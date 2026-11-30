package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/model/ExchangeLegacyTokenMutation;", C4Constants.LogDomain.DEFAULT, "input", "Lcom/disney/id/android/model/ExchangeLegacyTokenInput;", "<init>", "(Lcom/disney/id/android/model/ExchangeLegacyTokenInput;)V", "getInput", "()Lcom/disney/id/android/model/ExchangeLegacyTokenInput;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ExchangeLegacyTokenMutation {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String EXCHANGE_LEGACY_TOKEN_MUTATION = "mutation exchangeLegacyToken($input: ExchangeLegacyTokenInput!) {\n          exchangeLegacyToken(input: $input) {\n            token {\n              access_token\n                expires_in\n              refresh_token\n              refresh_expires_in\n              id_token\n              token_type\n              issued_token_type\n              scope\n              profile {\n                sub\n                aud\n                iss\n                exp\n                iat\n                sid\n              }\n            }\n          }\n        }";

    @SerializedName("input")
    @NotNull
    private final ExchangeLegacyTokenInput input;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/id/android/model/ExchangeLegacyTokenMutation$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "EXCHANGE_LEGACY_TOKEN_MUTATION", C4Constants.LogDomain.DEFAULT, "build", "Lcom/disney/id/android/model/GraphMutation;", "Lcom/disney/id/android/model/ExchangeLegacyTokenMutation;", "swid", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final GraphMutation<ExchangeLegacyTokenMutation> build(@NotNull String swid, @NotNull String refreshToken) {
            Intrinsics.checkNotNullParameter(swid, "swid");
            Intrinsics.checkNotNullParameter(refreshToken, UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY);
            return new GraphMutation<>(ExchangeLegacyTokenMutation.EXCHANGE_LEGACY_TOKEN_MUTATION, new ExchangeLegacyTokenMutation(new ExchangeLegacyTokenInput(swid, refreshToken)));
        }

        private Companion() {
        }
    }

    public ExchangeLegacyTokenMutation(@NotNull ExchangeLegacyTokenInput exchangeLegacyTokenInput) {
        Intrinsics.checkNotNullParameter(exchangeLegacyTokenInput, "input");
        this.input = exchangeLegacyTokenInput;
    }

    public static /* synthetic */ ExchangeLegacyTokenMutation copy$default(ExchangeLegacyTokenMutation exchangeLegacyTokenMutation, ExchangeLegacyTokenInput exchangeLegacyTokenInput, int i, Object obj) {
        if ((i & 1) != 0) {
            exchangeLegacyTokenInput = exchangeLegacyTokenMutation.input;
        }
        return exchangeLegacyTokenMutation.copy(exchangeLegacyTokenInput);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExchangeLegacyTokenInput getInput() {
        return this.input;
    }

    @NotNull
    public final ExchangeLegacyTokenMutation copy(@NotNull ExchangeLegacyTokenInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new ExchangeLegacyTokenMutation(input);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ExchangeLegacyTokenMutation) && Intrinsics.areEqual(this.input, ((ExchangeLegacyTokenMutation) other).input);
    }

    @NotNull
    public final ExchangeLegacyTokenInput getInput() {
        return this.input;
    }

    public int hashCode() {
        return this.input.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExchangeLegacyTokenMutation(input=" + this.input + ")";
    }
}
