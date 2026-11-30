package com.salesforce.android.smi.network.api.auth;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/salesforce/android/smi/network/api/auth/UserVerificationToken;", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationTokenRequest;", "userVerificationType", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationToken$UserVerificationType;", "customerIdentityToken", "", "lastEventId", "<init>", "(Lcom/salesforce/android/smi/network/api/auth/UserVerificationToken$UserVerificationType;Ljava/lang/String;Ljava/lang/String;)V", "getUserVerificationType", "()Lcom/salesforce/android/smi/network/api/auth/UserVerificationToken$UserVerificationType;", "getCustomerIdentityToken", "()Ljava/lang/String;", "getLastEventId", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "UserVerificationType", "Factory", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserVerificationToken implements UserVerificationTokenRequest {

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String customerIdentityToken;

    @NotNull
    private final String lastEventId;

    @NotNull
    private final UserVerificationType userVerificationType;

    /* JADX INFO: renamed from: com.salesforce.android.smi.network.api.auth.UserVerificationToken$Factory, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/salesforce/android/smi/network/api/auth/UserVerificationToken$Factory;", "", "<init>", "()V", "externalToken", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationToken;", "token", "", "passthroughToken", "lastEventId", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ UserVerificationToken passthroughToken$default(Companion companion, String str, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = "0";
            }
            return companion.passthroughToken(str, str2);
        }

        @NotNull
        public final UserVerificationToken externalToken(@NotNull String token) {
            Intrinsics.checkNotNullParameter(token, "token");
            return new UserVerificationToken(UserVerificationType.JWT, token, null, 4, null);
        }

        @NotNull
        public final UserVerificationToken passthroughToken(@NotNull String token, @NotNull String lastEventId) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(lastEventId, "lastEventId");
            return new UserVerificationToken(UserVerificationType.Passthrough, token, lastEventId);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/network/api/auth/UserVerificationToken$UserVerificationType;", "", "<init>", "(Ljava/lang/String;I)V", "JWT", "Passthrough", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum UserVerificationType {
        JWT,
        Passthrough;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<UserVerificationType> getEntries() {
            return $ENTRIES;
        }
    }

    public UserVerificationToken(@NotNull UserVerificationType userVerificationType, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(userVerificationType, "userVerificationType");
        Intrinsics.checkNotNullParameter(str, "customerIdentityToken");
        Intrinsics.checkNotNullParameter(str2, "lastEventId");
        this.userVerificationType = userVerificationType;
        this.customerIdentityToken = str;
        this.lastEventId = str2;
    }

    public static /* synthetic */ UserVerificationToken copy$default(UserVerificationToken userVerificationToken, UserVerificationType userVerificationType, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            userVerificationType = userVerificationToken.userVerificationType;
        }
        if ((i & 2) != 0) {
            str = userVerificationToken.customerIdentityToken;
        }
        if ((i & 4) != 0) {
            str2 = userVerificationToken.lastEventId;
        }
        return userVerificationToken.copy(userVerificationType, str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UserVerificationType getUserVerificationType() {
        return this.userVerificationType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCustomerIdentityToken() {
        return this.customerIdentityToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLastEventId() {
        return this.lastEventId;
    }

    @NotNull
    public final UserVerificationToken copy(@NotNull UserVerificationType userVerificationType, @NotNull String customerIdentityToken, @NotNull String lastEventId) {
        Intrinsics.checkNotNullParameter(userVerificationType, "userVerificationType");
        Intrinsics.checkNotNullParameter(customerIdentityToken, "customerIdentityToken");
        Intrinsics.checkNotNullParameter(lastEventId, "lastEventId");
        return new UserVerificationToken(userVerificationType, customerIdentityToken, lastEventId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserVerificationToken)) {
            return false;
        }
        UserVerificationToken userVerificationToken = (UserVerificationToken) other;
        return this.userVerificationType == userVerificationToken.userVerificationType && Intrinsics.areEqual(this.customerIdentityToken, userVerificationToken.customerIdentityToken) && Intrinsics.areEqual(this.lastEventId, userVerificationToken.lastEventId);
    }

    @Override // com.salesforce.android.smi.network.api.auth.UserVerificationTokenRequest
    @NotNull
    public String getCustomerIdentityToken() {
        return this.customerIdentityToken;
    }

    @NotNull
    public final String getLastEventId() {
        return this.lastEventId;
    }

    @Override // com.salesforce.android.smi.network.api.auth.UserVerificationTokenRequest
    @NotNull
    public UserVerificationType getUserVerificationType() {
        return this.userVerificationType;
    }

    public int hashCode() {
        return (((this.userVerificationType.hashCode() * 31) + this.customerIdentityToken.hashCode()) * 31) + this.lastEventId.hashCode();
    }

    @NotNull
    public String toString() {
        return "UserVerificationToken(userVerificationType=" + this.userVerificationType + ", customerIdentityToken=" + this.customerIdentityToken + ", lastEventId=" + this.lastEventId + ")";
    }

    public /* synthetic */ UserVerificationToken(UserVerificationType userVerificationType, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(userVerificationType, str, (i & 4) != 0 ? "0" : str2);
    }
}
