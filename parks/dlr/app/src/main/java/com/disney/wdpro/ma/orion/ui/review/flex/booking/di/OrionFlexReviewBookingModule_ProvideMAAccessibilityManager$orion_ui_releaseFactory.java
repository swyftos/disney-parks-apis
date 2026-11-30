package com.disney.wdpro.ma.orion.ui.review.flex.booking.di;

import android.content.Context;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexReviewBookingModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory implements e<MAAccessibilityManager> {
    private final j<Context> contextProvider;
    private final OrionFlexReviewBookingModule module;

    private OrionFlexReviewBookingModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(OrionFlexReviewBookingModule orionFlexReviewBookingModule, j<Context> jVar) {
        this.module = orionFlexReviewBookingModule;
        this.contextProvider = jVar;
    }

    public static OrionFlexReviewBookingModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory create(OrionFlexReviewBookingModule orionFlexReviewBookingModule, j<Context> jVar) {
        return new OrionFlexReviewBookingModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(orionFlexReviewBookingModule, jVar);
    }

    public static MAAccessibilityManager provideMAAccessibilityManager$orion_ui_release(OrionFlexReviewBookingModule orionFlexReviewBookingModule, Context context) {
        return (MAAccessibilityManager) i.e(orionFlexReviewBookingModule.provideMAAccessibilityManager$orion_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityManager m838get() {
        return provideMAAccessibilityManager$orion_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
