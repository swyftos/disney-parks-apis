package com.disney.wdpro.support.util;

import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class StringUtils {
    private static final String COUNTRY_US = "US";
    private static final String LANGUAGE_EN = "en";

    public static String changeToEnglishQuotation(String str) {
        return (Locale.getDefault().getLanguage().equalsIgnoreCase("en") && Locale.getDefault().getCountry().equalsIgnoreCase(COUNTRY_US)) ? str.replaceAll("“(.*?)”", "\"$1\"").replace("‘", "'").replaceAll("’", "'") : str;
    }
}
