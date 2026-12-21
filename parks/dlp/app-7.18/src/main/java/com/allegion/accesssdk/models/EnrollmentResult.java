package com.allegion.accesssdk.models;

import com.allegion.accesssdk.models.responses.EnrollmentResponse;
import com.allegion.accesssdk.utilities.AnalyticsConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0015\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0010\u001a\u00020\bHÆ\u0003J\t\u0010\u0011\u001a\u00020\nHÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\b\u0010\u0019\u001a\u00020\u0005H\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/allegion/accesssdk/models/EnrollmentResult;", "Ljava/io/Serializable;", "enrollmentResponse", "Lcom/allegion/accesssdk/models/responses/EnrollmentResponse;", "accessToken", "", "(Lcom/allegion/accesssdk/models/responses/EnrollmentResponse;Ljava/lang/String;)V", AnalyticsConstants.ACCOUNT_CATEGORY, "Lcom/allegion/accesssdk/models/Account;", "connectedAccount", "Lcom/allegion/accesssdk/models/ConnectedAccount;", "(Lcom/allegion/accesssdk/models/Account;Lcom/allegion/accesssdk/models/ConnectedAccount;)V", "getAccount", "()Lcom/allegion/accesssdk/models/Account;", "getConnectedAccount", "()Lcom/allegion/accesssdk/models/ConnectedAccount;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class EnrollmentResult implements Serializable {

    @NotNull
    private final Account account;

    @NotNull
    private final ConnectedAccount connectedAccount;

    public static /* synthetic */ EnrollmentResult copy$default(EnrollmentResult enrollmentResult, Account account, ConnectedAccount connectedAccount, int i, Object obj) {
        if ((i & 1) != 0) {
            account = enrollmentResult.account;
        }
        if ((i & 2) != 0) {
            connectedAccount = enrollmentResult.connectedAccount;
        }
        return enrollmentResult.copy(account, connectedAccount);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ConnectedAccount getConnectedAccount() {
        return this.connectedAccount;
    }

    @NotNull
    public final EnrollmentResult copy(@NotNull Account account, @NotNull ConnectedAccount connectedAccount) {
        Intrinsics.checkNotNullParameter(account, AnalyticsConstants.ACCOUNT_CATEGORY);
        Intrinsics.checkNotNullParameter(connectedAccount, "connectedAccount");
        return new EnrollmentResult(account, connectedAccount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnrollmentResult)) {
            return false;
        }
        EnrollmentResult enrollmentResult = (EnrollmentResult) other;
        return Intrinsics.areEqual(this.account, enrollmentResult.account) && Intrinsics.areEqual(this.connectedAccount, enrollmentResult.connectedAccount);
    }

    public int hashCode() {
        return (this.account.hashCode() * 31) + this.connectedAccount.hashCode();
    }

    public EnrollmentResult(@NotNull Account account, @NotNull ConnectedAccount connectedAccount) {
        Intrinsics.checkNotNullParameter(account, AnalyticsConstants.ACCOUNT_CATEGORY);
        Intrinsics.checkNotNullParameter(connectedAccount, "connectedAccount");
        this.account = account;
        this.connectedAccount = connectedAccount;
    }

    @NotNull
    public final Account getAccount() {
        return this.account;
    }

    @NotNull
    public final ConnectedAccount getConnectedAccount() {
        return this.connectedAccount;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnrollmentResult(@NotNull EnrollmentResponse enrollmentResponse, @NotNull String str) {
        this(new Account(enrollmentResponse.getAccount().getDeviceID(), enrollmentResponse.getAccount().getAccountID()), new ConnectedAccount(enrollmentResponse.getConnectedAccountCore(), str));
        Intrinsics.checkNotNullParameter(enrollmentResponse, "enrollmentResponse");
        Intrinsics.checkNotNullParameter(str, "accessToken");
    }

    @NotNull
    public String toString() {
        return "EnrollmentResult: account: [" + this.account + "] connectedAccount: [" + this.connectedAccount + "]";
    }
}
