package com.disney.wdpro.my_plans_ui.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.my_plans_ui.ui.activity.ResortHybridEnvironment;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class MyPlansUIModule_ProvideHybridDeepLinkCheckOutFactory implements jm0.e<c0> {
    private final j<Context> contextProvider;
    private final j<ResortHybridEnvironment> environmentProvider;
    private final MyPlansUIModule module;

    private MyPlansUIModule_ProvideHybridDeepLinkCheckOutFactory(MyPlansUIModule myPlansUIModule, j<Context> jVar, j<ResortHybridEnvironment> jVar2) {
        this.module = myPlansUIModule;
        this.contextProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static MyPlansUIModule_ProvideHybridDeepLinkCheckOutFactory create(MyPlansUIModule myPlansUIModule, j<Context> jVar, j<ResortHybridEnvironment> jVar2) {
        return new MyPlansUIModule_ProvideHybridDeepLinkCheckOutFactory(myPlansUIModule, jVar, jVar2);
    }

    public static c0 provideHybridDeepLinkCheckOut(MyPlansUIModule myPlansUIModule, Context context, ResortHybridEnvironment resortHybridEnvironment) {
        return (c0) i.e(myPlansUIModule.provideHybridDeepLinkCheckOut(context, resortHybridEnvironment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m256get() {
        return provideHybridDeepLinkCheckOut(this.module, (Context) this.contextProvider.get(), (ResortHybridEnvironment) this.environmentProvider.get());
    }
}
