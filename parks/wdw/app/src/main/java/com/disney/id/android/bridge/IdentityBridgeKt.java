package com.disney.id.android.bridge;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.configuration.IdentityConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0004\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\b\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\t"}, d2 = {"guestKey", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/core/configuration/IdentityConfig;", "userKey", "tokenKey", "registeredDeviceKey", "deviceTokenKey", "streamingGrantKey", "streamingTokenKey", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class IdentityBridgeKt {
    @NotNull
    public static final String deviceTokenKey(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<this>");
        return identityConfig.getClientId() + ".device_token";
    }

    @NotNull
    public static final String guestKey(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<this>");
        return identityConfig.getClientId() + ".guest";
    }

    @NotNull
    public static final String registeredDeviceKey(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<this>");
        return identityConfig.getClientId() + ".registeredDevice";
    }

    @NotNull
    public static final String streamingGrantKey(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<this>");
        return identityConfig.getClientId() + ".streaming_grant";
    }

    @NotNull
    public static final String streamingTokenKey(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<this>");
        return identityConfig.getClientId() + ".streaming_token";
    }

    @NotNull
    public static final String tokenKey(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<this>");
        return identityConfig.getClientId() + ".token";
    }

    @NotNull
    public static final String userKey(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<this>");
        return identityConfig.getClientId() + ".user";
    }
}
