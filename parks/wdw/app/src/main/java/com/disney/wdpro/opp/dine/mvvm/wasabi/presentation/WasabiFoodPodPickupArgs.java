package com.disney.wdpro.opp.dine.mvvm.wasabi.presentation;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003J\t\u0010)\u001a\u00020\u000eHÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003Jv\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020\u000e2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\tHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001f¨\u00061"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodPickupArgs;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "headerTitle", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "instruction", "orderVnId", "locationId", "facilityName", WasabiAnalyticsHelper.KEY_ORDER_STATE, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, WasabiAnalyticsHelper.KEY_PICKUP_TYPE, WasabiAnalyticsHelper.KEY_ENTRY_POINT, "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "arrivalWindowActive", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "orderCancellable", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;ZZ)V", "getHeaderTitle", "()Ljava/lang/String;", "getInstruction", "getOrderVnId", "getLocationId", "getFacilityName", "getOrderState", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPickupType", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getArrivalWindowActive", "()Z", "getOrderCancellable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;ZZ)Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodPickupArgs;", "equals", "other", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WasabiFoodPodPickupArgs {
    public static final int $stable = 0;
    private final boolean arrivalWindowActive;

    @NotNull
    private final MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint;

    @NotNull
    private final String facilityName;

    @NotNull
    private final String headerTitle;

    @NotNull
    private final String instruction;

    @NotNull
    private final String locationId;
    private final boolean orderCancellable;

    @Nullable
    private final Integer orderState;

    @NotNull
    private final String orderVnId;

    @Nullable
    private final String pickupType;

    public WasabiFoodPodPickupArgs(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable Integer num, @Nullable String str6, @NotNull MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "headerTitle");
        Intrinsics.checkNotNullParameter(str2, "instruction");
        Intrinsics.checkNotNullParameter(str3, "orderVnId");
        Intrinsics.checkNotNullParameter(str4, "locationId");
        Intrinsics.checkNotNullParameter(str5, "facilityName");
        Intrinsics.checkNotNullParameter(entryPoint, WasabiAnalyticsHelper.KEY_ENTRY_POINT);
        this.headerTitle = str;
        this.instruction = str2;
        this.orderVnId = str3;
        this.locationId = str4;
        this.facilityName = str5;
        this.orderState = num;
        this.pickupType = str6;
        this.entryPoint = entryPoint;
        this.arrivalWindowActive = z;
        this.orderCancellable = z2;
    }

    public static /* synthetic */ WasabiFoodPodPickupArgs copy$default(WasabiFoodPodPickupArgs wasabiFoodPodPickupArgs, String str, String str2, String str3, String str4, String str5, Integer num, String str6, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wasabiFoodPodPickupArgs.headerTitle;
        }
        if ((i & 2) != 0) {
            str2 = wasabiFoodPodPickupArgs.instruction;
        }
        if ((i & 4) != 0) {
            str3 = wasabiFoodPodPickupArgs.orderVnId;
        }
        if ((i & 8) != 0) {
            str4 = wasabiFoodPodPickupArgs.locationId;
        }
        if ((i & 16) != 0) {
            str5 = wasabiFoodPodPickupArgs.facilityName;
        }
        if ((i & 32) != 0) {
            num = wasabiFoodPodPickupArgs.orderState;
        }
        if ((i & 64) != 0) {
            str6 = wasabiFoodPodPickupArgs.pickupType;
        }
        if ((i & 128) != 0) {
            entryPoint = wasabiFoodPodPickupArgs.entryPoint;
        }
        if ((i & 256) != 0) {
            z = wasabiFoodPodPickupArgs.arrivalWindowActive;
        }
        if ((i & 512) != 0) {
            z2 = wasabiFoodPodPickupArgs.orderCancellable;
        }
        boolean z3 = z;
        boolean z4 = z2;
        String str7 = str6;
        MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint2 = entryPoint;
        String str8 = str5;
        Integer num2 = num;
        return wasabiFoodPodPickupArgs.copy(str, str2, str3, str4, str8, num2, str7, entryPoint2, z3, z4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getOrderCancellable() {
        return this.orderCancellable;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInstruction() {
        return this.instruction;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrderVnId() {
        return this.orderVnId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLocationId() {
        return this.locationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFacilityName() {
        return this.facilityName;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getOrderState() {
        return this.orderState;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPickupType() {
        return this.pickupType;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final MobileOrderOrderDetailEventRecorder.EntryPoint getEntryPoint() {
        return this.entryPoint;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getArrivalWindowActive() {
        return this.arrivalWindowActive;
    }

    @NotNull
    public final WasabiFoodPodPickupArgs copy(@NotNull String headerTitle, @NotNull String instruction, @NotNull String orderVnId, @NotNull String locationId, @NotNull String facilityName, @Nullable Integer orderState, @Nullable String pickupType, @NotNull MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, boolean arrivalWindowActive, boolean orderCancellable) {
        Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
        Intrinsics.checkNotNullParameter(instruction, "instruction");
        Intrinsics.checkNotNullParameter(orderVnId, "orderVnId");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(entryPoint, WasabiAnalyticsHelper.KEY_ENTRY_POINT);
        return new WasabiFoodPodPickupArgs(headerTitle, instruction, orderVnId, locationId, facilityName, orderState, pickupType, entryPoint, arrivalWindowActive, orderCancellable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WasabiFoodPodPickupArgs)) {
            return false;
        }
        WasabiFoodPodPickupArgs wasabiFoodPodPickupArgs = (WasabiFoodPodPickupArgs) other;
        return Intrinsics.areEqual(this.headerTitle, wasabiFoodPodPickupArgs.headerTitle) && Intrinsics.areEqual(this.instruction, wasabiFoodPodPickupArgs.instruction) && Intrinsics.areEqual(this.orderVnId, wasabiFoodPodPickupArgs.orderVnId) && Intrinsics.areEqual(this.locationId, wasabiFoodPodPickupArgs.locationId) && Intrinsics.areEqual(this.facilityName, wasabiFoodPodPickupArgs.facilityName) && Intrinsics.areEqual(this.orderState, wasabiFoodPodPickupArgs.orderState) && Intrinsics.areEqual(this.pickupType, wasabiFoodPodPickupArgs.pickupType) && this.entryPoint == wasabiFoodPodPickupArgs.entryPoint && this.arrivalWindowActive == wasabiFoodPodPickupArgs.arrivalWindowActive && this.orderCancellable == wasabiFoodPodPickupArgs.orderCancellable;
    }

    public final boolean getArrivalWindowActive() {
        return this.arrivalWindowActive;
    }

    @NotNull
    public final MobileOrderOrderDetailEventRecorder.EntryPoint getEntryPoint() {
        return this.entryPoint;
    }

    @NotNull
    public final String getFacilityName() {
        return this.facilityName;
    }

    @NotNull
    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    @NotNull
    public final String getInstruction() {
        return this.instruction;
    }

    @NotNull
    public final String getLocationId() {
        return this.locationId;
    }

    public final boolean getOrderCancellable() {
        return this.orderCancellable;
    }

    @Nullable
    public final Integer getOrderState() {
        return this.orderState;
    }

    @NotNull
    public final String getOrderVnId() {
        return this.orderVnId;
    }

    @Nullable
    public final String getPickupType() {
        return this.pickupType;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.headerTitle.hashCode() * 31) + this.instruction.hashCode()) * 31) + this.orderVnId.hashCode()) * 31) + this.locationId.hashCode()) * 31) + this.facilityName.hashCode()) * 31;
        Integer num = this.orderState;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.pickupType;
        return ((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.entryPoint.hashCode()) * 31) + Boolean.hashCode(this.arrivalWindowActive)) * 31) + Boolean.hashCode(this.orderCancellable);
    }

    @NotNull
    public String toString() {
        return "WasabiFoodPodPickupArgs(headerTitle=" + this.headerTitle + ", instruction=" + this.instruction + ", orderVnId=" + this.orderVnId + ", locationId=" + this.locationId + ", facilityName=" + this.facilityName + ", orderState=" + this.orderState + ", pickupType=" + this.pickupType + ", entryPoint=" + this.entryPoint + ", arrivalWindowActive=" + this.arrivalWindowActive + ", orderCancellable=" + this.orderCancellable + ")";
    }

    public /* synthetic */ WasabiFoodPodPickupArgs(String str, String str2, String str3, String str4, String str5, Integer num, String str6, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? MobileOrderOrderDetailEventRecorder.EntryPoint.Unknown : entryPoint, (i & 256) != 0 ? false : z, (i & 512) != 0 ? false : z2);
    }
}
