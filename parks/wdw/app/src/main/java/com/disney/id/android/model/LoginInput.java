package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.biometrics.IdentityBiometricSupport;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR$\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/disney/id/android/model/LoginInput;", C4Constants.LogDomain.DEFAULT, IdentityBiometricSupport.LOGIN_VALUE, C4Constants.LogDomain.DEFAULT, "password", "metadata", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getLoginValue", "()Ljava/lang/String;", "getPassword", "getMetadata", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class LoginInput {
    public static final int $stable = 8;

    @SerializedName(IdentityBiometricSupport.LOGIN_VALUE)
    @NotNull
    private final String loginValue;

    @SerializedName("metadata")
    @Nullable
    private final Map<String, Boolean> metadata;

    @SerializedName("password")
    @NotNull
    private final String password;

    public LoginInput(@NotNull String str, @NotNull String str2, @Nullable Map<String, Boolean> map) {
        Intrinsics.checkNotNullParameter(str, IdentityBiometricSupport.LOGIN_VALUE);
        Intrinsics.checkNotNullParameter(str2, "password");
        this.loginValue = str;
        this.password = str2;
        this.metadata = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LoginInput copy$default(LoginInput loginInput, String str, String str2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = loginInput.loginValue;
        }
        if ((i & 2) != 0) {
            str2 = loginInput.password;
        }
        if ((i & 4) != 0) {
            map = loginInput.metadata;
        }
        return loginInput.copy(str, str2, map);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLoginValue() {
        return this.loginValue;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    @Nullable
    public final Map<String, Boolean> component3() {
        return this.metadata;
    }

    @NotNull
    public final LoginInput copy(@NotNull String loginValue, @NotNull String password, @Nullable Map<String, Boolean> metadata) {
        Intrinsics.checkNotNullParameter(loginValue, IdentityBiometricSupport.LOGIN_VALUE);
        Intrinsics.checkNotNullParameter(password, "password");
        return new LoginInput(loginValue, password, metadata);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginInput)) {
            return false;
        }
        LoginInput loginInput = (LoginInput) other;
        return Intrinsics.areEqual(this.loginValue, loginInput.loginValue) && Intrinsics.areEqual(this.password, loginInput.password) && Intrinsics.areEqual(this.metadata, loginInput.metadata);
    }

    @NotNull
    public final String getLoginValue() {
        return this.loginValue;
    }

    @Nullable
    public final Map<String, Boolean> getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final String getPassword() {
        return this.password;
    }

    public int hashCode() {
        int iHashCode = ((this.loginValue.hashCode() * 31) + this.password.hashCode()) * 31;
        Map<String, Boolean> map = this.metadata;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    @NotNull
    public String toString() {
        return "LoginInput(loginValue=" + this.loginValue + ", password=" + this.password + ", metadata=" + this.metadata + ")";
    }
}
