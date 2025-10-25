package org.xlys.tech.design.creationalPattern.factoryPattern.bestPractise;

import java.text.NumberFormat;
import java.util.Calendar;

public class BestPractise {


    public static void main(String[] args) {
        /*
         * case 1: java.util.Calendar ---> CalendarProviderImpl
         * */
        Calendar cal = Calendar.getInstance();

        // case 2: java.util.Calendar ---> CalendarProviderImpl
        NumberFormat nf = NumberFormat.getInstance();

//        case 3: java.util.ResourceBundle
        /**
         *
         * public static final Control getControl(List<String> formats) {
         *             if (formats.equals(Control.FORMAT_PROPERTIES)) {
         *                 return SingleFormatControl.PROPERTIES_ONLY;
         *             }
         *             if (formats.equals(Control.FORMAT_CLASS)) {
         *                 return SingleFormatControl.CLASS_ONLY;
         *             }
         *             if (formats.equals(Control.FORMAT_DEFAULT)) {
         *                 return Control.INSTANCE;
         *             }
         *             throw new IllegalArgumentException();
         *         }
         *
         * */
    }
}
