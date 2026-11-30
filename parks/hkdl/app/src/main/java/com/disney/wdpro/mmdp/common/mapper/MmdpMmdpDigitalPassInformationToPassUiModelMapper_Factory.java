package com.disney.wdpro.mmdp.common.mapper;

import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemesCache;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpMmdpDigitalPassInformationToPassUiModelMapper_Factory implements e<MmdpMmdpDigitalPassInformationToPassUiModelMapper> {
    private final j<MmdpThemesCache> themesCacheProvider;

    private MmdpMmdpDigitalPassInformationToPassUiModelMapper_Factory(j<MmdpThemesCache> jVar) {
        this.themesCacheProvider = jVar;
    }

    public static MmdpMmdpDigitalPassInformationToPassUiModelMapper_Factory create(j<MmdpThemesCache> jVar) {
        return new MmdpMmdpDigitalPassInformationToPassUiModelMapper_Factory(jVar);
    }

    public static MmdpMmdpDigitalPassInformationToPassUiModelMapper newInstance(MmdpThemesCache mmdpThemesCache) {
        return new MmdpMmdpDigitalPassInformationToPassUiModelMapper(mmdpThemesCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpMmdpDigitalPassInformationToPassUiModelMapper m60get() {
        return newInstance((MmdpThemesCache) this.themesCacheProvider.get());
    }
}
