package com.disney.wdpro.profile_ui.utils;

import com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationHandler;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001#B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0015J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0007HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006$"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationResponse;", "Ljava/io/Serializable;", "swid", "", "status", "Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationStatus;", ResidencyVerificationHandler.HOUSEHOLD_COUNT, "", ResidencyVerificationHandler.VALIDITY_END_DATE, ResidencyVerificationHandler.ERROR_CODE, "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationStatus;ILjava/lang/String;Ljava/lang/String;)V", "getSwid", "()Ljava/lang/String;", "getStatus", "()Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationStatus;", "getHouseholdCount", "()I", "getValidityEndDate", "getErrorCode", "success", "", "error", "cancelled", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ResidencyVerificationResponse implements Serializable {

    @NotNull
    public static final String ACCESS_TOKEN_EXPIRED_ERROR = "ACCESS_TOKEN_EXPIRED_ERROR";

    @NotNull
    public static final String PAGE_LOAD_ERROR = "PAGE_LOAD_ERROR";

    @NotNull
    public static final String UNKNOWN_ERROR = "UNKNOWN_ERROR";

    @NotNull
    public static final String USER_NOT_LOGGED_IN_ERROR = "USER_NOT_LOGGED_IN_ERROR";

    @Nullable
    private final String errorCode;
    private final int householdCount;

    @NotNull
    private final ResidencyVerificationStatus status;

    @NotNull
    private final String swid;

    @Nullable
    private final String validityEndDate;

    public ResidencyVerificationResponse(@NotNull String str, @NotNull ResidencyVerificationStatus residencyVerificationStatus, int i, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(str, "swid");
        Intrinsics.checkNotNullParameter(residencyVerificationStatus, "status");
        this.swid = str;
        this.status = residencyVerificationStatus;
        this.householdCount = i;
        this.validityEndDate = str2;
        this.errorCode = str3;
    }

    public static /* synthetic */ ResidencyVerificationResponse copy$default(ResidencyVerificationResponse residencyVerificationResponse, String str, ResidencyVerificationStatus residencyVerificationStatus, int i, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = residencyVerificationResponse.swid;
        }
        if ((i2 & 2) != 0) {
            residencyVerificationStatus = residencyVerificationResponse.status;
        }
        if ((i2 & 4) != 0) {
            i = residencyVerificationResponse.householdCount;
        }
        if ((i2 & 8) != 0) {
            str2 = residencyVerificationResponse.validityEndDate;
        }
        if ((i2 & 16) != 0) {
            str3 = residencyVerificationResponse.errorCode;
        }
        String str4 = str3;
        int i3 = i;
        return residencyVerificationResponse.copy(str, residencyVerificationStatus, i3, str2, str4);
    }

    public final boolean cancelled() {
        return this.status == ResidencyVerificationStatus.CANCEL;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ResidencyVerificationStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getHouseholdCount() {
        return this.householdCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getValidityEndDate() {
        return this.validityEndDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    @NotNull
    public final ResidencyVerificationResponse copy(@NotNull String swid, @NotNull ResidencyVerificationStatus status, int householdCount, @Nullable String validityEndDate, @Nullable String errorCode) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(status, "status");
        return new ResidencyVerificationResponse(swid, status, householdCount, validityEndDate, errorCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResidencyVerificationResponse)) {
            return false;
        }
        ResidencyVerificationResponse residencyVerificationResponse = (ResidencyVerificationResponse) other;
        return Intrinsics.areEqual(this.swid, residencyVerificationResponse.swid) && this.status == residencyVerificationResponse.status && this.householdCount == residencyVerificationResponse.householdCount && Intrinsics.areEqual(this.validityEndDate, residencyVerificationResponse.validityEndDate) && Intrinsics.areEqual(this.errorCode, residencyVerificationResponse.errorCode);
    }

    public final boolean error() {
        return this.status == ResidencyVerificationStatus.ERROR;
    }

    @Nullable
    public final String getErrorCode() {
        return this.errorCode;
    }

    public final int getHouseholdCount() {
        return this.householdCount;
    }

    @NotNull
    public final ResidencyVerificationStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final String getSwid() {
        return this.swid;
    }

    @Nullable
    public final String getValidityEndDate() {
        return this.validityEndDate;
    }

    public int hashCode() {
        int iHashCode = ((((this.swid.hashCode() * 31) + this.status.hashCode()) * 31) + Integer.hashCode(this.householdCount)) * 31;
        String str = this.validityEndDate;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorCode;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean success() {
        return this.status == ResidencyVerificationStatus.SUCCESS;
    }

    @NotNull
    public String toString() {
        return "ResidencyVerificationResponse(swid=" + this.swid + ", status=" + this.status + ", householdCount=" + this.householdCount + ", validityEndDate=" + this.validityEndDate + ", errorCode=" + this.errorCode + ")";
    }
}
