package com.disney.hkdlcore.models.responses;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.constants.CoreConstant;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010/\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0084\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u00020\u00072\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0003HÖ\u0001J\t\u00107\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u001bR \u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010$R \u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001f\"\u0004\b&\u0010!¨\u00068"}, d2 = {"Lcom/disney/hkdlcore/models/responses/FeatureConfig;", C4Constants.LogDomain.DEFAULT, "appOtpCountDown", C4Constants.LogDomain.DEFAULT, "appQrCountDown", "appApplePayTimeout", "enableDSP", C4Constants.LogDomain.DEFAULT, "enableDpa", "hideOldPurchasesAfterDay", "decimalPlace", "httpRequestTimeoutInSec", "productOrderApiVersion", C4Constants.LogDomain.DEFAULT, "useVoucher", "profileSvcVersion", "<init>", "(IIIZZILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;)V", "getAppOtpCountDown", "()I", "getAppQrCountDown", "getAppApplePayTimeout", "getEnableDSP", "()Z", "getEnableDpa", "getHideOldPurchasesAfterDay", "getDecimalPlace", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHttpRequestTimeoutInSec", "getProductOrderApiVersion", "()Ljava/lang/String;", "setProductOrderApiVersion", "(Ljava/lang/String;)V", "getUseVoucher", "setUseVoucher", "(Z)V", "getProfileSvcVersion", "setProfileSvcVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(IIIZZILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;)Lcom/disney/hkdlcore/models/responses/FeatureConfig;", "equals", "other", "hashCode", "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class FeatureConfig {
    public static final int $stable = 8;

    @SerializedName("APP_APPLE_PAY_TIMEOUT")
    private final int appApplePayTimeout;

    @SerializedName("APP_OTP_COUNTDOWN")
    private final int appOtpCountDown;

    @SerializedName("APP_QR_COUNTDOWN")
    private final int appQrCountDown;

    @SerializedName("DECIMAL_PLACE")
    private final Integer decimalPlace;

    @SerializedName("ENABLE_DSP")
    private final boolean enableDSP;

    @SerializedName("ENABLE_DPA")
    private final boolean enableDpa;

    @SerializedName("HIDE_OLD_PURCHASES_AFTER_DAY")
    private final int hideOldPurchasesAfterDay;

    @SerializedName("HTTP_REQUEST_TIMEOUT_IN_SEC")
    private final Integer httpRequestTimeoutInSec;

    @SerializedName("PRODUCT_ORDER_API_VERSION")
    private String productOrderApiVersion;

    @SerializedName("PROFILE_SVC_VERSION")
    private String profileSvcVersion;

    @SerializedName("USE_VOUCHER")
    private boolean useVoucher;

    public FeatureConfig(int i, int i2, int i3, boolean z, boolean z2, int i4, Integer num, Integer num2, String str, boolean z3, String str2) {
        this.appOtpCountDown = i;
        this.appQrCountDown = i2;
        this.appApplePayTimeout = i3;
        this.enableDSP = z;
        this.enableDpa = z2;
        this.hideOldPurchasesAfterDay = i4;
        this.decimalPlace = num;
        this.httpRequestTimeoutInSec = num2;
        this.productOrderApiVersion = str;
        this.useVoucher = z3;
        this.profileSvcVersion = str2;
    }

    public static /* synthetic */ FeatureConfig copy$default(FeatureConfig featureConfig, int i, int i2, int i3, boolean z, boolean z2, int i4, Integer num, Integer num2, String str, boolean z3, String str2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = featureConfig.appOtpCountDown;
        }
        if ((i5 & 2) != 0) {
            i2 = featureConfig.appQrCountDown;
        }
        if ((i5 & 4) != 0) {
            i3 = featureConfig.appApplePayTimeout;
        }
        if ((i5 & 8) != 0) {
            z = featureConfig.enableDSP;
        }
        if ((i5 & 16) != 0) {
            z2 = featureConfig.enableDpa;
        }
        if ((i5 & 32) != 0) {
            i4 = featureConfig.hideOldPurchasesAfterDay;
        }
        if ((i5 & 64) != 0) {
            num = featureConfig.decimalPlace;
        }
        if ((i5 & 128) != 0) {
            num2 = featureConfig.httpRequestTimeoutInSec;
        }
        if ((i5 & 256) != 0) {
            str = featureConfig.productOrderApiVersion;
        }
        if ((i5 & 512) != 0) {
            z3 = featureConfig.useVoucher;
        }
        if ((i5 & 1024) != 0) {
            str2 = featureConfig.profileSvcVersion;
        }
        boolean z4 = z3;
        String str3 = str2;
        Integer num3 = num2;
        String str4 = str;
        int i6 = i4;
        Integer num4 = num;
        boolean z5 = z2;
        int i7 = i3;
        return featureConfig.copy(i, i2, i7, z, z5, i6, num4, num3, str4, z4, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAppOtpCountDown() {
        return this.appOtpCountDown;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getUseVoucher() {
        return this.useVoucher;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getProfileSvcVersion() {
        return this.profileSvcVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAppQrCountDown() {
        return this.appQrCountDown;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAppApplePayTimeout() {
        return this.appApplePayTimeout;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEnableDSP() {
        return this.enableDSP;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getEnableDpa() {
        return this.enableDpa;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getHideOldPurchasesAfterDay() {
        return this.hideOldPurchasesAfterDay;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getDecimalPlace() {
        return this.decimalPlace;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getHttpRequestTimeoutInSec() {
        return this.httpRequestTimeoutInSec;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getProductOrderApiVersion() {
        return this.productOrderApiVersion;
    }

    public final FeatureConfig copy(int appOtpCountDown, int appQrCountDown, int appApplePayTimeout, boolean enableDSP, boolean enableDpa, int hideOldPurchasesAfterDay, Integer decimalPlace, Integer httpRequestTimeoutInSec, String productOrderApiVersion, boolean useVoucher, String profileSvcVersion) {
        return new FeatureConfig(appOtpCountDown, appQrCountDown, appApplePayTimeout, enableDSP, enableDpa, hideOldPurchasesAfterDay, decimalPlace, httpRequestTimeoutInSec, productOrderApiVersion, useVoucher, profileSvcVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureConfig)) {
            return false;
        }
        FeatureConfig featureConfig = (FeatureConfig) other;
        return this.appOtpCountDown == featureConfig.appOtpCountDown && this.appQrCountDown == featureConfig.appQrCountDown && this.appApplePayTimeout == featureConfig.appApplePayTimeout && this.enableDSP == featureConfig.enableDSP && this.enableDpa == featureConfig.enableDpa && this.hideOldPurchasesAfterDay == featureConfig.hideOldPurchasesAfterDay && Intrinsics.areEqual(this.decimalPlace, featureConfig.decimalPlace) && Intrinsics.areEqual(this.httpRequestTimeoutInSec, featureConfig.httpRequestTimeoutInSec) && Intrinsics.areEqual(this.productOrderApiVersion, featureConfig.productOrderApiVersion) && this.useVoucher == featureConfig.useVoucher && Intrinsics.areEqual(this.profileSvcVersion, featureConfig.profileSvcVersion);
    }

    public final int getAppApplePayTimeout() {
        return this.appApplePayTimeout;
    }

    public final int getAppOtpCountDown() {
        return this.appOtpCountDown;
    }

    public final int getAppQrCountDown() {
        return this.appQrCountDown;
    }

    public final Integer getDecimalPlace() {
        return this.decimalPlace;
    }

    public final boolean getEnableDSP() {
        return this.enableDSP;
    }

    public final boolean getEnableDpa() {
        return this.enableDpa;
    }

    public final int getHideOldPurchasesAfterDay() {
        return this.hideOldPurchasesAfterDay;
    }

    public final Integer getHttpRequestTimeoutInSec() {
        return this.httpRequestTimeoutInSec;
    }

    public final String getProductOrderApiVersion() {
        return this.productOrderApiVersion;
    }

    public final String getProfileSvcVersion() {
        return this.profileSvcVersion;
    }

    public final boolean getUseVoucher() {
        return this.useVoucher;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Integer.hashCode(this.appOtpCountDown) * 31) + Integer.hashCode(this.appQrCountDown)) * 31) + Integer.hashCode(this.appApplePayTimeout)) * 31) + Boolean.hashCode(this.enableDSP)) * 31) + Boolean.hashCode(this.enableDpa)) * 31) + Integer.hashCode(this.hideOldPurchasesAfterDay)) * 31;
        Integer num = this.decimalPlace;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.httpRequestTimeoutInSec;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.productOrderApiVersion;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.useVoucher)) * 31;
        String str2 = this.profileSvcVersion;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setProductOrderApiVersion(String str) {
        this.productOrderApiVersion = str;
    }

    public final void setProfileSvcVersion(String str) {
        this.profileSvcVersion = str;
    }

    public final void setUseVoucher(boolean z) {
        this.useVoucher = z;
    }

    public String toString() {
        return "FeatureConfig(appOtpCountDown=" + this.appOtpCountDown + ", appQrCountDown=" + this.appQrCountDown + ", appApplePayTimeout=" + this.appApplePayTimeout + ", enableDSP=" + this.enableDSP + ", enableDpa=" + this.enableDpa + ", hideOldPurchasesAfterDay=" + this.hideOldPurchasesAfterDay + ", decimalPlace=" + this.decimalPlace + ", httpRequestTimeoutInSec=" + this.httpRequestTimeoutInSec + ", productOrderApiVersion=" + this.productOrderApiVersion + ", useVoucher=" + this.useVoucher + ", profileSvcVersion=" + this.profileSvcVersion + ")";
    }

    public /* synthetic */ FeatureConfig(int i, int i2, int i3, boolean z, boolean z2, int i4, Integer num, Integer num2, String str, boolean z3, String str2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, z, z2, i4, (i5 & 64) != 0 ? 0 : num, (i5 & 128) != 0 ? 30 : num2, (i5 & 256) != 0 ? CoreConstant.DEFAULT_PRODUCT_ORDER_API_VERSION : str, z3, (i5 & 1024) != 0 ? CoreConstant.DEFAULT_PROFILE_SVC_VERSION : str2);
    }
}
