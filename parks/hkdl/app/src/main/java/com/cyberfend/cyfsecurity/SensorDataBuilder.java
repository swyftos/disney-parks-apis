package com.cyberfend.cyfsecurity;

import android.util.Pair;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import hq0.f0;
import hq0.s0;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class SensorDataBuilder {
    private static final SensorDataBuilder a = new SensorDataBuilder();
    public static volatile boolean b = false;

    @Instrumented
    class a implements Runnable {
        static String b;
        static GSJ c;

        static {
            a(false);
        }

        a() {
        }

        public static /* synthetic */ void a(boolean z) {
            if (z) {
                a(false);
            }
            b = s0.b("rxv|ZpeB^HjRGAHNq");
            c = s0.b("Hsq{\\cMJPLcBWc\fMbYBmd\n\u0012");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                SensorDataBuilder.this.initializeKeyN();
            } catch (Exception e) {
                LogInstrumentation.e(b, ((String) c) + e.getMessage(), e);
            }
        }
    }

    SensorDataBuilder() {
    }

    static SensorDataBuilder a() {
        return a;
    }

    public void b() {
        try {
            new Thread(new a()).start();
        } catch (Exception e) {
            f0.b(e);
        }
    }

    public native synchronized String buildN(ArrayList<Pair<String, String>> arrayList);

    public native synchronized void decryptN();

    public native synchronized void encryptKeyN();

    public native synchronized void initializeKeyN();
}
