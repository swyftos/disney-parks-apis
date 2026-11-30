package com.disney.wdpro.hawkeye.domain.theme.repository;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import ft.HawkeyeMbpThemeCategory;
import java.util.List;
import jm0.e;
import jm0.j;
import su.w;

/* JADX INFO: loaded from: classes33.dex */
public final class c implements e<b> {
    private final j<ku.a> apiClientProvider;
    private final j<ModelMapper<su.b, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData>> assetStateToAssetDataMapperProvider;
    private final j<ModelMapper<w, List<HawkeyeMbpThemeCategory>>> mapperProvider;

    private c(j<ku.a> jVar, j<ModelMapper<w, List<HawkeyeMbpThemeCategory>>> jVar2, j<ModelMapper<su.b, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData>> jVar3) {
        this.apiClientProvider = jVar;
        this.mapperProvider = jVar2;
        this.assetStateToAssetDataMapperProvider = jVar3;
    }

    public static c a(j<ku.a> jVar, j<ModelMapper<w, List<HawkeyeMbpThemeCategory>>> jVar2, j<ModelMapper<su.b, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData>> jVar3) {
        return new c(jVar, jVar2, jVar3);
    }

    public static b c(ku.a aVar, ModelMapper<w, List<HawkeyeMbpThemeCategory>> modelMapper, ModelMapper<su.b, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData> modelMapper2) {
        return new b(aVar, modelMapper, modelMapper2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((ku.a) this.apiClientProvider.get(), (ModelMapper) this.mapperProvider.get(), (ModelMapper) this.assetStateToAssetDataMapperProvider.get());
    }
}
