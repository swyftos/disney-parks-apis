package com.disney.wdpro.ma.services.controllers;

import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.ma.services.commons.DeviceTime;
import com.disney.wdpro.ma.services.di.AuthInterceptorProvider;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import com.disney.wdpro.ma.services.environment.MAServicesEnvironment;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b$\u0010%Jb\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010HÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u0010/\u001a\u00020\u00102\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00103\u001a\u0004\b4\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00105\u001a\u0004\b6\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00107\u001a\u0004\b8\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00109\u001a\u0004\b:\u0010\u001fR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010;\u001a\u0004\b<\u0010!R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010=\u001a\u0004\b>\u0010#R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010?\u001a\u0004\b@\u0010%\"\u0004\bA\u0010B¨\u0006C"}, d2 = {"Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "", "Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;", OppServicesCrashHelper.OPP_SERVICES_ERROR_ENVIRONMENT, "Lcom/disney/wdpro/httpclient/l;", "apiClient", "Lcom/disney/wdpro/httpclient/h;", "decoder", "Lcom/disney/wdpro/httpclient/j;", "encoder", "Lcom/disney/wdpro/ma/services/commons/DeviceTime;", "deviceTime", "Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;", "interceptorProvider", "Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "maHeaderProvider", "", "addAkamaiHeader", "<init>", "(Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/httpclient/h;Lcom/disney/wdpro/httpclient/j;Lcom/disney/wdpro/ma/services/commons/DeviceTime;Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;Z)V", "withAkamaiHeaders", "()Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "component1", "()Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;", "component2", "()Lcom/disney/wdpro/httpclient/l;", "component3", "()Lcom/disney/wdpro/httpclient/h;", "component4", "()Lcom/disney/wdpro/httpclient/j;", "component5", "()Lcom/disney/wdpro/ma/services/commons/DeviceTime;", "component6", "()Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;", "component7", "()Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "component8", "()Z", "copy", "(Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/httpclient/h;Lcom/disney/wdpro/httpclient/j;Lcom/disney/wdpro/ma/services/commons/DeviceTime;Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;Z)Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;", "getEnvironment", "Lcom/disney/wdpro/httpclient/l;", "getApiClient", "Lcom/disney/wdpro/httpclient/h;", "getDecoder", "Lcom/disney/wdpro/httpclient/j;", "getEncoder", "Lcom/disney/wdpro/ma/services/commons/DeviceTime;", "getDeviceTime", "Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;", "getInterceptorProvider", "Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "getMaHeaderProvider", "Z", "getAddAkamaiHeader", "setAddAkamaiHeader", "(Z)V", "ma-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ControllerConfiguration {
    private boolean addAkamaiHeader;

    @NotNull
    private final l apiClient;

    @NotNull
    private final h decoder;

    @NotNull
    private final DeviceTime deviceTime;

    @NotNull
    private final j encoder;

    @NotNull
    private final MAServicesEnvironment environment;

    @NotNull
    private final AuthInterceptorProvider interceptorProvider;

    @Nullable
    private final MAHeaderProvider maHeaderProvider;

    public ControllerConfiguration(@NotNull MAServicesEnvironment mAServicesEnvironment, @NotNull l lVar, @NotNull h hVar, @NotNull j jVar, @NotNull DeviceTime deviceTime, @NotNull AuthInterceptorProvider authInterceptorProvider, @Nullable MAHeaderProvider mAHeaderProvider, boolean z) {
        Intrinsics.checkNotNullParameter(mAServicesEnvironment, OppServicesCrashHelper.OPP_SERVICES_ERROR_ENVIRONMENT);
        Intrinsics.checkNotNullParameter(lVar, "apiClient");
        Intrinsics.checkNotNullParameter(hVar, "decoder");
        Intrinsics.checkNotNullParameter(jVar, "encoder");
        Intrinsics.checkNotNullParameter(deviceTime, "deviceTime");
        Intrinsics.checkNotNullParameter(authInterceptorProvider, "interceptorProvider");
        this.environment = mAServicesEnvironment;
        this.apiClient = lVar;
        this.decoder = hVar;
        this.encoder = jVar;
        this.deviceTime = deviceTime;
        this.interceptorProvider = authInterceptorProvider;
        this.maHeaderProvider = mAHeaderProvider;
        this.addAkamaiHeader = z;
    }

    public static /* synthetic */ ControllerConfiguration copy$default(ControllerConfiguration controllerConfiguration, MAServicesEnvironment mAServicesEnvironment, l lVar, h hVar, j jVar, DeviceTime deviceTime, AuthInterceptorProvider authInterceptorProvider, MAHeaderProvider mAHeaderProvider, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            mAServicesEnvironment = controllerConfiguration.environment;
        }
        if ((i & 2) != 0) {
            lVar = controllerConfiguration.apiClient;
        }
        if ((i & 4) != 0) {
            hVar = controllerConfiguration.decoder;
        }
        if ((i & 8) != 0) {
            jVar = controllerConfiguration.encoder;
        }
        if ((i & 16) != 0) {
            deviceTime = controllerConfiguration.deviceTime;
        }
        if ((i & 32) != 0) {
            authInterceptorProvider = controllerConfiguration.interceptorProvider;
        }
        if ((i & 64) != 0) {
            mAHeaderProvider = controllerConfiguration.maHeaderProvider;
        }
        if ((i & 128) != 0) {
            z = controllerConfiguration.addAkamaiHeader;
        }
        MAHeaderProvider mAHeaderProvider2 = mAHeaderProvider;
        boolean z2 = z;
        DeviceTime deviceTime2 = deviceTime;
        AuthInterceptorProvider authInterceptorProvider2 = authInterceptorProvider;
        return controllerConfiguration.copy(mAServicesEnvironment, lVar, hVar, jVar, deviceTime2, authInterceptorProvider2, mAHeaderProvider2, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAServicesEnvironment getEnvironment() {
        return this.environment;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final l getApiClient() {
        return this.apiClient;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final h getDecoder() {
        return this.decoder;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final j getEncoder() {
        return this.encoder;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final DeviceTime getDeviceTime() {
        return this.deviceTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AuthInterceptorProvider getInterceptorProvider() {
        return this.interceptorProvider;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MAHeaderProvider getMaHeaderProvider() {
        return this.maHeaderProvider;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getAddAkamaiHeader() {
        return this.addAkamaiHeader;
    }

    @NotNull
    public final ControllerConfiguration copy(@NotNull MAServicesEnvironment environment, @NotNull l apiClient, @NotNull h decoder, @NotNull j encoder, @NotNull DeviceTime deviceTime, @NotNull AuthInterceptorProvider interceptorProvider, @Nullable MAHeaderProvider maHeaderProvider, boolean addAkamaiHeader) {
        Intrinsics.checkNotNullParameter(environment, OppServicesCrashHelper.OPP_SERVICES_ERROR_ENVIRONMENT);
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(deviceTime, "deviceTime");
        Intrinsics.checkNotNullParameter(interceptorProvider, "interceptorProvider");
        return new ControllerConfiguration(environment, apiClient, decoder, encoder, deviceTime, interceptorProvider, maHeaderProvider, addAkamaiHeader);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ControllerConfiguration)) {
            return false;
        }
        ControllerConfiguration controllerConfiguration = (ControllerConfiguration) other;
        return Intrinsics.areEqual(this.environment, controllerConfiguration.environment) && Intrinsics.areEqual(this.apiClient, controllerConfiguration.apiClient) && Intrinsics.areEqual(this.decoder, controllerConfiguration.decoder) && Intrinsics.areEqual(this.encoder, controllerConfiguration.encoder) && Intrinsics.areEqual(this.deviceTime, controllerConfiguration.deviceTime) && Intrinsics.areEqual(this.interceptorProvider, controllerConfiguration.interceptorProvider) && Intrinsics.areEqual(this.maHeaderProvider, controllerConfiguration.maHeaderProvider) && this.addAkamaiHeader == controllerConfiguration.addAkamaiHeader;
    }

    public final boolean getAddAkamaiHeader() {
        return this.addAkamaiHeader;
    }

    @NotNull
    public final l getApiClient() {
        return this.apiClient;
    }

    @NotNull
    public final h getDecoder() {
        return this.decoder;
    }

    @NotNull
    public final DeviceTime getDeviceTime() {
        return this.deviceTime;
    }

    @NotNull
    public final j getEncoder() {
        return this.encoder;
    }

    @NotNull
    public final MAServicesEnvironment getEnvironment() {
        return this.environment;
    }

    @NotNull
    public final AuthInterceptorProvider getInterceptorProvider() {
        return this.interceptorProvider;
    }

    @Nullable
    public final MAHeaderProvider getMaHeaderProvider() {
        return this.maHeaderProvider;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.environment.hashCode() * 31) + this.apiClient.hashCode()) * 31) + this.decoder.hashCode()) * 31) + this.encoder.hashCode()) * 31) + this.deviceTime.hashCode()) * 31) + this.interceptorProvider.hashCode()) * 31;
        MAHeaderProvider mAHeaderProvider = this.maHeaderProvider;
        return ((iHashCode + (mAHeaderProvider == null ? 0 : mAHeaderProvider.hashCode())) * 31) + Boolean.hashCode(this.addAkamaiHeader);
    }

    public final void setAddAkamaiHeader(boolean z) {
        this.addAkamaiHeader = z;
    }

    @NotNull
    public String toString() {
        return "ControllerConfiguration(environment=" + this.environment + ", apiClient=" + this.apiClient + ", decoder=" + this.decoder + ", encoder=" + this.encoder + ", deviceTime=" + this.deviceTime + ", interceptorProvider=" + this.interceptorProvider + ", maHeaderProvider=" + this.maHeaderProvider + ", addAkamaiHeader=" + this.addAkamaiHeader + ")";
    }

    @NotNull
    public final ControllerConfiguration withAkamaiHeaders() {
        return copy$default(this, null, null, null, null, null, null, null, true, 127, null);
    }

    public /* synthetic */ ControllerConfiguration(MAServicesEnvironment mAServicesEnvironment, l lVar, h hVar, j jVar, DeviceTime deviceTime, AuthInterceptorProvider authInterceptorProvider, MAHeaderProvider mAHeaderProvider, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mAServicesEnvironment, lVar, hVar, jVar, deviceTime, authInterceptorProvider, (i & 64) != 0 ? null : mAHeaderProvider, (i & 128) != 0 ? false : z);
    }
}
