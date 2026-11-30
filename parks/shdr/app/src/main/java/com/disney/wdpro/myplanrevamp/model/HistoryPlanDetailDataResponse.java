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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u0093\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\"\"\u0004\b&\u0010$R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$¨\u0006;"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/HistoryPlanDetailDataResponse;", "Ljava/io/Serializable;", UIProperty.backgroundImage, "", "planDateText", "planName", "planId", "itemQuantityDescription", "emptyPageDefaultImage", "emptyPageDefaultText", "earlyEnterItems", "", "Lcom/disney/wdpro/myplanrevamp/model/ItemData;", "premierItems", "planItems", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getBackgroundImage", "()Ljava/lang/String;", "setBackgroundImage", "(Ljava/lang/String;)V", "getPlanDateText", "setPlanDateText", "getPlanName", "setPlanName", "getPlanId", "setPlanId", "getItemQuantityDescription", "setItemQuantityDescription", "getEmptyPageDefaultImage", "setEmptyPageDefaultImage", "getEmptyPageDefaultText", "setEmptyPageDefaultText", "getEarlyEnterItems", "()Ljava/util/List;", "setEarlyEnterItems", "(Ljava/util/List;)V", "getPremierItems", "setPremierItems", "getPlanItems", "setPlanItems", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HistoryPlanDetailDataResponse implements Serializable {
    private String backgroundImage;
    private List<ItemData> earlyEnterItems;
    private String emptyPageDefaultImage;
    private String emptyPageDefaultText;
    private String itemQuantityDescription;
    private String planDateText;
    private String planId;
    private List<ItemData> planItems;
    private String planName;
    private List<ItemData> premierItems;

    public HistoryPlanDetailDataResponse() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public HistoryPlanDetailDataResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, List<ItemData> list, List<ItemData> list2, List<ItemData> list3) {
        this.backgroundImage = str;
        this.planDateText = str2;
        this.planName = str3;
        this.planId = str4;
        this.itemQuantityDescription = str5;
        this.emptyPageDefaultImage = str6;
        this.emptyPageDefaultText = str7;
        this.earlyEnterItems = list;
        this.premierItems = list2;
        this.planItems = list3;
    }

    public /* synthetic */ HistoryPlanDetailDataResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? CollectionsKt.emptyList() : list, (i & 256) != 0 ? CollectionsKt.emptyList() : list2, (i & 512) != 0 ? CollectionsKt.emptyList() : list3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HistoryPlanDetailDataResponse copy$default(HistoryPlanDetailDataResponse historyPlanDetailDataResponse, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = historyPlanDetailDataResponse.backgroundImage;
        }
        if ((i & 2) != 0) {
            str2 = historyPlanDetailDataResponse.planDateText;
        }
        if ((i & 4) != 0) {
            str3 = historyPlanDetailDataResponse.planName;
        }
        if ((i & 8) != 0) {
            str4 = historyPlanDetailDataResponse.planId;
        }
        if ((i & 16) != 0) {
            str5 = historyPlanDetailDataResponse.itemQuantityDescription;
        }
        if ((i & 32) != 0) {
            str6 = historyPlanDetailDataResponse.emptyPageDefaultImage;
        }
        if ((i & 64) != 0) {
            str7 = historyPlanDetailDataResponse.emptyPageDefaultText;
        }
        if ((i & 128) != 0) {
            list = historyPlanDetailDataResponse.earlyEnterItems;
        }
        if ((i & 256) != 0) {
            list2 = historyPlanDetailDataResponse.premierItems;
        }
        if ((i & 512) != 0) {
            list3 = historyPlanDetailDataResponse.planItems;
        }
        List list4 = list2;
        List list5 = list3;
        String str8 = str7;
        List list6 = list;
        String str9 = str5;
        String str10 = str6;
        return historyPlanDetailDataResponse.copy(str, str2, str3, str4, str9, str10, str8, list6, list4, list5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final List<ItemData> component10() {
        return this.planItems;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlanDateText() {
        return this.planDateText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlanName() {
        return this.planName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlanId() {
        return this.planId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getItemQuantityDescription() {
        return this.itemQuantityDescription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEmptyPageDefaultImage() {
        return this.emptyPageDefaultImage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEmptyPageDefaultText() {
        return this.emptyPageDefaultText;
    }

    public final List<ItemData> component8() {
        return this.earlyEnterItems;
    }

    public final List<ItemData> component9() {
        return this.premierItems;
    }

    public final HistoryPlanDetailDataResponse copy(String backgroundImage, String planDateText, String planName, String planId, String itemQuantityDescription, String emptyPageDefaultImage, String emptyPageDefaultText, List<ItemData> earlyEnterItems, List<ItemData> premierItems, List<ItemData> planItems) {
        return new HistoryPlanDetailDataResponse(backgroundImage, planDateText, planName, planId, itemQuantityDescription, emptyPageDefaultImage, emptyPageDefaultText, earlyEnterItems, premierItems, planItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HistoryPlanDetailDataResponse)) {
            return false;
        }
        HistoryPlanDetailDataResponse historyPlanDetailDataResponse = (HistoryPlanDetailDataResponse) other;
        return Intrinsics.areEqual(this.backgroundImage, historyPlanDetailDataResponse.backgroundImage) && Intrinsics.areEqual(this.planDateText, historyPlanDetailDataResponse.planDateText) && Intrinsics.areEqual(this.planName, historyPlanDetailDataResponse.planName) && Intrinsics.areEqual(this.planId, historyPlanDetailDataResponse.planId) && Intrinsics.areEqual(this.itemQuantityDescription, historyPlanDetailDataResponse.itemQuantityDescription) && Intrinsics.areEqual(this.emptyPageDefaultImage, historyPlanDetailDataResponse.emptyPageDefaultImage) && Intrinsics.areEqual(this.emptyPageDefaultText, historyPlanDetailDataResponse.emptyPageDefaultText) && Intrinsics.areEqual(this.earlyEnterItems, historyPlanDetailDataResponse.earlyEnterItems) && Intrinsics.areEqual(this.premierItems, historyPlanDetailDataResponse.premierItems) && Intrinsics.areEqual(this.planItems, historyPlanDetailDataResponse.planItems);
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final List<ItemData> getEarlyEnterItems() {
        return this.earlyEnterItems;
    }

    public final String getEmptyPageDefaultImage() {
        return this.emptyPageDefaultImage;
    }

    public final String getEmptyPageDefaultText() {
        return this.emptyPageDefaultText;
    }

    public final String getItemQuantityDescription() {
        return this.itemQuantityDescription;
    }

    public final String getPlanDateText() {
        return this.planDateText;
    }

    public final String getPlanId() {
        return this.planId;
    }

    public final List<ItemData> getPlanItems() {
        return this.planItems;
    }

    public final String getPlanName() {
        return this.planName;
    }

    public final List<ItemData> getPremierItems() {
        return this.premierItems;
    }

    public int hashCode() {
        String str = this.backgroundImage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.planDateText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.planName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.planId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.itemQuantityDescription;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.emptyPageDefaultImage;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.emptyPageDefaultText;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<ItemData> list = this.earlyEnterItems;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        List<ItemData> list2 = this.premierItems;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ItemData> list3 = this.planItems;
        return iHashCode9 + (list3 != null ? list3.hashCode() : 0);
    }

    public final void setBackgroundImage(String str) {
        this.backgroundImage = str;
    }

    public final void setEarlyEnterItems(List<ItemData> list) {
        this.earlyEnterItems = list;
    }

    public final void setEmptyPageDefaultImage(String str) {
        this.emptyPageDefaultImage = str;
    }

    public final void setEmptyPageDefaultText(String str) {
        this.emptyPageDefaultText = str;
    }

    public final void setItemQuantityDescription(String str) {
        this.itemQuantityDescription = str;
    }

    public final void setPlanDateText(String str) {
        this.planDateText = str;
    }

    public final void setPlanId(String str) {
        this.planId = str;
    }

    public final void setPlanItems(List<ItemData> list) {
        this.planItems = list;
    }

    public final void setPlanName(String str) {
        this.planName = str;
    }

    public final void setPremierItems(List<ItemData> list) {
        this.premierItems = list;
    }

    public String toString() {
        return "HistoryPlanDetailDataResponse(backgroundImage=" + this.backgroundImage + ", planDateText=" + this.planDateText + ", planName=" + this.planName + ", planId=" + this.planId + ", itemQuantityDescription=" + this.itemQuantityDescription + ", emptyPageDefaultImage=" + this.emptyPageDefaultImage + ", emptyPageDefaultText=" + this.emptyPageDefaultText + ", earlyEnterItems=" + this.earlyEnterItems + ", premierItems=" + this.premierItems + ", planItems=" + this.planItems + ")";
    }
}
