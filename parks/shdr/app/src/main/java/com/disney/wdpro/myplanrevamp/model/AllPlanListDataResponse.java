package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J{\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u00067"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/AllPlanListDataResponse;", "Ljava/io/Serializable;", UIProperty.backgroundImage, "", "title", "leftDecoration", "rightDecoration", "linkIcon", "emptyPageDefaultImage", "disclaimerFirstLine", "disclaimerSecondLine", "groupPlans", "", "Lcom/disney/wdpro/myplanrevamp/model/GroupPlans;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getBackgroundImage", "()Ljava/lang/String;", "setBackgroundImage", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getLeftDecoration", "setLeftDecoration", "getRightDecoration", "setRightDecoration", "getLinkIcon", "setLinkIcon", "getEmptyPageDefaultImage", "setEmptyPageDefaultImage", "getDisclaimerFirstLine", "setDisclaimerFirstLine", "getDisclaimerSecondLine", "setDisclaimerSecondLine", "getGroupPlans", "()Ljava/util/List;", "setGroupPlans", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AllPlanListDataResponse implements Serializable {
    private String backgroundImage;
    private String disclaimerFirstLine;
    private String disclaimerSecondLine;
    private String emptyPageDefaultImage;
    private List<GroupPlans> groupPlans;
    private String leftDecoration;
    private String linkIcon;
    private String rightDecoration;
    private String title;

    public AllPlanListDataResponse() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public AllPlanListDataResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List<GroupPlans> list) {
        this.backgroundImage = str;
        this.title = str2;
        this.leftDecoration = str3;
        this.rightDecoration = str4;
        this.linkIcon = str5;
        this.emptyPageDefaultImage = str6;
        this.disclaimerFirstLine = str7;
        this.disclaimerSecondLine = str8;
        this.groupPlans = list;
    }

    public /* synthetic */ AllPlanListDataResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8, (i & 256) != 0 ? CollectionsKt.emptyList() : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AllPlanListDataResponse copy$default(AllPlanListDataResponse allPlanListDataResponse, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = allPlanListDataResponse.backgroundImage;
        }
        if ((i & 2) != 0) {
            str2 = allPlanListDataResponse.title;
        }
        if ((i & 4) != 0) {
            str3 = allPlanListDataResponse.leftDecoration;
        }
        if ((i & 8) != 0) {
            str4 = allPlanListDataResponse.rightDecoration;
        }
        if ((i & 16) != 0) {
            str5 = allPlanListDataResponse.linkIcon;
        }
        if ((i & 32) != 0) {
            str6 = allPlanListDataResponse.emptyPageDefaultImage;
        }
        if ((i & 64) != 0) {
            str7 = allPlanListDataResponse.disclaimerFirstLine;
        }
        if ((i & 128) != 0) {
            str8 = allPlanListDataResponse.disclaimerSecondLine;
        }
        if ((i & 256) != 0) {
            list = allPlanListDataResponse.groupPlans;
        }
        String str9 = str8;
        List list2 = list;
        String str10 = str6;
        String str11 = str7;
        String str12 = str5;
        String str13 = str3;
        return allPlanListDataResponse.copy(str, str2, str13, str4, str12, str10, str11, str9, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLeftDecoration() {
        return this.leftDecoration;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRightDecoration() {
        return this.rightDecoration;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLinkIcon() {
        return this.linkIcon;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEmptyPageDefaultImage() {
        return this.emptyPageDefaultImage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisclaimerFirstLine() {
        return this.disclaimerFirstLine;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDisclaimerSecondLine() {
        return this.disclaimerSecondLine;
    }

    public final List<GroupPlans> component9() {
        return this.groupPlans;
    }

    public final AllPlanListDataResponse copy(String backgroundImage, String title, String leftDecoration, String rightDecoration, String linkIcon, String emptyPageDefaultImage, String disclaimerFirstLine, String disclaimerSecondLine, List<GroupPlans> groupPlans) {
        return new AllPlanListDataResponse(backgroundImage, title, leftDecoration, rightDecoration, linkIcon, emptyPageDefaultImage, disclaimerFirstLine, disclaimerSecondLine, groupPlans);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AllPlanListDataResponse)) {
            return false;
        }
        AllPlanListDataResponse allPlanListDataResponse = (AllPlanListDataResponse) other;
        return Intrinsics.areEqual(this.backgroundImage, allPlanListDataResponse.backgroundImage) && Intrinsics.areEqual(this.title, allPlanListDataResponse.title) && Intrinsics.areEqual(this.leftDecoration, allPlanListDataResponse.leftDecoration) && Intrinsics.areEqual(this.rightDecoration, allPlanListDataResponse.rightDecoration) && Intrinsics.areEqual(this.linkIcon, allPlanListDataResponse.linkIcon) && Intrinsics.areEqual(this.emptyPageDefaultImage, allPlanListDataResponse.emptyPageDefaultImage) && Intrinsics.areEqual(this.disclaimerFirstLine, allPlanListDataResponse.disclaimerFirstLine) && Intrinsics.areEqual(this.disclaimerSecondLine, allPlanListDataResponse.disclaimerSecondLine) && Intrinsics.areEqual(this.groupPlans, allPlanListDataResponse.groupPlans);
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final String getDisclaimerFirstLine() {
        return this.disclaimerFirstLine;
    }

    public final String getDisclaimerSecondLine() {
        return this.disclaimerSecondLine;
    }

    public final String getEmptyPageDefaultImage() {
        return this.emptyPageDefaultImage;
    }

    public final List<GroupPlans> getGroupPlans() {
        return this.groupPlans;
    }

    public final String getLeftDecoration() {
        return this.leftDecoration;
    }

    public final String getLinkIcon() {
        return this.linkIcon;
    }

    public final String getRightDecoration() {
        return this.rightDecoration;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.backgroundImage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.leftDecoration;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rightDecoration;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.linkIcon;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.emptyPageDefaultImage;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.disclaimerFirstLine;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.disclaimerSecondLine;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List<GroupPlans> list = this.groupPlans;
        return iHashCode8 + (list != null ? list.hashCode() : 0);
    }

    public final void setBackgroundImage(String str) {
        this.backgroundImage = str;
    }

    public final void setDisclaimerFirstLine(String str) {
        this.disclaimerFirstLine = str;
    }

    public final void setDisclaimerSecondLine(String str) {
        this.disclaimerSecondLine = str;
    }

    public final void setEmptyPageDefaultImage(String str) {
        this.emptyPageDefaultImage = str;
    }

    public final void setGroupPlans(List<GroupPlans> list) {
        this.groupPlans = list;
    }

    public final void setLeftDecoration(String str) {
        this.leftDecoration = str;
    }

    public final void setLinkIcon(String str) {
        this.linkIcon = str;
    }

    public final void setRightDecoration(String str) {
        this.rightDecoration = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "AllPlanListDataResponse(backgroundImage=" + this.backgroundImage + ", title=" + this.title + ", leftDecoration=" + this.leftDecoration + ", rightDecoration=" + this.rightDecoration + ", linkIcon=" + this.linkIcon + ", emptyPageDefaultImage=" + this.emptyPageDefaultImage + ", disclaimerFirstLine=" + this.disclaimerFirstLine + ", disclaimerSecondLine=" + this.disclaimerSecondLine + ", groupPlans=" + this.groupPlans + ")";
    }
}
