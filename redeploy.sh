#!/bin/bash
TOMCAT_PATH="/Users/agradipchakravorty/Downloads/apache-tomcat-9.0.119"

echo "🛑 Stopping Tomcat..."
sh $TOMCAT_PATH/bin/shutdown.sh 2>/dev/null

echo "🧹 Clearing out stale webapps and work caches..."
rm -rf $TOMCAT_PATH/webapps/cheque-ocr-1.0
rm -rf $TOMCAT_PATH/webapps/cheque-ocr-1.0.war
rm -rf $TOMCAT_PATH/work/Catalina/localhost/cheque-ocr-1.0

echo "📦 Packaging fresh build target via Maven..."
mvn clean package

echo "🚀 Injecting fresh .war deployment..."
cp target/cheque-ocr-1.0.war $TOMCAT_PATH/webapps/

echo "⚡ Revving up Tomcat Engine..."
sh $TOMCAT_PATH/bin/startup.sh

echo "✅ Redeployment Complete! Hit your browser refresh."
