package com.disney.id.android.core.deviceregistration;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;

/* JADX INFO: compiled from: IdentityDevice.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/disney/id/android/core/deviceregistration/DeviceMetadata;", "", "isTest", "", "ttlInDays", "", "<init>", "(ZI)V", "()Z", "getTtlInDays", "()I", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class DeviceMetadata {
    public static final int $stable = 0;
    private final boolean isTest;
    private final int ttlInDays;

    public static /* synthetic */ DeviceMetadata copy$default(DeviceMetadata deviceMetadata, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = deviceMetadata.isTest;
        }
        if ((i2 & 2) != 0) {
            i = deviceMetadata.ttlInDays;
        }
        return deviceMetadata.copy(z, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsTest() {
        return this.isTest;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTtlInDays() {
        return this.ttlInDays;
    }

    public final DeviceMetadata copy(boolean isTest, int ttlInDays) {
        return new DeviceMetadata(isTest, ttlInDays);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceMetadata)) {
            return false;
        }
        DeviceMetadata deviceMetadata = (DeviceMetadata) other;
        return this.isTest == deviceMetadata.isTest && this.ttlInDays == deviceMetadata.ttlInDays;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isTest) * 31) + Integer.hashCode(this.ttlInDays);
    }

    public String toString() {
        return "DeviceMetadata(isTest=" + this.isTest + ", ttlInDays=" + this.ttlInDays + ")";
    }

    public DeviceMetadata(boolean z, int i) {
        this.isTest = z;
        this.ttlInDays = i;
    }

    public final boolean isTest() {
        return this.isTest;
    }

    public final int getTtlInDays() {
        return this.ttlInDays;
    }
}
