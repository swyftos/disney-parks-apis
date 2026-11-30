package com.disney.wdpro.ma.orion.ui.booked_experiences.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionBookedExperienceModalFragmentModule_ProvideImageLoaderFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultImageLoaderProvider;
    private final OrionBookedExperienceModalFragmentModule module;

    private OrionBookedExperienceModalFragmentModule_ProvideImageLoaderFactory(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule, j<MADefaultImageLoader> jVar) {
        this.module = orionBookedExperienceModalFragmentModule;
        this.defaultImageLoaderProvider = jVar;
    }

    public static OrionBookedExperienceModalFragmentModule_ProvideImageLoaderFactory create(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule, j<MADefaultImageLoader> jVar) {
        return new OrionBookedExperienceModalFragmentModule_ProvideImageLoaderFactory(orionBookedExperienceModalFragmentModule, jVar);
    }

    public static MAImageLoader provideImageLoader(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(orionBookedExperienceModalFragmentModule.provideImageLoader(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m25get() {
        return provideImageLoader(this.module, (MADefaultImageLoader) this.defaultImageLoaderProvider.get());
    }
}
