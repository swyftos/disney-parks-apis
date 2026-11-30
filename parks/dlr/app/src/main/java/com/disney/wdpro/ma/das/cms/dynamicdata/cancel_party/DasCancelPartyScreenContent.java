package com.disney.wdpro.ma.das.cms.dynamicdata.cancel_party;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.content.DasCommonScreenContent;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.google.android.gms.vision.barcode.Barcode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 G2\u00020\u0001:\u0001GB¥\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\f\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\bHÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\fHÆ\u0003J\t\u0010=\u001a\u00020\fHÆ\u0003J\u0015\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160\u0015HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003JÉ\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\f2\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0003HÆ\u0001J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020EHÖ\u0001J\t\u0010F\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0011\u0010\u0012\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$R\u0011\u0010\u0013\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010$R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001b¨\u0006H"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/cancel_party/DasCancelPartyScreenContent;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "pageTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderText", "selectAllMessage", "selectedPartyTitle", "selectedPartyDisclaimerAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "selectedPartyDisclaimer", "nonSelectedPartyTitle", "selectGuestAccessibility", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "disabledSelectGuestAccessibility", "guestAddedAccessibilityAnnouncement", "guestRemovedAccessibilityAnnouncement", "disabledSelectedGuestDisclaimerAccessibility", "continueCTA", "requiredGuestQualifier", "currentUserSuffix", "dlrAdmissionTypes", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/content/DasCommonScreenContent$DasAdmissionType;", "idEndingInText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getPageTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoaderText", "getSelectAllMessage", "getSelectedPartyTitle", "getSelectedPartyDisclaimerAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getSelectedPartyDisclaimer", "getNonSelectedPartyTitle", "getSelectGuestAccessibility", "()Ljava/lang/String;", "getDisabledSelectGuestAccessibility", "getGuestAddedAccessibilityAnnouncement", "getGuestRemovedAccessibilityAnnouncement", "getDisabledSelectedGuestDisclaimerAccessibility", "getContinueCTA", "getRequiredGuestQualifier", "getCurrentUserSuffix", "getDlrAdmissionTypes", "()Ljava/util/Map;", "getIdEndingInText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "Companion", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasCancelPartyScreenContent {

    @NotNull
    public static final String PARTY_COUNT = "{party}";

    @NotNull
    private final TextWithAccessibility continueCTA;

    @NotNull
    private final String currentUserSuffix;

    @Nullable
    private final String disabledSelectGuestAccessibility;

    @Nullable
    private final String disabledSelectedGuestDisclaimerAccessibility;

    @NotNull
    private final Map<String, DasCommonScreenContent.DasAdmissionType> dlrAdmissionTypes;

    @Nullable
    private final String guestAddedAccessibilityAnnouncement;

    @Nullable
    private final String guestRemovedAccessibilityAnnouncement;

    @NotNull
    private final TextWithAccessibility idEndingInText;

    @NotNull
    private final TextWithAccessibility loaderText;

    @NotNull
    private final TextWithAccessibility nonSelectedPartyTitle;

    @NotNull
    private final TextWithAccessibility pageTitle;

    @NotNull
    private final String requiredGuestQualifier;

    @NotNull
    private final TextWithAccessibility selectAllMessage;

    @Nullable
    private final String selectGuestAccessibility;

    @NotNull
    private final TextWithAccessibility selectedPartyDisclaimer;

    @NotNull
    private final MAAssetType selectedPartyDisclaimerAsset;

    @NotNull
    private final TextWithAccessibility selectedPartyTitle;

    public DasCancelPartyScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull TextWithAccessibility textWithAccessibility6, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @NotNull TextWithAccessibility textWithAccessibility7, @NotNull String str6, @NotNull String str7, @NotNull Map<String, DasCommonScreenContent.DasAdmissionType> map, @NotNull TextWithAccessibility textWithAccessibility8) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "pageTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "loaderText");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "selectAllMessage");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "selectedPartyTitle");
        Intrinsics.checkNotNullParameter(mAAssetType, "selectedPartyDisclaimerAsset");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "selectedPartyDisclaimer");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "nonSelectedPartyTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility7, "continueCTA");
        Intrinsics.checkNotNullParameter(str6, "requiredGuestQualifier");
        Intrinsics.checkNotNullParameter(str7, "currentUserSuffix");
        Intrinsics.checkNotNullParameter(map, "dlrAdmissionTypes");
        Intrinsics.checkNotNullParameter(textWithAccessibility8, "idEndingInText");
        this.pageTitle = textWithAccessibility;
        this.loaderText = textWithAccessibility2;
        this.selectAllMessage = textWithAccessibility3;
        this.selectedPartyTitle = textWithAccessibility4;
        this.selectedPartyDisclaimerAsset = mAAssetType;
        this.selectedPartyDisclaimer = textWithAccessibility5;
        this.nonSelectedPartyTitle = textWithAccessibility6;
        this.selectGuestAccessibility = str;
        this.disabledSelectGuestAccessibility = str2;
        this.guestAddedAccessibilityAnnouncement = str3;
        this.guestRemovedAccessibilityAnnouncement = str4;
        this.disabledSelectedGuestDisclaimerAccessibility = str5;
        this.continueCTA = textWithAccessibility7;
        this.requiredGuestQualifier = str6;
        this.currentUserSuffix = str7;
        this.dlrAdmissionTypes = map;
        this.idEndingInText = textWithAccessibility8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasCancelPartyScreenContent copy$default(DasCancelPartyScreenContent dasCancelPartyScreenContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, String str, String str2, String str3, String str4, String str5, TextWithAccessibility textWithAccessibility7, String str6, String str7, Map map, TextWithAccessibility textWithAccessibility8, int i, Object obj) {
        TextWithAccessibility textWithAccessibility9;
        Map map2;
        TextWithAccessibility textWithAccessibility10 = (i & 1) != 0 ? dasCancelPartyScreenContent.pageTitle : textWithAccessibility;
        TextWithAccessibility textWithAccessibility11 = (i & 2) != 0 ? dasCancelPartyScreenContent.loaderText : textWithAccessibility2;
        TextWithAccessibility textWithAccessibility12 = (i & 4) != 0 ? dasCancelPartyScreenContent.selectAllMessage : textWithAccessibility3;
        TextWithAccessibility textWithAccessibility13 = (i & 8) != 0 ? dasCancelPartyScreenContent.selectedPartyTitle : textWithAccessibility4;
        MAAssetType mAAssetType2 = (i & 16) != 0 ? dasCancelPartyScreenContent.selectedPartyDisclaimerAsset : mAAssetType;
        TextWithAccessibility textWithAccessibility14 = (i & 32) != 0 ? dasCancelPartyScreenContent.selectedPartyDisclaimer : textWithAccessibility5;
        TextWithAccessibility textWithAccessibility15 = (i & 64) != 0 ? dasCancelPartyScreenContent.nonSelectedPartyTitle : textWithAccessibility6;
        String str8 = (i & Barcode.ITF) != 0 ? dasCancelPartyScreenContent.selectGuestAccessibility : str;
        String str9 = (i & Barcode.QR_CODE) != 0 ? dasCancelPartyScreenContent.disabledSelectGuestAccessibility : str2;
        String str10 = (i & Barcode.UPC_A) != 0 ? dasCancelPartyScreenContent.guestAddedAccessibilityAnnouncement : str3;
        String str11 = (i & Barcode.UPC_E) != 0 ? dasCancelPartyScreenContent.guestRemovedAccessibilityAnnouncement : str4;
        String str12 = (i & Barcode.PDF417) != 0 ? dasCancelPartyScreenContent.disabledSelectedGuestDisclaimerAccessibility : str5;
        TextWithAccessibility textWithAccessibility16 = (i & Barcode.AZTEC) != 0 ? dasCancelPartyScreenContent.continueCTA : textWithAccessibility7;
        String str13 = (i & 8192) != 0 ? dasCancelPartyScreenContent.requiredGuestQualifier : str6;
        TextWithAccessibility textWithAccessibility17 = textWithAccessibility10;
        String str14 = (i & 16384) != 0 ? dasCancelPartyScreenContent.currentUserSuffix : str7;
        Map map3 = (i & 32768) != 0 ? dasCancelPartyScreenContent.dlrAdmissionTypes : map;
        if ((i & 65536) != 0) {
            map2 = map3;
            textWithAccessibility9 = dasCancelPartyScreenContent.idEndingInText;
        } else {
            textWithAccessibility9 = textWithAccessibility8;
            map2 = map3;
        }
        return dasCancelPartyScreenContent.copy(textWithAccessibility17, textWithAccessibility11, textWithAccessibility12, textWithAccessibility13, mAAssetType2, textWithAccessibility14, textWithAccessibility15, str8, str9, str10, str11, str12, textWithAccessibility16, str13, str14, map2, textWithAccessibility9);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDisabledSelectedGuestDisclaimerAccessibility() {
        return this.disabledSelectedGuestDisclaimerAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final TextWithAccessibility getContinueCTA() {
        return this.continueCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getRequiredGuestQualifier() {
        return this.requiredGuestQualifier;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getCurrentUserSuffix() {
        return this.currentUserSuffix;
    }

    @NotNull
    public final Map<String, DasCommonScreenContent.DasAdmissionType> component16() {
        return this.dlrAdmissionTypes;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final TextWithAccessibility getIdEndingInText() {
        return this.idEndingInText;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getLoaderText() {
        return this.loaderText;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getSelectAllMessage() {
        return this.selectAllMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MAAssetType getSelectedPartyDisclaimerAsset() {
        return this.selectedPartyDisclaimerAsset;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getSelectedPartyDisclaimer() {
        return this.selectedPartyDisclaimer;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getNonSelectedPartyTitle() {
        return this.nonSelectedPartyTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDisabledSelectGuestAccessibility() {
        return this.disabledSelectGuestAccessibility;
    }

    @NotNull
    public final DasCancelPartyScreenContent copy(@NotNull TextWithAccessibility pageTitle, @NotNull TextWithAccessibility loaderText, @NotNull TextWithAccessibility selectAllMessage, @NotNull TextWithAccessibility selectedPartyTitle, @NotNull MAAssetType selectedPartyDisclaimerAsset, @NotNull TextWithAccessibility selectedPartyDisclaimer, @NotNull TextWithAccessibility nonSelectedPartyTitle, @Nullable String selectGuestAccessibility, @Nullable String disabledSelectGuestAccessibility, @Nullable String guestAddedAccessibilityAnnouncement, @Nullable String guestRemovedAccessibilityAnnouncement, @Nullable String disabledSelectedGuestDisclaimerAccessibility, @NotNull TextWithAccessibility continueCTA, @NotNull String requiredGuestQualifier, @NotNull String currentUserSuffix, @NotNull Map<String, DasCommonScreenContent.DasAdmissionType> dlrAdmissionTypes, @NotNull TextWithAccessibility idEndingInText) {
        Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
        Intrinsics.checkNotNullParameter(loaderText, "loaderText");
        Intrinsics.checkNotNullParameter(selectAllMessage, "selectAllMessage");
        Intrinsics.checkNotNullParameter(selectedPartyTitle, "selectedPartyTitle");
        Intrinsics.checkNotNullParameter(selectedPartyDisclaimerAsset, "selectedPartyDisclaimerAsset");
        Intrinsics.checkNotNullParameter(selectedPartyDisclaimer, "selectedPartyDisclaimer");
        Intrinsics.checkNotNullParameter(nonSelectedPartyTitle, "nonSelectedPartyTitle");
        Intrinsics.checkNotNullParameter(continueCTA, "continueCTA");
        Intrinsics.checkNotNullParameter(requiredGuestQualifier, "requiredGuestQualifier");
        Intrinsics.checkNotNullParameter(currentUserSuffix, "currentUserSuffix");
        Intrinsics.checkNotNullParameter(dlrAdmissionTypes, "dlrAdmissionTypes");
        Intrinsics.checkNotNullParameter(idEndingInText, "idEndingInText");
        return new DasCancelPartyScreenContent(pageTitle, loaderText, selectAllMessage, selectedPartyTitle, selectedPartyDisclaimerAsset, selectedPartyDisclaimer, nonSelectedPartyTitle, selectGuestAccessibility, disabledSelectGuestAccessibility, guestAddedAccessibilityAnnouncement, guestRemovedAccessibilityAnnouncement, disabledSelectedGuestDisclaimerAccessibility, continueCTA, requiredGuestQualifier, currentUserSuffix, dlrAdmissionTypes, idEndingInText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasCancelPartyScreenContent)) {
            return false;
        }
        DasCancelPartyScreenContent dasCancelPartyScreenContent = (DasCancelPartyScreenContent) other;
        return Intrinsics.areEqual(this.pageTitle, dasCancelPartyScreenContent.pageTitle) && Intrinsics.areEqual(this.loaderText, dasCancelPartyScreenContent.loaderText) && Intrinsics.areEqual(this.selectAllMessage, dasCancelPartyScreenContent.selectAllMessage) && Intrinsics.areEqual(this.selectedPartyTitle, dasCancelPartyScreenContent.selectedPartyTitle) && Intrinsics.areEqual(this.selectedPartyDisclaimerAsset, dasCancelPartyScreenContent.selectedPartyDisclaimerAsset) && Intrinsics.areEqual(this.selectedPartyDisclaimer, dasCancelPartyScreenContent.selectedPartyDisclaimer) && Intrinsics.areEqual(this.nonSelectedPartyTitle, dasCancelPartyScreenContent.nonSelectedPartyTitle) && Intrinsics.areEqual(this.selectGuestAccessibility, dasCancelPartyScreenContent.selectGuestAccessibility) && Intrinsics.areEqual(this.disabledSelectGuestAccessibility, dasCancelPartyScreenContent.disabledSelectGuestAccessibility) && Intrinsics.areEqual(this.guestAddedAccessibilityAnnouncement, dasCancelPartyScreenContent.guestAddedAccessibilityAnnouncement) && Intrinsics.areEqual(this.guestRemovedAccessibilityAnnouncement, dasCancelPartyScreenContent.guestRemovedAccessibilityAnnouncement) && Intrinsics.areEqual(this.disabledSelectedGuestDisclaimerAccessibility, dasCancelPartyScreenContent.disabledSelectedGuestDisclaimerAccessibility) && Intrinsics.areEqual(this.continueCTA, dasCancelPartyScreenContent.continueCTA) && Intrinsics.areEqual(this.requiredGuestQualifier, dasCancelPartyScreenContent.requiredGuestQualifier) && Intrinsics.areEqual(this.currentUserSuffix, dasCancelPartyScreenContent.currentUserSuffix) && Intrinsics.areEqual(this.dlrAdmissionTypes, dasCancelPartyScreenContent.dlrAdmissionTypes) && Intrinsics.areEqual(this.idEndingInText, dasCancelPartyScreenContent.idEndingInText);
    }

    @NotNull
    public final TextWithAccessibility getContinueCTA() {
        return this.continueCTA;
    }

    @NotNull
    public final String getCurrentUserSuffix() {
        return this.currentUserSuffix;
    }

    @Nullable
    public final String getDisabledSelectGuestAccessibility() {
        return this.disabledSelectGuestAccessibility;
    }

    @Nullable
    public final String getDisabledSelectedGuestDisclaimerAccessibility() {
        return this.disabledSelectedGuestDisclaimerAccessibility;
    }

    @NotNull
    public final Map<String, DasCommonScreenContent.DasAdmissionType> getDlrAdmissionTypes() {
        return this.dlrAdmissionTypes;
    }

    @Nullable
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @Nullable
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @NotNull
    public final TextWithAccessibility getIdEndingInText() {
        return this.idEndingInText;
    }

    @NotNull
    public final TextWithAccessibility getLoaderText() {
        return this.loaderText;
    }

    @NotNull
    public final TextWithAccessibility getNonSelectedPartyTitle() {
        return this.nonSelectedPartyTitle;
    }

    @NotNull
    public final TextWithAccessibility getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    public final String getRequiredGuestQualifier() {
        return this.requiredGuestQualifier;
    }

    @NotNull
    public final TextWithAccessibility getSelectAllMessage() {
        return this.selectAllMessage;
    }

    @Nullable
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    @NotNull
    public final TextWithAccessibility getSelectedPartyDisclaimer() {
        return this.selectedPartyDisclaimer;
    }

    @NotNull
    public final MAAssetType getSelectedPartyDisclaimerAsset() {
        return this.selectedPartyDisclaimerAsset;
    }

    @NotNull
    public final TextWithAccessibility getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.pageTitle.hashCode() * 31) + this.loaderText.hashCode()) * 31) + this.selectAllMessage.hashCode()) * 31) + this.selectedPartyTitle.hashCode()) * 31) + this.selectedPartyDisclaimerAsset.hashCode()) * 31) + this.selectedPartyDisclaimer.hashCode()) * 31) + this.nonSelectedPartyTitle.hashCode()) * 31;
        String str = this.selectGuestAccessibility;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.disabledSelectGuestAccessibility;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.guestAddedAccessibilityAnnouncement;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.guestRemovedAccessibilityAnnouncement;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.disabledSelectedGuestDisclaimerAccessibility;
        return ((((((((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.continueCTA.hashCode()) * 31) + this.requiredGuestQualifier.hashCode()) * 31) + this.currentUserSuffix.hashCode()) * 31) + this.dlrAdmissionTypes.hashCode()) * 31) + this.idEndingInText.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasCancelPartyScreenContent(pageTitle=" + this.pageTitle + ", loaderText=" + this.loaderText + ", selectAllMessage=" + this.selectAllMessage + ", selectedPartyTitle=" + this.selectedPartyTitle + ", selectedPartyDisclaimerAsset=" + this.selectedPartyDisclaimerAsset + ", selectedPartyDisclaimer=" + this.selectedPartyDisclaimer + ", nonSelectedPartyTitle=" + this.nonSelectedPartyTitle + ", selectGuestAccessibility=" + this.selectGuestAccessibility + ", disabledSelectGuestAccessibility=" + this.disabledSelectGuestAccessibility + ", guestAddedAccessibilityAnnouncement=" + this.guestAddedAccessibilityAnnouncement + ", guestRemovedAccessibilityAnnouncement=" + this.guestRemovedAccessibilityAnnouncement + ", disabledSelectedGuestDisclaimerAccessibility=" + this.disabledSelectedGuestDisclaimerAccessibility + ", continueCTA=" + this.continueCTA + ", requiredGuestQualifier=" + this.requiredGuestQualifier + ", currentUserSuffix=" + this.currentUserSuffix + ", dlrAdmissionTypes=" + this.dlrAdmissionTypes + ", idEndingInText=" + this.idEndingInText + ")";
    }
}
