package com.braze.support;

import com.braze.support.q;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.M;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f24853a = BrazeLogger.INSTANCE.getBrazeLogTag("HttpUtils");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SimpleDateFormat f24854b = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);

    public static final Long a(final String str) {
        try {
            Double dN = Ua.s.n(str);
            if (dN != null) {
                return Long.valueOf((long) (dN.doubleValue() * 1000));
            }
            Date date = f24854b.parse(str);
            if (date != null) {
                return Long.valueOf(date.getTime() - DateTimeUtils.nowInMilliseconds());
            }
            return null;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f24853a, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: b3.l1
                @Override // Ka.a
                public final Object invoke() {
                    return q.b(str);
                }
            }, 8, (Object) null);
            return null;
        }
    }

    public static final String b(String str) {
        return "Could not parse http-date value: " + str;
    }

    public static final LinkedHashMap a(Map map) {
        C4448t.f(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (((String) entry.getKey()) != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(M.d(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            C4448t.c(key);
            Locale US = Locale.US;
            C4448t.e(US, "US");
            String lowerCase = ((String) key).toLowerCase(US);
            C4448t.e(lowerCase, "toLowerCase(...)");
            linkedHashMap2.put(lowerCase, entry2.getValue());
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(M.d(linkedHashMap2.size()));
        for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
            linkedHashMap3.put(entry3.getKey(), C4423q.v0((Iterable) entry3.getValue(), null, null, null, 0, null, null, 63, null));
        }
        return linkedHashMap3;
    }
}
