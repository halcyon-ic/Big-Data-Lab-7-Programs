crop_prod = LOAD 'crop_production.csv' USING PigStorage(',') AS (State_Name:chararray, District_Name:chararray, Crop_Year:int, Season:chararray, Crop:chararray, Area:float, Production:float);
DESCRIBE crop_prod;
total_production = GROUP crop_prod BY Crop;
sum_production = FOREACH total_production GENERATE group AS Crop, SUM(crop_prod.Production) AS Total_Production;
DUMP sum_production;

/*
EXECUTION STEPS - Pig Program 1: Crop Production
Copy these commands into Ubuntu terminal for practice.

cd ~/BDL_7_priority_practice_pack/Pig_CropProduction
pig -x local crop_total_production_only.pig

Alternative full-task file:
pig -x local crop_production_all_tasks.pig
*/
