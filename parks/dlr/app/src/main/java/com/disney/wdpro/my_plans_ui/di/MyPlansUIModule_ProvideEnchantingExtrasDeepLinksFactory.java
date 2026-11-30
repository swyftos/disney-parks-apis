package com.disney.wdpro.my_plans_ui.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class MyPlansUIModule_ProvideEnchantingExtrasDeepLinksFactory implements tk0.e<a0> {
    private final j<Context> contextProvider;
    private final MyPlansUIModule module;

    private MyPlansUIModule_ProvideEnchantingExtrasDeepLinksFactory(MyPlansUIModule myPlansUIModule, j<Context> jVar) {
        this.module = myPlansUIModule;
        this.contextProvider = jVar;
    }

    public static MyPlansUIModule_ProvideEnchantingExtrasDeepLinksFactory create(MyPlansUIModule myPlansUIModule, j<Context> jVar) {
        return new MyPlansUIModule_ProvideEnchantingExtrasDeepLinksFactory(myPlansUIModule, jVar);
    }

    public static a0 provideEnchantingExtrasDeepLinks(MyPlansUIModule myPlansUIModule, Context context) {
        return (a0) i.e(myPlansUIModule.provideEnchantingExtrasDeepLinks(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m252get() {
        return provideEnchantingExtrasDeepLinks(this.module, (Context) this.contextProvider.get());
    }
}
