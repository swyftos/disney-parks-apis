package com.allegion.accesssdk.models.responses;

import com.allegion.accesssdk.BuildConfig;
import com.allegion.accesssdk.enums.PayloadState;
import com.allegion.accesssdk.interfaces.DeviceAccessible;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/allegion/accesssdk/models/responses/AccessResponse;", "", BuildConfig.DEVICE_KEY_REFERENCE, "Lcom/allegion/accesssdk/interfaces/DeviceAccessible;", "state", "Lcom/allegion/accesssdk/enums/PayloadState;", "(Lcom/allegion/accesssdk/interfaces/DeviceAccessible;Lcom/allegion/accesssdk/enums/PayloadState;)V", "getDevice", "()Lcom/allegion/accesssdk/interfaces/DeviceAccessible;", "getState", "()Lcom/allegion/accesssdk/enums/PayloadState;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AccessResponse {

    @NotNull
    private final DeviceAccessible device;

    @NotNull
    private final PayloadState state;

    public static /* synthetic */ AccessResponse copy$default(AccessResponse accessResponse, DeviceAccessible deviceAccessible, PayloadState payloadState, int i, Object obj) {
        if ((i & 1) != 0) {
            deviceAccessible = accessResponse.device;
        }
        if ((i & 2) != 0) {
            payloadState = accessResponse.state;
        }
        return accessResponse.copy(deviceAccessible, payloadState);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DeviceAccessible getDevice() {
        return this.device;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PayloadState getState() {
        return this.state;
    }

    @NotNull
    public final AccessResponse copy(@NotNull DeviceAccessible device, @NotNull PayloadState state) {
        Intrinsics.checkNotNullParameter(device, BuildConfig.DEVICE_KEY_REFERENCE);
        Intrinsics.checkNotNullParameter(state, "state");
        return new AccessResponse(device, state);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessResponse)) {
            return false;
        }
        AccessResponse accessResponse = (AccessResponse) other;
        return Intrinsics.areEqual(this.device, accessResponse.device) && this.state == accessResponse.state;
    }

    public int hashCode() {
        return (this.device.hashCode() * 31) + this.state.hashCode();
    }

    @NotNull
    public String toString() {
        return "AccessResponse(device=" + this.device + ", state=" + this.state + ")";
    }

    public AccessResponse(@NotNull DeviceAccessible deviceAccessible, @NotNull PayloadState payloadState) {
        Intrinsics.checkNotNullParameter(deviceAccessible, BuildConfig.DEVICE_KEY_REFERENCE);
        Intrinsics.checkNotNullParameter(payloadState, "state");
        this.device = deviceAccessible;
        this.state = payloadState;
    }

    @NotNull
    public final DeviceAccessible getDevice() {
        return this.device;
    }

    @NotNull
    public final PayloadState getState() {
        return this.state;
    }
}
