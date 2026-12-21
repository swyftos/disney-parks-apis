package com.wdpr.ee.ra.rahybrid.util;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Constants {
    public static final Pattern IMAGE_PATTERN = Pattern.compile("(?:([^:/?#]+):)?(?://([^/?#]*))?([^?#]*\\.(?:jpg|gif|png))(?:\\?([^#]*))?(?:#(.*))?");
    public static final Pattern JS_PATTERN = Pattern.compile("(?:([^:/?#]+):)?(?://([^/?#]*))?([^?#]*\\.(?:js))(?:\\?([^#]*))?(?:#(.*))?");
    public static final Pattern CSS_PATTERN = Pattern.compile("(?:([^:/?#]+):)?(?://([^/?#]*))?([^?#]*\\.(?:css))(?:\\?([^#]*))?(?:#(.*))?");

    public static String getSSOErrorCode(String str) {
        return str;
    }
}
