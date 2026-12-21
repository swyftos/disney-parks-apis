package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FolioConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J$\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/FolioConfig;", "Ljava/io/Serializable;", "orderMgmtSystemDisplayOpenOrders", "", AnalyticsConstants.EVENT_ID, "", "<init>", "(Ljava/lang/Boolean;J)V", "getOrderMgmtSystemDisplayOpenOrders", "()Ljava/lang/Boolean;", "setOrderMgmtSystemDisplayOpenOrders", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getId", "()J", "setId", "(J)V", "component1", "component2", "copy", "(Ljava/lang/Boolean;J)Lcom/go/disney/disneycruise/onboard/model/folio/FolioConfig;", "equals", "other", "", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class FolioConfig implements Serializable {
    private long id;

    @SerializedName("orderMgmtSystem.displayOpenOrders")
    private Boolean orderMgmtSystemDisplayOpenOrders;

    public FolioConfig() {
        this(null, 0L, 3, null);
    }

    public static /* synthetic */ FolioConfig copy$default(FolioConfig folioConfig, Boolean bool, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = folioConfig.orderMgmtSystemDisplayOpenOrders;
        }
        if ((i & 2) != 0) {
            j = folioConfig.id;
        }
        return folioConfig.copy(bool, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getOrderMgmtSystemDisplayOpenOrders() {
        return this.orderMgmtSystemDisplayOpenOrders;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getId() {
        return this.id;
    }

    public final FolioConfig copy(Boolean orderMgmtSystemDisplayOpenOrders, long id) {
        return new FolioConfig(orderMgmtSystemDisplayOpenOrders, id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FolioConfig)) {
            return false;
        }
        FolioConfig folioConfig = (FolioConfig) other;
        return Intrinsics.areEqual(this.orderMgmtSystemDisplayOpenOrders, folioConfig.orderMgmtSystemDisplayOpenOrders) && this.id == folioConfig.id;
    }

    public int hashCode() {
        Boolean bool = this.orderMgmtSystemDisplayOpenOrders;
        return ((bool == null ? 0 : bool.hashCode()) * 31) + Long.hashCode(this.id);
    }

    public String toString() {
        return "FolioConfig(orderMgmtSystemDisplayOpenOrders=" + this.orderMgmtSystemDisplayOpenOrders + ", id=" + this.id + ")";
    }

    public FolioConfig(Boolean bool, long j) {
        this.orderMgmtSystemDisplayOpenOrders = bool;
        this.id = j;
    }

    public /* synthetic */ FolioConfig(Boolean bool, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? 0L : j);
    }

    public final Boolean getOrderMgmtSystemDisplayOpenOrders() {
        return this.orderMgmtSystemDisplayOpenOrders;
    }

    public final void setOrderMgmtSystemDisplayOpenOrders(Boolean bool) {
        this.orderMgmtSystemDisplayOpenOrders = bool;
    }

    public final long getId() {
        return this.id;
    }

    public final void setId(long j) {
        this.id = j;
    }
}
