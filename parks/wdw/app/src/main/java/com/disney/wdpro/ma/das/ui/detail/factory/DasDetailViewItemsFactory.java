package com.disney.wdpro.ma.das.ui.detail.factory;

import com.disney.wdpro.ma.das.cms.dynamicdata.common.DasDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.PartyCountSubstitutionKt;
import com.disney.wdpro.ma.das.cms.dynamicdata.detail.DasDetailScreenContent;
import com.disney.wdpro.ma.das.domain.common.DasGuestNameFormatter;
import com.disney.wdpro.ma.das.domain.common.DasGuestQualifierContent;
import com.disney.wdpro.ma.das.domain.common.DasPartyGuestSort;
import com.disney.wdpro.ma.das.domain.model.DasEntitlementDetail;
import com.disney.wdpro.ma.das.domain.model.DasEntitlementDetailGuest;
import com.disney.wdpro.ma.das.domain.model.DasRedeemPeriod;
import com.disney.wdpro.ma.das.domain.repositories.facility.DasAccessibilityFacetProvider;
import com.disney.wdpro.ma.das.domain.repositories.facility.DasFacilityDetail;
import com.disney.wdpro.ma.das.domain.repositories.party.DasGuestImageAssetHelper;
import com.disney.wdpro.ma.das.services.format.DasDisplayDateTimeFormatter;
import com.disney.wdpro.ma.das.ui.detail.compose.DasDetailUiState;
import com.disney.wdpro.ma.das.ui.detail.compose.items.DasDetailItem;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.facility.model.MAParkExperience;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u001c\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\"\u0010!\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\u0012\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0018\u0010%\u001a\u00020&2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0002J4\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000201H\u0002J\f\u00103\u001a\u00020\u001b*\u00020\u001bH\u0002J\u0010\u00104\u001a\u00020\u001b2\u0006\u00105\u001a\u00020\u001bH\u0002J\u0012\u00106\u001a\u00020(2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/factory/DasDetailViewItemsFactory;", _UrlKt.FRAGMENT_ENCODE_SET, "mapDeeplinkBuilder", "Lcom/disney/wdpro/ma/das/ui/detail/factory/DasMapDeeplinkBuilder;", "facetRowsFactory", "Lcom/disney/wdpro/ma/das/ui/detail/factory/DasFacetRowsFactory;", "accessibilityFacetProvider", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasAccessibilityFacetProvider;", "guestImageAssetHelper", "Lcom/disney/wdpro/ma/das/domain/repositories/party/DasGuestImageAssetHelper;", "guestNameFormatter", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestNameFormatter;", "dateTimeFormatter", "Lcom/disney/wdpro/ma/das/services/format/DasDisplayDateTimeFormatter;", "<init>", "(Lcom/disney/wdpro/ma/das/ui/detail/factory/DasMapDeeplinkBuilder;Lcom/disney/wdpro/ma/das/ui/detail/factory/DasFacetRowsFactory;Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasAccessibilityFacetProvider;Lcom/disney/wdpro/ma/das/domain/repositories/party/DasGuestImageAssetHelper;Lcom/disney/wdpro/ma/das/domain/common/DasGuestNameFormatter;Lcom/disney/wdpro/ma/das/services/format/DasDisplayDateTimeFormatter;)V", "getViewTypes", "Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState$Content;", "entitlementDetail", "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail;", "screenContent", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/detail/DasDetailScreenContent;", "facility", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "facilityDetail", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityDetail;", "mapFacilityType", _UrlKt.FRAGMENT_ENCODE_SET, "header", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$Header;", "dateTimeRow", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$LabelValue;", "actionButtons", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$ActionButtons;", "ticketRedemptionInfo", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$TicketRedemptionInfo;", "partyList", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$PartyList;", "resolveGuestAvatar", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "guest", "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetailGuest;", "redeemWindow", "Lkotlin/Pair;", "redeem", "Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod$Redeem;", "content", "isEntertainment", _UrlKt.FRAGMENT_ENCODE_SET, "experienceEndsBeforeParkClose", "toRedeemDisplayLabel", "arriveBetweenRowLabel", "cmsLabel", "resolveThumbnail", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasDetailViewItemsFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasDetailViewItemsFactory.kt\ncom/disney/wdpro/ma/das/ui/detail/factory/DasDetailViewItemsFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,259:1\n1#2:260\n1563#3:261\n1634#3,3:262\n*S KotlinDebug\n*F\n+ 1 DasDetailViewItemsFactory.kt\ncom/disney/wdpro/ma/das/ui/detail/factory/DasDetailViewItemsFactory\n*L\n158#1:261\n158#1:262,3\n*E\n"})
public final class DasDetailViewItemsFactory {
    public static final int $stable = 8;

