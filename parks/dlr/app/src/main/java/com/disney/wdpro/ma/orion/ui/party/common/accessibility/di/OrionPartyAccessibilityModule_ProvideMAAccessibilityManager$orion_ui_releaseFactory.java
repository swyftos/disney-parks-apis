package com.disney.wdpro.ma.orion.ui.party.common.accessibility.di;

import android.content.Context;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyAccessibilityModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory implements e<MAAccessibilityManager> {
    private final j<Context> contextProvider;
    private final OrionPartyAccessibilityModule module;

    private OrionPartyAccessibilityModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(OrionPartyAccessibilityModule orionPartyAccessibilityModule, j<Context> jVar) {
        this.module = orionPartyAccessibilityModule;
        this.contextProvider = jVar;
    }

    public static OrionPartyAccessibilityModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory create(OrionPartyAccessibilityModule orionPartyAccessibilityModule, j<Context> jVar) {
        return new OrionPartyAccessibilityModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(orionPartyAccessibilityModule, jVar);
    }

    public static MAAccessibilityManager provideMAAccessibilityManager$orion_ui_release(OrionPartyAccessibilityModule orionPartyAccessibilityModule, Context context) {
        return (MAAccessibilityManager) i.e(orionPartyAccessibilityModule.provideMAAccessibilityManager$orion_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityManager m650get() {
        return provideMAAccessibilityManager$orion_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
