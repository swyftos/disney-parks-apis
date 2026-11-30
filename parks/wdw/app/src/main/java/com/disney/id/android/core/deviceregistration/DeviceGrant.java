package com.disney.id.android.core.deviceregistration;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/id/android/core/deviceregistration/DeviceGrant;", C4Constants.LogDomain.DEFAULT, "grantType", C4Constants.LogDomain.DEFAULT, SensitiveDataObfuscator.SharedKeys.ASSERTION, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGrantType", "()Ljava/lang/String;", "getAssertion", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class DeviceGrant {
    public static final int $stable = 0;

    @SerializedName(SensitiveDataObfuscator.SharedKeys.ASSERTION)
    @NotNull
    private final String assertion;

    @SerializedName("grantType")
    @NotNull
    private final String grantType;

    public DeviceGrant(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "grantType");
        Intrinsics.checkNotNullParameter(str2, SensitiveDataObfuscator.SharedKeys.ASSERTION);
        this.grantType = str;
        this.assertion = str2;
    }

    public static /* synthetic */ DeviceGrant copy$default(DeviceGrant deviceGrant, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deviceGrant.grantType;
        }
        if ((i & 2) != 0) {
            str2 = deviceGrant.assertion;
        }
        return deviceGrant.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGrantType() {
        return this.grantType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAssertion() {
        return this.assertion;
    }

    @NotNull
    public final DeviceGrant copy(@NotNull String grantType, @NotNull String assertion) {
        Intrinsics.checkNotNullParameter(grantType, "grantType");
        Intrinsics.checkNotNullParameter(assertion, SensitiveDataObfuscator.SharedKeys.ASSERTION);
        return new DeviceGrant(grantType, assertion);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceGrant)) {
            return false;
        }
        DeviceGrant deviceGrant = (DeviceGrant) other;
        return Intrinsics.areEqual(this.grantType, deviceGrant.grantType) && Intrinsics.areEqual(this.assertion, deviceGrant.assertion);
    }

    @NotNull
    public final String getAssertion() {
        return this.assertion;
    }

    @NotNull
    public final String getGrantType() {
        return this.grantType;
    }

    public int hashCode() {
        return (this.grantType.hashCode() * 31) + this.assertion.hashCode();
    }

    @NotNull
    public String toString() {
        return "DeviceGrant(grantType=" + this.grantType + ", assertion=" + this.assertion + ")";
    }
}
