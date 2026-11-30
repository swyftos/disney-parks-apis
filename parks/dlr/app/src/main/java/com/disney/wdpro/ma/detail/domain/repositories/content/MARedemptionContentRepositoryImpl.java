package com.disney.wdpro.ma.detail.domain.repositories.content;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MABackgroundCMS;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSRedemption;
import com.disney.wdpro.ma.detail.domain.repositories.redeem.RedemptionEntitlementType;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAGradientDrawableSpec;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAPeptasiaDrawableSpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0017H\u0002J\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/content/MARedemptionContentRepositoryImpl;", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/MARedemptionContentRepository;", "context", "Landroid/content/Context;", "dynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDynamicData;", "assetCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/MARedemptionScreenContent;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "mapToMaRedemptionData", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/MARedemptionData;", "value", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSRedemption;", "getPlaceholderDrawableSpec", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "assetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "backgroundColor", "", "getImageUrl", "", "asset", "getGradientDrawableSpec", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableSpec;", "background", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MABackgroundCMS;", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMARedemptionContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MARedemptionContentRepository.kt\ncom/disney/wdpro/ma/detail/domain/repositories/content/MARedemptionContentRepositoryImpl\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,190:1\n138#2,2:191\n140#2,2:201\n126#3:193\n153#3,3:194\n126#3:197\n153#3,3:198\n1563#4:203\n1634#4,3:204\n1740#4,3:208\n1563#4:211\n1634#4,3:212\n1563#4:215\n1634#4,3:216\n1#5:207\n*S KotlinDebug\n*F\n+ 1 MARedemptionContentRepository.kt\ncom/disney/wdpro/ma/detail/domain/repositories/content/MARedemptionContentRepositoryImpl\n*L\n72#1:191,2\n72#1:201,2\n75#1:193\n75#1:194,3\n92#1:197\n92#1:198,3\n119#1:203\n119#1:204,3\n121#1:208,3\n183#1:211\n183#1:212,3\n187#1:215\n187#1:216,3\n*E\n"})
public final class MARedemptionContentRepositoryImpl implements MARedemptionContentRepository {

    @NotNull
    private final MAAssetCache<MADetailCMSDocument> assetCache;

    @NotNull
    private final Context context;

    @NotNull
    private final MagicAccessDynamicData<MADetailCMSDocument> dynamicData;

