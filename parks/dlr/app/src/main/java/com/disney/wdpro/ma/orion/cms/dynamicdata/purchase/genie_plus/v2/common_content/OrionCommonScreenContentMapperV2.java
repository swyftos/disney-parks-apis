package com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BY\b\u0007\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0001\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0001\u0012\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\f0\u0001\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0002H\u0016R\u001c\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentMapperV2;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2;", "loaderMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonLoaderRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionLoaderContentV2;", "gateErrorsMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGateErrorsRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionUserEligibilityGateErrors;", "geniePlusProductMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonV2ProductOptionRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionGenieCommonV2ProductOptionScreenContent;", "assetCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "<init>", "(Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "map", "input", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionCommonScreenContentMapperV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionCommonScreenContentMapperV2.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentMapperV2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n1#2:59\n463#3:60\n413#3:61\n1252#4,4:62\n*S KotlinDebug\n*F\n+ 1 OrionCommonScreenContentMapperV2.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentMapperV2\n*L\n54#1:60\n54#1:61\n54#1:62,4\n*E\n"})
public final class OrionCommonScreenContentMapperV2 implements ModelMapper<OrionGenieCommonV2RawContent, OrionCommonScreenContentV2> {

    @NotNull
    private final MAAssetCache<OrionCMSDocument> assetCache;

    @NotNull
    private final ModelMapper<OrionGenieCommonV2RawContent.OrionGateErrorsRawContent, OrionCommonScreenContentV2.OrionUserEligibilityGateErrors> gateErrorsMapper;

    @NotNull
    private final ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> geniePlusProductMapper;

    @NotNull
    private final ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2> loaderMapper;

    @Inject
    public OrionCommonScreenContentMapperV2(@NotNull ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2> modelMapper, @NotNull ModelMapper<OrionGenieCommonV2RawContent.OrionGateErrorsRawContent, OrionCommonScreenContentV2.OrionUserEligibilityGateErrors> modelMapper2, @NotNull ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> modelMapper3, @NotNull MAAssetCache<OrionCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(modelMapper, "loaderMapper");
        Intrinsics.checkNotNullParameter(modelMapper2, "gateErrorsMapper");
        Intrinsics.checkNotNullParameter(modelMapper3, "geniePlusProductMapper");
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.loaderMapper = modelMapper;
        this.gateErrorsMapper = modelMapper2;
        this.geniePlusProductMapper = modelMapper3;
        this.assetCache = mAAssetCache;
    }

    @NotNull
    public OrionCommonScreenContentV2 map(@NotNull OrionGenieCommonV2RawContent input) {
        OrionCommonScreenContentV2.OrionLoadingFailedError orionLoadingFailedError;
        MAAssetType placeHolder;
        Intrinsics.checkNotNullParameter(input, "input");
        OrionCommonScreenContentV2.OrionLoaderContentV2 orionLoaderContentV2 = (OrionCommonScreenContentV2.OrionLoaderContentV2) this.loaderMapper.map(input.getLoader());
        String today = input.getToday();
        String str = today == null ? "" : today;
        String tomorrow = input.getTomorrow();
        String str2 = tomorrow == null ? "" : tomorrow;
        OrionCommonScreenContentV2.OrionUserEligibilityGateErrors orionUserEligibilityGateErrors = (OrionCommonScreenContentV2.OrionUserEligibilityGateErrors) this.gateErrorsMapper.map(input.getGateErrors());
        OrionGenieCommonV2RawContent.OrionGenieCommonLoadingFailedErrorRawContent loadingFailedError = input.getLoadingFailedError();
        if (loadingFailedError != null) {
            String assetId = loadingFailedError.getAssetId();
            if (assetId == null || (placeHolder = this.assetCache.get(assetId)) == null) {
                placeHolder = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
            }
            TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
            orionLoadingFailedError = new OrionCommonScreenContentV2.OrionLoadingFailedError(placeHolder, companion.toAccessibilityText(loadingFailedError.getDescription(), loadingFailedError.getDescriptionAccessibility()), companion.toAccessibilityText(loadingFailedError.getRetryLinkText(), loadingFailedError.getRetryLinkAccessibility()), companion.toAccessibilityText(loadingFailedError.getTitle(), loadingFailedError.getTitleAccessibility()));
        } else {
            MAAssetType.MAImageAsset placeHolder2 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
            TextWithAccessibility.Companion companion2 = TextWithAccessibility.Companion;
            orionLoadingFailedError = new OrionCommonScreenContentV2.OrionLoadingFailedError(placeHolder2, companion2.empty(), companion2.empty(), companion2.empty());
        }
        Map<String, OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent> geniePlusProductOptions = input.getGeniePlusProductOptions();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(geniePlusProductOptions.size()));
        Iterator<T> it = geniePlusProductOptions.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), (OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent) this.geniePlusProductMapper.map(entry.getValue()));
        }
        return new OrionCommonScreenContentV2(orionLoaderContentV2, orionLoadingFailedError, str, str2, orionUserEligibilityGateErrors, linkedHashMap);
    }
}
