package com.disney.wdpro.recommender.ui.experiences;

import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ExperiencesItemAdapter_MembersInjector implements sk0.b<ExperiencesItemAdapter> {
    private final j<ExperiencesItemAdapterUtils> experiencesItemAdapterUtilsProvider;
    private final j<PicassoUtils> picassoUtilsProvider;

    private ExperiencesItemAdapter_MembersInjector(j<PicassoUtils> jVar, j<ExperiencesItemAdapterUtils> jVar2) {
        this.picassoUtilsProvider = jVar;
        this.experiencesItemAdapterUtilsProvider = jVar2;
    }

    public static sk0.b<ExperiencesItemAdapter> create(j<PicassoUtils> jVar, j<ExperiencesItemAdapterUtils> jVar2) {
        return new ExperiencesItemAdapter_MembersInjector(jVar, jVar2);
    }

    public static void injectExperiencesItemAdapterUtils(ExperiencesItemAdapter experiencesItemAdapter, ExperiencesItemAdapterUtils experiencesItemAdapterUtils) {
        experiencesItemAdapter.experiencesItemAdapterUtils = experiencesItemAdapterUtils;
    }

    public static void injectPicassoUtils(ExperiencesItemAdapter experiencesItemAdapter, PicassoUtils picassoUtils) {
        experiencesItemAdapter.picassoUtils = picassoUtils;
    }

    public void injectMembers(ExperiencesItemAdapter experiencesItemAdapter) {
        injectPicassoUtils(experiencesItemAdapter, (PicassoUtils) this.picassoUtilsProvider.get());
        injectExperiencesItemAdapterUtils(experiencesItemAdapter, (ExperiencesItemAdapterUtils) this.experiencesItemAdapterUtilsProvider.get());
    }
}
