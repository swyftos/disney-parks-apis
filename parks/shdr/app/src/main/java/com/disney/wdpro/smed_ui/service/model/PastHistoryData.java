package com.disney.wdpro.smed_ui.service.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/model/PastHistoryData;", "Ljava/io/Serializable;", "recordDate", "", "parties", "", "Lcom/disney/wdpro/smed_ui/service/model/PrizeAndPartyData;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getRecordDate", "()Ljava/lang/String;", "setRecordDate", "(Ljava/lang/String;)V", "getParties", "()Ljava/util/List;", "setParties", "(Ljava/util/List;)V", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PastHistoryData implements Serializable {
    private List<PrizeAndPartyData> parties;
    private String recordDate;

    public PastHistoryData(String recordDate, List<PrizeAndPartyData> parties) {
        Intrinsics.checkNotNullParameter(recordDate, "recordDate");
        Intrinsics.checkNotNullParameter(parties, "parties");
        this.recordDate = recordDate;
        this.parties = parties;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PastHistoryData copy$default(PastHistoryData pastHistoryData, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pastHistoryData.recordDate;
        }
        if ((i & 2) != 0) {
            list = pastHistoryData.parties;
        }
        return pastHistoryData.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRecordDate() {
        return this.recordDate;
    }

    public final List<PrizeAndPartyData> component2() {
        return this.parties;
    }

    public final PastHistoryData copy(String recordDate, List<PrizeAndPartyData> parties) {
        Intrinsics.checkNotNullParameter(recordDate, "recordDate");
        Intrinsics.checkNotNullParameter(parties, "parties");
        return new PastHistoryData(recordDate, parties);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PastHistoryData)) {
            return false;
        }
        PastHistoryData pastHistoryData = (PastHistoryData) other;
        return Intrinsics.areEqual(this.recordDate, pastHistoryData.recordDate) && Intrinsics.areEqual(this.parties, pastHistoryData.parties);
    }

    public final List<PrizeAndPartyData> getParties() {
        return this.parties;
    }

    public final String getRecordDate() {
        return this.recordDate;
    }

    public int hashCode() {
        return (this.recordDate.hashCode() * 31) + this.parties.hashCode();
    }

    public final void setParties(List<PrizeAndPartyData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.parties = list;
    }

    public final void setRecordDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.recordDate = str;
    }

    public String toString() {
        return "PastHistoryData(recordDate=" + this.recordDate + ", parties=" + this.parties + ")";
    }
}
