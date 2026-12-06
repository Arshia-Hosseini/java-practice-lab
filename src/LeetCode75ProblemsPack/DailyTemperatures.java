package LeetCode75ProblemsPack;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/*
Given an array of integers temperatures represents the daily temperatures,
 return an array answer such that answer[i] is the number of days you have to wait after the ith day to get a warmer temperature.
 If there is no future day for which this is possible, keep answer[i] == 0 instead.
 */
public class DailyTemperatures {
    public static int[] dailyTemperatures(int[] temperatures) {


        int[]daysToWait = new int[temperatures.length];


        for(int i=0;i<temperatures.length;i++){

            for(int j = i+1; j<temperatures.length;j++){
                if(temperatures[i] < temperatures[j]){
                    daysToWait[i] = j-i;
                    break;
                }

            }
        }

    return daysToWait;

    }

    public static void main(String[] args){
        int[] temperatures = new int[]{73, 74, 75, 71, 69, 72, 76, 73};
        System.out.println(java.util.Arrays.toString(dailyTemperatures(temperatures)));
    }
}
