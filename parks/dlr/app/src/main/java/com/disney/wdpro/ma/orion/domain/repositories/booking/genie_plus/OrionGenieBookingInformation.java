package com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/OrionGenieBookingInformation;", "", EADetailsManagerImpl.ORDER_ID, "", "navigationParkId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "getNavigationParkId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGenieBookingInformation {

    @Nullable
    private final String navigationParkId;

    @NotNull
    private final String orderId;

    public OrionGenieBookingInformation(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, EADetailsManagerImpl.ORDER_ID);
        this.orderId = str;
        this.navigationParkId = str2;
    }

    public static /* synthetic */ OrionGenieBookingInformation copy$default(OrionGenieBookingInformation orionGenieBookingInformation, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionGenieBookingInformation.orderId;
        }
        if ((i & 2) != 0) {
            str2 = orionGenieBookingInformation.navigationParkId;
        }
        return orionGenieBookingInformation.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNavigationParkId() {
        return this.navigationParkId;
    }

    @NotNull
    public final OrionGenieBookingInformation copy(@NotNull String orderId, @Nullable String navigationParkId) {
        Intrinsics.checkNotNullParameter(orderId, EADetailsManagerImpl.ORDER_ID);
        return new OrionGenieBookingInformation(orderId, navigationParkId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGenieBookingInformation)) {
            return false;
        }
        OrionGenieBookingInformation orionGenieBookingInformation = (OrionGenieBookingInformation) other;
        return Intrinsics.areEqual(this.orderId, orionGenieBookingInformation.orderId) && Intrinsics.areEqual(this.navigationParkId, orionGenieBookingInformation.navigationParkId);
    }

    @Nullable
    public final String getNavigationParkId() {
        return this.navigationParkId;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    public int hashCode() {
        int iHashCode = this.orderId.hashCode() * 31;
        String str = this.navigationParkId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "OrionGenieBookingInformation(orderId=" + this.orderId + ", navigationParkId=" + this.navigationParkId + ")";
    }
}
