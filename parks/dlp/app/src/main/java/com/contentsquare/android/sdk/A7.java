package com.contentsquare.android.sdk;

import ch.qos.logback.core.joran.action.Action;
import com.contentsquare.android.core.features.logging.Logger;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class A7 {

    @NotNull
    public final Logger a = new Logger("TimeCollector");

    @NotNull
    public final LinkedHashMap b = new LinkedHashMap();

    @NotNull
    public final LinkedHashMap c = new LinkedHashMap();

    public static void a(A7 a7, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        a7.getClass();
        Intrinsics.checkNotNullParameter(str, Action.KEY_ATTRIBUTE);
        if (!a7.b.containsKey(str)) {
            a7.b.put(str, Long.valueOf(jCurrentTimeMillis));
            return;
        }
        a7.a.d("Time measurement with key \"" + str + "\" already in progress");
    }

    public static void b(A7 a7, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        a7.getClass();
        Intrinsics.checkNotNullParameter(str, Action.KEY_ATTRIBUTE);
        if (!a7.b.containsKey(str)) {
            a7.a.d("Time measurement with key \"" + str + "\" not started");
            return;
        }
        Long l = (Long) a7.b.get(str);
        if (l != null) {
            long jLongValue = jCurrentTimeMillis - l.longValue();
            if (a7.c.containsKey(str)) {
                List list = (List) a7.c.get(str);
                if (list != null) {
                    list.add(Long.valueOf(jLongValue));
                }
            } else {
                a7.c.put(str, CollectionsKt.mutableListOf(new Long[]{Long.valueOf(jLongValue)}));
            }
        }
    }
}
