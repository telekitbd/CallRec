#!/system/bin/sh
MODDIR=${0%/*}
LOG=/data/local/tmp/callrec.log
JAR=/data/local/tmp/callrec.jar
until [ "$(getprop sys.boot_completed)" = "1" ]; do sleep 5; done
sleep 15
rm -f $JAR $LOG
cp $MODDIR/recorder.jar $JAR
chmod 444 $JAR
touch $LOG
chown 2000:2000 $LOG
while [ ! -f $MODDIR/disable ]; do
  su 2000 -c "CLASSPATH=$JAR app_process /system/bin com.voip.callrec.Recorder" >> $LOG 2>&1
  sleep 10
done
