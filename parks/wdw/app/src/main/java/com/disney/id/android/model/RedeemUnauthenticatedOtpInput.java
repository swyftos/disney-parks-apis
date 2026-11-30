package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J=\u0010\u0014\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\"\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/id/android/model/RedeemUnauthenticatedOtpInput;", C4Constants.LogDomain.DEFAULT, "alias", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "passcode", "deliveryMethod", UXProxyConstants.Telemetry.REASON_KEY, "<init>", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAlias", "()Ljava/util/Map;", "getPasscode", "()Ljava/lang/String;", "getDeliveryMethod", "getReason", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RedeemUnauthenticatedOtpInput {
    public static final int $stable = 8;

    @SerializedName("alias")
    @NotNull
    private final Map<String, Object> alias;

    @SerializedName("deliveryMethod")
    @NotNull
    private final String deliveryMethod;

    @SerializedName("passcode")
    @NotNull
    private final String passcode;

    @SerializedName(UXProxyConstants.Telemetry.REASON_KEY)
    @NotNull
    private final String reason;

    public RedeemUnauthenticatedOtpInput(@NotNull Map<String, ? extends Object> map, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(map, "alias");
        Intrinsics.checkNotNullParameter(str, "passcode");
        Intrinsics.checkNotNullParameter(str2, "deliveryMethod");
        Intrinsics.checkNotNullParameter(str3, UXProxyConstants.Telemetry.REASON_KEY);
        this.alias = map;
        this.passcode = str;
        this.deliveryMethod = str2;
        this.reason = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RedeemUnauthenticatedOtpInput copy$default(RedeemUnauthenticatedOtpInput redeemUnauthenticatedOtpInput, Map map, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            map = redeemUnauthenticatedOtpInput.alias;
        }
        if ((i & 2) != 0) {
            str = redeemUnauthenticatedOtpInput.passcode;
        }
        if ((i & 4) != 0) {
            str2 = redeemUnauthenticatedOtpInput.deliveryMethod;
        }
        if ((i & 8) != 0) {
            str3 = redeemUnauthenticatedOtpInput.reason;
        }
        return redeemUnauthenticatedOtpInput.copy(map, str, str2, str3);
    }

    @NotNull
    public final Map<String, Object> component1() {
        return this.alias;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPasscode() {
        return this.passcode;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeliveryMethod() {
        return this.deliveryMethod;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    @NotNull
    public final RedeemUnauthenticatedOtpInput copy(@NotNull Map<String, ? extends Object> alias, @NotNull String passcode, @NotNull String deliveryMethod, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(passcode, "passcode");
        Intrinsics.checkNotNullParameter(deliveryMethod, "deliveryMethod");
        Intrinsics.checkNotNullParameter(reason, UXProxyConstants.Telemetry.REASON_KEY);
        return new RedeemUnauthenticatedOtpInput(alias, passcode, deliveryMethod, reason);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedeemUnauthenticatedOtpInput)) {
            return false;
        }
        RedeemUnauthenticatedOtpInput redeemUnauthenticatedOtpInput = (RedeemUnauthenticatedOtpInput) other;
        return Intrinsics.areEqual(this.alias, redeemUnauthenticatedOtpInput.alias) && Intrinsics.areEqual(this.passcode, redeemUnauthenticatedOtpInput.passcode) && Intrinsics.areEqual(this.deliveryMethod, redeemUnauthenticatedOtpInput.deliveryMethod) && Intrinsics.areEqual(this.reason, redeemUnauthenticatedOtpInput.reason);
    }

    @NotNull
    public final Map<String, Object> getAlias() {
        return this.alias;
    }

    @NotNull
    public final String getDeliveryMethod() {
        return this.deliveryMethod;
    }

    @NotNull
    public final String getPasscode() {
        return this.passcode;
    }

    @NotNull
    public final String getReason() {
        return this.reason;
    }

    public int hashCode() {
        return (((((this.alias.hashCode() * 31) + this.passcode.hashCode()) * 31) + this.deliveryMethod.hashCode()) * 31) + this.reason.hashCode();
    }

    @NotNull
    public String toString() {
        return "RedeemUnauthenticatedOtpInput(alias=" + this.alias + ", passcode=" + this.passcode + ", deliveryMethod=" + this.deliveryMethod + ", reason=" + this.reason + ")";
    }
}
