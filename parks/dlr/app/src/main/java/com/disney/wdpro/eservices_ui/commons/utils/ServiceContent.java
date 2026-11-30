package com.disney.wdpro.eservices_ui.commons.utils;

import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/ServiceContent;", "", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", "userSwid", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReservationNumber", "()Ljava/lang/String;", "getUserSwid", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class ServiceContent {

    @Nullable
    private final String reservationNumber;

    @Nullable
    private final String userSwid;

    public ServiceContent(@Nullable String str, @Nullable String str2) {
        this.reservationNumber = str;
        this.userSwid = str2;
    }

    public static /* synthetic */ ServiceContent copy$default(ServiceContent serviceContent, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = serviceContent.getReservationNumber();
        }
        if ((i & 2) != 0) {
            str2 = serviceContent.getUserSwid();
        }
        return serviceContent.copy(str, str2);
    }

    @Nullable
    public final String component1() {
        return getReservationNumber();
    }

    @Nullable
    public final String component2() {
        return getUserSwid();
    }

    @NotNull
    public final ServiceContent copy(@Nullable String reservationNumber, @Nullable String userSwid) {
        return new ServiceContent(reservationNumber, userSwid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceContent)) {
            return false;
        }
        ServiceContent serviceContent = (ServiceContent) other;
        return Intrinsics.areEqual(getReservationNumber(), serviceContent.getReservationNumber()) && Intrinsics.areEqual(getUserSwid(), serviceContent.getUserSwid());
    }

    @Nullable
    public String getReservationNumber() {
        return this.reservationNumber;
    }

    @Nullable
    public String getUserSwid() {
        return this.userSwid;
    }

    public int hashCode() {
        return ((getReservationNumber() == null ? 0 : getReservationNumber().hashCode()) * 31) + (getUserSwid() != null ? getUserSwid().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ServiceContent(reservationNumber=" + getReservationNumber() + ", userSwid=" + getUserSwid() + ")";
    }
}
