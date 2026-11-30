package com.disney.wdpro.ma.orion.cms.dynamicdata.common.styles.di;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase_styles.MALocalFontResProvider;
import com.disney.wdpro.ma.support.couchbase_styles.model.MATextStyle;
import com.disney.wdpro.ma.support.couchbase_styles.model.raw.MARawTextStyle;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionCmsStylesModule_ProvideTextStyleMapper$orion_cms_releaseFactory implements e<ModelMapper<MARawTextStyle, MATextStyle>> {
    private final j<MALocalFontResProvider> localFontResProvider;
    private final OrionCmsStylesModule module;

    private OrionCmsStylesModule_ProvideTextStyleMapper$orion_cms_releaseFactory(OrionCmsStylesModule orionCmsStylesModule, j<MALocalFontResProvider> jVar) {
        this.module = orionCmsStylesModule;
        this.localFontResProvider = jVar;
    }

    public static OrionCmsStylesModule_ProvideTextStyleMapper$orion_cms_releaseFactory create(OrionCmsStylesModule orionCmsStylesModule, j<MALocalFontResProvider> jVar) {
        return new OrionCmsStylesModule_ProvideTextStyleMapper$orion_cms_releaseFactory(orionCmsStylesModule, jVar);
    }

    public static ModelMapper<MARawTextStyle, MATextStyle> provideTextStyleMapper$orion_cms_release(OrionCmsStylesModule orionCmsStylesModule, MALocalFontResProvider mALocalFontResProvider) {
        return (ModelMapper) i.e(orionCmsStylesModule.provideTextStyleMapper$orion_cms_release(mALocalFontResProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<MARawTextStyle, MATextStyle> m32get() {
        return provideTextStyleMapper$orion_cms_release(this.module, (MALocalFontResProvider) this.localFontResProvider.get());
    }
}
