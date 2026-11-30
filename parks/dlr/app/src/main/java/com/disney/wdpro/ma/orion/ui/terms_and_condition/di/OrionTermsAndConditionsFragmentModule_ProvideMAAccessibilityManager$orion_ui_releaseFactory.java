package com.disney.wdpro.ma.orion.ui.terms_and_condition.di;

import android.content.Context;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTermsAndConditionsFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory implements e<MAAccessibilityManager> {
    private final j<Context> contextProvider;
    private final OrionTermsAndConditionsFragmentModule module;

    private OrionTermsAndConditionsFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule, j<Context> jVar) {
        this.module = orionTermsAndConditionsFragmentModule;
        this.contextProvider = jVar;
    }

    public static OrionTermsAndConditionsFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory create(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule, j<Context> jVar) {
        return new OrionTermsAndConditionsFragmentModule_ProvideMAAccessibilityManager$orion_ui_releaseFactory(orionTermsAndConditionsFragmentModule, jVar);
    }

    public static MAAccessibilityManager provideMAAccessibilityManager$orion_ui_release(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule, Context context) {
        return (MAAccessibilityManager) i.e(orionTermsAndConditionsFragmentModule.provideMAAccessibilityManager$orion_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityManager m961get() {
        return provideMAAccessibilityManager$orion_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
