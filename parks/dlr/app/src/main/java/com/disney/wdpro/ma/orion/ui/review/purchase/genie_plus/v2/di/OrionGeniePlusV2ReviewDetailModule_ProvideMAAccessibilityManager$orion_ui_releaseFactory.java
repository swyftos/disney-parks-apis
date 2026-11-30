package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.di;

import android.content.Context;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2ReviewDetailModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory implements e<MAAccessibilityManager> {
    private final j<Context> contextProvider;
    private final OrionGeniePlusV2ReviewDetailModule module;

    private OrionGeniePlusV2ReviewDetailModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, j<Context> jVar) {
        this.module = orionGeniePlusV2ReviewDetailModule;
        this.contextProvider = jVar;
    }

    public static OrionGeniePlusV2ReviewDetailModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory create(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, j<Context> jVar) {
        return new OrionGeniePlusV2ReviewDetailModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(orionGeniePlusV2ReviewDetailModule, jVar);
    }

    public static MAAccessibilityManager provideMAAccessibilityManager$orion_ui_release(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, Context context) {
        return (MAAccessibilityManager) i.e(orionGeniePlusV2ReviewDetailModule.provideMAAccessibilityManager$orion_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityManager m864get() {
        return provideMAAccessibilityManager$orion_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
