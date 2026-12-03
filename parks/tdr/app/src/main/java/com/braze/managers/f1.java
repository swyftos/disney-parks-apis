package com.braze.managers;

import com.braze.support.BrazeLogger;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final /* synthetic */ class f1 extends kotlin.jvm.internal.q implements Ka.r {
    public f1(h1 h1Var) {
        super(4, h1Var, h1.class, "log", "log$android_sdk_base_release(Ljava/lang/String;Lcom/braze/support/BrazeLogger$Priority;Ljava/lang/String;Ljava/lang/Throwable;)V", 0);
    }

    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        String str = (String) obj;
        BrazeLogger.Priority priority = (BrazeLogger.Priority) obj2;
        String str2 = (String) obj3;
        kotlin.jvm.internal.t.f(str, "p0");
        kotlin.jvm.internal.t.f(priority, "p1");
        kotlin.jvm.internal.t.f(str2, "p2");
        ((h1) ((kotlin.jvm.internal.f) this).receiver).a(str, priority, str2, (Throwable) obj4);
        return G.a;
    }
}
