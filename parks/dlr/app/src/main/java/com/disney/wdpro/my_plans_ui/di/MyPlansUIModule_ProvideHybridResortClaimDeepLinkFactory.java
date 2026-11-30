package com.disney.wdpro.my_plans_ui.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.my_plans_ui.ui.activity.ResortHybridEnvironment;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class MyPlansUIModule_ProvideHybridResortClaimDeepLinkFactory implements tk0.e<a0> {
    private final j<Context> contextProvider;
    private final j<ResortHybridEnvironment> environmentProvider;
    private final MyPlansUIModule module;

    private MyPlansUIModule_ProvideHybridResortClaimDeepLinkFactory(MyPlansUIModule myPlansUIModule, j<Context> jVar, j<ResortHybridEnvironment> jVar2) {
        this.module = myPlansUIModule;
        this.contextProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static MyPlansUIModule_ProvideHybridResortClaimDeepLinkFactory create(MyPlansUIModule myPlansUIModule, j<Context> jVar, j<ResortHybridEnvironment> jVar2) {
        return new MyPlansUIModule_ProvideHybridResortClaimDeepLinkFactory(myPlansUIModule, jVar, jVar2);
    }

    public static a0 provideHybridResortClaimDeepLink(MyPlansUIModule myPlansUIModule, Context context, ResortHybridEnvironment resortHybridEnvironment) {
        return (a0) i.e(myPlansUIModule.provideHybridResortClaimDeepLink(context, resortHybridEnvironment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m258get() {
        return provideHybridResortClaimDeepLink(this.module, (Context) this.contextProvider.get(), (ResortHybridEnvironment) this.environmentProvider.get());
    }
}
