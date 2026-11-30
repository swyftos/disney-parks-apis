package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010$\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jj\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/disney/id/android/model/RegisterInput;", C4Constants.LogDomain.DEFAULT, SensitiveDataObfuscator.SharedKeys.EMAIL, C4Constants.LogDomain.DEFAULT, "password", "legalAssertions", C4Constants.LogDomain.DEFAULT, "marketing", "Lcom/disney/id/android/model/RegisterMarketingInput;", "profile", "Lcom/disney/id/android/model/RegisterProfileInput;", "autogenerateUsername", C4Constants.LogDomain.DEFAULT, "metadata", "Lcom/disney/id/android/model/RegisterMetadataInput;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/id/android/model/RegisterProfileInput;Ljava/lang/Boolean;Lcom/disney/id/android/model/RegisterMetadataInput;)V", "getEmail", "()Ljava/lang/String;", "getPassword", "getLegalAssertions", "()Ljava/util/List;", "getMarketing", "getProfile", "()Lcom/disney/id/android/model/RegisterProfileInput;", "getAutogenerateUsername", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMetadata", "()Lcom/disney/id/android/model/RegisterMetadataInput;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/id/android/model/RegisterProfileInput;Ljava/lang/Boolean;Lcom/disney/id/android/model/RegisterMetadataInput;)Lcom/disney/id/android/model/RegisterInput;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RegisterInput {
    public static final int $stable = 8;

    @SerializedName("autogenerateUsername")
    @Nullable
    private final Boolean autogenerateUsername;

    @SerializedName(SensitiveDataObfuscator.SharedKeys.EMAIL)
    @NotNull
    private final String email;

    @SerializedName("legalAssertions")
    @Nullable
    private final List<String> legalAssertions;

    @SerializedName("marketing")
    @Nullable
    private final List<RegisterMarketingInput> marketing;

    @SerializedName("metadata")
    @Nullable
    private final RegisterMetadataInput metadata;

    @SerializedName("password")
    @NotNull
    private final String password;

    @SerializedName("profile")
    @Nullable
    private final RegisterProfileInput profile;

    public RegisterInput(@NotNull String str, @NotNull String str2, @Nullable List<String> list, @Nullable List<RegisterMarketingInput> list2, @Nullable RegisterProfileInput registerProfileInput, @Nullable Boolean bool, @Nullable RegisterMetadataInput registerMetadataInput) {
        Intrinsics.checkNotNullParameter(str, SensitiveDataObfuscator.SharedKeys.EMAIL);
        Intrinsics.checkNotNullParameter(str2, "password");
        this.email = str;
        this.password = str2;
        this.legalAssertions = list;
        this.marketing = list2;
        this.profile = registerProfileInput;
        this.autogenerateUsername = bool;
        this.metadata = registerMetadataInput;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RegisterInput copy$default(RegisterInput registerInput, String str, String str2, List list, List list2, RegisterProfileInput registerProfileInput, Boolean bool, RegisterMetadataInput registerMetadataInput, int i, Object obj) {
        if ((i & 1) != 0) {
            str = registerInput.email;
        }
        if ((i & 2) != 0) {
            str2 = registerInput.password;
        }
        if ((i & 4) != 0) {
            list = registerInput.legalAssertions;
        }
        if ((i & 8) != 0) {
            list2 = registerInput.marketing;
        }
        if ((i & 16) != 0) {
            registerProfileInput = registerInput.profile;
        }
        if ((i & 32) != 0) {
            bool = registerInput.autogenerateUsername;
        }
        if ((i & 64) != 0) {
            registerMetadataInput = registerInput.metadata;
        }
        Boolean bool2 = bool;
        RegisterMetadataInput registerMetadataInput2 = registerMetadataInput;
        RegisterProfileInput registerProfileInput2 = registerProfileInput;
        List list3 = list;
        return registerInput.copy(str, str2, list3, list2, registerProfileInput2, bool2, registerMetadataInput2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    @Nullable
    public final List<String> component3() {
        return this.legalAssertions;
    }

    @Nullable
    public final List<RegisterMarketingInput> component4() {
        return this.marketing;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RegisterProfileInput getProfile() {
        return this.profile;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getAutogenerateUsername() {
        return this.autogenerateUsername;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final RegisterMetadataInput getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final RegisterInput copy(@NotNull String email, @NotNull String password, @Nullable List<String> legalAssertions, @Nullable List<RegisterMarketingInput> marketing, @Nullable RegisterProfileInput profile, @Nullable Boolean autogenerateUsername, @Nullable RegisterMetadataInput metadata) {
        Intrinsics.checkNotNullParameter(email, SensitiveDataObfuscator.SharedKeys.EMAIL);
        Intrinsics.checkNotNullParameter(password, "password");
        return new RegisterInput(email, password, legalAssertions, marketing, profile, autogenerateUsername, metadata);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterInput)) {
            return false;
        }
        RegisterInput registerInput = (RegisterInput) other;
        return Intrinsics.areEqual(this.email, registerInput.email) && Intrinsics.areEqual(this.password, registerInput.password) && Intrinsics.areEqual(this.legalAssertions, registerInput.legalAssertions) && Intrinsics.areEqual(this.marketing, registerInput.marketing) && Intrinsics.areEqual(this.profile, registerInput.profile) && Intrinsics.areEqual(this.autogenerateUsername, registerInput.autogenerateUsername) && Intrinsics.areEqual(this.metadata, registerInput.metadata);
    }

    @Nullable
    public final Boolean getAutogenerateUsername() {
        return this.autogenerateUsername;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final List<String> getLegalAssertions() {
        return this.legalAssertions;
    }

    @Nullable
    public final List<RegisterMarketingInput> getMarketing() {
        return this.marketing;
    }

    @Nullable
    public final RegisterMetadataInput getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final String getPassword() {
        return this.password;
    }

    @Nullable
    public final RegisterProfileInput getProfile() {
        return this.profile;
    }

    public int hashCode() {
        int iHashCode = ((this.email.hashCode() * 31) + this.password.hashCode()) * 31;
        List<String> list = this.legalAssertions;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<RegisterMarketingInput> list2 = this.marketing;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        RegisterProfileInput registerProfileInput = this.profile;
        int iHashCode4 = (iHashCode3 + (registerProfileInput == null ? 0 : registerProfileInput.hashCode())) * 31;
        Boolean bool = this.autogenerateUsername;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        RegisterMetadataInput registerMetadataInput = this.metadata;
        return iHashCode5 + (registerMetadataInput != null ? registerMetadataInput.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RegisterInput(email=" + this.email + ", password=" + this.password + ", legalAssertions=" + this.legalAssertions + ", marketing=" + this.marketing + ", profile=" + this.profile + ", autogenerateUsername=" + this.autogenerateUsername + ", metadata=" + this.metadata + ")";
    }
}
