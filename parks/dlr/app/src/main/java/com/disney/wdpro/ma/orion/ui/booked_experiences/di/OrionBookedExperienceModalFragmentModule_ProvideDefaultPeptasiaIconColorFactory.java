package com.disney.wdpro.ma.orion.ui.booked_experiences.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionBookedExperienceModalFragmentModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final OrionBookedExperienceModalFragmentModule module;

    private OrionBookedExperienceModalFragmentModule_ProvideDefaultPeptasiaIconColorFactory(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule, j<Context> jVar) {
        this.module = orionBookedExperienceModalFragmentModule;
        this.contextProvider = jVar;
    }

    public static OrionBookedExperienceModalFragmentModule_ProvideDefaultPeptasiaIconColorFactory create(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule, j<Context> jVar) {
        return new OrionBookedExperienceModalFragmentModule_ProvideDefaultPeptasiaIconColorFactory(orionBookedExperienceModalFragmentModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule, Context context) {
        return orionBookedExperienceModalFragmentModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m23get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
