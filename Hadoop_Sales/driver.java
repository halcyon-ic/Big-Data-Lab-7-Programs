package sales;
import java.io.*;
import java.util.*;
import org.apache.hadoop.mapred.*;
import org.apache.hadoop.io.*;
import org.apache.hadoop.fs.Path;

public class driver
{
    public static void main(String args[]) throws IOException
    {
   	 JobConf conf=new JobConf(driver.class);
   	 conf.setMapperClass(mapper.class);
   	 conf.setReducerClass(reducer.class);
   	 conf.setOutputKeyClass(Text.class);
   	 conf.setOutputValueClass(IntWritable.class);
   	 FileInputFormat.addInputPath(conf, new Path(args[0]));
   	 FileOutputFormat.setOutputPath(conf,new Path(args[1]));
   	 JobClient.runJob(conf);
    }
}

/*
EXECUTION STEPS - Hadoop Program: Sales Analysis
Copy these commands into Ubuntu terminal for practice.

cd ~/BDL_7_priority_practice_pack/Hadoop_Sales
rm -rf sales sales.jar
javac -classpath "$(hadoop classpath)" -d . driver.java mapper.java reducer.java
jar -cvf sales.jar -C . sales
hdfs dfs -mkdir -p /bdl/sales/input
hdfs dfs -put -f sales.csv /bdl/sales/input/
hdfs dfs -rm -r -f /bdl/sales/output
hadoop jar sales.jar sales.driver /bdl/sales/input /bdl/sales/output
hdfs dfs -cat /bdl/sales/output/part-00000
*/
