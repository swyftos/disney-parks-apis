package com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class EnchantingExtrasUIModule_ProvideEnchantingExtrasDeepLinksFactory implements e<c0> {
    private final j<Context> contextProvider;
    private final EnchantingExtrasUIModule module;

    private EnchantingExtrasUIModule_ProvideEnchantingExtrasDeepLinksFactory(EnchantingExtrasUIModule enchantingExtrasUIModule, j<Context> jVar) {
        this.module = enchantingExtrasUIModule;
        this.contextProvider = jVar;
    }

    public static EnchantingExtrasUIModule_ProvideEnchantingExtrasDeepLinksFactory create(EnchantingExtrasUIModule enchantingExtrasUIModule, j<Context> jVar) {
        return new EnchantingExtrasUIModule_ProvideEnchantingExtrasDeepLinksFactory(enchantingExtrasUIModule, jVar);
    }

    public static c0 provideEnchantingExtrasDeepLinks(EnchantingExtrasUIModule enchantingExtrasUIModule, Context context) {
        return (c0) i.e(enchantingExtrasUIModule.provideEnchantingExtrasDeepLinks(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m27get() {
        return provideEnchantingExtrasDeepLinks(this.module, (Context) this.contextProvider.get());
    }
}
