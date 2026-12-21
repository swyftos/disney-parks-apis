package com.google.android.gms.internal.play_billing;

import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3052r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3056s f29185a = new C3056s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Logger f29187c;

    C3052r0(Class cls) {
        this.f29186b = cls.getName();
    }

    final Logger a() {
        Logger logger = this.f29187c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f29185a) {
            try {
                Logger logger2 = this.f29187c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f29186b);
                this.f29187c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
