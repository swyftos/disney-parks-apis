package com.braze.managers;

import p144kotlin.jvm.internal.C4446q;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final /* synthetic */ class d0 extends C4446q implements Ka.l {
    public d0(g0 g0Var) {
        super(1, g0Var, g0.class, "ingestDustMessages", "ingestDustMessages$android_sdk_base_release(Lcom/braze/models/dust/IDustMessage;)V", 0);
    }

    @Override // Ka.l
    public final Object invoke(Object obj) {
        com.braze.models.dust.g p10 = (com.braze.models.dust.g) obj;
        C4448t.f(p10, "p0");
        ((g0) this.receiver).a(p10);
        return G.f62060a;
    }
}