    @NotNull
    private final DasAccessibilityFacetProvider accessibilityFacetProvider;

    @NotNull
    private final DasDisplayDateTimeFormatter dateTimeFormatter;

    @NotNull
    private final DasFacetRowsFactory facetRowsFactory;

    @NotNull
    private final DasGuestImageAssetHelper guestImageAssetHelper;

    @NotNull
    private final DasGuestNameFormatter guestNameFormatter;

    @NotNull
    private final DasMapDeeplinkBuilder mapDeeplinkBuilder;

    @Inject
    public DasDetailViewItemsFactory(@NotNull DasMapDeeplinkBuilder dasMapDeeplinkBuilder, @NotNull DasFacetRowsFactory dasFacetRowsFactory, @NotNull DasAccessibilityFacetProvider dasAccessibilityFacetProvider, @NotNull DasGuestImageAssetHelper dasGuestImageAssetHelper, @NotNull DasGuestNameFormatter dasGuestNameFormatter, @NotNull DasDisplayDateTimeFormatter dasDisplayDateTimeFormatter) {
        Intrinsics.checkNotNullParameter(dasMapDeeplinkBuilder, "mapDeeplinkBuilder");
        Intrinsics.checkNotNullParameter(dasFacetRowsFactory, "facetRowsFactory");
        Intrinsics.checkNotNullParameter(dasAccessibilityFacetProvider, "accessibilityFacetProvider");
        Intrinsics.checkNotNullParameter(dasGuestImageAssetHelper, "guestImageAssetHelper");
        Intrinsics.checkNotNullParameter(dasGuestNameFormatter, "guestNameFormatter");
        Intrinsics.checkNotNullParameter(dasDisplayDateTimeFormatter, "dateTimeFormatter");
        this.mapDeeplinkBuilder = dasMapDeeplinkBuilder;
        this.facetRowsFactory = dasFacetRowsFactory;
        this.accessibilityFacetProvider = dasAccessibilityFacetProvider;
        this.guestImageAssetHelper = dasGuestImageAssetHelper;
        this.guestNameFormatter = dasGuestNameFormatter;
        this.dateTimeFormatter = dasDisplayDateTimeFormatter;
    }

    private final DasDetailItem.ActionButtons actionButtons(DasEntitlementDetail entitlementDetail, DasDetailScreenContent screenContent, String mapFacilityType) {
        TextWithAccessibility locationButtonLabel = screenContent.getLocationButtonLabel();
        DasMapDeeplinkBuilder dasMapDeeplinkBuilder = this.mapDeeplinkBuilder;
        String facilityId = entitlementDetail.getFacilityId();
        if (mapFacilityType == null) {
            mapFacilityType = entitlementDetail.getFacilityType();
        }
        String strBuild = dasMapDeeplinkBuilder.build(facilityId, mapFacilityType);
        DasDefaultPeptasiaAssetTypes dasDefaultPeptasiaAssetTypes = DasDefaultPeptasiaAssetTypes.INSTANCE;
        MAAssetType.MAImageAsset mapsIcon = dasDefaultPeptasiaAssetTypes.getMapsIcon();
        TextWithAccessibility cancelButtonLabel = screenContent.getCancelButtonLabel();
        if (!entitlementDetail.getCanCancel()) {
            cancelButtonLabel = null;
        }
        return new DasDetailItem.ActionButtons(locationButtonLabel, strBuild, mapsIcon, cancelButtonLabel, dasDefaultPeptasiaAssetTypes.getCancelReturnTimeIcon());
    }

