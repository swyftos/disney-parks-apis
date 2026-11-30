package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/model/RegisterMutation;", C4Constants.LogDomain.DEFAULT, "input", "Lcom/disney/id/android/model/RegisterInput;", "<init>", "(Lcom/disney/id/android/model/RegisterInput;)V", "getInput", "()Lcom/disney/id/android/model/RegisterInput;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RegisterMutation {

    @NotNull
    private static final String REGISTER_MUTATION = "mutation register($input: RegisterInput!) {\n  register(input: $input) {\n    user {\n      keys {\n        identityId\n        swid\n      }\n      identity {\n        id\n        swid\n        email\n        username\n      }\n      oneIDGuest {\n        profile {\n          swid\n          username\n          countryCodeDetected\n          region\n          ageBand\n          emailVerified\n          firstName\n        }\n        displayName {\n          namespace\n          displayName\n          proposedDisplayName\n          proposedStatus\n          moderationStatusDate\n        }\n        marketing {\n          code\n          subscribed\n          textID\n        }\n        entitlements {\n          digitalAssetName\n          digitalAssetSourceName\n          productId\n          assetId\n          effectiveDate\n          expirationDate\n          policyType\n        }\n        s2\n        etag\n        payload\n      }\n      assignments {\n        featureId\n        variantId\n        version\n        type\n      }\n    }\n    tokens {\n      idToken\n    }\n    oneIDToken {\n      access_token\n      refresh_token\n      swid\n      ttl\n      refresh_ttl\n      scope\n      sso\n      id_token\n      authenticator\n      loginValue\n      high_trust_expires_in\n      initial_grant_in_chain_time\n      client_id\n      sessionTransferKey\n      exp\n      iat\n      refresh_exp\n      high_trust_exp\n    }\n  }\n}";

    @SerializedName("input")
    @NotNull
    private final RegisterInput input;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J_\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/model/RegisterMutation$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "REGISTER_MUTATION", C4Constants.LogDomain.DEFAULT, "build", "Lcom/disney/id/android/model/GraphMutation;", "Lcom/disney/id/android/model/RegisterMutation;", SensitiveDataObfuscator.SharedKeys.EMAIL, "password", "legalAssertions", C4Constants.LogDomain.DEFAULT, "marketing", "Lcom/disney/id/android/model/RegisterMarketingInput;", "profile", "Lcom/disney/id/android/model/RegisterProfileInput;", "autogenerateUsername", C4Constants.LogDomain.DEFAULT, "metadata", "Lcom/disney/id/android/model/RegisterMetadataInput;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/id/android/model/RegisterProfileInput;Ljava/lang/Boolean;Lcom/disney/id/android/model/RegisterMetadataInput;)Lcom/disney/id/android/model/GraphMutation;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final GraphMutation<RegisterMutation> build(@NotNull String email, @NotNull String password, @Nullable List<String> legalAssertions, @Nullable List<RegisterMarketingInput> marketing, @Nullable RegisterProfileInput profile, @Nullable Boolean autogenerateUsername, @Nullable RegisterMetadataInput metadata) {
            Intrinsics.checkNotNullParameter(email, SensitiveDataObfuscator.SharedKeys.EMAIL);
            Intrinsics.checkNotNullParameter(password, "password");
            return new GraphMutation<>(RegisterMutation.REGISTER_MUTATION, new RegisterMutation(new RegisterInput(email, password, legalAssertions, marketing, profile, autogenerateUsername, metadata)));
        }

        private Companion() {
        }
    }

    public RegisterMutation(@NotNull RegisterInput registerInput) {
        Intrinsics.checkNotNullParameter(registerInput, "input");
        this.input = registerInput;
    }

    public static /* synthetic */ RegisterMutation copy$default(RegisterMutation registerMutation, RegisterInput registerInput, int i, Object obj) {
        if ((i & 1) != 0) {
            registerInput = registerMutation.input;
        }
        return registerMutation.copy(registerInput);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RegisterInput getInput() {
        return this.input;
    }

    @NotNull
    public final RegisterMutation copy(@NotNull RegisterInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new RegisterMutation(input);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RegisterMutation) && Intrinsics.areEqual(this.input, ((RegisterMutation) other).input);
    }

    @NotNull
    public final RegisterInput getInput() {
        return this.input;
    }

    public int hashCode() {
        return this.input.hashCode();
    }

    @NotNull
    public String toString() {
        return "RegisterMutation(input=" + this.input + ")";
    }
}
