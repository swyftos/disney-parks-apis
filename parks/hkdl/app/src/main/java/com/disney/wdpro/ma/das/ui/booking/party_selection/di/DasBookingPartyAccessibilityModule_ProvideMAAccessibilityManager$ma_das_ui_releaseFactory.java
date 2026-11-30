package com.disney.wdpro.ma.das.ui.booking.party_selection.di;

import android.content.Context;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingPartyAccessibilityModule_ProvideMAAccessibilityManager$ma_das_ui_releaseFactory implements e<MAAccessibilityManager> {
    private final j<Context> contextProvider;
    private final DasBookingPartyAccessibilityModule module;

    private DasBookingPartyAccessibilityModule_ProvideMAAccessibilityManager$ma_das_ui_releaseFactory(DasBookingPartyAccessibilityModule dasBookingPartyAccessibilityModule, j<Context> jVar) {
        this.module = dasBookingPartyAccessibilityModule;
        this.contextProvider = jVar;
    }

    public static DasBookingPartyAccessibilityModule_ProvideMAAccessibilityManager$ma_das_ui_releaseFactory create(DasBookingPartyAccessibilityModule dasBookingPartyAccessibilityModule, j<Context> jVar) {
        return new DasBookingPartyAccessibilityModule_ProvideMAAccessibilityManager$ma_das_ui_releaseFactory(dasBookingPartyAccessibilityModule, jVar);
    }

    public static MAAccessibilityManager provideMAAccessibilityManager$ma_das_ui_release(DasBookingPartyAccessibilityModule dasBookingPartyAccessibilityModule, Context context) {
        return (MAAccessibilityManager) i.e(dasBookingPartyAccessibilityModule.provideMAAccessibilityManager$ma_das_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityManager m86get() {
        return provideMAAccessibilityManager$ma_das_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
