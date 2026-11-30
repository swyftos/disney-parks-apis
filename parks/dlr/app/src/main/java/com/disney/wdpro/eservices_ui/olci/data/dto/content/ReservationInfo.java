package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationInfo;", "", "title", "", "adultsLabel", "childrenLabel", "adultLabel", "childLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getAdultsLabel", "getChildrenLabel", "getAdultLabel", "getChildLabel", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ReservationInfo {
    public static final int $stable = 0;

    @Nullable
    private final String adultLabel;

    @Nullable
    private final String adultsLabel;

    @Nullable
    private final String childLabel;

    @Nullable
    private final String childrenLabel;

    @Nullable
    private final String title;

    public ReservationInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.title = str;
        this.adultsLabel = str2;
        this.childrenLabel = str3;
        this.adultLabel = str4;
        this.childLabel = str5;
    }

    public static /* synthetic */ ReservationInfo copy$default(ReservationInfo reservationInfo, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = reservationInfo.title;
        }
        if ((i & 2) != 0) {
            str2 = reservationInfo.adultsLabel;
        }
        if ((i & 4) != 0) {
            str3 = reservationInfo.childrenLabel;
        }
        if ((i & 8) != 0) {
            str4 = reservationInfo.adultLabel;
        }
        if ((i & 16) != 0) {
            str5 = reservationInfo.childLabel;
        }
        String str6 = str5;
        String str7 = str3;
        return reservationInfo.copy(str, str2, str7, str4, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAdultsLabel() {
        return this.adultsLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChildrenLabel() {
        return this.childrenLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAdultLabel() {
        return this.adultLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getChildLabel() {
        return this.childLabel;
    }

    @NotNull
    public final ReservationInfo copy(@Nullable String title, @Nullable String adultsLabel, @Nullable String childrenLabel, @Nullable String adultLabel, @Nullable String childLabel) {
        return new ReservationInfo(title, adultsLabel, childrenLabel, adultLabel, childLabel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReservationInfo)) {
            return false;
        }
        ReservationInfo reservationInfo = (ReservationInfo) other;
        return Intrinsics.areEqual(this.title, reservationInfo.title) && Intrinsics.areEqual(this.adultsLabel, reservationInfo.adultsLabel) && Intrinsics.areEqual(this.childrenLabel, reservationInfo.childrenLabel) && Intrinsics.areEqual(this.adultLabel, reservationInfo.adultLabel) && Intrinsics.areEqual(this.childLabel, reservationInfo.childLabel);
    }

    @Nullable
    public final String getAdultLabel() {
        return this.adultLabel;
    }

    @Nullable
    public final String getAdultsLabel() {
        return this.adultsLabel;
    }

    @Nullable
    public final String getChildLabel() {
        return this.childLabel;
    }

    @Nullable
    public final String getChildrenLabel() {
        return this.childrenLabel;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.adultsLabel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.childrenLabel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.adultLabel;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.childLabel;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReservationInfo(title=" + this.title + ", adultsLabel=" + this.adultsLabel + ", childrenLabel=" + this.childrenLabel + ", adultLabel=" + this.adultLabel + ", childLabel=" + this.childLabel + ")";
    }
}
