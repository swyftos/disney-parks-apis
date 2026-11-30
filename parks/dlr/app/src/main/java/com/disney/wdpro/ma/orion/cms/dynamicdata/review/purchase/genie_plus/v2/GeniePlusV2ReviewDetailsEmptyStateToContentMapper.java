package com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieReviewDetailsV2RawContent;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailsEmptyStateToContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsEmptyStateRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsEmptyStateScreenContent;", "assetCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSGeniePlusV2Document;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "map", "input", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGeniePlusV2ReviewDetailsEmptyStateToContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeniePlusV2ReviewDetailsEmptyStateToContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailsEmptyStateToContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,22:1\n1#2:23\n*E\n"})
public final class GeniePlusV2ReviewDetailsEmptyStateToContentMapper implements ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsEmptyStateRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsEmptyStateScreenContent> {

    @NotNull
    private final MAAssetCache<OrionCMSGeniePlusV2Document> assetCache;

    @Inject
    public GeniePlusV2ReviewDetailsEmptyStateToContentMapper(@NotNull MAAssetCache<OrionCMSGeniePlusV2Document> mAAssetCache) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.assetCache = mAAssetCache;
    }

    @NotNull
    public OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsEmptyStateScreenContent map(@NotNull OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsEmptyStateRawContent input) {
        MAAssetType placeHolder;
        Intrinsics.checkNotNullParameter(input, "input");
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(input.getText(), input.getTextAccessibility());
        String assetId = input.getAssetId();
        if (assetId == null || (placeHolder = this.assetCache.get(assetId)) == null) {
            placeHolder = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
        }
        return new OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsEmptyStateScreenContent(accessibilityText, placeHolder);
    }
}
