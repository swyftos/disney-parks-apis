package com.disney.wdpro.ma.orion.ui.booking.flex.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionFlexBookingActivityModule_ProvideImageLoaderFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultImageLoaderProvider;
    private final OrionFlexBookingActivityModule module;

    private OrionFlexBookingActivityModule_ProvideImageLoaderFactory(OrionFlexBookingActivityModule orionFlexBookingActivityModule, j<MADefaultImageLoader> jVar) {
        this.module = orionFlexBookingActivityModule;
        this.defaultImageLoaderProvider = jVar;
    }

    public static OrionFlexBookingActivityModule_ProvideImageLoaderFactory create(OrionFlexBookingActivityModule orionFlexBookingActivityModule, j<MADefaultImageLoader> jVar) {
        return new OrionFlexBookingActivityModule_ProvideImageLoaderFactory(orionFlexBookingActivityModule, jVar);
    }

    public static MAImageLoader provideImageLoader(OrionFlexBookingActivityModule orionFlexBookingActivityModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(orionFlexBookingActivityModule.provideImageLoader(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m35get() {
        return provideImageLoader(this.module, (MADefaultImageLoader) this.defaultImageLoaderProvider.get());
    }
}
