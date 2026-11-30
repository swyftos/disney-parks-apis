package com.snap.camerakit.internal;

import com.looksery.sdk.InstrumentationDelegatesFactory;
import com.looksery.sdk.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cv2 implements InstrumentationDelegatesFactory {
    public static final cv2 a = new cv2();
    public static final in3 b;
    public static final m50 c;
    public static volatile boolean d;

    static {
        in3 in3Var = new in3();
        b = in3Var;
        c = new m50(in3Var);
    }

    public static final void a(Logger.LogLevel logLevel, String str) {
        b.a(new y56(logLevel, str));
        if (d) {
            fu0.a.a("LensesNative", str, new Object[0]);
        }
    }

    public final Logger newLogger() {
        return new Logger() { // from class: com.snap.camerakit.internal.bv2
            public final void printMessage(Logger.LogLevel logLevel, String str) {
                cv2.a(logLevel, str);
            }
        };
    }
}
