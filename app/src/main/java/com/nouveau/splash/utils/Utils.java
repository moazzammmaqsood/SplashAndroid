package com.nouveau.splash.utils;

import android.content.Context;
import android.widget.Toast;

import java.text.DateFormat;
import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Utils {


    public static void Message(String message, Context context){
        Toast.makeText(context,message,Toast.LENGTH_LONG).show();
    }

    public static String getDatetoString(Date date){

        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String strDate = dateFormat.format(date);
        return  strDate;

    }
    public  static String getLastMonth(){
        // Calendar.MONTH is 0-based; subtracting via add() also rolls the year back in January
        // (e.g. Jan 2027 -> "2026-Dec") instead of indexing months[-1].
        Calendar c=Calendar.getInstance();
        c.add(Calendar.MONTH, -1);
        String[] months = new DateFormatSymbols().getShortMonths();
        return c.get(Calendar.YEAR)+"-"+months[c.get(Calendar.MONTH)];

    }
    public  static String getToken(String token){
        return "Bearer="+token;
    }


    public static String getDatetoStringformatted(Date date) {
        DateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy");
        String strDate = dateFormat.format(date);
        return  strDate;
    }
}
