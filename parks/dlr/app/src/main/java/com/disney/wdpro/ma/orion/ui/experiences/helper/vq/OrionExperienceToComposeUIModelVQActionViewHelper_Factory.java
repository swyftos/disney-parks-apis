package com.disney.wdpro.ma.orion.ui.experiences.helper.vq;

import com.disney.wdpro.ma.orion.domain.repositories.virtual_queue.OrionMultiVQDeepLinkExceptionHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperienceToComposeUIModelVQActionViewHelper_Factory implements e<OrionExperienceToComposeUIModelVQActionViewHelper> {
    private final j<OrionMultiVQDeepLinkExceptionHelper> deepLinkExceptionHelperProvider;
    private final j<OrionVQNotPreExistingAvailableViewHelper> orionVQNotPreExistingAvailableViewHelperProvider;
    private final j<OrionVQPreExistingViewHelper> orionVQPreExistingViewHelperProvider;
    private final j<OrionVQUnavailableViewHelper> orionVQUnavailableViewHelperProvider;

    private OrionExperienceToComposeUIModelVQActionViewHelper_Factory(j<OrionVQNotPreExistingAvailableViewHelper> jVar, j<OrionVQPreExistingViewHelper> jVar2, j<OrionVQUnavailableViewHelper> jVar3, j<OrionMultiVQDeepLinkExceptionHelper> jVar4) {
        this.orionVQNotPreExistingAvailableViewHelperProvider = jVar;
        this.orionVQPreExistingViewHelperProvider = jVar2;
        this.orionVQUnavailableViewHelperProvider = jVar3;
        this.deepLinkExceptionHelperProvider = jVar4;
    }

    public static OrionExperienceToComposeUIModelVQActionViewHelper_Factory create(j<OrionVQNotPreExistingAvailableViewHelper> jVar, j<OrionVQPreExistingViewHelper> jVar2, j<OrionVQUnavailableViewHelper> jVar3, j<OrionMultiVQDeepLinkExceptionHelper> jVar4) {
        return new OrionExperienceToComposeUIModelVQActionViewHelper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionExperienceToComposeUIModelVQActionViewHelper newInstance(OrionVQNotPreExistingAvailableViewHelper orionVQNotPreExistingAvailableViewHelper, OrionVQPreExistingViewHelper orionVQPreExistingViewHelper, OrionVQUnavailableViewHelper orionVQUnavailableViewHelper, OrionMultiVQDeepLinkExceptionHelper orionMultiVQDeepLinkExceptionHelper) {
        return new OrionExperienceToComposeUIModelVQActionViewHelper(orionVQNotPreExistingAvailableViewHelper, orionVQPreExistingViewHelper, orionVQUnavailableViewHelper, orionMultiVQDeepLinkExceptionHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionExperienceToComposeUIModelVQActionViewHelper m297get() {
        return newInstance((OrionVQNotPreExistingAvailableViewHelper) this.orionVQNotPreExistingAvailableViewHelperProvider.get(), (OrionVQPreExistingViewHelper) this.orionVQPreExistingViewHelperProvider.get(), (OrionVQUnavailableViewHelper) this.orionVQUnavailableViewHelperProvider.get(), (OrionMultiVQDeepLinkExceptionHelper) this.deepLinkExceptionHelperProvider.get());
    }
}
