package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/model/UpdateGuestMutation;", C4Constants.LogDomain.DEFAULT, "input", "Lcom/disney/id/android/model/UpdateGuestInput;", "<init>", "(Lcom/disney/id/android/model/UpdateGuestInput;)V", "getInput", "()Lcom/disney/id/android/model/UpdateGuestInput;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class UpdateGuestMutation {

    @NotNull
    private static final String UPDATE_GUEST_MUTATION = "mutation updateUserBySwid($input: UpdateUserBySwidInput!) {\n          updateUserBySwid(input: $input) {\n            user {\n              oneIDGuest {\n                profile {\n                  swid\n                  referenceId\n                  testProfileFlag\n                  username\n                  prefix\n                  firstName\n                  middleName\n                  lastName\n                  suffix\n                  languagePreference\n                  region\n                  email\n                  parentEmail\n                  dateOfBirth\n                  gender\n                  ageBand\n                  ageBandAssumed\n                  countryCodeDetected\n                  emailVerified\n                  parentEmailVerified\n                  registrationDate\n                  dateLastModified\n                  linkedAccountsAvailable\n                  status\n                  addresses {\n                    addressGuid\n                    type\n                    line1\n                    line2\n                    line3\n                    city\n                    stateProvince\n                    postalCode\n                    country\n                    preferred\n                    dateCreated\n                    dateLastModified\n                  }\n                  phones {\n                    phoneGuid\n                    type\n                    number\n                    internationalPrefix\n                    extension\n                    preferred\n                    dateCreated\n                    dateLastModified\n                    countryCode\n                    verified\n                  }\n                  pronunciationName\n                }\n                linkedAccounts {\n                  swid\n                  isNRT\n                  isPrimaryDID\n                  username\n                  email\n                  parentEmail\n                  dateRegistered\n                  dateLastLogin\n                  registeredAffiliate\n                  loginDomains\n                  status\n                }\n                displayName {\n                  namespace\n                  displayName\n                  proposedDisplayName\n                  proposedStatus\n                  moderationStatusDate\n                }\n                geolocation {\n                  ip\n                  continentAlpha2\n                  countryAlpha2\n                  regionAlpha2\n                  latitude\n                  longitude\n                  usedFallback\n                }\n                marketing {\n                  code\n                  subscribed\n                  textID\n                }\n                entitlements {\n                  digitalAssetName\n                  digitalAssetSourceName\n                  productId\n                  assetId\n                  effectiveDate\n                  expirationDate\n                  policyType\n                }\n                s2\n                etag\n                payload\n              }\n            }\n          }\n        }";

    @SerializedName("input")
    @NotNull
    private final UpdateGuestInput input;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/id/android/model/UpdateGuestMutation$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "UPDATE_GUEST_MUTATION", C4Constants.LogDomain.DEFAULT, "build", "Lcom/disney/id/android/model/GraphMutation;", "Lcom/disney/id/android/model/UpdateGuestMutation;", "swid", "updateGuestRequest", "Lcom/disney/id/android/model/UpdateGuestRequest;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final GraphMutation<UpdateGuestMutation> build(@NotNull String swid, @NotNull UpdateGuestRequest updateGuestRequest) {
            Intrinsics.checkNotNullParameter(swid, "swid");
            Intrinsics.checkNotNullParameter(updateGuestRequest, "updateGuestRequest");
            return new GraphMutation<>(UpdateGuestMutation.UPDATE_GUEST_MUTATION, new UpdateGuestMutation(new UpdateGuestInput(swid, updateGuestRequest)));
        }

        private Companion() {
        }
    }

    public UpdateGuestMutation(@NotNull UpdateGuestInput updateGuestInput) {
        Intrinsics.checkNotNullParameter(updateGuestInput, "input");
        this.input = updateGuestInput;
    }

    public static /* synthetic */ UpdateGuestMutation copy$default(UpdateGuestMutation updateGuestMutation, UpdateGuestInput updateGuestInput, int i, Object obj) {
        if ((i & 1) != 0) {
            updateGuestInput = updateGuestMutation.input;
        }
        return updateGuestMutation.copy(updateGuestInput);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UpdateGuestInput getInput() {
        return this.input;
    }

    @NotNull
    public final UpdateGuestMutation copy(@NotNull UpdateGuestInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new UpdateGuestMutation(input);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UpdateGuestMutation) && Intrinsics.areEqual(this.input, ((UpdateGuestMutation) other).input);
    }

    @NotNull
    public final UpdateGuestInput getInput() {
        return this.input;
    }

    public int hashCode() {
        return this.input.hashCode();
    }

    @NotNull
    public String toString() {
        return "UpdateGuestMutation(input=" + this.input + ")";
    }
}
