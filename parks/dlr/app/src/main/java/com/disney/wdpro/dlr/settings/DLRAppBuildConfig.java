package com.disney.wdpro.dlr.settings;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B/\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dlr/settings/DLRAppBuildConfig;", "Lcom/disney/wdpro/commons/c;", "Lcom/disney/wdpro/park/settings/a;", "Lcom/disney/wdpro/park/settings/s;", "", "buildVariantConfig", "apptentiveSignature", "apptentiveKey", "oneTrustMobileAppId", "oneTrustCdnLocation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppTemptiveKey", "()Ljava/lang/String;", "getAppTemptiveSignature", "getBuildVariantVersion", "provideOneTrustMobileAppId", "provideOneTrustCdnLocation", "Ljava/lang/String;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DLRAppBuildConfig extends com.disney.wdpro.commons.c implements com.disney.wdpro.park.settings.a, com.disney.wdpro.park.settings.s {

    @NotNull
    private final String apptentiveKey;

    @NotNull
    private final String apptentiveSignature;

    @NotNull
    private final String buildVariantConfig;

    @NotNull
    private final String oneTrustCdnLocation;

    @NotNull
    private final String oneTrustMobileAppId;

    public DLRAppBuildConfig(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "buildVariantConfig");
        Intrinsics.checkNotNullParameter(str2, "apptentiveSignature");
        Intrinsics.checkNotNullParameter(str3, "apptentiveKey");
        Intrinsics.checkNotNullParameter(str4, "oneTrustMobileAppId");
        Intrinsics.checkNotNullParameter(str5, "oneTrustCdnLocation");
        this.buildVariantConfig = str;
        this.apptentiveSignature = str2;
        this.apptentiveKey = str3;
        this.oneTrustMobileAppId = str4;
        this.oneTrustCdnLocation = str5;
    }

    @NotNull
    /* JADX INFO: renamed from: getAppTemptiveKey, reason: from getter */
    public String getApptentiveKey() {
        return this.apptentiveKey;
    }

    @NotNull
    /* JADX INFO: renamed from: getAppTemptiveSignature, reason: from getter */
    public String getApptentiveSignature() {
        return this.apptentiveSignature;
    }

    @NotNull
    /* JADX INFO: renamed from: getBuildVariantVersion, reason: from getter */
    public String getBuildVariantConfig() {
        return this.buildVariantConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: provideOneTrustCdnLocation, reason: from getter */
    public String getOneTrustCdnLocation() {
        return this.oneTrustCdnLocation;
    }

    @NotNull
    /* JADX INFO: renamed from: provideOneTrustMobileAppId, reason: from getter */
    public String getOneTrustMobileAppId() {
        return this.oneTrustMobileAppId;
    }
}
