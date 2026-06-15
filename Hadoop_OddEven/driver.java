package oddeven;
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
EXECUTION STEPS - Hadoop Program: Odd Even Sum and Count
Copy these commands into Ubuntu terminal for practice.

cd ~/BDL_7_priority_practice_pack/Hadoop_OddEven
rm -rf oddeven oddeven.jar
javac -classpath "$(hadoop classpath)" -d . driver.java mapper.java reducer.java
jar -cvf oddeven.jar -C . oddeven
hdfs dfs -mkdir -p /bdl/oddeven/input
hdfs dfs -put -f input.txt /bdl/oddeven/input/
hdfs dfs -rm -r -f /bdl/oddeven/output
hadoop jar oddeven.jar oddeven.driver /bdl/oddeven/input /bdl/oddeven/output
hdfs dfs -cat /bdl/oddeven/output/part-00000
*/
