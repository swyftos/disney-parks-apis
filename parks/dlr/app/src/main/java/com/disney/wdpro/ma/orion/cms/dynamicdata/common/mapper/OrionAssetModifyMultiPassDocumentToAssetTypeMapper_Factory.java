package com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.google.common.base.p;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionAssetModifyMultiPassDocumentToAssetTypeMapper_Factory implements e<OrionAssetModifyMultiPassDocumentToAssetTypeMapper> {
    private final j<o> crashHelperProvider;
    private final j<p<Float>> defaultPeptasiaIconSizeProvider;
    private final j<MAAssetType.MAVideoLoopMode> defaultVideoLoopModeProvider;
    private final j<String> deviceDpiProvider;
    private final j<p<Integer>> placeholderImageProvider;

    private OrionAssetModifyMultiPassDocumentToAssetTypeMapper_Factory(j<o> jVar, j<p<Integer>> jVar2, j<p<Float>> jVar3, j<MAAssetType.MAVideoLoopMode> jVar4, j<String> jVar5) {
        this.crashHelperProvider = jVar;
        this.placeholderImageProvider = jVar2;
        this.defaultPeptasiaIconSizeProvider = jVar3;
        this.defaultVideoLoopModeProvider = jVar4;
        this.deviceDpiProvider = jVar5;
    }

    public static OrionAssetModifyMultiPassDocumentToAssetTypeMapper_Factory create(j<o> jVar, j<p<Integer>> jVar2, j<p<Float>> jVar3, j<MAAssetType.MAVideoLoopMode> jVar4, j<String> jVar5) {
        return new OrionAssetModifyMultiPassDocumentToAssetTypeMapper_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionAssetModifyMultiPassDocumentToAssetTypeMapper newInstance(o oVar, p<Integer> pVar, p<Float> pVar2, MAAssetType.MAVideoLoopMode mAVideoLoopMode, String str) {
        return new OrionAssetModifyMultiPassDocumentToAssetTypeMapper(oVar, pVar, pVar2, mAVideoLoopMode, str);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionAssetModifyMultiPassDocumentToAssetTypeMapper m8get() {
        return newInstance((o) this.crashHelperProvider.get(), (p) this.placeholderImageProvider.get(), (p) this.defaultPeptasiaIconSizeProvider.get(), (MAAssetType.MAVideoLoopMode) this.defaultVideoLoopModeProvider.get(), (String) this.deviceDpiProvider.get());
    }
}
