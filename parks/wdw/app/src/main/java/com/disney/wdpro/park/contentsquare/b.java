package com.disney.wdpro.park.contentsquare;

import android.content.Context;

/* JADX INFO: loaded from: classes22.dex */
public final class b implements jm0.e<a> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<h> enablementPolicyProvider;
    private final jm0.j<k> screenMappingsProvider;
    private final jm0.j<c> sdkProvider;

    private b(jm0.j<Context> jVar, jm0.j<k> jVar2, jm0.j<h> jVar3, jm0.j<c> jVar4) {
        this.contextProvider = jVar;
        this.screenMappingsProvider = jVar2;
        this.enablementPolicyProvider = jVar3;
        this.sdkProvider = jVar4;
    }

    public static b a(jm0.j<Context> jVar, jm0.j<k> jVar2, jm0.j<h> jVar3, jm0.j<c> jVar4) {
        return new b(jVar, jVar2, jVar3, jVar4);
    }

    public static a c(Context context, k kVar, h hVar, c cVar) {
        return new a(context, kVar, hVar, cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (k) this.screenMappingsProvider.get(), (h) this.enablementPolicyProvider.get(), (c) this.sdkProvider.get());
    }
}
