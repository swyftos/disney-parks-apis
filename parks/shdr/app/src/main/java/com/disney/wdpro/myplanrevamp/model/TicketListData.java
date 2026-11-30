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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/TicketListData;", "Ljava/io/Serializable;", "ticketInfos", "", "Lcom/disney/wdpro/myplanrevamp/model/TicketInfo;", "<init>", "(Ljava/util/List;)V", "getTicketInfos", "()Ljava/util/List;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TicketListData implements Serializable {
    private final List<TicketInfo> ticketInfos;

    /* JADX WARN: Multi-variable type inference failed */
    public TicketListData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public TicketListData(List<TicketInfo> list) {
        this.ticketInfos = list;
    }

    public /* synthetic */ TicketListData(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TicketListData copy$default(TicketListData ticketListData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = ticketListData.ticketInfos;
        }
        return ticketListData.copy(list);
    }

    public final List<TicketInfo> component1() {
        return this.ticketInfos;
    }

    public final TicketListData copy(List<TicketInfo> ticketInfos) {
        return new TicketListData(ticketInfos);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TicketListData) && Intrinsics.areEqual(this.ticketInfos, ((TicketListData) other).ticketInfos);
    }

    public final List<TicketInfo> getTicketInfos() {
        return this.ticketInfos;
    }

    public int hashCode() {
        List<TicketInfo> list = this.ticketInfos;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "TicketListData(ticketInfos=" + this.ticketInfos + ")";
    }
}
