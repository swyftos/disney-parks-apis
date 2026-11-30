package com.disney.wdpro.ma.orion.domain.repositories.virtual_queue;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionMultiVQDeepLinkExceptionHelper_Factory implements e<OrionMultiVQDeepLinkExceptionHelper> {
    private final j<MABannerFactory> bannerFactoryProvider;
    private final j<o> crashHelperProvider;

    private OrionMultiVQDeepLinkExceptionHelper_Factory(j<o> jVar, j<MABannerFactory> jVar2) {
        this.crashHelperProvider = jVar;
        this.bannerFactoryProvider = jVar2;
    }

    public static OrionMultiVQDeepLinkExceptionHelper_Factory create(j<o> jVar, j<MABannerFactory> jVar2) {
        return new OrionMultiVQDeepLinkExceptionHelper_Factory(jVar, jVar2);
    }

    public static OrionMultiVQDeepLinkExceptionHelper newInstance(o oVar, MABannerFactory mABannerFactory) {
        return new OrionMultiVQDeepLinkExceptionHelper(oVar, mABannerFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionMultiVQDeepLinkExceptionHelper m111get() {
        return newInstance((o) this.crashHelperProvider.get(), (MABannerFactory) this.bannerFactoryProvider.get());
    }
}
