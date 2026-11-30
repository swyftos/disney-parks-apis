package com.disney.id.android.bridge;

import com.disney.id.android.core.configuration.IdentityConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0004\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\b\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\t"}, d2 = {"guestKey", "", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "userKey", "tokenKey", "registeredDeviceKey", "deviceTokenKey", "streamingGrantKey", "streamingTokenKey", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class IdentityBridgeKt {
    public static final String deviceTokenKey(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<this>");
        return identityConfig.getClientId() + ".device_token";
    }

    public static final String guestKey(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<this>");
        return identityConfig.getClientId() + ".guest";
    }

    public static final String registeredDeviceKey(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<this>");
        return identityConfig.getClientId() + ".registeredDevice";
    }

    public static final String streamingGrantKey(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<this>");
        return identityConfig.getClientId() + ".streaming_grant";
    }

    public static final String streamingTokenKey(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<this>");
        return identityConfig.getClientId() + ".streaming_token";
    }

    public static final String tokenKey(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<this>");
        return identityConfig.getClientId() + ".token";
    }

    public static final String userKey(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<this>");
        return identityConfig.getClientId() + ".user";
    }
}
