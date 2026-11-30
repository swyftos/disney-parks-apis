package com.disney.wdpro.eservices_ui.olci.domain;

import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInArguments;", "", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", "sourceCheckIn", "localeAsString", "pageKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReservationNumber", "()Ljava/lang/String;", "getSourceCheckIn", "getLocaleAsString", "getPageKey", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CheckInArguments {
    public static final int $stable = 0;

    @NotNull
    private final String localeAsString;

    @Nullable
    private final String pageKey;

    @Nullable
    private final String reservationNumber;

    @Nullable
    private final String sourceCheckIn;

    public CheckInArguments(@Nullable String str, @Nullable String str2, @NotNull String str3, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str3, "localeAsString");
        this.reservationNumber = str;
        this.sourceCheckIn = str2;
        this.localeAsString = str3;
        this.pageKey = str4;
    }

    public static /* synthetic */ CheckInArguments copy$default(CheckInArguments checkInArguments, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = checkInArguments.reservationNumber;
        }
        if ((i & 2) != 0) {
            str2 = checkInArguments.sourceCheckIn;
        }
        if ((i & 4) != 0) {
            str3 = checkInArguments.localeAsString;
        }
        if ((i & 8) != 0) {
            str4 = checkInArguments.pageKey;
        }
        return checkInArguments.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReservationNumber() {
        return this.reservationNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSourceCheckIn() {
        return this.sourceCheckIn;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocaleAsString() {
        return this.localeAsString;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPageKey() {
        return this.pageKey;
    }

    @NotNull
    public final CheckInArguments copy(@Nullable String reservationNumber, @Nullable String sourceCheckIn, @NotNull String localeAsString, @Nullable String pageKey) {
        Intrinsics.checkNotNullParameter(localeAsString, "localeAsString");
        return new CheckInArguments(reservationNumber, sourceCheckIn, localeAsString, pageKey);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInArguments)) {
            return false;
        }
        CheckInArguments checkInArguments = (CheckInArguments) other;
        return Intrinsics.areEqual(this.reservationNumber, checkInArguments.reservationNumber) && Intrinsics.areEqual(this.sourceCheckIn, checkInArguments.sourceCheckIn) && Intrinsics.areEqual(this.localeAsString, checkInArguments.localeAsString) && Intrinsics.areEqual(this.pageKey, checkInArguments.pageKey);
    }

    @NotNull
    public final String getLocaleAsString() {
        return this.localeAsString;
    }

    @Nullable
    public final String getPageKey() {
        return this.pageKey;
    }

    @Nullable
    public final String getReservationNumber() {
        return this.reservationNumber;
    }

    @Nullable
    public final String getSourceCheckIn() {
        return this.sourceCheckIn;
    }

    public int hashCode() {
        String str = this.reservationNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sourceCheckIn;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.localeAsString.hashCode()) * 31;
        String str3 = this.pageKey;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckInArguments(reservationNumber=" + this.reservationNumber + ", sourceCheckIn=" + this.sourceCheckIn + ", localeAsString=" + this.localeAsString + ", pageKey=" + this.pageKey + ")";
    }
}
