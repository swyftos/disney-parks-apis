package com.allegion.accesssdk.models.responses;

import com.allegion.accesssdk.models.Account;
import com.allegion.accesssdk.models.ConnectedAccountCore;
import com.allegion.accesssdk.utilities.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/allegion/accesssdk/models/responses/EnrollmentResponse;", "", AnalyticsConstants.ACCOUNT_CATEGORY, "Lcom/allegion/accesssdk/models/Account;", "connectedAccountCore", "Lcom/allegion/accesssdk/models/ConnectedAccountCore;", "(Lcom/allegion/accesssdk/models/Account;Lcom/allegion/accesssdk/models/ConnectedAccountCore;)V", "getAccount", "()Lcom/allegion/accesssdk/models/Account;", "getConnectedAccountCore", "()Lcom/allegion/accesssdk/models/ConnectedAccountCore;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class EnrollmentResponse {

    @NotNull
    private final Account account;

    @NotNull
    private final ConnectedAccountCore connectedAccountCore;

    public static /* synthetic */ EnrollmentResponse copy$default(EnrollmentResponse enrollmentResponse, Account account, ConnectedAccountCore connectedAccountCore, int i, Object obj) {
        if ((i & 1) != 0) {
            account = enrollmentResponse.account;
        }
        if ((i & 2) != 0) {
            connectedAccountCore = enrollmentResponse.connectedAccountCore;
        }
        return enrollmentResponse.copy(account, connectedAccountCore);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ConnectedAccountCore getConnectedAccountCore() {
        return this.connectedAccountCore;
    }

    @NotNull
    public final EnrollmentResponse copy(@NotNull Account account, @NotNull ConnectedAccountCore connectedAccountCore) {
        Intrinsics.checkNotNullParameter(account, AnalyticsConstants.ACCOUNT_CATEGORY);
        Intrinsics.checkNotNullParameter(connectedAccountCore, "connectedAccountCore");
        return new EnrollmentResponse(account, connectedAccountCore);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnrollmentResponse)) {
            return false;
        }
        EnrollmentResponse enrollmentResponse = (EnrollmentResponse) other;
        return Intrinsics.areEqual(this.account, enrollmentResponse.account) && Intrinsics.areEqual(this.connectedAccountCore, enrollmentResponse.connectedAccountCore);
    }

    public int hashCode() {
        return (this.account.hashCode() * 31) + this.connectedAccountCore.hashCode();
    }

    public EnrollmentResponse(@NotNull Account account, @NotNull ConnectedAccountCore connectedAccountCore) {
        Intrinsics.checkNotNullParameter(account, AnalyticsConstants.ACCOUNT_CATEGORY);
        Intrinsics.checkNotNullParameter(connectedAccountCore, "connectedAccountCore");
        this.account = account;
        this.connectedAccountCore = connectedAccountCore;
    }

    @NotNull
    public final Account getAccount() {
        return this.account;
    }

    @NotNull
    public final ConnectedAccountCore getConnectedAccountCore() {
        return this.connectedAccountCore;
    }

    @NotNull
    public String toString() {
        return "EnrollmentResponse: account:[" + this.account + "] connectedAccountCore:[" + this.connectedAccountCore + "]";
    }
}
