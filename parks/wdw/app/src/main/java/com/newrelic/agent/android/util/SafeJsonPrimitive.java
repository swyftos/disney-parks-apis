package com.newrelic.agent.android.util;

import com.newrelic.com.google.gson.q;

/* JADX INFO: loaded from: classes4.dex */
public class SafeJsonPrimitive {
    public static final char NULL_CHAR = ' ';
    public static final String NULL_STRING = "null";
    public static final Number NULL_NUMBER = Float.valueOf(Float.NaN);
    public static final Boolean NULL_BOOL = Boolean.FALSE;

    public static String checkNull(String str) {
        return str == null ? NULL_STRING : str;
    }

    public static q factory(Boolean bool) {
        return new q(checkNull(bool));
    }

    public static Boolean checkNull(Boolean bool) {
        return bool == null ? NULL_BOOL : bool;
    }

    public static q factory(Number number) {
        return new q(checkNull(number));
    }

    public static Number checkNull(Number number) {
        return number == null ? NULL_NUMBER : number;
    }

    public static q factory(String str) {
        return new q(checkNull(str));
    }

    public static Character checkNull(Character ch) {
        return Character.valueOf(ch == null ? NULL_CHAR : ch.charValue());
    }

    public static q factory(Character ch) {
        return new q(checkNull(ch));
    }

    public static q factory(Double d) {
        if (d.floatValue() > 2.1474836E9f && d.longValue() == d.doubleValue()) {
            return new q(Long.valueOf(d.longValue()));
        }
        return new q(checkNull(d));
    }
}
