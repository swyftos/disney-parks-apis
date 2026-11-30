package com.disney.wdpro.ma.das.cms.dynamicdata.party_selection.booking;

import com.disney.wdpro.ma.das.cms.dynamicdata.common.content.DasCommonScreenContent;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 G2\u00020\u0001:\u0001GB\u009d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00160\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u000bHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u000fHÆ\u0003J\t\u0010:\u001a\u00020\u000fHÆ\u0003J\t\u0010;\u001a\u00020\u000fHÆ\u0003J\t\u0010<\u001a\u00020\u000fHÆ\u0003J\t\u0010=\u001a\u00020\u000fHÆ\u0003J\u0015\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00160\u0015HÆ\u0003J\t\u0010?\u001a\u00020\u000fHÆ\u0003J¿\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00160\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u000fHÆ\u0001J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020EHÖ\u0001J\t\u0010F\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\u0011\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010'R\u0011\u0010\u0013\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0017\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010'¨\u0006H"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/party_selection/booking/DasBookingPartyScreenContent;", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loader", "primaryGuestTitle", "primaryGuestCta", "selectAllCta", "selectedPartySectionTitle", "unSelectedPartySectionTitle", "guestServicesIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "guestServicesInfo", "continueCta", "selectGuestAccessibility", "", "guestAddedAccessibilityAnnouncement", "guestRemovedAccessibilityAnnouncement", "requiredGuestQualifier", "currentUserSuffix", "dlrAdmissionTypes", "", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/content/DasCommonScreenContent$DasAdmissionType;", "disabledSelectGuestAccessibility", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoader", "getPrimaryGuestTitle", "getPrimaryGuestCta", "getSelectAllCta", "getSelectedPartySectionTitle", "getUnSelectedPartySectionTitle", "getGuestServicesIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getGuestServicesInfo", "getContinueCta", "getSelectGuestAccessibility", "()Ljava/lang/String;", "getGuestAddedAccessibilityAnnouncement", "getGuestRemovedAccessibilityAnnouncement", "getRequiredGuestQualifier", "getCurrentUserSuffix", "getDlrAdmissionTypes", "()Ljava/util/Map;", "getDisabledSelectGuestAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasBookingPartyScreenContent {
    public static final String PARTY_COUNT = "{party}";
    private final TextWithAccessibility continueCta;
    private final String currentUserSuffix;
    private final String disabledSelectGuestAccessibility;
    private final Map<String, DasCommonScreenContent.DasAdmissionType> dlrAdmissionTypes;
    private final String guestAddedAccessibilityAnnouncement;
    private final String guestRemovedAccessibilityAnnouncement;
    private final MAAssetType guestServicesIcon;
    private final TextWithAccessibility guestServicesInfo;
    private final TextWithAccessibility loader;
    private final TextWithAccessibility primaryGuestCta;
    private final TextWithAccessibility primaryGuestTitle;
    private final String requiredGuestQualifier;
    private final TextWithAccessibility screenTitle;
    private final TextWithAccessibility selectAllCta;
    private final String selectGuestAccessibility;
    private final TextWithAccessibility selectedPartySectionTitle;
    private final TextWithAccessibility unSelectedPartySectionTitle;

    public DasBookingPartyScreenContent(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility8, TextWithAccessibility textWithAccessibility9, String str, String str2, String str3, String str4, String str5, Map<String, DasCommonScreenContent.DasAdmissionType> map, String str6) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "loader");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "primaryGuestTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "primaryGuestCta");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "selectAllCta");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "selectedPartySectionTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility7, "unSelectedPartySectionTitle");
        Intrinsics.checkNotNullParameter(mAAssetType, "guestServicesIcon");
        Intrinsics.checkNotNullParameter(textWithAccessibility8, "guestServicesInfo");
        Intrinsics.checkNotNullParameter(textWithAccessibility9, "continueCta");
        Intrinsics.checkNotNullParameter(str, "selectGuestAccessibility");
        Intrinsics.checkNotNullParameter(str2, "guestAddedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(str3, "guestRemovedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(str4, "requiredGuestQualifier");
        Intrinsics.checkNotNullParameter(str5, "currentUserSuffix");
        Intrinsics.checkNotNullParameter(map, "dlrAdmissionTypes");
        Intrinsics.checkNotNullParameter(str6, "disabledSelectGuestAccessibility");
        this.screenTitle = textWithAccessibility;
        this.loader = textWithAccessibility2;
        this.primaryGuestTitle = textWithAccessibility3;
        this.primaryGuestCta = textWithAccessibility4;
        this.selectAllCta = textWithAccessibility5;
        this.selectedPartySectionTitle = textWithAccessibility6;
        this.unSelectedPartySectionTitle = textWithAccessibility7;
        this.guestServicesIcon = mAAssetType;
        this.guestServicesInfo = textWithAccessibility8;
        this.continueCta = textWithAccessibility9;
        this.selectGuestAccessibility = str;
        this.guestAddedAccessibilityAnnouncement = str2;
        this.guestRemovedAccessibilityAnnouncement = str3;
        this.requiredGuestQualifier = str4;
        this.currentUserSuffix = str5;
        this.dlrAdmissionTypes = map;
        this.disabledSelectGuestAccessibility = str6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasBookingPartyScreenContent copy$default(DasBookingPartyScreenContent dasBookingPartyScreenContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility8, TextWithAccessibility textWithAccessibility9, String str, String str2, String str3, String str4, String str5, Map map, String str6, int i, Object obj) {
        String str7;
        Map map2;
        TextWithAccessibility textWithAccessibility10 = (i & 1) != 0 ? dasBookingPartyScreenContent.screenTitle : textWithAccessibility;
        TextWithAccessibility textWithAccessibility11 = (i & 2) != 0 ? dasBookingPartyScreenContent.loader : textWithAccessibility2;
        TextWithAccessibility textWithAccessibility12 = (i & 4) != 0 ? dasBookingPartyScreenContent.primaryGuestTitle : textWithAccessibility3;
        TextWithAccessibility textWithAccessibility13 = (i & 8) != 0 ? dasBookingPartyScreenContent.primaryGuestCta : textWithAccessibility4;
        TextWithAccessibility textWithAccessibility14 = (i & 16) != 0 ? dasBookingPartyScreenContent.selectAllCta : textWithAccessibility5;
        TextWithAccessibility textWithAccessibility15 = (i & 32) != 0 ? dasBookingPartyScreenContent.selectedPartySectionTitle : textWithAccessibility6;
        TextWithAccessibility textWithAccessibility16 = (i & 64) != 0 ? dasBookingPartyScreenContent.unSelectedPartySectionTitle : textWithAccessibility7;
        MAAssetType mAAssetType2 = (i & 128) != 0 ? dasBookingPartyScreenContent.guestServicesIcon : mAAssetType;
        TextWithAccessibility textWithAccessibility17 = (i & 256) != 0 ? dasBookingPartyScreenContent.guestServicesInfo : textWithAccessibility8;
        TextWithAccessibility textWithAccessibility18 = (i & 512) != 0 ? dasBookingPartyScreenContent.continueCta : textWithAccessibility9;
        String str8 = (i & 1024) != 0 ? dasBookingPartyScreenContent.selectGuestAccessibility : str;
        String str9 = (i & 2048) != 0 ? dasBookingPartyScreenContent.guestAddedAccessibilityAnnouncement : str2;
        String str10 = (i & 4096) != 0 ? dasBookingPartyScreenContent.guestRemovedAccessibilityAnnouncement : str3;
        String str11 = (i & 8192) != 0 ? dasBookingPartyScreenContent.requiredGuestQualifier : str4;
        TextWithAccessibility textWithAccessibility19 = textWithAccessibility10;
        String str12 = (i & 16384) != 0 ? dasBookingPartyScreenContent.currentUserSuffix : str5;
        Map map3 = (i & 32768) != 0 ? dasBookingPartyScreenContent.dlrAdmissionTypes : map;
        if ((i & 65536) != 0) {
            map2 = map3;
            str7 = dasBookingPartyScreenContent.disabledSelectGuestAccessibility;
        } else {
            str7 = str6;
            map2 = map3;
        }
        return dasBookingPartyScreenContent.copy(textWithAccessibility19, textWithAccessibility11, textWithAccessibility12, textWithAccessibility13, textWithAccessibility14, textWithAccessibility15, textWithAccessibility16, mAAssetType2, textWithAccessibility17, textWithAccessibility18, str8, str9, str10, str11, str12, map2, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextWithAccessibility getContinueCta() {
        return this.continueCta;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getRequiredGuestQualifier() {
        return this.requiredGuestQualifier;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getCurrentUserSuffix() {
        return this.currentUserSuffix;
    }

    public final Map<String, DasCommonScreenContent.DasAdmissionType> component16() {
        return this.dlrAdmissionTypes;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getDisabledSelectGuestAccessibility() {
        return this.disabledSelectGuestAccessibility;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getLoader() {
        return this.loader;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getPrimaryGuestTitle() {
        return this.primaryGuestTitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getPrimaryGuestCta() {
        return this.primaryGuestCta;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getSelectAllCta() {
        return this.selectAllCta;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getSelectedPartySectionTitle() {
        return this.selectedPartySectionTitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getUnSelectedPartySectionTitle() {
        return this.unSelectedPartySectionTitle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final MAAssetType getGuestServicesIcon() {
        return this.guestServicesIcon;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextWithAccessibility getGuestServicesInfo() {
        return this.guestServicesInfo;
    }

    public final DasBookingPartyScreenContent copy(TextWithAccessibility screenTitle, TextWithAccessibility loader, TextWithAccessibility primaryGuestTitle, TextWithAccessibility primaryGuestCta, TextWithAccessibility selectAllCta, TextWithAccessibility selectedPartySectionTitle, TextWithAccessibility unSelectedPartySectionTitle, MAAssetType guestServicesIcon, TextWithAccessibility guestServicesInfo, TextWithAccessibility continueCta, String selectGuestAccessibility, String guestAddedAccessibilityAnnouncement, String guestRemovedAccessibilityAnnouncement, String requiredGuestQualifier, String currentUserSuffix, Map<String, DasCommonScreenContent.DasAdmissionType> dlrAdmissionTypes, String disabledSelectGuestAccessibility) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(primaryGuestTitle, "primaryGuestTitle");
        Intrinsics.checkNotNullParameter(primaryGuestCta, "primaryGuestCta");
        Intrinsics.checkNotNullParameter(selectAllCta, "selectAllCta");
        Intrinsics.checkNotNullParameter(selectedPartySectionTitle, "selectedPartySectionTitle");
        Intrinsics.checkNotNullParameter(unSelectedPartySectionTitle, "unSelectedPartySectionTitle");
        Intrinsics.checkNotNullParameter(guestServicesIcon, "guestServicesIcon");
        Intrinsics.checkNotNullParameter(guestServicesInfo, "guestServicesInfo");
        Intrinsics.checkNotNullParameter(continueCta, "continueCta");
        Intrinsics.checkNotNullParameter(selectGuestAccessibility, "selectGuestAccessibility");
        Intrinsics.checkNotNullParameter(guestAddedAccessibilityAnnouncement, "guestAddedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(guestRemovedAccessibilityAnnouncement, "guestRemovedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(requiredGuestQualifier, "requiredGuestQualifier");
        Intrinsics.checkNotNullParameter(currentUserSuffix, "currentUserSuffix");
        Intrinsics.checkNotNullParameter(dlrAdmissionTypes, "dlrAdmissionTypes");
        Intrinsics.checkNotNullParameter(disabledSelectGuestAccessibility, "disabledSelectGuestAccessibility");
        return new DasBookingPartyScreenContent(screenTitle, loader, primaryGuestTitle, primaryGuestCta, selectAllCta, selectedPartySectionTitle, unSelectedPartySectionTitle, guestServicesIcon, guestServicesInfo, continueCta, selectGuestAccessibility, guestAddedAccessibilityAnnouncement, guestRemovedAccessibilityAnnouncement, requiredGuestQualifier, currentUserSuffix, dlrAdmissionTypes, disabledSelectGuestAccessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasBookingPartyScreenContent)) {
            return false;
        }
        DasBookingPartyScreenContent dasBookingPartyScreenContent = (DasBookingPartyScreenContent) other;
        return Intrinsics.areEqual(this.screenTitle, dasBookingPartyScreenContent.screenTitle) && Intrinsics.areEqual(this.loader, dasBookingPartyScreenContent.loader) && Intrinsics.areEqual(this.primaryGuestTitle, dasBookingPartyScreenContent.primaryGuestTitle) && Intrinsics.areEqual(this.primaryGuestCta, dasBookingPartyScreenContent.primaryGuestCta) && Intrinsics.areEqual(this.selectAllCta, dasBookingPartyScreenContent.selectAllCta) && Intrinsics.areEqual(this.selectedPartySectionTitle, dasBookingPartyScreenContent.selectedPartySectionTitle) && Intrinsics.areEqual(this.unSelectedPartySectionTitle, dasBookingPartyScreenContent.unSelectedPartySectionTitle) && Intrinsics.areEqual(this.guestServicesIcon, dasBookingPartyScreenContent.guestServicesIcon) && Intrinsics.areEqual(this.guestServicesInfo, dasBookingPartyScreenContent.guestServicesInfo) && Intrinsics.areEqual(this.continueCta, dasBookingPartyScreenContent.continueCta) && Intrinsics.areEqual(this.selectGuestAccessibility, dasBookingPartyScreenContent.selectGuestAccessibility) && Intrinsics.areEqual(this.guestAddedAccessibilityAnnouncement, dasBookingPartyScreenContent.guestAddedAccessibilityAnnouncement) && Intrinsics.areEqual(this.guestRemovedAccessibilityAnnouncement, dasBookingPartyScreenContent.guestRemovedAccessibilityAnnouncement) && Intrinsics.areEqual(this.requiredGuestQualifier, dasBookingPartyScreenContent.requiredGuestQualifier) && Intrinsics.areEqual(this.currentUserSuffix, dasBookingPartyScreenContent.currentUserSuffix) && Intrinsics.areEqual(this.dlrAdmissionTypes, dasBookingPartyScreenContent.dlrAdmissionTypes) && Intrinsics.areEqual(this.disabledSelectGuestAccessibility, dasBookingPartyScreenContent.disabledSelectGuestAccessibility);
    }

    public final TextWithAccessibility getContinueCta() {
        return this.continueCta;
    }

    public final String getCurrentUserSuffix() {
        return this.currentUserSuffix;
    }

    public final String getDisabledSelectGuestAccessibility() {
        return this.disabledSelectGuestAccessibility;
    }

    public final Map<String, DasCommonScreenContent.DasAdmissionType> getDlrAdmissionTypes() {
        return this.dlrAdmissionTypes;
    }

    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    public final MAAssetType getGuestServicesIcon() {
        return this.guestServicesIcon;
    }

    public final TextWithAccessibility getGuestServicesInfo() {
        return this.guestServicesInfo;
    }

    public final TextWithAccessibility getLoader() {
        return this.loader;
    }

    public final TextWithAccessibility getPrimaryGuestCta() {
        return this.primaryGuestCta;
    }

    public final TextWithAccessibility getPrimaryGuestTitle() {
        return this.primaryGuestTitle;
    }

    public final String getRequiredGuestQualifier() {
        return this.requiredGuestQualifier;
    }

    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    public final TextWithAccessibility getSelectAllCta() {
        return this.selectAllCta;
    }

    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    public final TextWithAccessibility getSelectedPartySectionTitle() {
        return this.selectedPartySectionTitle;
    }

    public final TextWithAccessibility getUnSelectedPartySectionTitle() {
        return this.unSelectedPartySectionTitle;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((this.screenTitle.hashCode() * 31) + this.loader.hashCode()) * 31) + this.primaryGuestTitle.hashCode()) * 31) + this.primaryGuestCta.hashCode()) * 31) + this.selectAllCta.hashCode()) * 31) + this.selectedPartySectionTitle.hashCode()) * 31) + this.unSelectedPartySectionTitle.hashCode()) * 31) + this.guestServicesIcon.hashCode()) * 31) + this.guestServicesInfo.hashCode()) * 31) + this.continueCta.hashCode()) * 31) + this.selectGuestAccessibility.hashCode()) * 31) + this.guestAddedAccessibilityAnnouncement.hashCode()) * 31) + this.guestRemovedAccessibilityAnnouncement.hashCode()) * 31) + this.requiredGuestQualifier.hashCode()) * 31) + this.currentUserSuffix.hashCode()) * 31) + this.dlrAdmissionTypes.hashCode()) * 31) + this.disabledSelectGuestAccessibility.hashCode();
    }

    public String toString() {
        return "DasBookingPartyScreenContent(screenTitle=" + this.screenTitle + ", loader=" + this.loader + ", primaryGuestTitle=" + this.primaryGuestTitle + ", primaryGuestCta=" + this.primaryGuestCta + ", selectAllCta=" + this.selectAllCta + ", selectedPartySectionTitle=" + this.selectedPartySectionTitle + ", unSelectedPartySectionTitle=" + this.unSelectedPartySectionTitle + ", guestServicesIcon=" + this.guestServicesIcon + ", guestServicesInfo=" + this.guestServicesInfo + ", continueCta=" + this.continueCta + ", selectGuestAccessibility=" + this.selectGuestAccessibility + ", guestAddedAccessibilityAnnouncement=" + this.guestAddedAccessibilityAnnouncement + ", guestRemovedAccessibilityAnnouncement=" + this.guestRemovedAccessibilityAnnouncement + ", requiredGuestQualifier=" + this.requiredGuestQualifier + ", currentUserSuffix=" + this.currentUserSuffix + ", dlrAdmissionTypes=" + this.dlrAdmissionTypes + ", disabledSelectGuestAccessibility=" + this.disabledSelectGuestAccessibility + ")";
    }

    public /* synthetic */ DasBookingPartyScreenContent(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility8, TextWithAccessibility textWithAccessibility9, String str, String str2, String str3, String str4, String str5, Map map, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4, textWithAccessibility5, textWithAccessibility6, textWithAccessibility7, mAAssetType, textWithAccessibility8, textWithAccessibility9, str, str2, str3, str4, str5, map, (i & 65536) != 0 ? "" : str6);
    }
}
