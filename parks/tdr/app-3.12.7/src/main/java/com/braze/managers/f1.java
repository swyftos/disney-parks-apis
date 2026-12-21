package com.braze.managers;

import com.braze.support.BrazeLogger;
import p144kotlin.jvm.internal.C4446q;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final /* synthetic */ class f1 extends C4446q implements Ka.r {
    public f1(h1 h1Var) {
        super(4, h1Var, h1.class, "log", "log$android_sdk_base_release(Ljava/lang/String;Lcom/braze/support/BrazeLogger$Priority;Ljava/lang/String;Ljava/lang/Throwable;)V", 0);
    }

    @Override // Ka.r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        String p10 = (String) obj;
        BrazeLogger.Priority p11 = (BrazeLogger.Priority) obj2;
        String p12 = (String) obj3;
        C4448t.f(p10, "p0");
        C4448t.f(p11, "p1");
        C4448t.f(p12, "p2");
        ((h1) this.receiver).a(p10, p11, p12, (Throwable) obj4);
        return G.f62060a;
    }
}
