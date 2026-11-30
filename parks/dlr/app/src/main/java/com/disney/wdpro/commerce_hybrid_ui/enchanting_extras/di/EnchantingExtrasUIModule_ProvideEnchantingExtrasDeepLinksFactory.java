package com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class EnchantingExtrasUIModule_ProvideEnchantingExtrasDeepLinksFactory implements e<a0> {
    private final j<Context> contextProvider;
    private final EnchantingExtrasUIModule module;

    private EnchantingExtrasUIModule_ProvideEnchantingExtrasDeepLinksFactory(EnchantingExtrasUIModule enchantingExtrasUIModule, j<Context> jVar) {
        this.module = enchantingExtrasUIModule;
        this.contextProvider = jVar;
    }

    public static EnchantingExtrasUIModule_ProvideEnchantingExtrasDeepLinksFactory create(EnchantingExtrasUIModule enchantingExtrasUIModule, j<Context> jVar) {
        return new EnchantingExtrasUIModule_ProvideEnchantingExtrasDeepLinksFactory(enchantingExtrasUIModule, jVar);
    }

    public static a0 provideEnchantingExtrasDeepLinks(EnchantingExtrasUIModule enchantingExtrasUIModule, Context context) {
        return (a0) i.e(enchantingExtrasUIModule.provideEnchantingExtrasDeepLinks(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m38get() {
        return provideEnchantingExtrasDeepLinks(this.module, (Context) this.contextProvider.get());
    }
}
