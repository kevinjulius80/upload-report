#!/bin/bash

app="uploadreport-1.0.0.jar"
maxInstance=1
acummulator=1
exprdefault=0
pidfile="uploadreport.pid"
logfile="config/logback.xml"
configfile="config/application.properties"
trxname="uploadreport"
trxlog="out-uploadreport.log"

get_property_value() {
	key="$1"
	value=$(grep "^$key=" "$configfile" | cut -d'=' -f2-)
	echo "$value"
}

case $1 in
start)
	#check number of currently running instances
	if [ -f $pidfile ];
	then
		pids=$(<$pidfile)
		pidArr=($pids)
		exprdefault=${#pidArr[@]}
		if [ "$maxInstance" -le "${#pidArr[@]}" ];
		then
			echo "Too many instance running, please stop one of them"
			exit 2
		fi
	else
		#backup the previous log
		if [ -f $trxlog ];			
		then
			# curdate=`date +%Y%m%d_%H%M%S`
			# if [ ! -d "log" ];
			# then
			# 	mkdir "log"
			# fi
			rm $trxlog
		fi
	fi

	#start the messageincallback

	finalexpr=$(expr $acummulator + $exprdefault)
	echo "Starting $trxname"
	java -Dlogback.configurationFile=$logfile -jar $app -f $configfile > $trxlog 2>&1 &
	#java -Xmx512M -jar $app -f $configfile > $trxlog 2>&1 &
	pid=$!
	echo "$trxname started ($pid)"

	#save the pid into file	
	if [ -f $pidfile ];
	then
		echo -n " $pid" >> $pidfile
	else
		# backup the previous log
		# if [ -f $trxlog ];			
		# then
		# 	curdate=`date +%Y%m%d_%H%M%S`
		# 	rm $trxlog
		# fi
		echo -n $pid > $pidfile
	fi
	;;
force-stop)
	if [ -f $pidfile ];
	then
		#stop messageincallback
		pids=$(<$pidfile)
		pidArr=($pids)
		
		lastPid=${pidArr[@]: -1:1}

		kill -15 $lastPid
		echo "Please wait for 10 Seconds to kill application"
		sleep 10
        	#kill -9 $lastPid
		#echo "messageincallback $trxname with pid=$lastPid has been stopped"

		#rewrite pidfile
		if [ 1 = ${#pidArr[@]} ];
		then
			rm -f $pidfile
		else
			afterPid=("${pidArr[@]/$lastPid}")
			echo -n "${afterPid[@]}" > $pidfile
		fi
	else
		echo "Previous instance not found, please start it first"
	fi
	;;
stop)
	if [ -f $pidfile ];
	then
		#stop messageincallback
		pids=$(<$pidfile)
		pidArr=($pids)

		lastPid=${pidArr[@]: -1:1}

		app_port=$(get_property_value "server.port")
		response=$(curl -s "http://localhost:9083/stopconsume")
		echo "Do not force stop, or it will cause data loss"
		echo "Preparing to stop... it might be take a while..."

		# Compare the response content
		expected_content="readytostop"

		if [ "$response" = "$expected_content" ]; then
			kill -15 $lastPid
			echo "Please wait for 2 Seconds to kill application"
			sleep 2
			kill -9 $lastPid
			echo "$trxname with pid=$lastPid has been stopped"

			#rewrite pidfile
			if [ 1 = ${#pidArr[@]} ];
			then
				rm -f $pidfile
			else
				afterPid=("${pidArr[@]/$lastPid}")
				echo -n "${afterPid[@]}" > $pidfile
			fi
		else
			echo "Response does not match expected content. App won't be stopped"
		fi
	else
		echo "Previous instance not found, please start it first"
	fi
	;;
stop-all)
	#stop all messageincallback
	pids=$(<$pidfile)
        
	kill -15 $pids		
	echo "Please wait for 10 seconds to kill application"
	sleep 10
	echo "Stoping all $trxname with $pids"	
	kill -9 $pids
	rm -f $pidfile	
	;;
*)
	echo "Usage: ./start.sh <start|stop|force-stop|stop-all>"
	exit 1
	;;
esac

exit 0
