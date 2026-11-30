package com.disney.wdpro.ma.das.cms.dynamicdata.jam;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.cms.R;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.JamDocument;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamCmsToScreenContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent;", "assetCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDocument;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "map", "input", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasJamCmsToScreenContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasJamCmsToScreenContentMapper.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamCmsToScreenContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,63:1\n1#2:64\n463#3:65\n413#3:66\n1252#4,4:67\n*S KotlinDebug\n*F\n+ 1 DasJamCmsToScreenContentMapper.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamCmsToScreenContentMapper\n*L\n29#1:65\n29#1:66\n29#1:67,4\n*E\n"})
public final class DasJamCmsToScreenContentMapper implements ModelMapper<JamDocument, DasJamScreenContent> {

    @NotNull
    private final MAAssetCache<DasCMSDocument> assetCache;

    @Inject
    public DasJamCmsToScreenContentMapper(@NotNull MAAssetCache<DasCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.assetCache = mAAssetCache;
    }

    @NotNull
    public DasJamScreenContent map(@NotNull JamDocument input) {
        MAAssetType mAImageAsset;
        Map mapEmptyMap;
        String title;
        String titleAccessibility;
        String description;
        String descriptionAccessibility;
        Intrinsics.checkNotNullParameter(input, "input");
        String conflictsResolvedAssetId = input.getConflictsResolvedAssetId();
        String str = null;
        if (conflictsResolvedAssetId == null || (mAImageAsset = this.assetCache.get(conflictsResolvedAssetId)) == null) {
            mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue241", BitmapDescriptorFactory.HUE_RED, new MAColorType.MAResourceColor(R.color.white), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        }
        Map<String, JamDocument.JamConflictTypeDetailsDocument> conflictTypes = input.getConflictTypes();
        if (conflictTypes != null) {
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(conflictTypes.size()));
            Iterator<T> it = conflictTypes.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                JamDocument.JamConflictTypeDetailsDocument jamConflictTypeDetailsDocument = (JamDocument.JamConflictTypeDetailsDocument) entry.getValue();
                String str2 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                if (jamConflictTypeDetailsDocument == null || (title = jamConflictTypeDetailsDocument.getTitle()) == null) {
                    title = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                }
                JamDocument.JamConflictTypeDetailsDocument jamConflictTypeDetailsDocument2 = (JamDocument.JamConflictTypeDetailsDocument) entry.getValue();
                if (jamConflictTypeDetailsDocument2 == null || (titleAccessibility = jamConflictTypeDetailsDocument2.getTitleAccessibility()) == null) {
                    titleAccessibility = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                }
                TextWithAccessibility textWithAccessibility = new TextWithAccessibility(title, titleAccessibility);
                JamDocument.JamConflictTypeDetailsDocument jamConflictTypeDetailsDocument3 = (JamDocument.JamConflictTypeDetailsDocument) entry.getValue();
                if (jamConflictTypeDetailsDocument3 == null || (description = jamConflictTypeDetailsDocument3.getDescription()) == null) {
                    description = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                }
                JamDocument.JamConflictTypeDetailsDocument jamConflictTypeDetailsDocument4 = (JamDocument.JamConflictTypeDetailsDocument) entry.getValue();
                if (jamConflictTypeDetailsDocument4 != null && (descriptionAccessibility = jamConflictTypeDetailsDocument4.getDescriptionAccessibility()) != null) {
                    str2 = descriptionAccessibility;
                }
                mapEmptyMap.put(key, new DasJamScreenContent.JamConflictTypeDetailsContent(textWithAccessibility, new TextWithAccessibility(description, str2), CollectionsKt.emptyList()));
            }
        } else {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Map map = mapEmptyMap;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        String pageTitle = input.getPageTitle();
        String pageTitleAccessibility = input.getPageTitleAccessibility();
        if (pageTitleAccessibility == null || pageTitleAccessibility.length() <= 0) {
            pageTitleAccessibility = null;
        }
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(pageTitle, pageTitleAccessibility);
        String removeButtonCTA = input.getRemoveButtonCTA();
        String removeButtonCTAAccessibility = input.getRemoveButtonCTAAccessibility();
        if (removeButtonCTAAccessibility == null || removeButtonCTAAccessibility.length() <= 0) {
            removeButtonCTAAccessibility = null;
        }
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(removeButtonCTA, removeButtonCTAAccessibility);
        String removeButtonStyle = input.getRemoveButtonStyle();
        if (removeButtonStyle == null) {
            removeButtonStyle = "secondary";
        }
        String upperCase = removeButtonStyle.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String conflictsResolvedPageTitle = input.getConflictsResolvedPageTitle();
        String conflictsResolvedPageTitleAccessibility = input.getConflictsResolvedPageTitleAccessibility();
        if (conflictsResolvedPageTitleAccessibility == null || conflictsResolvedPageTitleAccessibility.length() <= 0) {
            conflictsResolvedPageTitleAccessibility = null;
        }
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(conflictsResolvedPageTitle, conflictsResolvedPageTitleAccessibility);
        String conflictsResolvedSectionTitle = input.getConflictsResolvedSectionTitle();
        String conflictsResolvedSectionTitleAccessibility = input.getConflictsResolvedSectionTitleAccessibility();
        if (conflictsResolvedSectionTitleAccessibility == null || conflictsResolvedSectionTitleAccessibility.length() <= 0) {
            conflictsResolvedSectionTitleAccessibility = null;
        }
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(conflictsResolvedSectionTitle, conflictsResolvedSectionTitleAccessibility);
        String continueCTA = input.getContinueCTA();
        String continueCTAAccessibility = input.getContinueCTAAccessibility();
        if (continueCTAAccessibility == null || continueCTAAccessibility.length() <= 0) {
            continueCTAAccessibility = null;
        }
        DasJamScreenContent.JamConflictsResolvedStateContent jamConflictsResolvedStateContent = new DasJamScreenContent.JamConflictsResolvedStateContent(accessibilityText3, accessibilityText4, mAImageAsset, companion.toAccessibilityText(continueCTA, continueCTAAccessibility));
        String deadEndCTA = input.getDeadEndCTA();
        String deadEndCTAAccessibility = input.getDeadEndCTAAccessibility();
        if (deadEndCTAAccessibility != null && deadEndCTAAccessibility.length() > 0) {
            str = deadEndCTAAccessibility;
        }
        return new DasJamScreenContent(accessibilityText, map, accessibilityText2, upperCase, jamConflictsResolvedStateContent, companion.toAccessibilityText(deadEndCTA, str));
    }
}
