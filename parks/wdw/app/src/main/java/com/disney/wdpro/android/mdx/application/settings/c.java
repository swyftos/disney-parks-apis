package com.disney.wdpro.android.mdx.application.settings;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.park.settings.s;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/settings/c;", "Lcom/disney/wdpro/commons/c;", "Lcom/disney/wdpro/park/settings/a;", "Lcom/disney/wdpro/park/settings/s;", C4Constants.LogDomain.DEFAULT, "a", "()Ljava/lang/String;", "b", "c", "d", "e", "buildVariantConfig", "Ljava/lang/String;", "apptentiveSignature", "apptentiveKey", "oneTrustMobileAppId", "oneTrustCdnLocation", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class c extends com.disney.wdpro.commons.c implements com.disney.wdpro.park.settings.a, s {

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

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getApptentiveKey() {
        return this.apptentiveKey;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getApptentiveSignature() {
        return this.apptentiveSignature;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public String getBuildVariantConfig() {
        return this.buildVariantConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public String getOneTrustCdnLocation() {
        return this.oneTrustCdnLocation;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public String getOneTrustMobileAppId() {
        return this.oneTrustMobileAppId;
    }
}
