package com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithSingleOptionContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithSingleOptionRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithTwoOptionsContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithTwoOptionsRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieReviewDetailsV2RawContent;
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
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0097\u0001\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0001\u0012\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\f0\u0001\u0012\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f0\u0001\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00120\u0001\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0001\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0002H\u0016J\u000e\u0010\u001d\u001a\u00020\u001e*\u0004\u0018\u00010\u001fH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00120\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailToContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "assetCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSGeniePlusV2Document;", "twoOptionDialogMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithTwoOptionsRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithTwoOptionsContent;", "singleOptionDialogMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithSingleOptionRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithSingleOptionContent;", "errorBannersMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", "importantDetailsContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsScreenContent;", "emptyStateMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsEmptyStateRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsEmptyStateScreenContent;", "experienceLoadingFailedErrorMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsLoadingFailedErrorRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsLoadingFailedErrorScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "map", "input", "toScreenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsDialogsContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsDialogsRawContent;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGeniePlusV2ReviewDetailToContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeniePlusV2ReviewDetailToContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailToContentMapper\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n463#2:82\n413#2:83\n463#2:89\n413#2:90\n1252#3,4:84\n1252#3,4:91\n1#4:88\n*S KotlinDebug\n*F\n+ 1 GeniePlusV2ReviewDetailToContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailToContentMapper\n*L\n48#1:82\n48#1:83\n64#1:89\n64#1:90\n48#1:84,4\n64#1:91,4\n*E\n"})
public final class GeniePlusV2ReviewDetailToContentMapper implements ModelMapper<OrionGenieReviewDetailsV2RawContent, OrionGenieReviewDetailsV2ScreenContent> {

    @NotNull
    private final MAAssetCache<OrionCMSGeniePlusV2Document> assetCache;

    @NotNull
    private final ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsEmptyStateRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsEmptyStateScreenContent> emptyStateMapper;

    @NotNull
    private final ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent> errorBannersMapper;

    @NotNull
    private final ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsLoadingFailedErrorRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsLoadingFailedErrorScreenContent> experienceLoadingFailedErrorMapper;

    @NotNull
    private final ModelMapper<OrionImportantDetailsRawContent, OrionImportantDetailsScreenContent> importantDetailsContentMapper;

    @NotNull
    private final ModelMapper<OrionDialogWithSingleOptionRawContent, OrionDialogWithSingleOptionContent> singleOptionDialogMapper;

    @NotNull
    private final ModelMapper<OrionDialogWithTwoOptionsRawContent, OrionDialogWithTwoOptionsContent> twoOptionDialogMapper;

