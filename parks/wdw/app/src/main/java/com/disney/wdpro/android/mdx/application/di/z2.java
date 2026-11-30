package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: classes32.dex */
public final class z2 implements jm0.e<DineConfiguration> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<DestinationCode> destinationCodeProvider;
    private final jm0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final w2 module;

    private z2(w2 w2Var, jm0.j<Context> jVar, jm0.j<DestinationCode> jVar2, jm0.j<GlobalResourceManager> jVar3) {
        this.module = w2Var;
        this.contextProvider = jVar;
        this.destinationCodeProvider = jVar2;
        this.globalResourceManagerProvider = jVar3;
    }

    public static z2 a(w2 w2Var, jm0.j<Context> jVar, jm0.j<DestinationCode> jVar2, jm0.j<GlobalResourceManager> jVar3) {
        return new z2(w2Var, jVar, jVar2, jVar3);
    }

    public static DineConfiguration c(w2 w2Var, Context context, DestinationCode destinationCode, GlobalResourceManager globalResourceManager) {
        return (DineConfiguration) jm0.i.e(w2Var.c(context, destinationCode, globalResourceManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DineConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
