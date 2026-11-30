package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.model.RegisterMarketingInput;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0003JA\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/uxproxy/RegisterPayload;", C4Constants.LogDomain.DEFAULT, SensitiveDataObfuscator.SharedKeys.EMAIL, C4Constants.LogDomain.DEFAULT, "password", "legalAssertions", C4Constants.LogDomain.DEFAULT, "marketing", "Lcom/disney/id/android/model/RegisterMarketingInput;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getEmail", "()Ljava/lang/String;", "getPassword", "getLegalAssertions", "()Ljava/util/List;", "getMarketing", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RegisterPayload {
    public static final int $stable = 8;

    @SerializedName(SensitiveDataObfuscator.SharedKeys.EMAIL)
    @NotNull
    private final String email;

    @SerializedName("legalAssertions")
    @Nullable
    private final List<String> legalAssertions;

    @SerializedName("marketing")
    @Nullable
    private final List<RegisterMarketingInput> marketing;

    @SerializedName("password")
    @NotNull
    private final String password;

    public RegisterPayload(@NotNull String str, @NotNull String str2, @Nullable List<String> list, @Nullable List<RegisterMarketingInput> list2) {
        Intrinsics.checkNotNullParameter(str, SensitiveDataObfuscator.SharedKeys.EMAIL);
        Intrinsics.checkNotNullParameter(str2, "password");
        this.email = str;
        this.password = str2;
        this.legalAssertions = list;
        this.marketing = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RegisterPayload copy$default(RegisterPayload registerPayload, String str, String str2, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = registerPayload.email;
        }
        if ((i & 2) != 0) {
            str2 = registerPayload.password;
        }
        if ((i & 4) != 0) {
            list = registerPayload.legalAssertions;
        }
        if ((i & 8) != 0) {
            list2 = registerPayload.marketing;
        }
        return registerPayload.copy(str, str2, list, list2);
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

    @NotNull
    public final RegisterPayload copy(@NotNull String email, @NotNull String password, @Nullable List<String> legalAssertions, @Nullable List<RegisterMarketingInput> marketing) {
        Intrinsics.checkNotNullParameter(email, SensitiveDataObfuscator.SharedKeys.EMAIL);
        Intrinsics.checkNotNullParameter(password, "password");
        return new RegisterPayload(email, password, legalAssertions, marketing);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterPayload)) {
            return false;
        }
        RegisterPayload registerPayload = (RegisterPayload) other;
        return Intrinsics.areEqual(this.email, registerPayload.email) && Intrinsics.areEqual(this.password, registerPayload.password) && Intrinsics.areEqual(this.legalAssertions, registerPayload.legalAssertions) && Intrinsics.areEqual(this.marketing, registerPayload.marketing);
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

    @NotNull
    public final String getPassword() {
        return this.password;
    }

    public int hashCode() {
        int iHashCode = ((this.email.hashCode() * 31) + this.password.hashCode()) * 31;
        List<String> list = this.legalAssertions;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<RegisterMarketingInput> list2 = this.marketing;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RegisterPayload(email=" + this.email + ", password=" + this.password + ", legalAssertions=" + this.legalAssertions + ", marketing=" + this.marketing + ")";
    }
}
