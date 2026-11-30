package com.disney.wdpro.ma.orion.cms.dynamicdata.common.styles.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.styles.MALocalFontResProviderImpl;
import com.disney.wdpro.ma.support.couchbase_styles.MALocalFontResProvider;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionCmsStylesModule_ProvideInternalFontResProviderFactory implements e<MALocalFontResProvider> {
    private final j<MALocalFontResProviderImpl> fontProviderImplProvider;
    private final OrionCmsStylesModule module;

    private OrionCmsStylesModule_ProvideInternalFontResProviderFactory(OrionCmsStylesModule orionCmsStylesModule, j<MALocalFontResProviderImpl> jVar) {
        this.module = orionCmsStylesModule;
        this.fontProviderImplProvider = jVar;
    }

    public static OrionCmsStylesModule_ProvideInternalFontResProviderFactory create(OrionCmsStylesModule orionCmsStylesModule, j<MALocalFontResProviderImpl> jVar) {
        return new OrionCmsStylesModule_ProvideInternalFontResProviderFactory(orionCmsStylesModule, jVar);
    }

    public static MALocalFontResProvider provideInternalFontResProvider(OrionCmsStylesModule orionCmsStylesModule, MALocalFontResProviderImpl mALocalFontResProviderImpl) {
        return (MALocalFontResProvider) i.e(orionCmsStylesModule.provideInternalFontResProvider(mALocalFontResProviderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MALocalFontResProvider m29get() {
        return provideInternalFontResProvider(this.module, (MALocalFontResProviderImpl) this.fontProviderImplProvider.get());
    }
}
