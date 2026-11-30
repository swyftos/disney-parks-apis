package com.disney.wdpro.ma.das.cms.dynamicdata.party_selection.booking;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.cms.R;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.SelectGuest;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/party_selection/booking/DasSelectGuestCmsToBookingPartySpecificContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/SelectGuest;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/party_selection/booking/DasBookingPartySpecificContent;", "assetCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDocument;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "map", "input", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasSelectGuestCmsToBookingPartySpecificContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasSelectGuestCmsToBookingPartySpecificContentMapper.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/party_selection/booking/DasSelectGuestCmsToBookingPartySpecificContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,56:1\n1#2:57\n*E\n"})
public final class DasSelectGuestCmsToBookingPartySpecificContentMapper implements ModelMapper<SelectGuest, DasBookingPartySpecificContent> {

    @NotNull
    private final MAAssetCache<DasCMSDocument> assetCache;

    @Inject
    public DasSelectGuestCmsToBookingPartySpecificContentMapper(@NotNull MAAssetCache<DasCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.assetCache = mAAssetCache;
    }

    @NotNull
    public DasBookingPartySpecificContent map(@NotNull SelectGuest input) {
        MAAssetType mAImageAsset;
        String strReplace$default;
        Intrinsics.checkNotNullParameter(input, "input");
        String infoFooterAssetId = input.getInfoFooterAssetId();
        String str = null;
        if (infoFooterAssetId == null || (mAImageAsset = this.assetCache.get(infoFooterAssetId)) == null) {
            mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue201", 42.0f, new MAColorType.MAResourceColor(R.color.temp_hyperion_slate_900_color)), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        }
        MAAssetType mAAssetType = mAImageAsset;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        String pageTitle = input.getPageTitle();
        String pageTitleAccessibility = input.getPageTitleAccessibility();
        if (pageTitleAccessibility == null || pageTitleAccessibility.length() <= 0) {
            pageTitleAccessibility = null;
        }
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(pageTitle, pageTitleAccessibility);
        String loaderText = input.getLoaderText();
        String loaderTextAccessibility = input.getLoaderTextAccessibility();
        if (loaderTextAccessibility == null || loaderTextAccessibility.length() <= 0) {
            loaderTextAccessibility = null;
        }
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(loaderText, loaderTextAccessibility);
        String requiredGuestHeader = input.getRequiredGuestHeader();
        if (requiredGuestHeader == null) {
            requiredGuestHeader = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        String requiredGuestHeaderAccessibility = input.getRequiredGuestHeaderAccessibility();
        if (requiredGuestHeaderAccessibility == null) {
            requiredGuestHeaderAccessibility = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(requiredGuestHeader, requiredGuestHeaderAccessibility);
        String changeRequiredGuestCTA = input.getChangeRequiredGuestCTA();
        String changeRequiredGuestCTAAccessibility = input.getChangeRequiredGuestCTAAccessibility();
        if (changeRequiredGuestCTAAccessibility == null || changeRequiredGuestCTAAccessibility.length() <= 0) {
            changeRequiredGuestCTAAccessibility = null;
        }
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(changeRequiredGuestCTA, changeRequiredGuestCTAAccessibility);
        String selectAllMessage = input.getSelectAllMessage();
        String selectAllMessageAccessibility = input.getSelectAllMessageAccessibility();
        if (selectAllMessageAccessibility == null || selectAllMessageAccessibility.length() <= 0) {
            selectAllMessageAccessibility = null;
        }
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(selectAllMessage, selectAllMessageAccessibility);
        String selectedPartyTitle = input.getSelectedPartyTitle();
        String selectedPartyTitleAccessibility = input.getSelectedPartyTitleAccessibility();
        if (selectedPartyTitleAccessibility == null || selectedPartyTitleAccessibility.length() <= 0) {
            selectedPartyTitleAccessibility = null;
        }
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(selectedPartyTitle, selectedPartyTitleAccessibility);
        String nonSelectedPartyTitle = input.getNonSelectedPartyTitle();
        String nonSelectedPartyTitleAccessibility = input.getNonSelectedPartyTitleAccessibility();
        if (nonSelectedPartyTitleAccessibility == null || nonSelectedPartyTitleAccessibility.length() <= 0) {
            nonSelectedPartyTitleAccessibility = null;
        }
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText(nonSelectedPartyTitle, nonSelectedPartyTitleAccessibility);
        String infoFooterMessage = input.getInfoFooterMessage();
        if (infoFooterMessage != null) {
            String dasWebLinkWDW = input.getDasWebLinkWDW();
            strReplace$default = StringsKt.replace$default(infoFooterMessage, "{link}", dasWebLinkWDW == null ? ItineraryCacheAnalyticsUtils.EMPTY_FIELD : dasWebLinkWDW, false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        String infoFooterMessageAccessibility = input.getInfoFooterMessageAccessibility();
        if (infoFooterMessageAccessibility == null || infoFooterMessageAccessibility.length() <= 0) {
            infoFooterMessageAccessibility = null;
        }
        TextWithAccessibility accessibilityText7 = companion.toAccessibilityText(strReplace$default, infoFooterMessageAccessibility);
        String continueCTA = input.getContinueCTA();
        String continueCTAAccessibility = input.getContinueCTAAccessibility();
        if (continueCTAAccessibility != null && continueCTAAccessibility.length() > 0) {
            str = continueCTAAccessibility;
        }
        TextWithAccessibility accessibilityText8 = companion.toAccessibilityText(continueCTA, str);
        String selectGuestAccessibility = input.getSelectGuestAccessibility();
        String str2 = selectGuestAccessibility == null ? ItineraryCacheAnalyticsUtils.EMPTY_FIELD : selectGuestAccessibility;
        String guestAddedAccessibilityAnnouncement = input.getGuestAddedAccessibilityAnnouncement();
        String str3 = guestAddedAccessibilityAnnouncement == null ? ItineraryCacheAnalyticsUtils.EMPTY_FIELD : guestAddedAccessibilityAnnouncement;
        String guestRemovedAccessibilityAnnouncement = input.getGuestRemovedAccessibilityAnnouncement();
        String str4 = guestRemovedAccessibilityAnnouncement == null ? ItineraryCacheAnalyticsUtils.EMPTY_FIELD : guestRemovedAccessibilityAnnouncement;
        String disabledSelectGuestAccessibility = input.getDisabledSelectGuestAccessibility();
        return new DasBookingPartySpecificContent(accessibilityText, accessibilityText2, textWithAccessibility, accessibilityText3, accessibilityText4, accessibilityText5, accessibilityText6, mAAssetType, accessibilityText7, accessibilityText8, str2, str3, str4, disabledSelectGuestAccessibility == null ? ItineraryCacheAnalyticsUtils.EMPTY_FIELD : disabledSelectGuestAccessibility);
    }
}
