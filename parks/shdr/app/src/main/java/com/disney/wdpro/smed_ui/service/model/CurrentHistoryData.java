package com.disney.wdpro.smed_ui.service.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.mobile.auth.BuildConfig;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J5\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R&\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/model/CurrentHistoryData;", "Ljava/io/Serializable;", "recordDate", "", "eStagePrizeList", "", "Lcom/disney/wdpro/smed_ui/service/model/PrizeAndPartyData;", "onlinePrizeList", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getRecordDate", "()Ljava/lang/String;", "setRecordDate", "(Ljava/lang/String;)V", "getEStagePrizeList", "()Ljava/util/List;", "setEStagePrizeList", "(Ljava/util/List;)V", "getOnlinePrizeList", "setOnlinePrizeList", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CurrentHistoryData implements Serializable {

    @SerializedName("e-stage")
    private List<PrizeAndPartyData> eStagePrizeList;

    @SerializedName(BuildConfig.FLAVOR_env)
    private List<PrizeAndPartyData> onlinePrizeList;
    private String recordDate;

    public CurrentHistoryData(String recordDate, List<PrizeAndPartyData> eStagePrizeList, List<PrizeAndPartyData> list) {
        Intrinsics.checkNotNullParameter(recordDate, "recordDate");
        Intrinsics.checkNotNullParameter(eStagePrizeList, "eStagePrizeList");
        this.recordDate = recordDate;
        this.eStagePrizeList = eStagePrizeList;
        this.onlinePrizeList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CurrentHistoryData copy$default(CurrentHistoryData currentHistoryData, String str, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = currentHistoryData.recordDate;
        }
        if ((i & 2) != 0) {
            list = currentHistoryData.eStagePrizeList;
        }
        if ((i & 4) != 0) {
            list2 = currentHistoryData.onlinePrizeList;
        }
        return currentHistoryData.copy(str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRecordDate() {
        return this.recordDate;
    }

    public final List<PrizeAndPartyData> component2() {
        return this.eStagePrizeList;
    }

    public final List<PrizeAndPartyData> component3() {
        return this.onlinePrizeList;
    }

    public final CurrentHistoryData copy(String recordDate, List<PrizeAndPartyData> eStagePrizeList, List<PrizeAndPartyData> onlinePrizeList) {
        Intrinsics.checkNotNullParameter(recordDate, "recordDate");
        Intrinsics.checkNotNullParameter(eStagePrizeList, "eStagePrizeList");
        return new CurrentHistoryData(recordDate, eStagePrizeList, onlinePrizeList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CurrentHistoryData)) {
            return false;
        }
        CurrentHistoryData currentHistoryData = (CurrentHistoryData) other;
        return Intrinsics.areEqual(this.recordDate, currentHistoryData.recordDate) && Intrinsics.areEqual(this.eStagePrizeList, currentHistoryData.eStagePrizeList) && Intrinsics.areEqual(this.onlinePrizeList, currentHistoryData.onlinePrizeList);
    }

    public final List<PrizeAndPartyData> getEStagePrizeList() {
        return this.eStagePrizeList;
    }

    public final List<PrizeAndPartyData> getOnlinePrizeList() {
        return this.onlinePrizeList;
    }

    public final String getRecordDate() {
        return this.recordDate;
    }

    public int hashCode() {
        int iHashCode = ((this.recordDate.hashCode() * 31) + this.eStagePrizeList.hashCode()) * 31;
        List<PrizeAndPartyData> list = this.onlinePrizeList;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final void setEStagePrizeList(List<PrizeAndPartyData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.eStagePrizeList = list;
    }

    public final void setOnlinePrizeList(List<PrizeAndPartyData> list) {
        this.onlinePrizeList = list;
    }

    public final void setRecordDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.recordDate = str;
    }

    public String toString() {
        return "CurrentHistoryData(recordDate=" + this.recordDate + ", eStagePrizeList=" + this.eStagePrizeList + ", onlinePrizeList=" + this.onlinePrizeList + ")";
    }
}
