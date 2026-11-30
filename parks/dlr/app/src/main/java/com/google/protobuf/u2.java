package com.google.protobuf;

import java.util.Collections;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class u2 {
    private static final Logger b = Logger.getLogger(u2.class.getName());
    private final Map<String, q.b> a;

    private static class a {
        private static final u2 a = new u2(Collections.EMPTY_MAP);
    }

    u2(Map<String, q.b> map) {
        this.a = map;
    }

    public static u2 c() {
        return a.a;
    }

    private static String d(String str) throws n0 {
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length > 1) {
            return strArrSplit[strArrSplit.length - 1];
        }
        throw new n0("Invalid type url found: " + str);
    }

    public q.b a(String str) {
        return this.a.get(str);
    }

    public final q.b b(String str) throws n0 {
        return a(d(str));
    }
}
