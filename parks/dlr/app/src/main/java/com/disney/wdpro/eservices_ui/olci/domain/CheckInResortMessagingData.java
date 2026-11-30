package com.disney.wdpro.eservices_ui.olci.domain;

import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInResortMessagingData;", "", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "", OlciAnalyticsUtils.NOTIFICATIONS_KEY_PHONE_VALUE, "isSavedByUser", "", "isCheckInUpdatable", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "getEmail", "()Ljava/lang/String;", "getPhone", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CheckInResortMessagingData {
    public static final int $stable = 0;

    @Nullable
    private final String email;
    private final boolean isCheckInUpdatable;
    private final boolean isSavedByUser;

    @Nullable
    private final String phone;

    public CheckInResortMessagingData(@Nullable String str, @Nullable String str2, boolean z, boolean z2) {
        this.email = str;
        this.phone = str2;
        this.isSavedByUser = z;
        this.isCheckInUpdatable = z2;
    }

    public static /* synthetic */ CheckInResortMessagingData copy$default(CheckInResortMessagingData checkInResortMessagingData, String str, String str2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = checkInResortMessagingData.email;
        }
        if ((i & 2) != 0) {
            str2 = checkInResortMessagingData.phone;
        }
        if ((i & 4) != 0) {
            z = checkInResortMessagingData.isSavedByUser;
        }
        if ((i & 8) != 0) {
            z2 = checkInResortMessagingData.isCheckInUpdatable;
        }
        return checkInResortMessagingData.copy(str, str2, z, z2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSavedByUser() {
        return this.isSavedByUser;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsCheckInUpdatable() {
        return this.isCheckInUpdatable;
    }

    @NotNull
    public final CheckInResortMessagingData copy(@Nullable String email, @Nullable String phone, boolean isSavedByUser, boolean isCheckInUpdatable) {
        return new CheckInResortMessagingData(email, phone, isSavedByUser, isCheckInUpdatable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInResortMessagingData)) {
            return false;
        }
        CheckInResortMessagingData checkInResortMessagingData = (CheckInResortMessagingData) other;
        return Intrinsics.areEqual(this.email, checkInResortMessagingData.email) && Intrinsics.areEqual(this.phone, checkInResortMessagingData.phone) && this.isSavedByUser == checkInResortMessagingData.isSavedByUser && this.isCheckInUpdatable == checkInResortMessagingData.isCheckInUpdatable;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final String getPhone() {
        return this.phone;
    }

    public int hashCode() {
        String str = this.email;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.phone;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isSavedByUser)) * 31) + Boolean.hashCode(this.isCheckInUpdatable);
    }

    public final boolean isCheckInUpdatable() {
        return this.isCheckInUpdatable;
    }

    public final boolean isSavedByUser() {
        return this.isSavedByUser;
    }

    @NotNull
    public String toString() {
        return "CheckInResortMessagingData(email=" + this.email + ", phone=" + this.phone + ", isSavedByUser=" + this.isSavedByUser + ", isCheckInUpdatable=" + this.isCheckInUpdatable + ")";
    }
}
