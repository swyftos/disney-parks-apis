package com.disney.id.android.core.deviceregistration;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.model.Grant;
import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\bH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/id/android/core/deviceregistration/IdentityRegisteredDeviceHolder;", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "<init>", "()V", IdentityBridge.REGISTERED_DEVICE, "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/disney/id/android/core/deviceregistration/RegisteredDevice;", "streamingGrant", "Lcom/disney/id/android/model/Grant;", "get", "set", C4Constants.LogDomain.DEFAULT, "getUnifiedGrant", "getStreamingGrant", "setStreamingGrant", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class IdentityRegisteredDeviceHolder implements RegisteredDeviceHolder {

    @NotNull
    private static final String TAG = "IdentityRegisteredDeviceHolder";

    @NotNull
    private final AtomicReference<RegisteredDevice> registeredDevice = new AtomicReference<>(null);

    @NotNull
    private final AtomicReference<Grant> streamingGrant = new AtomicReference<>(null);
    public static final int $stable = 8;

    @Override // com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder
    @Nullable
    public RegisteredDevice get() {
        RegisteredDevice registeredDevice = this.registeredDevice.get();
        if (registeredDevice != null) {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Returning RegisteredDevice from Memory", null, null, 12, null);
            return registeredDevice;
        }
        Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "No RegisteredDevice Found", null, null, 12, null);
        return registeredDevice;
    }

    @Override // com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder
    @Nullable
    public Grant getStreamingGrant() {
        Grant grant = this.streamingGrant.get();
        if (grant != null) {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Returning Streaming Grant from Memory", null, null, 12, null);
            return grant;
        }
        Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "No Streaming Grant Found", null, null, 12, null);
        return grant;
    }

    @Override // com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder
    @Nullable
    public Grant getUnifiedGrant() {
        RegisteredDevice registeredDevice = this.registeredDevice.get();
        if (registeredDevice != null) {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Returning Unified Grant from Memory", null, null, 12, null);
        } else {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "No Unified Grant Found", null, null, 12, null);
        }
        if (registeredDevice != null) {
            return new Grant(registeredDevice.getAssertion(), registeredDevice.getGrantType());
        }
        return null;
    }

    @Override // com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder
    public void set(@Nullable RegisteredDevice registeredDevice) {
        if (registeredDevice != null) {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Storing RegisteredDevice in Memory", null, null, 12, null);
        } else {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Removing RegisteredDevice from Memory", null, null, 12, null);
        }
        this.registeredDevice.set(registeredDevice);
    }

    @Override // com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder
    public void setStreamingGrant(@Nullable Grant streamingGrant) {
        if (streamingGrant == null) {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Removing Streaming Grant from Memory", null, null, 12, null);
        } else {
            if (streamingGrant.getAssertion().length() == 0 || streamingGrant.getGrantType().length() == 0) {
                Stumper.Companion.w$default(Stumper.INSTANCE, TAG, "Invalid streaming grant: assertion or grantType is missing or empty", null, null, 12, null);
                return;
            }
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Storing Streaming Grant in Memory", null, null, 12, null);
        }
        this.streamingGrant.set(streamingGrant);
    }
}
