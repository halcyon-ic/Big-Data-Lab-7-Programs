package wordcount;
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
EXECUTION STEPS - Hadoop Program: Word Count
Copy these commands into Ubuntu terminal for practice.

cd ~/BDL_7_priority_practice_pack/Hadoop_WordCount
rm -rf wordcount wordcount.jar
javac -classpath "$(hadoop classpath)" -d . driver.java mapper.java reducer.java
jar -cvf wordcount.jar -C . wordcount
hdfs dfs -mkdir -p /bdl/wordcount/input
hdfs dfs -put -f input.txt /bdl/wordcount/input/
hdfs dfs -rm -r -f /bdl/wordcount/output
hadoop jar wordcount.jar wordcount.driver /bdl/wordcount/input /bdl/wordcount/output
hdfs dfs -cat /bdl/wordcount/output/part-00000
*/
