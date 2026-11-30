package com.disney.wdpro.ma.orion.ui.pam.confirmation.di;

import android.content.Context;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamPaymentConfirmedFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory implements e<MAAccessibilityManager> {
    private final j<Context> contextProvider;
    private final OrionPamPaymentConfirmedFragmentModule module;

    private OrionPamPaymentConfirmedFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule, j<Context> jVar) {
        this.module = orionPamPaymentConfirmedFragmentModule;
        this.contextProvider = jVar;
    }

    public static OrionPamPaymentConfirmedFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory create(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule, j<Context> jVar) {
        return new OrionPamPaymentConfirmedFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(orionPamPaymentConfirmedFragmentModule, jVar);
    }

    public static MAAccessibilityManager provideMAAccessibilityManager$orion_ui_release(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule, Context context) {
        return (MAAccessibilityManager) i.e(orionPamPaymentConfirmedFragmentModule.provideMAAccessibilityManager$orion_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityManager m541get() {
        return provideMAAccessibilityManager$orion_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
