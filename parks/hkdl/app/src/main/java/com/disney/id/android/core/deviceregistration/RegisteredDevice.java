package com.disney.id.android.core.deviceregistration;

import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.google.android.gms.vision.barcode.Barcode;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u001f\b\u0081\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\rHÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fHÆ\u0003Jy\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fHÆ\u0001J\u0013\u0010*\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\rHÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001aR\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006."}, d2 = {"Lcom/disney/id/android/core/deviceregistration/RegisteredDevice;", "", SensitiveDataObfuscator.SharedKeys.ASSERTION, "", "grantType", "category", "deviceId", "expiresAt", "fingerprintId", "formFactor", "isTest", "", "ttlInDays", "", "profileIds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/util/List;)V", "getAssertion", "()Ljava/lang/String;", "getGrantType", "getCategory", "getDeviceId", "getExpiresAt", "getFingerprintId", "getFormFactor", "()Z", "getTtlInDays", "()I", "getProfileIds", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RegisteredDevice {
    public static final int $stable = 8;

    @SerializedName(SensitiveDataObfuscator.SharedKeys.ASSERTION)
    private final String assertion;

    @SerializedName("category")
    private final String category;

    @SerializedName("deviceId")
    private final String deviceId;

    @SerializedName("expiresAt")
    private final String expiresAt;

    @SerializedName("fingerprintId")
    private final String fingerprintId;

    @SerializedName("formFactor")
    private final String formFactor;

    @SerializedName("grant_type")
    private final String grantType;

    @SerializedName("isTest")
    private final boolean isTest;

    @SerializedName("profileIds")
    private final List<String> profileIds;

    @SerializedName("ttlInDays")
    private final int ttlInDays;

    public RegisteredDevice(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, int i, List<String> list) {
        Intrinsics.checkNotNullParameter(str, SensitiveDataObfuscator.SharedKeys.ASSERTION);
        Intrinsics.checkNotNullParameter(str2, "grantType");
        Intrinsics.checkNotNullParameter(str3, "category");
        Intrinsics.checkNotNullParameter(str4, "deviceId");
        Intrinsics.checkNotNullParameter(str7, "formFactor");
        this.assertion = str;
        this.grantType = str2;
        this.category = str3;
        this.deviceId = str4;
        this.expiresAt = str5;
        this.fingerprintId = str6;
        this.formFactor = str7;
        this.isTest = z;
        this.ttlInDays = i;
        this.profileIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RegisteredDevice copy$default(RegisteredDevice registeredDevice, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = registeredDevice.assertion;
        }
        if ((i2 & 2) != 0) {
            str2 = registeredDevice.grantType;
        }
        if ((i2 & 4) != 0) {
            str3 = registeredDevice.category;
        }
        if ((i2 & 8) != 0) {
            str4 = registeredDevice.deviceId;
        }
        if ((i2 & 16) != 0) {
            str5 = registeredDevice.expiresAt;
        }
        if ((i2 & 32) != 0) {
            str6 = registeredDevice.fingerprintId;
        }
        if ((i2 & 64) != 0) {
            str7 = registeredDevice.formFactor;
        }
        if ((i2 & Barcode.ITF) != 0) {
            z = registeredDevice.isTest;
        }
        if ((i2 & 256) != 0) {
            i = registeredDevice.ttlInDays;
        }
        if ((i2 & Barcode.UPC_A) != 0) {
            list = registeredDevice.profileIds;
        }
        int i3 = i;
        List list2 = list;
        String str8 = str7;
        boolean z2 = z;
        String str9 = str5;
        String str10 = str6;
        return registeredDevice.copy(str, str2, str3, str4, str9, str10, str8, z2, i3, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAssertion() {
        return this.assertion;
    }

    public final List<String> component10() {
        return this.profileIds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGrantType() {
        return this.grantType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExpiresAt() {
        return this.expiresAt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFingerprintId() {
        return this.fingerprintId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFormFactor() {
        return this.formFactor;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsTest() {
        return this.isTest;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getTtlInDays() {
        return this.ttlInDays;
    }

    public final RegisteredDevice copy(String assertion, String grantType, String category, String deviceId, String expiresAt, String fingerprintId, String formFactor, boolean isTest, int ttlInDays, List<String> profileIds) {
        Intrinsics.checkNotNullParameter(assertion, SensitiveDataObfuscator.SharedKeys.ASSERTION);
        Intrinsics.checkNotNullParameter(grantType, "grantType");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(formFactor, "formFactor");
        return new RegisteredDevice(assertion, grantType, category, deviceId, expiresAt, fingerprintId, formFactor, isTest, ttlInDays, profileIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisteredDevice)) {
            return false;
        }
        RegisteredDevice registeredDevice = (RegisteredDevice) other;
        return Intrinsics.areEqual(this.assertion, registeredDevice.assertion) && Intrinsics.areEqual(this.grantType, registeredDevice.grantType) && Intrinsics.areEqual(this.category, registeredDevice.category) && Intrinsics.areEqual(this.deviceId, registeredDevice.deviceId) && Intrinsics.areEqual(this.expiresAt, registeredDevice.expiresAt) && Intrinsics.areEqual(this.fingerprintId, registeredDevice.fingerprintId) && Intrinsics.areEqual(this.formFactor, registeredDevice.formFactor) && this.isTest == registeredDevice.isTest && this.ttlInDays == registeredDevice.ttlInDays && Intrinsics.areEqual(this.profileIds, registeredDevice.profileIds);
    }

    public final String getAssertion() {
        return this.assertion;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getExpiresAt() {
        return this.expiresAt;
    }

    public final String getFingerprintId() {
        return this.fingerprintId;
    }

    public final String getFormFactor() {
        return this.formFactor;
    }

    public final String getGrantType() {
        return this.grantType;
    }

    public final List<String> getProfileIds() {
        return this.profileIds;
    }

    public final int getTtlInDays() {
        return this.ttlInDays;
    }

    public int hashCode() {
        int iHashCode = ((((((this.assertion.hashCode() * 31) + this.grantType.hashCode()) * 31) + this.category.hashCode()) * 31) + this.deviceId.hashCode()) * 31;
        String str = this.expiresAt;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fingerprintId;
        int iHashCode3 = (((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.formFactor.hashCode()) * 31) + Boolean.hashCode(this.isTest)) * 31) + Integer.hashCode(this.ttlInDays)) * 31;
        List<String> list = this.profileIds;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final boolean isTest() {
        return this.isTest;
    }

    public String toString() {
        return "RegisteredDevice(assertion=" + this.assertion + ", grantType=" + this.grantType + ", category=" + this.category + ", deviceId=" + this.deviceId + ", expiresAt=" + this.expiresAt + ", fingerprintId=" + this.fingerprintId + ", formFactor=" + this.formFactor + ", isTest=" + this.isTest + ", ttlInDays=" + this.ttlInDays + ", profileIds=" + this.profileIds + ")";
    }
}
