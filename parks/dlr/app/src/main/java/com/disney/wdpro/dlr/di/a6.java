package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class a6 implements tk0.e<DineConfiguration> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final y5 module;

    private a6(y5 y5Var, tk0.j<Context> jVar, tk0.j<DestinationCode> jVar2, tk0.j<GlobalResourceManager> jVar3) {
        this.module = y5Var;
        this.contextProvider = jVar;
        this.destinationCodeProvider = jVar2;
        this.globalResourceManagerProvider = jVar3;
    }

    public static a6 a(y5 y5Var, tk0.j<Context> jVar, tk0.j<DestinationCode> jVar2, tk0.j<GlobalResourceManager> jVar3) {
        return new a6(y5Var, jVar, jVar2, jVar3);
    }

    public static DineConfiguration c(y5 y5Var, Context context, DestinationCode destinationCode, GlobalResourceManager globalResourceManager) {
        return (DineConfiguration) tk0.i.e(y5Var.b(context, destinationCode, globalResourceManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DineConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