    @Inject
    public GeniePlusV2ReviewDetailToContentMapper(@NotNull MAAssetCache<OrionCMSGeniePlusV2Document> mAAssetCache, @NotNull ModelMapper<OrionDialogWithTwoOptionsRawContent, OrionDialogWithTwoOptionsContent> modelMapper, @NotNull ModelMapper<OrionDialogWithSingleOptionRawContent, OrionDialogWithSingleOptionContent> modelMapper2, @NotNull ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent> modelMapper3, @NotNull ModelMapper<OrionImportantDetailsRawContent, OrionImportantDetailsScreenContent> modelMapper4, @NotNull ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsEmptyStateRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsEmptyStateScreenContent> modelMapper5, @NotNull ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsLoadingFailedErrorRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsLoadingFailedErrorScreenContent> modelMapper6) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        Intrinsics.checkNotNullParameter(modelMapper, "twoOptionDialogMapper");
        Intrinsics.checkNotNullParameter(modelMapper2, "singleOptionDialogMapper");
        Intrinsics.checkNotNullParameter(modelMapper3, "errorBannersMapper");
        Intrinsics.checkNotNullParameter(modelMapper4, "importantDetailsContentMapper");
        Intrinsics.checkNotNullParameter(modelMapper5, "emptyStateMapper");
        Intrinsics.checkNotNullParameter(modelMapper6, "experienceLoadingFailedErrorMapper");
        this.assetCache = mAAssetCache;
        this.twoOptionDialogMapper = modelMapper;
        this.singleOptionDialogMapper = modelMapper2;
        this.errorBannersMapper = modelMapper3;
        this.importantDetailsContentMapper = modelMapper4;
        this.emptyStateMapper = modelMapper5;
        this.experienceLoadingFailedErrorMapper = modelMapper6;
    }

    private final OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsDialogsContent toScreenContent(OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsDialogsRawContent orionReviewDetailsDialogsRawContent) {
        return new OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsDialogsContent((OrionDialogWithTwoOptionsContent) this.twoOptionDialogMapper.map(orionReviewDetailsDialogsRawContent != null ? orionReviewDetailsDialogsRawContent.getRemove() : null), (OrionDialogWithSingleOptionContent) this.singleOptionDialogMapper.map(orionReviewDetailsDialogsRawContent != null ? orionReviewDetailsDialogsRawContent.getExpired() : null), (OrionDialogWithTwoOptionsContent) this.twoOptionDialogMapper.map(orionReviewDetailsDialogsRawContent != null ? orionReviewDetailsDialogsRawContent.getExitScreen() : null));
    }

    @NotNull
    public OrionGenieReviewDetailsV2ScreenContent map(@NotNull OrionGenieReviewDetailsV2RawContent input) {
        Map mapEmptyMap;
        OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsEmptyStateScreenContent orionReviewDetailsEmptyStateScreenContent;
        OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsLoadingFailedErrorScreenContent orionReviewDetailsLoadingFailedErrorScreenContent;
        Map mapEmptyMap2;
        MAAssetType violetInformationIcon;
        GeniePlusV2ReviewDetailToContentMapper geniePlusV2ReviewDetailToContentMapper = this;
        Intrinsics.checkNotNullParameter(input, "input");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(input.getScreenTitle(), input.getScreenTitleAccessibility());
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(input.getValidDateLabel(), input.getValidDateLabelAccessibility());
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(input.getSubTotal(), input.getSubTotalAccessibility());
        OrionImportantDetailsScreenContent orionImportantDetailsScreenContent = (OrionImportantDetailsScreenContent) geniePlusV2ReviewDetailToContentMapper.importantDetailsContentMapper.map(input.getImportantDetails());
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(input.getLegalDisclaimerText(), input.getLegalDisclaimerTextAccessibility());
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(input.getPrimaryCTA(), input.getPrimaryCTAAccessibility());
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText(input.getSecondaryCTA(), input.getSecondaryCTAAccessibility());
        TextWithAccessibility accessibilityText7 = companion.toAccessibilityText(input.getRemoveCTA(), input.getRemoveCTAAccessibility());
        TextWithAccessibility accessibilityText8 = companion.toAccessibilityText(input.getLoading(), input.getLoadingAccessibility());
        Map<String, OrionErrorBannerRawContent> errorBanners = input.getErrorBanners();
        if (errorBanners != null) {
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(errorBanners.size()));
            Iterator<T> it = errorBanners.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                mapEmptyMap.put(entry.getKey(), (OrionErrorBannerScreenContent) geniePlusV2ReviewDetailToContentMapper.errorBannersMapper.map((OrionErrorBannerRawContent) entry.getValue()));
            }
        } else {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Map map = mapEmptyMap;
        OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsDialogsContent screenContent = geniePlusV2ReviewDetailToContentMapper.toScreenContent(input.getDialogs());
        OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsEmptyStateRawContent emptyState = input.getEmptyState();
        if (emptyState == null || (orionReviewDetailsEmptyStateScreenContent = (OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsEmptyStateScreenContent) geniePlusV2ReviewDetailToContentMapper.emptyStateMapper.map(emptyState)) == null) {
            orionReviewDetailsEmptyStateScreenContent = new OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsEmptyStateScreenContent(TextWithAccessibility.Companion.empty(), OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder());
        }
        OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsEmptyStateScreenContent orionReviewDetailsEmptyStateScreenContent2 = orionReviewDetailsEmptyStateScreenContent;
        OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsLoadingFailedErrorRawContent experienceLoadingFailedError = input.getExperienceLoadingFailedError();
        if (experienceLoadingFailedError == null || (orionReviewDetailsLoadingFailedErrorScreenContent = (OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsLoadingFailedErrorScreenContent) geniePlusV2ReviewDetailToContentMapper.experienceLoadingFailedErrorMapper.map(experienceLoadingFailedError)) == null) {
            MAAssetType.MAImageAsset placeHolder = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
            TextWithAccessibility.Companion companion2 = TextWithAccessibility.Companion;
            orionReviewDetailsLoadingFailedErrorScreenContent = new OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsLoadingFailedErrorScreenContent(placeHolder, companion2.empty(), companion2.empty(), companion2.empty());
        }
        OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsLoadingFailedErrorScreenContent orionReviewDetailsLoadingFailedErrorScreenContent2 = orionReviewDetailsLoadingFailedErrorScreenContent;
        Map<String, OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsWarningStateRawContent> warningStates = input.getWarningStates();
        if (warningStates != null) {
            mapEmptyMap2 = new LinkedHashMap(MapsKt.mapCapacity(warningStates.size()));
            Iterator<T> it2 = warningStates.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                Object key = entry2.getKey();
                String assetId = ((OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsWarningStateRawContent) entry2.getValue()).getAssetId();
                if (assetId == null || (violetInformationIcon = geniePlusV2ReviewDetailToContentMapper.assetCache.get(assetId)) == null) {
                    violetInformationIcon = OrionDefaultPeptasiaAssetTypes.INSTANCE.getVioletInformationIcon();
                }
                mapEmptyMap2.put(key, new OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsWarningStateScreenContent(violetInformationIcon, TextWithAccessibility.Companion.toAccessibilityText(((OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsWarningStateRawContent) entry2.getValue()).getText(), ((OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsWarningStateRawContent) entry2.getValue()).getTextAccessibility())));
                geniePlusV2ReviewDetailToContentMapper = this;
            }
        } else {
            mapEmptyMap2 = MapsKt.emptyMap();
        }
        return new OrionGenieReviewDetailsV2ScreenContent(null, accessibilityText, accessibilityText2, accessibilityText3, orionImportantDetailsScreenContent, accessibilityText4, accessibilityText5, accessibilityText6, accessibilityText7, accessibilityText8, map, screenContent, orionReviewDetailsEmptyStateScreenContent2, orionReviewDetailsLoadingFailedErrorScreenContent2, mapEmptyMap2, 1, null);
    }
}