    @Inject
    public MARedemptionContentRepositoryImpl(@NotNull Context context, @NotNull MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData, @NotNull MAAssetCache<MADetailCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.context = context;
        this.dynamicData = magicAccessDynamicData;
        this.assetCache = mAAssetCache;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    private final MAGradientDrawableSpec getGradientDrawableSpec(MABackgroundCMS background) {
        List colors;
        List listListOf;
        List<String> locations;
        List<String> colors2;
        ArrayList arrayList = null;
        if (background != null && (colors2 = background.getColors()) != null) {
            if (colors2.size() != 1) {
                colors2 = null;
            }
            if (colors2 != null) {
                List mutableList = CollectionsKt.toMutableList(colors2);
                mutableList.add(CollectionsKt.first(colors2));
                colors = mutableList;
            } else if (background != null) {
                colors = background.getColors();
            } else {
                colors = null;
            }
        } else if (background != null) {
            colors = background.getColors();
        } else {
            colors = null;
        }
        if (colors != null) {
            List list = colors;
            listListOf = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                listListOf.add(new MAColorType.MAHexColor((String) it.next()));
            }
        } else {
            listListOf = CollectionsKt.listOf(new MAColorType.MAIntColor[]{new MAColorType.MAIntColor(-1), new MAColorType.MAIntColor(-1)});
        }
        List list2 = listListOf;
        if (background != null && (locations = background.getLocations()) != null) {
            if (locations.size() != list2.size()) {
                locations = null;
            }
            if (locations != null) {
                List<String> list3 = locations;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                Iterator<T> it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Float.valueOf(Float.parseFloat((String) it2.next())));
                }
            }
        }
        return new MAGradientDrawableSpec((MAGradientDrawableSpec.GradientType) null, (GradientDrawable.Orientation) null, list2, arrayList, 3, (DefaultConstructorMarker) null);
    }

    private final String getImageUrl(MAAssetType asset) {
        if (asset == null || !(asset instanceof MAAssetType.MAImageAsset)) {
            return null;
        }
        MAImageAssetType.MAImageUrl imageType = ((MAAssetType.MAImageAsset) asset).getImageType();
        if (imageType instanceof MAImageAssetType.MAImageUrl) {
            return imageType.getUrl();
        }
        return null;
    }

    private final MADrawableSpec getPlaceholderDrawableSpec(MAAssetType assetType, int backgroundColor) {
        Result colorInt;
        if (assetType == null || !(assetType instanceof MAAssetType.MAImageAsset)) {
            return null;
        }
        MAImageAssetType.MAPeptasiaIcon imageType = ((MAAssetType.MAImageAsset) assetType).getImageType();
        if (!(imageType instanceof MAImageAssetType.MAPeptasiaIcon)) {
            return null;
        }
        MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon = imageType;
        String peptasiaText = mAPeptasiaIcon.getPeptasiaText();
        MAColorType colorType = mAPeptasiaIcon.getColorType();
        int iIntValue = -1;
        if (colorType != null && (colorInt = colorType.toColorInt(this.context)) != null) {
            iIntValue = ((Number) ResultKt.successOr(colorInt, -1)).intValue();
        }
        return new MAPeptasiaDrawableSpec(peptasiaText, 54.0f, iIntValue, Integer.valueOf(backgroundColor), 0, (MAImageCropStrategy) null, 48, (DefaultConstructorMarker) null);
    }

    private final MARedemptionData mapToMaRedemptionData(MADetailCMSRedemption value) {
        Integer num;
        String placeholderExperienceAssetId = value.getPlaceholderExperienceAssetId();
        MAAssetType mAAssetType = placeholderExperienceAssetId != null ? this.assetCache.get(placeholderExperienceAssetId) : null;
        String rhbDefaultImgId = value.getRhbDefaultImgId();
        MAAssetType mAAssetType2 = rhbDefaultImgId != null ? this.assetCache.get(rhbDefaultImgId) : null;
        int iIntValue = ((Number) ResultKt.successOr(((MAColorType) CollectionsKt.first(getGradientDrawableSpec(value.getPlaceholderExperienceBackground()).getColors())).toColorInt(this.context), -16777216)).intValue();
        MAGradientDrawableSpec gradientDrawableSpec = getGradientDrawableSpec(value.getBackground());
        List colors = gradientDrawableSpec.getColors();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(colors, 10));
        Iterator it = colors.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Number) ResultKt.successOr(((MAColorType) it.next()).toColorInt(this.context), -1)).intValue()));
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                int iIntValue2 = ((Number) it2.next()).intValue();
                Integer num2 = (Integer) CollectionsKt.firstOrNull(arrayList);
                if (num2 == null || iIntValue2 != num2.intValue()) {
                    arrayList = null;
                    break;
                }
            }
        }
        MAColorType mAIntColor = (arrayList == null || (num = (Integer) CollectionsKt.firstOrNull(arrayList)) == null) ? null : new MAColorType.MAIntColor(num.intValue());
        String pageAnnouncementAccessibility = value.getPageAnnouncementAccessibility();
        String str = pageAnnouncementAccessibility == null ? "" : pageAnnouncementAccessibility;
        String pageIndicatorTextColor = value.getPageIndicatorTextColor();
        if (pageIndicatorTextColor == null) {
            pageIndicatorTextColor = "#253B56";
        }
        MAColorType.MAHexColor mAHexColor = new MAColorType.MAHexColor(pageIndicatorTextColor);
        String entitlementAccessibility = value.getEntitlementAccessibility();
        String str2 = entitlementAccessibility == null ? "" : entitlementAccessibility;
        MADrawableSpec placeholderDrawableSpec = getPlaceholderDrawableSpec(mAAssetType, iIntValue);
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(value.getProductTypeLabel(), (String) null);
        String notAvailableTextColor = value.getNotAvailableTextColor();
        if (notAvailableTextColor == null) {
            notAvailableTextColor = "#253B56";
        }
        MAColorType.MAHexColor mAHexColor2 = new MAColorType.MAHexColor(notAvailableTextColor);
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(value.getNotAvailableTitle(), (String) null);
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(value.getNotAvailableMessage(), (String) null);
        String loadingTextColor = value.getLoadingTextColor();
        MAColorType.MAHexColor mAHexColor3 = new MAColorType.MAHexColor(loadingTextColor != null ? loadingTextColor : "#253B56");
        String loaderStyle = value.getLoaderStyle();
        if (loaderStyle == null) {
            loaderStyle = "CLASSIC";
        }
        return new MARedemptionData(str, mAHexColor, gradientDrawableSpec, mAIntColor, placeholderDrawableSpec, str2, accessibilityText, mAHexColor2, accessibilityText2, accessibilityText3, mAHexColor3, MARedemptionData.MALoadingStyle.valueOf(loaderStyle), companion.toAccessibilityText(value.getLoaderMessage(), (String) null), companion.toAccessibilityText(value.getDoneButtonText(), (String) null), getImageUrl(mAAssetType2), companion.toAccessibilityText(value.getDisclaimerLabel(), (String) null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Override // com.disney.wdpro.ma.detail.domain.repositories.content.MARedemptionContentRepository
    @NotNull
    public Result<MARedemptionScreenContent> getScreenContent() throws MagicAccessDocumentFieldsNotFoundException {
        Map<String, MADetailCMSLabelInfo> mapEmptyMap;
        Map<String, MADetailCMSRedemption> redemption;
        try {
            MADetailCMSDocument mADetailCMSDocument = (MADetailCMSDocument) this.dynamicData.getDocument();
            if (mADetailCMSDocument == null || (mapEmptyMap = mADetailCMSDocument.getExperienceTypes()) == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            ArrayList arrayList = new ArrayList(mapEmptyMap.size());
            for (Map.Entry<String, MADetailCMSLabelInfo> entry : mapEmptyMap.entrySet()) {
                String upperCase = entry.getKey().toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                arrayList.add(TuplesKt.to(RedemptionEntitlementType.valueOf(upperCase), TextWithAccessibility.Companion.toAccessibilityText(entry.getValue().getExperienceTypeTitle(), (String) null)));
            }
            Map map = MapsKt.toMap(arrayList);
            MADetailCMSDocument mADetailCMSDocument2 = (MADetailCMSDocument) this.dynamicData.getDocument();
            if (mADetailCMSDocument2 == null || (redemption = mADetailCMSDocument2.getRedemption()) == null) {
                throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), "redemption", (String) null, 4, (DefaultConstructorMarker) null);
            }
            ArrayList arrayList2 = new ArrayList(redemption.size());
            for (Map.Entry<String, MADetailCMSRedemption> entry2 : redemption.entrySet()) {
                arrayList2.add(TuplesKt.to(MARedemptionScreenContent.RedemptionContentType.valueOf(entry2.getKey()), mapToMaRedemptionData(entry2.getValue())));
            }
            return new Result.Success(new MARedemptionScreenContent(map, MapsKt.toMap(arrayList2)));
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
