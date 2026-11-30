package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewAndConfirmActivityModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final OrionFlexModsReviewAndConfirmActivityModule module;

    private OrionFlexModsReviewAndConfirmActivityModule_ProvideDefaultPeptasiaIconColorFactory(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule, j<Context> jVar) {
        this.module = orionFlexModsReviewAndConfirmActivityModule;
        this.contextProvider = jVar;
    }

    public static OrionFlexModsReviewAndConfirmActivityModule_ProvideDefaultPeptasiaIconColorFactory create(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule, j<Context> jVar) {
        return new OrionFlexModsReviewAndConfirmActivityModule_ProvideDefaultPeptasiaIconColorFactory(orionFlexModsReviewAndConfirmActivityModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule, Context context) {
        return orionFlexModsReviewAndConfirmActivityModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m350get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
