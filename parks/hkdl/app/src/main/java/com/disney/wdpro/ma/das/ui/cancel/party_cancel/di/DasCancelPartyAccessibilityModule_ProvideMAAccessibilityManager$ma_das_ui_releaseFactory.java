package com.disney.wdpro.ma.das.ui.cancel.party_cancel.di;

import android.content.Context;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasCancelPartyAccessibilityModule_ProvideMAAccessibilityManager$ma_das_ui_releaseFactory implements e<MAAccessibilityManager> {
    private final j<Context> contextProvider;
    private final DasCancelPartyAccessibilityModule module;

    private DasCancelPartyAccessibilityModule_ProvideMAAccessibilityManager$ma_das_ui_releaseFactory(DasCancelPartyAccessibilityModule dasCancelPartyAccessibilityModule, j<Context> jVar) {
        this.module = dasCancelPartyAccessibilityModule;
        this.contextProvider = jVar;
    }

    public static DasCancelPartyAccessibilityModule_ProvideMAAccessibilityManager$ma_das_ui_releaseFactory create(DasCancelPartyAccessibilityModule dasCancelPartyAccessibilityModule, j<Context> jVar) {
        return new DasCancelPartyAccessibilityModule_ProvideMAAccessibilityManager$ma_das_ui_releaseFactory(dasCancelPartyAccessibilityModule, jVar);
    }

    public static MAAccessibilityManager provideMAAccessibilityManager$ma_das_ui_release(DasCancelPartyAccessibilityModule dasCancelPartyAccessibilityModule, Context context) {
        return (MAAccessibilityManager) i.e(dasCancelPartyAccessibilityModule.provideMAAccessibilityManager$ma_das_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityManager m135get() {
        return provideMAAccessibilityManager$ma_das_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
