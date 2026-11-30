package com.disney.wdpro.park.model;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/park/model/AnalyticsConfiguration;", "", "newRelicToken", "", "nonReleaseSuffix", "buildInfo", "versionName", "productionEnvironmentName", "environmentName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNewRelicToken", "()Ljava/lang/String;", "getNonReleaseSuffix", "getBuildInfo", "getVersionName", "getProductionEnvironmentName", "getEnvironmentName", "component1", "component2", "component3", "component4", "component5", "component6", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AnalyticsConfiguration {
    public static final int $stable = 0;
    private final String buildInfo;
    private final String environmentName;
    private final String newRelicToken;
    private final String nonReleaseSuffix;
    private final String productionEnvironmentName;
    private final String versionName;

    public AnalyticsConfiguration(String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "newRelicToken");
        Intrinsics.checkNotNullParameter(str2, "nonReleaseSuffix");
        Intrinsics.checkNotNullParameter(str3, "buildInfo");
        Intrinsics.checkNotNullParameter(str4, "versionName");
        Intrinsics.checkNotNullParameter(str5, "productionEnvironmentName");
        Intrinsics.checkNotNullParameter(str6, "environmentName");
        this.newRelicToken = str;
        this.nonReleaseSuffix = str2;
        this.buildInfo = str3;
        this.versionName = str4;
        this.productionEnvironmentName = str5;
        this.environmentName = str6;
    }

    public static /* synthetic */ AnalyticsConfiguration copy$default(AnalyticsConfiguration analyticsConfiguration, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = analyticsConfiguration.newRelicToken;
        }
        if ((i & 2) != 0) {
            str2 = analyticsConfiguration.nonReleaseSuffix;
        }
        if ((i & 4) != 0) {
            str3 = analyticsConfiguration.buildInfo;
        }
        if ((i & 8) != 0) {
            str4 = analyticsConfiguration.versionName;
        }
        if ((i & 16) != 0) {
            str5 = analyticsConfiguration.productionEnvironmentName;
        }
        if ((i & 32) != 0) {
            str6 = analyticsConfiguration.environmentName;
        }
        String str7 = str5;
        String str8 = str6;
        return analyticsConfiguration.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNewRelicToken() {
        return this.newRelicToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNonReleaseSuffix() {
        return this.nonReleaseSuffix;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBuildInfo() {
        return this.buildInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVersionName() {
        return this.versionName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProductionEnvironmentName() {
        return this.productionEnvironmentName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEnvironmentName() {
        return this.environmentName;
    }

    public final AnalyticsConfiguration copy(String newRelicToken, String nonReleaseSuffix, String buildInfo, String versionName, String productionEnvironmentName, String environmentName) {
        Intrinsics.checkNotNullParameter(newRelicToken, "newRelicToken");
        Intrinsics.checkNotNullParameter(nonReleaseSuffix, "nonReleaseSuffix");
        Intrinsics.checkNotNullParameter(buildInfo, "buildInfo");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(productionEnvironmentName, "productionEnvironmentName");
        Intrinsics.checkNotNullParameter(environmentName, "environmentName");
        return new AnalyticsConfiguration(newRelicToken, nonReleaseSuffix, buildInfo, versionName, productionEnvironmentName, environmentName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsConfiguration)) {
            return false;
        }
        AnalyticsConfiguration analyticsConfiguration = (AnalyticsConfiguration) other;
        return Intrinsics.areEqual(this.newRelicToken, analyticsConfiguration.newRelicToken) && Intrinsics.areEqual(this.nonReleaseSuffix, analyticsConfiguration.nonReleaseSuffix) && Intrinsics.areEqual(this.buildInfo, analyticsConfiguration.buildInfo) && Intrinsics.areEqual(this.versionName, analyticsConfiguration.versionName) && Intrinsics.areEqual(this.productionEnvironmentName, analyticsConfiguration.productionEnvironmentName) && Intrinsics.areEqual(this.environmentName, analyticsConfiguration.environmentName);
    }

    public final String getBuildInfo() {
        return this.buildInfo;
    }

    public final String getEnvironmentName() {
        return this.environmentName;
    }

    public final String getNewRelicToken() {
        return this.newRelicToken;
    }

    public final String getNonReleaseSuffix() {
        return this.nonReleaseSuffix;
    }

    public final String getProductionEnvironmentName() {
        return this.productionEnvironmentName;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public int hashCode() {
        return (((((((((this.newRelicToken.hashCode() * 31) + this.nonReleaseSuffix.hashCode()) * 31) + this.buildInfo.hashCode()) * 31) + this.versionName.hashCode()) * 31) + this.productionEnvironmentName.hashCode()) * 31) + this.environmentName.hashCode();
    }

    public String toString() {
        return "AnalyticsConfiguration(newRelicToken=" + this.newRelicToken + ", nonReleaseSuffix=" + this.nonReleaseSuffix + ", buildInfo=" + this.buildInfo + ", versionName=" + this.versionName + ", productionEnvironmentName=" + this.productionEnvironmentName + ", environmentName=" + this.environmentName + ")";
    }
}
