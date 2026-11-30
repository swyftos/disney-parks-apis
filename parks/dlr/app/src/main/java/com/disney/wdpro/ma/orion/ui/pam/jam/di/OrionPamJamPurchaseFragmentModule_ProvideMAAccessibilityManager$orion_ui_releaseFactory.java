package com.disney.wdpro.ma.orion.ui.pam.jam.di;

import android.content.Context;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamJamPurchaseFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory implements e<MAAccessibilityManager> {
    private final j<Context> contextProvider;
    private final OrionPamJamPurchaseFragmentModule module;

    private OrionPamJamPurchaseFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(OrionPamJamPurchaseFragmentModule orionPamJamPurchaseFragmentModule, j<Context> jVar) {
        this.module = orionPamJamPurchaseFragmentModule;
        this.contextProvider = jVar;
    }

    public static OrionPamJamPurchaseFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory create(OrionPamJamPurchaseFragmentModule orionPamJamPurchaseFragmentModule, j<Context> jVar) {
        return new OrionPamJamPurchaseFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(orionPamJamPurchaseFragmentModule, jVar);
    }

    public static MAAccessibilityManager provideMAAccessibilityManager$orion_ui_release(OrionPamJamPurchaseFragmentModule orionPamJamPurchaseFragmentModule, Context context) {
        return (MAAccessibilityManager) i.e(orionPamJamPurchaseFragmentModule.provideMAAccessibilityManager$orion_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityManager m559get() {
        return provideMAAccessibilityManager$orion_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
