package com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonGateErrorContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGateErrorsRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionUserEligibilityGateErrors;", "assetCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "map", "input", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionCommonGateErrorContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionCommonGateErrorContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonGateErrorContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1#2:45\n*E\n"})
public final class OrionCommonGateErrorContentMapper implements ModelMapper<OrionGenieCommonV2RawContent.OrionGateErrorsRawContent, OrionCommonScreenContentV2.OrionUserEligibilityGateErrors> {

    @NotNull
    private final MAAssetCache<OrionCMSDocument> assetCache;

    @Inject
    public OrionCommonGateErrorContentMapper(@NotNull MAAssetCache<OrionCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.assetCache = mAAssetCache;
    }

    @NotNull
    public OrionCommonScreenContentV2.OrionUserEligibilityGateErrors map(@Nullable OrionGenieCommonV2RawContent.OrionGateErrorsRawContent input) {
        OrionCommonScreenContentV2.OrionGateErrorContent orionGateErrorContent;
        OrionGenieCommonV2RawContent.OrionGateErrorRawContent userIsInWrongCountry;
        MAAssetType placeHolder;
        OrionGenieCommonV2RawContent.OrionGateErrorRawContent userIsUnderAge;
        MAAssetType placeHolder2;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility textWithAccessibilityEmpty = companion.empty();
        TextWithAccessibility textWithAccessibilityEmpty2 = companion.empty();
        OrionDefaultPeptasiaAssetTypes orionDefaultPeptasiaAssetTypes = OrionDefaultPeptasiaAssetTypes.INSTANCE;
        OrionCommonScreenContentV2.OrionGateErrorContent orionGateErrorContent2 = new OrionCommonScreenContentV2.OrionGateErrorContent(textWithAccessibilityEmpty, textWithAccessibilityEmpty2, orionDefaultPeptasiaAssetTypes.getPlaceHolder());
        if (input == null || (userIsUnderAge = input.getUserIsUnderAge()) == null) {
            orionGateErrorContent = orionGateErrorContent2;
        } else {
            TextWithAccessibility accessibilityText = companion.toAccessibilityText(userIsUnderAge.getTitle(), userIsUnderAge.getTitleAccessibility());
            TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(userIsUnderAge.getDescription(), userIsUnderAge.getDescriptionAccessibility());
            String assetId = userIsUnderAge.getAssetId();
            if (assetId == null || (placeHolder2 = this.assetCache.get(assetId)) == null) {
                placeHolder2 = orionDefaultPeptasiaAssetTypes.getPlaceHolder();
            }
            orionGateErrorContent = new OrionCommonScreenContentV2.OrionGateErrorContent(accessibilityText, accessibilityText2, placeHolder2);
        }
        if (input != null && (userIsInWrongCountry = input.getUserIsInWrongCountry()) != null) {
            TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(userIsInWrongCountry.getTitle(), userIsInWrongCountry.getTitleAccessibility());
            TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(userIsInWrongCountry.getDescription(), userIsInWrongCountry.getDescriptionAccessibility());
            String assetId2 = userIsInWrongCountry.getAssetId();
            if (assetId2 == null || (placeHolder = this.assetCache.get(assetId2)) == null) {
                placeHolder = orionDefaultPeptasiaAssetTypes.getPlaceHolder();
            }
            orionGateErrorContent2 = new OrionCommonScreenContentV2.OrionGateErrorContent(accessibilityText3, accessibilityText4, placeHolder);
        }
        return new OrionCommonScreenContentV2.OrionUserEligibilityGateErrors(orionGateErrorContent, orionGateErrorContent2);
    }
}
