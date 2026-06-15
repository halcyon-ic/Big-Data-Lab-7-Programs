import sys
if(len(sys.argv)!=4):
    print("Provide Input File and Output Directory")
    sys.exit(0)

from pyspark import SparkContext
sc =SparkContext()
f = sc.textFile(sys.argv[1])

temp=f.map(lambda x: (int(x[15:19]),int(x[87:92])))

mini=temp.reduceByKey(lambda a,b:a if a<b else b)
mini.saveAsTextFile(sys.argv[2])

maxi=temp.reduceByKey(lambda a,b:a if a>b else b)
maxi.saveAsTextFile(sys.argv[3])

"""
EXECUTION STEPS - Spark Program 2: Weather Minimum and Maximum Temperature
Copy these commands into Ubuntu terminal for practice.

cd ~/BDL_7_priority_practice_pack/Spark_Programs
rm -rf min_temp_output max_temp_output
spark-submit spark_program2_weather.py weather_report.txt min_temp_output max_temp_output
cat min_temp_output/part-00000
cat max_temp_output/part-00000
"""
