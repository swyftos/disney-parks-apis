package com.disney.wdpro.my_plans_ui.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class MyPlansUIModule_ProvideEnchantingExtrasDeepLinksFactory implements jm0.e<c0> {
    private final j<Context> contextProvider;
    private final MyPlansUIModule module;

    private MyPlansUIModule_ProvideEnchantingExtrasDeepLinksFactory(MyPlansUIModule myPlansUIModule, j<Context> jVar) {
        this.module = myPlansUIModule;
        this.contextProvider = jVar;
    }

    public static MyPlansUIModule_ProvideEnchantingExtrasDeepLinksFactory create(MyPlansUIModule myPlansUIModule, j<Context> jVar) {
        return new MyPlansUIModule_ProvideEnchantingExtrasDeepLinksFactory(myPlansUIModule, jVar);
    }

    public static c0 provideEnchantingExtrasDeepLinks(MyPlansUIModule myPlansUIModule, Context context) {
        return (c0) i.e(myPlansUIModule.provideEnchantingExtrasDeepLinks(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m252get() {
        return provideEnchantingExtrasDeepLinks(this.module, (Context) this.contextProvider.get());
    }
}
