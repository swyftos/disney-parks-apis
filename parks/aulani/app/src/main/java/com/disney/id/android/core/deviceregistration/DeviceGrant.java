package com.disney.id.android.core.deviceregistration;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdentityDevice.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/id/android/core/deviceregistration/DeviceGrant;", "", "grantType", "", "assertion", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGrantType", "()Ljava/lang/String;", "getAssertion", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class DeviceGrant {
    public static final int $stable = 0;
    private final String assertion;
    private final String grantType;

    public static /* synthetic */ DeviceGrant copy$default(DeviceGrant deviceGrant, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deviceGrant.grantType;
        }
        if ((i & 2) != 0) {
            str2 = deviceGrant.assertion;
        }
        return deviceGrant.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGrantType() {
        return this.grantType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAssertion() {
        return this.assertion;
    }

    public final DeviceGrant copy(String grantType, String assertion) {
        Intrinsics.checkNotNullParameter(grantType, "grantType");
        Intrinsics.checkNotNullParameter(assertion, "assertion");
        return new DeviceGrant(grantType, assertion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceGrant)) {
            return false;
        }
        DeviceGrant deviceGrant = (DeviceGrant) other;
        return Intrinsics.areEqual(this.grantType, deviceGrant.grantType) && Intrinsics.areEqual(this.assertion, deviceGrant.assertion);
    }

    public int hashCode() {
        return (this.grantType.hashCode() * 31) + this.assertion.hashCode();
    }

    public String toString() {
        return "DeviceGrant(grantType=" + this.grantType + ", assertion=" + this.assertion + ")";
    }

    public DeviceGrant(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "grantType");
        Intrinsics.checkNotNullParameter(str2, "assertion");
        this.grantType = str;
        this.assertion = str2;
    }

    public final String getGrantType() {
        return this.grantType;
    }

    public final String getAssertion() {
        return this.assertion;
    }
}
