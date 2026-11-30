package com.disney.id.android.bridge;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.configuration.IdentityConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdentityBridge.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0004\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0005"}, d2 = {"guestKey", "", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "tokenKey", "registeredDeviceKey", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class IdentityBridgeKt {
    public static final String guestKey(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<this>");
        return identityConfig.getClientId() + ".guest";
    }

    public static final String tokenKey(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<this>");
        return identityConfig.getClientId() + ".token";
    }

    public static final String registeredDeviceKey(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<this>");
        return identityConfig.getClientId() + ".registered_device";
    }
}
