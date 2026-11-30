package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/model/UIConfig;", C4Constants.LogDomain.DEFAULT, "biometricsEnabled", C4Constants.LogDomain.DEFAULT, "deviceRegistrationStrategy", "Lcom/disney/id/android/model/DeviceRegistrationStrategy;", "<init>", "(Ljava/lang/Boolean;Lcom/disney/id/android/model/DeviceRegistrationStrategy;)V", "getBiometricsEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDeviceRegistrationStrategy", "()Lcom/disney/id/android/model/DeviceRegistrationStrategy;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Lcom/disney/id/android/model/DeviceRegistrationStrategy;)Lcom/disney/id/android/model/UIConfig;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class UIConfig {
    public static final int $stable = 0;

    @SerializedName("biometricsEnabled")
    @Nullable
    private final Boolean biometricsEnabled;

    @SerializedName("deviceRegistrationStrategy")
    @Nullable
    private final DeviceRegistrationStrategy deviceRegistrationStrategy;

    public UIConfig(@Nullable Boolean bool, @Nullable DeviceRegistrationStrategy deviceRegistrationStrategy) {
        this.biometricsEnabled = bool;
        this.deviceRegistrationStrategy = deviceRegistrationStrategy;
    }

    public static /* synthetic */ UIConfig copy$default(UIConfig uIConfig, Boolean bool, DeviceRegistrationStrategy deviceRegistrationStrategy, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = uIConfig.biometricsEnabled;
        }
        if ((i & 2) != 0) {
            deviceRegistrationStrategy = uIConfig.deviceRegistrationStrategy;
        }
        return uIConfig.copy(bool, deviceRegistrationStrategy);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getBiometricsEnabled() {
        return this.biometricsEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeviceRegistrationStrategy getDeviceRegistrationStrategy() {
        return this.deviceRegistrationStrategy;
    }

    @NotNull
    public final UIConfig copy(@Nullable Boolean biometricsEnabled, @Nullable DeviceRegistrationStrategy deviceRegistrationStrategy) {
        return new UIConfig(biometricsEnabled, deviceRegistrationStrategy);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UIConfig)) {
            return false;
        }
        UIConfig uIConfig = (UIConfig) other;
        return Intrinsics.areEqual(this.biometricsEnabled, uIConfig.biometricsEnabled) && this.deviceRegistrationStrategy == uIConfig.deviceRegistrationStrategy;
    }

    @Nullable
    public final Boolean getBiometricsEnabled() {
        return this.biometricsEnabled;
    }

    @Nullable
    public final DeviceRegistrationStrategy getDeviceRegistrationStrategy() {
        return this.deviceRegistrationStrategy;
    }

    public int hashCode() {
        Boolean bool = this.biometricsEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        DeviceRegistrationStrategy deviceRegistrationStrategy = this.deviceRegistrationStrategy;
        return iHashCode + (deviceRegistrationStrategy != null ? deviceRegistrationStrategy.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UIConfig(biometricsEnabled=" + this.biometricsEnabled + ", deviceRegistrationStrategy=" + this.deviceRegistrationStrategy + ")";
    }
}