    private final String arriveBetweenRowLabel(String cmsLabel) {
        if (!StringsKt.contains$default(cmsLabel, "{startTime}", false, 2, (Object) null)) {
            return cmsLabel;
        }
        String strTrimEnd = StringsKt.trimEnd(StringsKt.trimEnd(StringsKt.substringBefore$default(cmsLabel, "{startTime}", (String) null, 2, (Object) null)).toString(), new char[]{':'});
        if (strTrimEnd.length() == 0) {
            return cmsLabel;
        }
        return strTrimEnd + ":";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final List<DasDetailItem.LabelValue> dateTimeRow(DasEntitlementDetail entitlementDetail, DasDetailScreenContent screenContent, MAFacility facility) throws NoWhenBranchMatchedException {
        DasDetailItem.LabelValue labelValue;
        DasRedeemPeriod redeemPeriod = entitlementDetail.getRedeemPeriod();
        Pair<String, String> pairRedeemWindow = redeemWindow(redeemPeriod.getRedeem(), screenContent, facility instanceof MAFacility.MAEntertainment, entitlementDetail.getExperienceEndsBeforeParkClose());
        String str = (String) pairRedeemWindow.component1();
        String str2 = (String) pairRedeemWindow.component2();
        LocalDateTime showtime = redeemPeriod.getShowtime();
        if (showtime != null) {
            String time = this.dateTimeFormatter.formatTime(showtime);
            String string = StringsKt.trimEnd(StringsKt.replace$default(screenContent.getShowtimeLabel(), "{startTime}", _UrlKt.FRAGMENT_ENCODE_SET, false, 4, (Object) null)).toString();
            if (StringsKt.isBlank(string)) {
                string = screenContent.getShowtimeLabel();
            }
            labelValue = new DasDetailItem.LabelValue(string, time, null, false, 12, null);
        } else {
            labelValue = null;
        }
        String validOnLabel = screenContent.getValidOnLabel();
        LocalDate validOn = entitlementDetail.getValidOn();
        String validOnDate = validOn != null ? this.dateTimeFormatter.formatValidOnDate(validOn) : null;
        if (validOnDate == null) {
            validOnDate = _UrlKt.FRAGMENT_ENCODE_SET;
        }
        return CollectionsKt.listOfNotNull(new DasDetailItem.LabelValue[]{new DasDetailItem.LabelValue(str, str2, null, false, 12, null), labelValue, new DasDetailItem.LabelValue(validOnLabel, validOnDate, null, false, 12, null)});
    }

    public static /* synthetic */ DasDetailUiState.Content getViewTypes$default(DasDetailViewItemsFactory dasDetailViewItemsFactory, DasEntitlementDetail dasEntitlementDetail, DasDetailScreenContent dasDetailScreenContent, MAFacility mAFacility, DasFacilityDetail dasFacilityDetail, String str, int i, Object obj) {
        if ((i & 8) != 0) {
            dasFacilityDetail = null;
        }
        if ((i & 16) != 0) {
            str = null;
        }
        return dasDetailViewItemsFactory.getViewTypes(dasEntitlementDetail, dasDetailScreenContent, mAFacility, dasFacilityDetail, str);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002f  */
    private final DasDetailItem.Header header(MAFacility facility, DasFacilityDetail facilityDetail) {
        String landName;
        String parkName;
        if (facilityDetail == null || (landName = facilityDetail.getLandName()) == null || StringsKt.isBlank(landName)) {
            landName = null;
        }
        String name = facility != null ? facility.getName() : null;
        if (name == null) {
            name = _UrlKt.FRAGMENT_ENCODE_SET;
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(name, (String) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        MAAssetType mAAssetTypeResolveThumbnail = resolveThumbnail(facility);
        if (landName == null) {
            MAParkExperience mAParkExperience = facility instanceof MAParkExperience ? (MAParkExperience) facility : null;
            if (mAParkExperience != null) {
                parkName = mAParkExperience.getParkName();
            } else {
                parkName = null;
            }
        } else {
            parkName = null;
        }
        return new DasDetailItem.Header(textWithAccessibility, textWithAccessibilityEmpty, mAAssetTypeResolveThumbnail, parkName, landName != null ? new TextWithAccessibility(landName, (String) null, 2, (DefaultConstructorMarker) null) : null);
    }

    private final DasDetailItem.PartyList partyList(DasEntitlementDetail entitlementDetail, DasDetailScreenContent screenContent) {
        TextWithAccessibility textWithAccessibilitySubstitutingPartyCount = PartyCountSubstitutionKt.substitutingPartyCount(screenContent.getPartySectionTitle(), entitlementDetail.getGuests().size());
        List<DasEntitlementDetailGuest> listSortEntitlementDetailGuests = DasPartyGuestSort.INSTANCE.sortEntitlementDetailGuests(entitlementDetail.getGuests());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortEntitlementDetailGuests, 10));
        for (DasEntitlementDetailGuest dasEntitlementDetailGuest : listSortEntitlementDetailGuests) {
            arrayList.add(new DasDetailItem.PartyList.PartyGuest(dasEntitlementDetailGuest.getGuestId(), this.guestNameFormatter.formatDisplayedText(new DasGuestQualifierContent(screenContent.getRequiredGuestQualifier(), screenContent.getCurrentUserSuffix()), dasEntitlementDetailGuest.getDisplayedText(), Boolean.valueOf(dasEntitlementDetailGuest.isPrimary()), Boolean.valueOf(Intrinsics.areEqual(dasEntitlementDetailGuest.isGWD(), Boolean.TRUE)), true), resolveGuestAvatar(dasEntitlementDetailGuest), dasEntitlementDetailGuest.getAdmissionType()));
        }
        return new DasDetailItem.PartyList(textWithAccessibilitySubstitutingPartyCount, arrayList);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Pair<String, String> redeemWindow(DasRedeemPeriod.Redeem redeem, DasDetailScreenContent content, boolean isEntertainment, boolean experienceEndsBeforeParkClose) throws NoWhenBranchMatchedException {
        String returnTimeLabel = content.getReturnTimeLabel();
        if (StringsKt.isBlank(returnTimeLabel)) {
            returnTimeLabel = content.getValidStartingLabel();
        }
        String redeemDisplayLabel = toRedeemDisplayLabel(content.getReturnBetweenLabel());
        if (StringsKt.isBlank(redeemDisplayLabel)) {
            redeemDisplayLabel = arriveBetweenRowLabel(content.getArriveBetweenLabel());
        }
        if (redeem instanceof DasRedeemPeriod.Redeem.After) {
            return TuplesKt.to(returnTimeLabel, this.dateTimeFormatter.formatTime(((DasRedeemPeriod.Redeem.After) redeem).getFrom()));
        }
        if (!(redeem instanceof DasRedeemPeriod.Redeem.Between)) {
            if (Intrinsics.areEqual(redeem, DasRedeemPeriod.Redeem.AllDay.INSTANCE)) {
                return TuplesKt.to(content.getAllDayLabel(), _UrlKt.FRAGMENT_ENCODE_SET);
            }
            throw new NoWhenBranchMatchedException();
        }
        DasRedeemPeriod.Redeem.Between between = (DasRedeemPeriod.Redeem.Between) redeem;
        String time = this.dateTimeFormatter.formatTime(between.getFrom());
        String time2 = this.dateTimeFormatter.formatTime(between.getTo());
        if (!isEntertainment && !experienceEndsBeforeParkClose) {
            return TuplesKt.to(returnTimeLabel, time);
        }
        return TuplesKt.to(redeemDisplayLabel, time + " - " + time2);
    }

    private final MAAssetType resolveGuestAvatar(DasEntitlementDetailGuest guest) {
        MAImageAssetType.MAImageUrl avatar = guest.getAvatar();
        MAImageAssetType.MAImageUrl mAImageUrl = avatar instanceof MAImageAssetType.MAImageUrl ? avatar : null;
        String url = mAImageUrl != null ? mAImageUrl.getUrl() : null;
        return (url == null || StringsKt.isBlank(url)) ? this.guestImageAssetHelper.getGuestAssetType((String) null, guest.getAdmissionType()) : new MAAssetType.MAImageAsset(guest.getAvatar(), MAImageCropStrategy.CIRCULAR);
    }

    private final MAAssetType resolveThumbnail(MAFacility facility) {
        String str;
        String imageUrl;
        if (!(facility instanceof MAFacility.MAAttraction)) {
            if (facility instanceof MAFacility.MAEntertainment) {
                imageUrl = ((MAFacility.MAEntertainment) facility).getImageUrl();
            } else {
                str = null;
            }
            return (str != null || StringsKt.isBlank(str)) ? DasDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder() : new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(str, (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        }
        imageUrl = ((MAFacility.MAAttraction) facility).getImageUrl();
        str = imageUrl;
        if (str != null) {
        }
    }

    private final DasDetailItem.TicketRedemptionInfo ticketRedemptionInfo(DasDetailScreenContent screenContent) {
        String ticketRedemptionInfo = screenContent.getTicketRedemptionInfo();
        if (StringsKt.isBlank(ticketRedemptionInfo)) {
            ticketRedemptionInfo = null;
        }
        if (ticketRedemptionInfo != null) {
            return new DasDetailItem.TicketRedemptionInfo(ticketRedemptionInfo, DasDefaultPeptasiaAssetTypes.INSTANCE.getInformationIcon());
        }
        return null;
    }

    private final String toRedeemDisplayLabel(String str) {
        int iIndexOf$default = StringsKt.indexOf$default(str, '{', 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            return StringsKt.trimEnd(str, new char[]{':'});
        }
        String strSubstring = str.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return StringsKt.trimEnd(StringsKt.trim(strSubstring).toString(), new char[]{':'});
    }

    @NotNull
    public final DasDetailUiState.Content getViewTypes(@NotNull DasEntitlementDetail entitlementDetail, @NotNull DasDetailScreenContent screenContent, @Nullable MAFacility facility, @Nullable DasFacilityDetail facilityDetail, @Nullable String mapFacilityType) {
        Intrinsics.checkNotNullParameter(entitlementDetail, "entitlementDetail");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        ArrayList arrayList = new ArrayList();
        arrayList.add(header(facility, facilityDetail));
        CollectionsKt.addAll(arrayList, dateTimeRow(entitlementDetail, screenContent, facility));
        DasDetailItem.TicketRedemptionInfo ticketRedemptionInfo = ticketRedemptionInfo(screenContent);
        if (ticketRedemptionInfo != null) {
            arrayList.add(ticketRedemptionInfo);
        }
        arrayList.add(actionButtons(entitlementDetail, screenContent, mapFacilityType));
        arrayList.add(partyList(entitlementDetail, screenContent));
        if (facilityDetail != null) {
            CollectionsKt.addAll(arrayList, this.facetRowsFactory.build(facilityDetail, screenContent));
            List accessibilityDescriptions = this.accessibilityFacetProvider.getAccessibilityDescriptions(facilityDetail.getFacets());
            if (!accessibilityDescriptions.isEmpty()) {
                arrayList.add(new DasDetailItem.AccessibilityDropdown(screenContent.getOtherInformationTitle(), accessibilityDescriptions, screenContent.getNorgiExpandedAccessibility(), screenContent.getNorgiCollapsedAccessibility()));
            }
            String summary = facilityDetail.getSummary();
            if (summary != null) {
                arrayList.add(new DasDetailItem.Summary(summary));
            }
        }
        return new DasDetailUiState.Content(arrayList, screenContent.getNonStandardDasTitle());
    }
}
