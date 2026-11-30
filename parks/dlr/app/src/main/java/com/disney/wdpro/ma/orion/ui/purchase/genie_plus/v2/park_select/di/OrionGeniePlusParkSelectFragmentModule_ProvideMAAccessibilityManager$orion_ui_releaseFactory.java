package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.di;

import android.content.Context;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusParkSelectFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory implements e<MAAccessibilityManager> {
    private final j<Context> contextProvider;
    private final OrionGeniePlusParkSelectFragmentModule module;

    private OrionGeniePlusParkSelectFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(OrionGeniePlusParkSelectFragmentModule orionGeniePlusParkSelectFragmentModule, j<Context> jVar) {
        this.module = orionGeniePlusParkSelectFragmentModule;
        this.contextProvider = jVar;
    }

    public static OrionGeniePlusParkSelectFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory create(OrionGeniePlusParkSelectFragmentModule orionGeniePlusParkSelectFragmentModule, j<Context> jVar) {
        return new OrionGeniePlusParkSelectFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(orionGeniePlusParkSelectFragmentModule, jVar);
    }

    public static MAAccessibilityManager provideMAAccessibilityManager$orion_ui_release(OrionGeniePlusParkSelectFragmentModule orionGeniePlusParkSelectFragmentModule, Context context) {
        return (MAAccessibilityManager) i.e(orionGeniePlusParkSelectFragmentModule.provideMAAccessibilityManager$orion_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityManager m764get() {
        return provideMAAccessibilityManager$orion_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
