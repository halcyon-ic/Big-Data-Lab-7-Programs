import sys
from pyspark import SparkContext

if(len(sys.argv)!=4):
    print("Provide Input File and Output Directory")
    sys.exit(0)

sc =SparkContext()
f = sc.textFile(sys.argv[1])

# Construction building or Count of building
temp=f.map(lambda x: (x.split(',')[16],1))
data=temp.countByKey()
dd=sc.parallelize(data.items())
dd.saveAsTextFile(sys.argv[2])

# County name and its frequency
temp=f.map(lambda x: (x.split(',')[2],1))
data=temp.countByKey()
dd=sc.parallelize(data.items())
dd.saveAsTextFile(sys.argv[3])

"""
EXECUTION STEPS - Spark Program 3: Insurance Data Analysis
Copy these commands into Ubuntu terminal for practice.

cd ~/BDL_7_priority_practice_pack/Spark_Programs
rm -rf building_count_output county_frequency_output
spark-submit spark_program3_insurance.py insurance_data.csv building_count_output county_frequency_output
cat building_count_output/part-00000
cat county_frequency_output/part-00000
"""
