package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.common.analytics.model.MmdpAnalyticsPass;
import com.disney.wdpro.mmdp.common.mapper.MmdpUiPassToAnalyticsPassMapper;
import com.disney.wdpro.mmdp.common.model.MmdpUiPass;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpPartySelectionMappers_ProvideMmdpUiPassToAnalyticsPassMapper$mmdp_lib_releaseFactory implements e<ModelMapper<MmdpUiPass, MmdpAnalyticsPass>> {
    private final j<MmdpUiPassToAnalyticsPassMapper> mapperProvider;
    private final MmdpPartySelectionMappers module;

    private MmdpPartySelectionMappers_ProvideMmdpUiPassToAnalyticsPassMapper$mmdp_lib_releaseFactory(MmdpPartySelectionMappers mmdpPartySelectionMappers, j<MmdpUiPassToAnalyticsPassMapper> jVar) {
        this.module = mmdpPartySelectionMappers;
        this.mapperProvider = jVar;
    }

    public static MmdpPartySelectionMappers_ProvideMmdpUiPassToAnalyticsPassMapper$mmdp_lib_releaseFactory create(MmdpPartySelectionMappers mmdpPartySelectionMappers, j<MmdpUiPassToAnalyticsPassMapper> jVar) {
        return new MmdpPartySelectionMappers_ProvideMmdpUiPassToAnalyticsPassMapper$mmdp_lib_releaseFactory(mmdpPartySelectionMappers, jVar);
    }

    public static ModelMapper<MmdpUiPass, MmdpAnalyticsPass> provideMmdpUiPassToAnalyticsPassMapper$mmdp_lib_release(MmdpPartySelectionMappers mmdpPartySelectionMappers, MmdpUiPassToAnalyticsPassMapper mmdpUiPassToAnalyticsPassMapper) {
        return (ModelMapper) i.e(mmdpPartySelectionMappers.provideMmdpUiPassToAnalyticsPassMapper$mmdp_lib_release(mmdpUiPassToAnalyticsPassMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<MmdpUiPass, MmdpAnalyticsPass> m277get() {
        return provideMmdpUiPassToAnalyticsPassMapper$mmdp_lib_release(this.module, (MmdpUiPassToAnalyticsPassMapper) this.mapperProvider.get());
    }
}
