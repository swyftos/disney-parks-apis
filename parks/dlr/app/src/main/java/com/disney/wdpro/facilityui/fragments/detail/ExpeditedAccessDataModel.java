package com.disney.wdpro.facilityui.fragments.detail;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.detail.b, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001B¿\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010(\u001a\u00020\u001a2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010#R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010*\u001a\u0004\b,\u0010#R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b0\u0010#R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b1\u0010/R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b2\u0010#R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b3\u0010#R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b4\u0010#R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010*\u001a\u0004\b5\u0010#R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010*\u001a\u0004\b6\u0010#R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010*\u001a\u0004\b7\u0010#R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010*\u001a\u0004\b8\u0010#R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010*\u001a\u0004\b9\u0010#R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010*\u001a\u0004\b:\u0010#R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010*\u001a\u0004\b;\u0010#R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010*\u001a\u0004\b<\u0010#R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010*\u001a\u0004\b=\u0010#R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010*\u001a\u0004\b>\u0010#R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010*\u001a\u0004\b?\u0010#R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010*\u001a\u0004\b@\u0010#R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010*\u001a\u0004\bD\u0010#R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010*\u001a\u0004\bE\u0010#R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010*\u001a\u0004\bF\u0010#R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010*\u001a\u0004\bG\u0010#¨\u0006H"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/b;", "", "", "header", "headerIcon", "", "Lcom/disney/wdpro/facilityui/fragments/detail/a;", "description", "partyTitle", "Lcom/disney/wdpro/facilityui/fragments/detail/s;", "partyMembers", "bottomCTAIcon", "bottomCTATitle", "bottomCTADeeplink", "bottomCTAAccessibility", "bottomCTAAnalytics", "cancelCTATitle", "cancelCTAIcon", "cancelCTADeeplink", "cancelCTAAnalytics", "cancelCTAAccessibility", "modifyCTATitle", "modifyCTAIcon", "modifyCTADeeplink", "modifyCTAAnalytics", "modifyCTAAccessibility", "", "isRedeemable", "redeemButtonTitle", "redeemButtonDeeplink", "redeemCTAAccessibility", "redeemCTAAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "k", "l", "Ljava/util/List;", "j", "()Ljava/util/List;", "r", "q", "d", "e", "c", "a", "b", "i", "h", "g", "f", "getCancelCTAAccessibility", TtmlNode.TAG_P, "o", "n", "m", "getModifyCTAAccessibility", "Ljava/lang/Boolean;", OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX, "()Ljava/lang/Boolean;", "t", "s", "u", "v", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExpeditedAccessDataModel {

    @Nullable
    private final String bottomCTAAccessibility;

    @Nullable
    private final String bottomCTAAnalytics;

    @Nullable
    private final String bottomCTADeeplink;

    @Nullable
    private final String bottomCTAIcon;

    @Nullable
    private final String bottomCTATitle;

    @Nullable
    private final String cancelCTAAccessibility;

    @Nullable
    private final String cancelCTAAnalytics;

    @Nullable
    private final String cancelCTADeeplink;

    @Nullable
    private final String cancelCTAIcon;

    @Nullable
    private final String cancelCTATitle;

    @Nullable
    private final List<Description> description;

    @Nullable
    private final String header;

    @Nullable
    private final String headerIcon;

    @Nullable
    private final Boolean isRedeemable;

    @Nullable
    private final String modifyCTAAccessibility;

    @Nullable
    private final String modifyCTAAnalytics;

    @Nullable
    private final String modifyCTADeeplink;

    @Nullable
    private final String modifyCTAIcon;

    @Nullable
    private final String modifyCTATitle;

    @Nullable
    private final List<PartyMember> partyMembers;

    @Nullable
    private final String partyTitle;

    @Nullable
    private final String redeemButtonDeeplink;

    @Nullable
    private final String redeemButtonTitle;

    @Nullable
    private final String redeemCTAAccessibility;

    @Nullable
    private final String redeemCTAAnalytics;

    public ExpeditedAccessDataModel(@Nullable String str, @Nullable String str2, @Nullable List<Description> list, @Nullable String str3, @Nullable List<PartyMember> list2, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable Boolean bool, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable String str22) {
        this.header = str;
        this.headerIcon = str2;
        this.description = list;
        this.partyTitle = str3;
        this.partyMembers = list2;
        this.bottomCTAIcon = str4;
        this.bottomCTATitle = str5;
        this.bottomCTADeeplink = str6;
        this.bottomCTAAccessibility = str7;
        this.bottomCTAAnalytics = str8;
        this.cancelCTATitle = str9;
        this.cancelCTAIcon = str10;
        this.cancelCTADeeplink = str11;
        this.cancelCTAAnalytics = str12;
        this.cancelCTAAccessibility = str13;
        this.modifyCTATitle = str14;
        this.modifyCTAIcon = str15;
        this.modifyCTADeeplink = str16;
        this.modifyCTAAnalytics = str17;
        this.modifyCTAAccessibility = str18;
        this.isRedeemable = bool;
        this.redeemButtonTitle = str19;
        this.redeemButtonDeeplink = str20;
        this.redeemCTAAccessibility = str21;
        this.redeemCTAAnalytics = str22;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBottomCTAAccessibility() {
        return this.bottomCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBottomCTAAnalytics() {
        return this.bottomCTAAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBottomCTADeeplink() {
        return this.bottomCTADeeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getBottomCTAIcon() {
        return this.bottomCTAIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getBottomCTATitle() {
        return this.bottomCTATitle;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpeditedAccessDataModel)) {
            return false;
        }
        ExpeditedAccessDataModel expeditedAccessDataModel = (ExpeditedAccessDataModel) other;
        return Intrinsics.areEqual(this.header, expeditedAccessDataModel.header) && Intrinsics.areEqual(this.headerIcon, expeditedAccessDataModel.headerIcon) && Intrinsics.areEqual(this.description, expeditedAccessDataModel.description) && Intrinsics.areEqual(this.partyTitle, expeditedAccessDataModel.partyTitle) && Intrinsics.areEqual(this.partyMembers, expeditedAccessDataModel.partyMembers) && Intrinsics.areEqual(this.bottomCTAIcon, expeditedAccessDataModel.bottomCTAIcon) && Intrinsics.areEqual(this.bottomCTATitle, expeditedAccessDataModel.bottomCTATitle) && Intrinsics.areEqual(this.bottomCTADeeplink, expeditedAccessDataModel.bottomCTADeeplink) && Intrinsics.areEqual(this.bottomCTAAccessibility, expeditedAccessDataModel.bottomCTAAccessibility) && Intrinsics.areEqual(this.bottomCTAAnalytics, expeditedAccessDataModel.bottomCTAAnalytics) && Intrinsics.areEqual(this.cancelCTATitle, expeditedAccessDataModel.cancelCTATitle) && Intrinsics.areEqual(this.cancelCTAIcon, expeditedAccessDataModel.cancelCTAIcon) && Intrinsics.areEqual(this.cancelCTADeeplink, expeditedAccessDataModel.cancelCTADeeplink) && Intrinsics.areEqual(this.cancelCTAAnalytics, expeditedAccessDataModel.cancelCTAAnalytics) && Intrinsics.areEqual(this.cancelCTAAccessibility, expeditedAccessDataModel.cancelCTAAccessibility) && Intrinsics.areEqual(this.modifyCTATitle, expeditedAccessDataModel.modifyCTATitle) && Intrinsics.areEqual(this.modifyCTAIcon, expeditedAccessDataModel.modifyCTAIcon) && Intrinsics.areEqual(this.modifyCTADeeplink, expeditedAccessDataModel.modifyCTADeeplink) && Intrinsics.areEqual(this.modifyCTAAnalytics, expeditedAccessDataModel.modifyCTAAnalytics) && Intrinsics.areEqual(this.modifyCTAAccessibility, expeditedAccessDataModel.modifyCTAAccessibility) && Intrinsics.areEqual(this.isRedeemable, expeditedAccessDataModel.isRedeemable) && Intrinsics.areEqual(this.redeemButtonTitle, expeditedAccessDataModel.redeemButtonTitle) && Intrinsics.areEqual(this.redeemButtonDeeplink, expeditedAccessDataModel.redeemButtonDeeplink) && Intrinsics.areEqual(this.redeemCTAAccessibility, expeditedAccessDataModel.redeemCTAAccessibility) && Intrinsics.areEqual(this.redeemCTAAnalytics, expeditedAccessDataModel.redeemCTAAnalytics);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getCancelCTAAnalytics() {
        return this.cancelCTAAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getCancelCTADeeplink() {
        return this.cancelCTADeeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getCancelCTAIcon() {
        return this.cancelCTAIcon;
    }

    public int hashCode() {
        String str = this.header;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.headerIcon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Description> list = this.description;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.partyTitle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<PartyMember> list2 = this.partyMembers;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str4 = this.bottomCTAIcon;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bottomCTATitle;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.bottomCTADeeplink;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.bottomCTAAccessibility;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.bottomCTAAnalytics;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.cancelCTATitle;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.cancelCTAIcon;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.cancelCTADeeplink;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.cancelCTAAnalytics;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.cancelCTAAccessibility;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.modifyCTATitle;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.modifyCTAIcon;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.modifyCTADeeplink;
        int iHashCode18 = (iHashCode17 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.modifyCTAAnalytics;
        int iHashCode19 = (iHashCode18 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.modifyCTAAccessibility;
        int iHashCode20 = (iHashCode19 + (str18 == null ? 0 : str18.hashCode())) * 31;
        Boolean bool = this.isRedeemable;
        int iHashCode21 = (iHashCode20 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str19 = this.redeemButtonTitle;
        int iHashCode22 = (iHashCode21 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.redeemButtonDeeplink;
        int iHashCode23 = (iHashCode22 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.redeemCTAAccessibility;
        int iHashCode24 = (iHashCode23 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.redeemCTAAnalytics;
        return iHashCode24 + (str22 != null ? str22.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getCancelCTATitle() {
        return this.cancelCTATitle;
    }

    @Nullable
    public final List<Description> j() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getModifyCTAAnalytics() {
        return this.modifyCTAAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getModifyCTADeeplink() {
        return this.modifyCTADeeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getModifyCTAIcon() {
        return this.modifyCTAIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getModifyCTATitle() {
        return this.modifyCTATitle;
    }

    @Nullable
    public final List<PartyMember> q() {
        return this.partyMembers;
    }

    @Nullable
    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getPartyTitle() {
        return this.partyTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getRedeemButtonDeeplink() {
        return this.redeemButtonDeeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getRedeemButtonTitle() {
        return this.redeemButtonTitle;
    }

    @NotNull
    public String toString() {
        return "ExpeditedAccessDataModel(header=" + this.header + ", headerIcon=" + this.headerIcon + ", description=" + this.description + ", partyTitle=" + this.partyTitle + ", partyMembers=" + this.partyMembers + ", bottomCTAIcon=" + this.bottomCTAIcon + ", bottomCTATitle=" + this.bottomCTATitle + ", bottomCTADeeplink=" + this.bottomCTADeeplink + ", bottomCTAAccessibility=" + this.bottomCTAAccessibility + ", bottomCTAAnalytics=" + this.bottomCTAAnalytics + ", cancelCTATitle=" + this.cancelCTATitle + ", cancelCTAIcon=" + this.cancelCTAIcon + ", cancelCTADeeplink=" + this.cancelCTADeeplink + ", cancelCTAAnalytics=" + this.cancelCTAAnalytics + ", cancelCTAAccessibility=" + this.cancelCTAAccessibility + ", modifyCTATitle=" + this.modifyCTATitle + ", modifyCTAIcon=" + this.modifyCTAIcon + ", modifyCTADeeplink=" + this.modifyCTADeeplink + ", modifyCTAAnalytics=" + this.modifyCTAAnalytics + ", modifyCTAAccessibility=" + this.modifyCTAAccessibility + ", isRedeemable=" + this.isRedeemable + ", redeemButtonTitle=" + this.redeemButtonTitle + ", redeemButtonDeeplink=" + this.redeemButtonDeeplink + ", redeemCTAAccessibility=" + this.redeemCTAAccessibility + ", redeemCTAAnalytics=" + this.redeemCTAAnalytics + ")";
    }

    @Nullable
    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getRedeemCTAAccessibility() {
        return this.redeemCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getRedeemCTAAnalytics() {
        return this.redeemCTAAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: w, reason: from getter */
    public final Boolean getIsRedeemable() {
        return this.isRedeemable;
    }
}
