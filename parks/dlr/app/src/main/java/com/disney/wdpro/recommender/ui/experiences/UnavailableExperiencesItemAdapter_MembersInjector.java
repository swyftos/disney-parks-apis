package com.disney.wdpro.recommender.ui.experiences;

import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class UnavailableExperiencesItemAdapter_MembersInjector implements sk0.b<UnavailableExperiencesItemAdapter> {
    private final j<PicassoUtils> picassoUtilsProvider;

    private UnavailableExperiencesItemAdapter_MembersInjector(j<PicassoUtils> jVar) {
        this.picassoUtilsProvider = jVar;
    }

    public static sk0.b<UnavailableExperiencesItemAdapter> create(j<PicassoUtils> jVar) {
        return new UnavailableExperiencesItemAdapter_MembersInjector(jVar);
    }

    public static void injectPicassoUtils(UnavailableExperiencesItemAdapter unavailableExperiencesItemAdapter, PicassoUtils picassoUtils) {
        unavailableExperiencesItemAdapter.picassoUtils = picassoUtils;
    }

    public void injectMembers(UnavailableExperiencesItemAdapter unavailableExperiencesItemAdapter) {
        injectPicassoUtils(unavailableExperiencesItemAdapter, (PicassoUtils) this.picassoUtilsProvider.get());
    }
}
