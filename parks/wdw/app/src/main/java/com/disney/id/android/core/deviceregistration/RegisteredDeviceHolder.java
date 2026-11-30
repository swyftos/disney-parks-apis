package com.disney.id.android.core.deviceregistration;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.model.Grant;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\n\u0010\t\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", C4Constants.LogDomain.DEFAULT, "get", "Lcom/disney/id/android/core/deviceregistration/RegisteredDevice;", "set", C4Constants.LogDomain.DEFAULT, IdentityBridge.REGISTERED_DEVICE, "getUnifiedGrant", "Lcom/disney/id/android/model/Grant;", "getStreamingGrant", "setStreamingGrant", "streamingGrant", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface RegisteredDeviceHolder {
    @Nullable
    RegisteredDevice get();

    @Nullable
    Grant getStreamingGrant();

    @Nullable
    Grant getUnifiedGrant();

    void set(@Nullable RegisteredDevice registeredDevice);

    void setStreamingGrant(@Nullable Grant streamingGrant);
}
