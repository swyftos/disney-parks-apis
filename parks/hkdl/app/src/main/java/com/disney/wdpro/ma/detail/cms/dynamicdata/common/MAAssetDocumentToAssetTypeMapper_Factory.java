package com.disney.wdpro.ma.detail.cms.dynamicdata.common;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.google.common.base.m;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MAAssetDocumentToAssetTypeMapper_Factory implements e<MAAssetDocumentToAssetTypeMapper> {
    private final j<n> crashHelperProvider;
    private final j<m<Float>> defaultPeptasiaIconSizeProvider;
    private final j<MAAssetType.MAVideoLoopMode> defaultVideoLoopModeProvider;
    private final j<String> deviceDpiProvider;
    private final j<m<Integer>> placeholderImageProvider;

    private MAAssetDocumentToAssetTypeMapper_Factory(j<n> jVar, j<m<Integer>> jVar2, j<m<Float>> jVar3, j<MAAssetType.MAVideoLoopMode> jVar4, j<String> jVar5) {
        this.crashHelperProvider = jVar;
        this.placeholderImageProvider = jVar2;
        this.defaultPeptasiaIconSizeProvider = jVar3;
        this.defaultVideoLoopModeProvider = jVar4;
        this.deviceDpiProvider = jVar5;
    }

    public static MAAssetDocumentToAssetTypeMapper_Factory create(j<n> jVar, j<m<Integer>> jVar2, j<m<Float>> jVar3, j<MAAssetType.MAVideoLoopMode> jVar4, j<String> jVar5) {
        return new MAAssetDocumentToAssetTypeMapper_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MAAssetDocumentToAssetTypeMapper newInstance(n nVar, m<Integer> mVar, m<Float> mVar2, MAAssetType.MAVideoLoopMode mAVideoLoopMode, String str) {
        return new MAAssetDocumentToAssetTypeMapper(nVar, mVar, mVar2, mAVideoLoopMode, str);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetDocumentToAssetTypeMapper m0get() {
        return newInstance((n) this.crashHelperProvider.get(), (m) this.placeholderImageProvider.get(), (m) this.defaultPeptasiaIconSizeProvider.get(), (MAAssetType.MAVideoLoopMode) this.defaultVideoLoopModeProvider.get(), (String) this.deviceDpiProvider.get());
    }
}
