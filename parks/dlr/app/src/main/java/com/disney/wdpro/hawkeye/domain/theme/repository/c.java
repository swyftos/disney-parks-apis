package com.disney.wdpro.hawkeye.domain.theme.repository;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import fu.AssetState;
import fu.MediaAssetPackageEligibility;
import java.util.List;
import ss.HawkeyeMbpThemeCategory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class c implements e<b> {
    private final j<xt.a> apiClientProvider;
    private final j<ModelMapper<AssetState, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData>> assetStateToAssetDataMapperProvider;
    private final j<ModelMapper<MediaAssetPackageEligibility, List<HawkeyeMbpThemeCategory>>> mapperProvider;

    private c(j<xt.a> jVar, j<ModelMapper<MediaAssetPackageEligibility, List<HawkeyeMbpThemeCategory>>> jVar2, j<ModelMapper<AssetState, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData>> jVar3) {
        this.apiClientProvider = jVar;
        this.mapperProvider = jVar2;
        this.assetStateToAssetDataMapperProvider = jVar3;
    }

    public static c a(j<xt.a> jVar, j<ModelMapper<MediaAssetPackageEligibility, List<HawkeyeMbpThemeCategory>>> jVar2, j<ModelMapper<AssetState, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData>> jVar3) {
        return new c(jVar, jVar2, jVar3);
    }

    public static b c(xt.a aVar, ModelMapper<MediaAssetPackageEligibility, List<HawkeyeMbpThemeCategory>> modelMapper, ModelMapper<AssetState, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData> modelMapper2) {
        return new b(aVar, modelMapper, modelMapper2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((xt.a) this.apiClientProvider.get(), (ModelMapper) this.mapperProvider.get(), (ModelMapper) this.assetStateToAssetDataMapperProvider.get());
    }
}
