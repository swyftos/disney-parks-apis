package com.disney.id.android.uxproxy;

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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0017\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bHÆ\u0003JF\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/disney/id/android/uxproxy/ExchangeCredentialsPayload;", C4Constants.LogDomain.DEFAULT, IdentityBiometricSupport.LOGIN_VALUE, C4Constants.LogDomain.DEFAULT, "password", "rememberMe", C4Constants.LogDomain.DEFAULT, "metadata", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Map;)V", "getLoginValue", "()Ljava/lang/String;", "getPassword", "getRememberMe", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMetadata", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Map;)Lcom/disney/id/android/uxproxy/ExchangeCredentialsPayload;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ExchangeCredentialsPayload {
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

    @SerializedName("rememberMe")
    @Nullable
    private final Boolean rememberMe;

    public ExchangeCredentialsPayload(@NotNull String str, @NotNull String str2, @Nullable Boolean bool, @Nullable Map<String, Boolean> map) {
        Intrinsics.checkNotNullParameter(str, IdentityBiometricSupport.LOGIN_VALUE);
        Intrinsics.checkNotNullParameter(str2, "password");
        this.loginValue = str;
        this.password = str2;
        this.rememberMe = bool;
        this.metadata = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExchangeCredentialsPayload copy$default(ExchangeCredentialsPayload exchangeCredentialsPayload, String str, String str2, Boolean bool, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = exchangeCredentialsPayload.loginValue;
        }
        if ((i & 2) != 0) {
            str2 = exchangeCredentialsPayload.password;
        }
        if ((i & 4) != 0) {
            bool = exchangeCredentialsPayload.rememberMe;
        }
        if ((i & 8) != 0) {
            map = exchangeCredentialsPayload.metadata;
        }
        return exchangeCredentialsPayload.copy(str, str2, bool, map);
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
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getRememberMe() {
        return this.rememberMe;
    }

    @Nullable
    public final Map<String, Boolean> component4() {
        return this.metadata;
    }

    @NotNull
    public final ExchangeCredentialsPayload copy(@NotNull String loginValue, @NotNull String password, @Nullable Boolean rememberMe, @Nullable Map<String, Boolean> metadata) {
        Intrinsics.checkNotNullParameter(loginValue, IdentityBiometricSupport.LOGIN_VALUE);
        Intrinsics.checkNotNullParameter(password, "password");
        return new ExchangeCredentialsPayload(loginValue, password, rememberMe, metadata);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExchangeCredentialsPayload)) {
            return false;
        }
        ExchangeCredentialsPayload exchangeCredentialsPayload = (ExchangeCredentialsPayload) other;
        return Intrinsics.areEqual(this.loginValue, exchangeCredentialsPayload.loginValue) && Intrinsics.areEqual(this.password, exchangeCredentialsPayload.password) && Intrinsics.areEqual(this.rememberMe, exchangeCredentialsPayload.rememberMe) && Intrinsics.areEqual(this.metadata, exchangeCredentialsPayload.metadata);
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

    @Nullable
    public final Boolean getRememberMe() {
        return this.rememberMe;
    }

    public int hashCode() {
        int iHashCode = ((this.loginValue.hashCode() * 31) + this.password.hashCode()) * 31;
        Boolean bool = this.rememberMe;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, Boolean> map = this.metadata;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExchangeCredentialsPayload(loginValue=" + this.loginValue + ", password=" + this.password + ", rememberMe=" + this.rememberMe + ", metadata=" + this.metadata + ")";
    }

    public /* synthetic */ ExchangeCredentialsPayload(String str, String str2, Boolean bool, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : map);
    }
}
