package com.disney.wdpro.ma.orion.ui.confirmation.di;

import android.content.Context;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPaymentConfirmedFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory implements e<MAAccessibilityManager> {
    private final j<Context> contextProvider;
    private final OrionPaymentConfirmedFragmentModule module;

    private OrionPaymentConfirmedFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule, j<Context> jVar) {
        this.module = orionPaymentConfirmedFragmentModule;
        this.contextProvider = jVar;
    }

    public static OrionPaymentConfirmedFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory create(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule, j<Context> jVar) {
        return new OrionPaymentConfirmedFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(orionPaymentConfirmedFragmentModule, jVar);
    }

    public static MAAccessibilityManager provideMAAccessibilityManager$orion_ui_release(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule, Context context) {
        return (MAAccessibilityManager) i.e(orionPaymentConfirmedFragmentModule.provideMAAccessibilityManager$orion_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityManager m81get() {
        return provideMAAccessibilityManager$orion_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
