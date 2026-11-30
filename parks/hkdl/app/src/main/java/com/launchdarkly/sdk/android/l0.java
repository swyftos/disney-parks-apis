package com.launchdarkly.sdk.android;

import android.os.Build;
import com.launchdarkly.sdk.LDValue;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
abstract class l0 {

    class a implements ThreadFactory {
        final AtomicLong a = new AtomicLong(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
            threadNewThread.setName(String.format(Locale.ROOT, "LaunchDarkly-DefaultEventProcessor-%d", Long.valueOf(this.a.getAndIncrement())));
            threadNewThread.setDaemon(true);
            return threadNewThread;
        }
    }

    static mf0.i.a a(jf0.c cVar) {
        c1 c1VarB = cVar.b();
        String strH = cVar.h();
        com.launchdarkly.sdk.j jVarB = LDValue.c().f("customBaseURI", !s1.b.equals(c1VarB.b.b())).f("customEventsURI", !s1.c.equals(c1VarB.b.a())).f("customStreamURI", !s1.a.equals(c1VarB.b.c())).f("backgroundPollingDisabled", c1VarB.i()).f("evaluationReasonsRequested", c1VarB.j()).b("mobileKeyCount", c1VarB.f().size()).b("maxCachedUsers", c1VarB.d());
        c(jVarB, c1VarB.d);
        c(jVarB, c1VarB.e);
        c(jVarB, c1VarB.h);
        HashMap map = new HashMap();
        for (Map.Entry<String, String> entry : i1.e(cVar).b()) {
            map.put(entry.getKey(), entry.getValue());
        }
        return new mf0.i.a(strH, "android-client-sdk", "5.11.1", "Android", LDValue.c().b("androidSDKVersion", Build.VERSION.SDK_INT).a(), map, Collections.singletonList(jVarB.a()));
    }

    static ScheduledExecutorService b() {
        return Executors.newSingleThreadScheduledExecutor(new a());
    }

    private static void c(com.launchdarkly.sdk.j jVar, jf0.d<?> dVar) {
        if (dVar instanceof jf0.g) {
            LDValue lDValueB = ((jf0.g) dVar).b(null);
            for (String str : lDValueB.n()) {
                jVar.d(str, lDValueB.g(str));
            }
        }
    }
}
