package com.disney.wdpro.eservices_ui.olci.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003JC\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInAddress;", "", "cardTitle", "", "firstLine", "secondLine", "thirdLine", "isAddressComplete", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getCardTitle", "()Ljava/lang/String;", "getFirstLine", "getSecondLine", "getThirdLine", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CheckInAddress {
    public static final int $stable = 0;

    @Nullable
    private final String cardTitle;

    @Nullable
    private final String firstLine;
    private final boolean isAddressComplete;

    @Nullable
    private final String secondLine;

    @Nullable
    private final String thirdLine;

    public CheckInAddress(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, boolean z) {
        this.cardTitle = str;
        this.firstLine = str2;
        this.secondLine = str3;
        this.thirdLine = str4;
        this.isAddressComplete = z;
    }

    public static /* synthetic */ CheckInAddress copy$default(CheckInAddress checkInAddress, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = checkInAddress.cardTitle;
        }
        if ((i & 2) != 0) {
            str2 = checkInAddress.firstLine;
        }
        if ((i & 4) != 0) {
            str3 = checkInAddress.secondLine;
        }
        if ((i & 8) != 0) {
            str4 = checkInAddress.thirdLine;
        }
        if ((i & 16) != 0) {
            z = checkInAddress.isAddressComplete;
        }
        boolean z2 = z;
        String str5 = str3;
        return checkInAddress.copy(str, str2, str5, str4, z2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCardTitle() {
        return this.cardTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFirstLine() {
        return this.firstLine;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSecondLine() {
        return this.secondLine;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getThirdLine() {
        return this.thirdLine;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsAddressComplete() {
        return this.isAddressComplete;
    }

    @NotNull
    public final CheckInAddress copy(@Nullable String cardTitle, @Nullable String firstLine, @Nullable String secondLine, @Nullable String thirdLine, boolean isAddressComplete) {
        return new CheckInAddress(cardTitle, firstLine, secondLine, thirdLine, isAddressComplete);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInAddress)) {
            return false;
        }
        CheckInAddress checkInAddress = (CheckInAddress) other;
        return Intrinsics.areEqual(this.cardTitle, checkInAddress.cardTitle) && Intrinsics.areEqual(this.firstLine, checkInAddress.firstLine) && Intrinsics.areEqual(this.secondLine, checkInAddress.secondLine) && Intrinsics.areEqual(this.thirdLine, checkInAddress.thirdLine) && this.isAddressComplete == checkInAddress.isAddressComplete;
    }

    @Nullable
    public final String getCardTitle() {
        return this.cardTitle;
    }

    @Nullable
    public final String getFirstLine() {
        return this.firstLine;
    }

    @Nullable
    public final String getSecondLine() {
        return this.secondLine;
    }

    @Nullable
    public final String getThirdLine() {
        return this.thirdLine;
    }

    public int hashCode() {
        String str = this.cardTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.firstLine;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.secondLine;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.thirdLine;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.isAddressComplete);
    }

    public final boolean isAddressComplete() {
        return this.isAddressComplete;
    }

    @NotNull
    public String toString() {
        return "CheckInAddress(cardTitle=" + this.cardTitle + ", firstLine=" + this.firstLine + ", secondLine=" + this.secondLine + ", thirdLine=" + this.thirdLine + ", isAddressComplete=" + this.isAddressComplete + ")";
    }
}
