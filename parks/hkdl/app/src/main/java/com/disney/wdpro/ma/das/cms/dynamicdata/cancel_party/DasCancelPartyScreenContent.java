package com.disney.wdpro.ma.das.cms.dynamicdata.cancel_party;

import com.disney.wdpro.ma.das.cms.dynamicdata.common.content.DasCommonScreenContent;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 G2\u00020\u0001:\u0001GB¥\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\f\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\bHÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\fHÆ\u0003J\t\u0010=\u001a\u00020\fHÆ\u0003J\u0015\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160\u0015HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003JÉ\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\f2\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0003HÆ\u0001J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020EHÖ\u0001J\t\u0010F\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0011\u0010\u0012\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$R\u0011\u0010\u0013\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010$R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001b¨\u0006H"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/cancel_party/DasCancelPartyScreenContent;", "", "pageTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderText", "selectAllMessage", "selectedPartyTitle", "selectedPartyDisclaimerAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "selectedPartyDisclaimer", "nonSelectedPartyTitle", "selectGuestAccessibility", "", "disabledSelectGuestAccessibility", "guestAddedAccessibilityAnnouncement", "guestRemovedAccessibilityAnnouncement", "disabledSelectedGuestDisclaimerAccessibility", "continueCTA", "requiredGuestQualifier", "currentUserSuffix", "dlrAdmissionTypes", "", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/content/DasCommonScreenContent$DasAdmissionType;", "idEndingInText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getPageTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoaderText", "getSelectAllMessage", "getSelectedPartyTitle", "getSelectedPartyDisclaimerAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getSelectedPartyDisclaimer", "getNonSelectedPartyTitle", "getSelectGuestAccessibility", "()Ljava/lang/String;", "getDisabledSelectGuestAccessibility", "getGuestAddedAccessibilityAnnouncement", "getGuestRemovedAccessibilityAnnouncement", "getDisabledSelectedGuestDisclaimerAccessibility", "getContinueCTA", "getRequiredGuestQualifier", "getCurrentUserSuffix", "getDlrAdmissionTypes", "()Ljava/util/Map;", "getIdEndingInText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasCancelPartyScreenContent {
    public static final String PARTY_COUNT = "{party}";
    private final TextWithAccessibility continueCTA;
    private final String currentUserSuffix;
    private final String disabledSelectGuestAccessibility;
    private final String disabledSelectedGuestDisclaimerAccessibility;
    private final Map<String, DasCommonScreenContent.DasAdmissionType> dlrAdmissionTypes;
    private final String guestAddedAccessibilityAnnouncement;
    private final String guestRemovedAccessibilityAnnouncement;
    private final TextWithAccessibility idEndingInText;
    private final TextWithAccessibility loaderText;
    private final TextWithAccessibility nonSelectedPartyTitle;
    private final TextWithAccessibility pageTitle;
    private final String requiredGuestQualifier;
    private final TextWithAccessibility selectAllMessage;
    private final String selectGuestAccessibility;
    private final TextWithAccessibility selectedPartyDisclaimer;
    private final MAAssetType selectedPartyDisclaimerAsset;
    private final TextWithAccessibility selectedPartyTitle;

    public DasCancelPartyScreenContent(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, String str, String str2, String str3, String str4, String str5, TextWithAccessibility textWithAccessibility7, String str6, String str7, Map<String, DasCommonScreenContent.DasAdmissionType> map, TextWithAccessibility textWithAccessibility8) {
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
        String str8 = (i & 128) != 0 ? dasCancelPartyScreenContent.selectGuestAccessibility : str;
        String str9 = (i & 256) != 0 ? dasCancelPartyScreenContent.disabledSelectGuestAccessibility : str2;
        String str10 = (i & 512) != 0 ? dasCancelPartyScreenContent.guestAddedAccessibilityAnnouncement : str3;
        String str11 = (i & 1024) != 0 ? dasCancelPartyScreenContent.guestRemovedAccessibilityAnnouncement : str4;
        String str12 = (i & 2048) != 0 ? dasCancelPartyScreenContent.disabledSelectedGuestDisclaimerAccessibility : str5;
        TextWithAccessibility textWithAccessibility16 = (i & 4096) != 0 ? dasCancelPartyScreenContent.continueCTA : textWithAccessibility7;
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

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getPageTitle() {
        return this.pageTitle;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDisabledSelectedGuestDisclaimerAccessibility() {
        return this.disabledSelectedGuestDisclaimerAccessibility;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final TextWithAccessibility getContinueCTA() {
        return this.continueCTA;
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
    public final TextWithAccessibility getIdEndingInText() {
        return this.idEndingInText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getLoaderText() {
        return this.loaderText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getSelectAllMessage() {
        return this.selectAllMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MAAssetType getSelectedPartyDisclaimerAsset() {
        return this.selectedPartyDisclaimerAsset;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getSelectedPartyDisclaimer() {
        return this.selectedPartyDisclaimer;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getNonSelectedPartyTitle() {
        return this.nonSelectedPartyTitle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDisabledSelectGuestAccessibility() {
        return this.disabledSelectGuestAccessibility;
    }

    public final DasCancelPartyScreenContent copy(TextWithAccessibility pageTitle, TextWithAccessibility loaderText, TextWithAccessibility selectAllMessage, TextWithAccessibility selectedPartyTitle, MAAssetType selectedPartyDisclaimerAsset, TextWithAccessibility selectedPartyDisclaimer, TextWithAccessibility nonSelectedPartyTitle, String selectGuestAccessibility, String disabledSelectGuestAccessibility, String guestAddedAccessibilityAnnouncement, String guestRemovedAccessibilityAnnouncement, String disabledSelectedGuestDisclaimerAccessibility, TextWithAccessibility continueCTA, String requiredGuestQualifier, String currentUserSuffix, Map<String, DasCommonScreenContent.DasAdmissionType> dlrAdmissionTypes, TextWithAccessibility idEndingInText) {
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

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasCancelPartyScreenContent)) {
            return false;
        }
        DasCancelPartyScreenContent dasCancelPartyScreenContent = (DasCancelPartyScreenContent) other;
        return Intrinsics.areEqual(this.pageTitle, dasCancelPartyScreenContent.pageTitle) && Intrinsics.areEqual(this.loaderText, dasCancelPartyScreenContent.loaderText) && Intrinsics.areEqual(this.selectAllMessage, dasCancelPartyScreenContent.selectAllMessage) && Intrinsics.areEqual(this.selectedPartyTitle, dasCancelPartyScreenContent.selectedPartyTitle) && Intrinsics.areEqual(this.selectedPartyDisclaimerAsset, dasCancelPartyScreenContent.selectedPartyDisclaimerAsset) && Intrinsics.areEqual(this.selectedPartyDisclaimer, dasCancelPartyScreenContent.selectedPartyDisclaimer) && Intrinsics.areEqual(this.nonSelectedPartyTitle, dasCancelPartyScreenContent.nonSelectedPartyTitle) && Intrinsics.areEqual(this.selectGuestAccessibility, dasCancelPartyScreenContent.selectGuestAccessibility) && Intrinsics.areEqual(this.disabledSelectGuestAccessibility, dasCancelPartyScreenContent.disabledSelectGuestAccessibility) && Intrinsics.areEqual(this.guestAddedAccessibilityAnnouncement, dasCancelPartyScreenContent.guestAddedAccessibilityAnnouncement) && Intrinsics.areEqual(this.guestRemovedAccessibilityAnnouncement, dasCancelPartyScreenContent.guestRemovedAccessibilityAnnouncement) && Intrinsics.areEqual(this.disabledSelectedGuestDisclaimerAccessibility, dasCancelPartyScreenContent.disabledSelectedGuestDisclaimerAccessibility) && Intrinsics.areEqual(this.continueCTA, dasCancelPartyScreenContent.continueCTA) && Intrinsics.areEqual(this.requiredGuestQualifier, dasCancelPartyScreenContent.requiredGuestQualifier) && Intrinsics.areEqual(this.currentUserSuffix, dasCancelPartyScreenContent.currentUserSuffix) && Intrinsics.areEqual(this.dlrAdmissionTypes, dasCancelPartyScreenContent.dlrAdmissionTypes) && Intrinsics.areEqual(this.idEndingInText, dasCancelPartyScreenContent.idEndingInText);
    }

    public final TextWithAccessibility getContinueCTA() {
        return this.continueCTA;
    }

    public final String getCurrentUserSuffix() {
        return this.currentUserSuffix;
    }

    public final String getDisabledSelectGuestAccessibility() {
        return this.disabledSelectGuestAccessibility;
    }

    public final String getDisabledSelectedGuestDisclaimerAccessibility() {
        return this.disabledSelectedGuestDisclaimerAccessibility;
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

    public final TextWithAccessibility getIdEndingInText() {
        return this.idEndingInText;
    }

    public final TextWithAccessibility getLoaderText() {
        return this.loaderText;
    }

    public final TextWithAccessibility getNonSelectedPartyTitle() {
        return this.nonSelectedPartyTitle;
    }

    public final TextWithAccessibility getPageTitle() {
        return this.pageTitle;
    }

    public final String getRequiredGuestQualifier() {
        return this.requiredGuestQualifier;
    }

    public final TextWithAccessibility getSelectAllMessage() {
        return this.selectAllMessage;
    }

    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    public final TextWithAccessibility getSelectedPartyDisclaimer() {
        return this.selectedPartyDisclaimer;
    }

    public final MAAssetType getSelectedPartyDisclaimerAsset() {
        return this.selectedPartyDisclaimerAsset;
    }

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

    public String toString() {
        return "DasCancelPartyScreenContent(pageTitle=" + this.pageTitle + ", loaderText=" + this.loaderText + ", selectAllMessage=" + this.selectAllMessage + ", selectedPartyTitle=" + this.selectedPartyTitle + ", selectedPartyDisclaimerAsset=" + this.selectedPartyDisclaimerAsset + ", selectedPartyDisclaimer=" + this.selectedPartyDisclaimer + ", nonSelectedPartyTitle=" + this.nonSelectedPartyTitle + ", selectGuestAccessibility=" + this.selectGuestAccessibility + ", disabledSelectGuestAccessibility=" + this.disabledSelectGuestAccessibility + ", guestAddedAccessibilityAnnouncement=" + this.guestAddedAccessibilityAnnouncement + ", guestRemovedAccessibilityAnnouncement=" + this.guestRemovedAccessibilityAnnouncement + ", disabledSelectedGuestDisclaimerAccessibility=" + this.disabledSelectedGuestDisclaimerAccessibility + ", continueCTA=" + this.continueCTA + ", requiredGuestQualifier=" + this.requiredGuestQualifier + ", currentUserSuffix=" + this.currentUserSuffix + ", dlrAdmissionTypes=" + this.dlrAdmissionTypes + ", idEndingInText=" + this.idEndingInText + ")";
    }
}
