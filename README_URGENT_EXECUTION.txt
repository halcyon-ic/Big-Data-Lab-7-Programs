BDL 7 Priority Practice Pack

Folder order:
1. Spark_Programs
2. Pig_CropProduction
3. Hadoop_WordCount
4. Hadoop_OddEven
5. Hadoop_Sales

SPARK EXECUTION:
cd Spark_Programs
spark-submit spark_program1_word.py
rm -rf weather_min weather_max
spark-submit spark_program2_weather.py weather_report.txt weather_min weather_max
cat weather_min/*
cat weather_max/*
rm -rf insurance_building insurance_county
spark-submit spark_program3_insurance.py insurance_data.csv insurance_building insurance_county
cat insurance_building/*
cat insurance_county/*

PIG EXECUTION:
cd ../Pig_CropProduction
pig -x local crop_total_production_only.pig
# or for all tasks:
pig -x local crop_production_all_tasks.pig

HADOOP MAPREDUCE EXECUTION PATTERN:
# Ensure hadoop command and CLASSPATH are configured.
# For each Hadoop folder:
cd Hadoop_WordCount
javac -d . *.java
# package name is wordcount, oddeven, or sales depending on folder
# WordCount:
echo Main-Class: wordcount.driver > Manifest.txt
jar cfm wordcount.jar Manifest.txt wordcount/*.class
rm -rf output
hadoop jar wordcount.jar input.txt output
cat output/*

# OddEven:
cd ../Hadoop_OddEven
javac -d . *.java
echo Main-Class: oddeven.driver > Manifest.txt
jar cfm oddeven.jar Manifest.txt oddeven/*.class
rm -rf output
hadoop jar oddeven.jar input.txt output
cat output/*

# Sales:
cd ../Hadoop_Sales
javac -d . *.java
echo Main-Class: sales.driver > Manifest.txt
jar cfm sales.jar Manifest.txt sales/*.class
rm -rf output
hadoop jar sales.jar sales.csv output
cat output/*
