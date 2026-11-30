package com.disney.wdpro.ma.orion.ui.experiences.di;

import android.content.Context;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperienceTimeFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory implements e<MAAccessibilityManager> {
    private final j<Context> contextProvider;
    private final OrionExperienceTimeFragmentModule module;

    private OrionExperienceTimeFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule, j<Context> jVar) {
        this.module = orionExperienceTimeFragmentModule;
        this.contextProvider = jVar;
    }

    public static OrionExperienceTimeFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory create(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule, j<Context> jVar) {
        return new OrionExperienceTimeFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(orionExperienceTimeFragmentModule, jVar);
    }

    public static MAAccessibilityManager provideMAAccessibilityManager$orion_ui_release(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule, Context context) {
        return (MAAccessibilityManager) i.e(orionExperienceTimeFragmentModule.provideMAAccessibilityManager$orion_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityManager m279get() {
        return provideMAAccessibilityManager$orion_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
