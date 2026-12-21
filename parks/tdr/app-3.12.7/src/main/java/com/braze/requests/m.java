package com.braze.requests;

import com.braze.support.BrazeLogger;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class m {
    public static final String b(String str) {
        return "No RequestEndpointDestination found for name: " + str;
    }

    public final n a(final String name) {
        C4448t.f(name, "name");
        try {
            return n.valueOf(name);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: W2.M
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.m.b(name);
                }
            }, 4, (Object) null);
            return null;
        }
    }
}
