package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import android.content.Context;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory implements e<MAAccessibilityManager> {
    private final j<Context> contextProvider;
    private final OrionReviewSelectionModule module;

    private OrionReviewSelectionModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(OrionReviewSelectionModule orionReviewSelectionModule, j<Context> jVar) {
        this.module = orionReviewSelectionModule;
        this.contextProvider = jVar;
    }

    public static OrionReviewSelectionModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory create(OrionReviewSelectionModule orionReviewSelectionModule, j<Context> jVar) {
        return new OrionReviewSelectionModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(orionReviewSelectionModule, jVar);
    }

    public static MAAccessibilityManager provideMAAccessibilityManager$orion_ui_release(OrionReviewSelectionModule orionReviewSelectionModule, Context context) {
        return (MAAccessibilityManager) i.e(orionReviewSelectionModule.provideMAAccessibilityManager$orion_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityManager m910get() {
        return provideMAAccessibilityManager$orion_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
