package com.disney.wdpro.ma.orion.ui.confirmation.v2.di;

import android.content.Context;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory implements e<MAAccessibilityManager> {
    private final j<Context> contextProvider;
    private final OrionGeniePlusV2PaymentConfirmedFragmentModule module;

    private OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(OrionGeniePlusV2PaymentConfirmedFragmentModule orionGeniePlusV2PaymentConfirmedFragmentModule, j<Context> jVar) {
        this.module = orionGeniePlusV2PaymentConfirmedFragmentModule;
        this.contextProvider = jVar;
    }

    public static OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory create(OrionGeniePlusV2PaymentConfirmedFragmentModule orionGeniePlusV2PaymentConfirmedFragmentModule, j<Context> jVar) {
        return new OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(orionGeniePlusV2PaymentConfirmedFragmentModule, jVar);
    }

    public static MAAccessibilityManager provideMAAccessibilityManager$orion_ui_release(OrionGeniePlusV2PaymentConfirmedFragmentModule orionGeniePlusV2PaymentConfirmedFragmentModule, Context context) {
        return (MAAccessibilityManager) i.e(orionGeniePlusV2PaymentConfirmedFragmentModule.provideMAAccessibilityManager$orion_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityManager m98get() {
        return provideMAAccessibilityManager$orion_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
