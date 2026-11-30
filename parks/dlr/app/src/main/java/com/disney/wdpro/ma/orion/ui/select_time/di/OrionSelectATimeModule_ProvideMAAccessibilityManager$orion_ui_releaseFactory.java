package com.disney.wdpro.ma.orion.ui.select_time.di;

import android.content.Context;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectATimeModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory implements e<MAAccessibilityManager> {
    private final j<Context> contextProvider;
    private final OrionSelectATimeModule module;

    private OrionSelectATimeModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(OrionSelectATimeModule orionSelectATimeModule, j<Context> jVar) {
        this.module = orionSelectATimeModule;
        this.contextProvider = jVar;
    }

    public static OrionSelectATimeModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory create(OrionSelectATimeModule orionSelectATimeModule, j<Context> jVar) {
        return new OrionSelectATimeModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(orionSelectATimeModule, jVar);
    }

    public static MAAccessibilityManager provideMAAccessibilityManager$orion_ui_release(OrionSelectATimeModule orionSelectATimeModule, Context context) {
        return (MAAccessibilityManager) i.e(orionSelectATimeModule.provideMAAccessibilityManager$orion_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityManager m947get() {
        return provideMAAccessibilityManager$orion_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
