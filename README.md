# Big Data Lab - 7 Priority Practice Programs

This repository contains the 7 Big Data Lab programs practised for execution and viva demonstration.

## Program List and Problem Statements

1. **Spark Program 1 - Word and Character Count**  
   Create an RDD from a paragraph, count the number of lines, split the paragraph into words, and print each word with its character length.

2. **Spark Program 2 - Weather Minimum and Maximum Temperature**  
   Read a weather report file using PySpark and calculate the minimum and maximum temperature for each year.

3. **Spark Program 3 - Insurance Data Analysis**  
   Read an insurance CSV dataset using PySpark and calculate construction/building count and county-name frequency.

4. **Pig Program 1 - Crop Production**  
   Load crop production data using Pig Latin and calculate the total production for each crop. The full-task file also includes average production per year, Karnataka crop filtering, and total area per crop for 2010.

5. **Hadoop MapReduce Program 1 - Word Count**  
   Use Mapper and Reducer classes to count the frequency of each word from an input text file.

6. **Hadoop MapReduce Program 2 - Odd Even**  
   Use Mapper and Reducer classes to classify numbers as odd or even, then calculate sum and count for each category.

7. **Hadoop MapReduce Program 3 - Sales Analysis**  
   Use Mapper and Reducer classes to process sales data and calculate totals based on country and card type.

---

## Folder Structure

```text
BDL_7_priority_practice_pack/
├── Spark_Programs/
│   ├── spark_program1_word.py
│   ├── spark_program2_weather.py
│   ├── spark_program3_insurance.py
│   ├── weather_report.txt
│   └── insurance_data.csv
├── Pig_CropProduction/
│   ├── crop_total_production_only.pig
│   ├── crop_production_all_tasks.pig
│   └── crop_production.csv
├── Hadoop_WordCount/
│   ├── driver.java
│   ├── mapper.java
│   ├── reducer.java
│   └── input.txt
├── Hadoop_OddEven/
│   ├── driver.java
│   ├── mapper.java
│   ├── reducer.java
│   └── input.txt
└── Hadoop_Sales/
    ├── driver.java
    ├── mapper.java
    ├── reducer.java
    └── sales.csv
```

---

## General Setup

Start Hadoop services before running Hadoop MapReduce programs:

```bash
start-dfs.sh
start-yarn.sh
jps
```

Expected important processes in `jps`:

```text
NameNode
DataNode
ResourceManager
NodeManager
```

---

## Spark Program Execution

### Spark Program 1

```bash
cd ~/BDL_7_priority_practice_pack/Spark_Programs
spark-submit spark_program1_word.py
```

### Spark Program 2

```bash
cd ~/BDL_7_priority_practice_pack/Spark_Programs
rm -rf min_temp_output max_temp_output
spark-submit spark_program2_weather.py weather_report.txt min_temp_output max_temp_output
cat min_temp_output/part-00000
cat max_temp_output/part-00000
```

### Spark Program 3

```bash
cd ~/BDL_7_priority_practice_pack/Spark_Programs
rm -rf building_count_output county_frequency_output
spark-submit spark_program3_insurance.py insurance_data.csv building_count_output county_frequency_output
cat building_count_output/part-00000
cat county_frequency_output/part-00000
```

---

## Pig Program Execution

```bash
cd ~/BDL_7_priority_practice_pack/Pig_CropProduction
pig -x local crop_total_production_only.pig
```

Alternative full-task file:

```bash
pig -x local crop_production_all_tasks.pig
```

---

## Hadoop MapReduce Execution

### Hadoop Word Count

```bash
cd ~/BDL_7_priority_practice_pack/Hadoop_WordCount
rm -rf wordcount wordcount.jar
javac -classpath "$(hadoop classpath)" -d . driver.java mapper.java reducer.java
jar -cvf wordcount.jar -C . wordcount
hdfs dfs -mkdir -p /bdl/wordcount/input
hdfs dfs -put -f input.txt /bdl/wordcount/input/
hdfs dfs -rm -r -f /bdl/wordcount/output
hadoop jar wordcount.jar wordcount.driver /bdl/wordcount/input /bdl/wordcount/output
hdfs dfs -cat /bdl/wordcount/output/part-00000
```

### Hadoop Odd Even

```bash
cd ~/BDL_7_priority_practice_pack/Hadoop_OddEven
rm -rf oddeven oddeven.jar
javac -classpath "$(hadoop classpath)" -d . driver.java mapper.java reducer.java
jar -cvf oddeven.jar -C . oddeven
hdfs dfs -mkdir -p /bdl/oddeven/input
hdfs dfs -put -f input.txt /bdl/oddeven/input/
hdfs dfs -rm -r -f /bdl/oddeven/output
hadoop jar oddeven.jar oddeven.driver /bdl/oddeven/input /bdl/oddeven/output
hdfs dfs -cat /bdl/oddeven/output/part-00000
```

### Hadoop Sales

```bash
cd ~/BDL_7_priority_practice_pack/Hadoop_Sales
rm -rf sales sales.jar
javac -classpath "$(hadoop classpath)" -d . driver.java mapper.java reducer.java
jar -cvf sales.jar -C . sales
hdfs dfs -mkdir -p /bdl/sales/input
hdfs dfs -put -f sales.csv /bdl/sales/input/
hdfs dfs -rm -r -f /bdl/sales/output
hadoop jar sales.jar sales.driver /bdl/sales/input /bdl/sales/output
hdfs dfs -cat /bdl/sales/output/part-00000
```

---

## Note

Execution steps have also been added as commented blocks at the end of the respective program files so they can be copied during practice.
