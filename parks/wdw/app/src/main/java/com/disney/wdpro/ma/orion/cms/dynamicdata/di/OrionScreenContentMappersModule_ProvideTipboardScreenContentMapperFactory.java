package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContentRepository;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionScreenContentMappersModule_ProvideTipboardScreenContentMapperFactory implements e<ModelMapper<OrionTipBoardScreenContentRepository.TipBoardContentV2, OrionTipBoardScreenContent>> {
    private final OrionScreenContentMappersModule module;
    private final j<OrionTipBoardScreenContentMapper> tipBoardScreenContentMapperProvider;

    private OrionScreenContentMappersModule_ProvideTipboardScreenContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionTipBoardScreenContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.tipBoardScreenContentMapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideTipboardScreenContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionTipBoardScreenContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideTipboardScreenContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionTipBoardScreenContentRepository.TipBoardContentV2, OrionTipBoardScreenContent> provideTipboardScreenContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionTipBoardScreenContentMapper orionTipBoardScreenContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideTipboardScreenContentMapper(orionTipBoardScreenContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionTipBoardScreenContentRepository.TipBoardContentV2, OrionTipBoardScreenContent> m150get() {
        return provideTipboardScreenContentMapper(this.module, (OrionTipBoardScreenContentMapper) this.tipBoardScreenContentMapperProvider.get());
    }
}
