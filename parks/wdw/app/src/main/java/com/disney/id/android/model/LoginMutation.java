package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.biometrics.IdentityBiometricSupport;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/model/LoginMutation;", C4Constants.LogDomain.DEFAULT, "input", "Lcom/disney/id/android/model/LoginInput;", "<init>", "(Lcom/disney/id/android/model/LoginInput;)V", "getInput", "()Lcom/disney/id/android/model/LoginInput;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class LoginMutation {

    @NotNull
    private static final String LOGIN_MUTATION = "mutation login($input: LoginInput!) {\n  login(input: $input) {\n    user {\n      keys {\n        identityId\n        swid\n      }\n      identity {\n        id\n        swid\n        email\n        username\n        mobilePhoneNumber {\n          internationalPrefix\n          countryCode\n          number\n          verified\n          created\n          lastModified\n          source\n        }\n      }\n      oneIDGuest {\n        profile {\n          swid\n          username\n          countryCodeDetected\n          region\n          ageBand\n          emailVerified\n          firstName\n        }\n        displayName {\n          namespace\n          displayName\n          proposedDisplayName\n          proposedStatus\n          moderationStatusDate\n        }\n        marketing {\n          code\n          subscribed\n          textID\n        }\n        entitlements {\n          digitalAssetName\n          digitalAssetSourceName\n          productId\n          assetId\n          effectiveDate\n          expirationDate\n          policyType\n        }\n        s2\n        etag\n        payload\n      }\n      assignments {\n        featureId\n        variantId\n        version\n        type\n      }\n    }\n    tokens {\n      idToken\n    }\n    oneIDToken {\n      access_token\n      refresh_token\n      swid\n      ttl\n      refresh_ttl\n      scope\n      sso\n      id_token\n      authenticator\n      loginValue\n      high_trust_expires_in\n      initial_grant_in_chain_time\n      client_id\n      sessionTransferKey\n      exp\n      iat\n      refresh_exp\n      high_trust_exp\n    }\n  }\n}";

    @SerializedName("input")
    @NotNull
    private final LoginInput input;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/id/android/model/LoginMutation$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "LOGIN_MUTATION", C4Constants.LogDomain.DEFAULT, "build", "Lcom/disney/id/android/model/GraphMutation;", "Lcom/disney/id/android/model/LoginMutation;", IdentityBiometricSupport.LOGIN_VALUE, "password", "metadata", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GraphMutation build$default(Companion companion, String str, String str2, Map map, int i, Object obj) {
            if ((i & 4) != 0) {
                map = null;
            }
            return companion.build(str, str2, map);
        }

        @NotNull
        public final GraphMutation<LoginMutation> build(@NotNull String loginValue, @NotNull String password, @Nullable Map<String, Boolean> metadata) {
            Intrinsics.checkNotNullParameter(loginValue, IdentityBiometricSupport.LOGIN_VALUE);
            Intrinsics.checkNotNullParameter(password, "password");
            return new GraphMutation<>(LoginMutation.LOGIN_MUTATION, new LoginMutation(new LoginInput(loginValue, password, metadata)));
        }

        private Companion() {
        }
    }

    public LoginMutation(@NotNull LoginInput loginInput) {
        Intrinsics.checkNotNullParameter(loginInput, "input");
        this.input = loginInput;
    }

    public static /* synthetic */ LoginMutation copy$default(LoginMutation loginMutation, LoginInput loginInput, int i, Object obj) {
        if ((i & 1) != 0) {
            loginInput = loginMutation.input;
        }
        return loginMutation.copy(loginInput);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LoginInput getInput() {
        return this.input;
    }

    @NotNull
    public final LoginMutation copy(@NotNull LoginInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new LoginMutation(input);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LoginMutation) && Intrinsics.areEqual(this.input, ((LoginMutation) other).input);
    }

    @NotNull
    public final LoginInput getInput() {
        return this.input;
    }

    public int hashCode() {
        return this.input.hashCode();
    }

    @NotNull
    public String toString() {
        return "LoginMutation(input=" + this.input + ")";
    }
}
