package com.disney.id.android.streaminginterface;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.deviceregistration.RegisteredDevice;
import com.disney.id.android.core.token.JWT;
import com.disney.id.android.core.token.JWTBuilder;
import com.disney.id.android.model.Grant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\f\u001a\u00020\r*\u00020\u0002H\u0000\"\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0018\u0010\t\u001a\u00020\n*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000b¨\u0006\u000e"}, d2 = {"assertionJWT", "Lcom/disney/id/android/core/token/JWT;", "Lcom/disney/id/android/model/Grant;", "getAssertionJWT", "(Lcom/disney/id/android/model/Grant;)Lcom/disney/id/android/core/token/JWT;", "deviceID", C4Constants.LogDomain.DEFAULT, "getDeviceID", "(Lcom/disney/id/android/model/Grant;)Ljava/lang/String;", "isLegacy", C4Constants.LogDomain.DEFAULT, "(Lcom/disney/id/android/model/Grant;)Z", "asRegisteredDevice", "Lcom/disney/id/android/core/deviceregistration/RegisteredDevice;", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class GrantExtensionsKt {
    @NotNull
    public static final RegisteredDevice asRegisteredDevice(@NotNull Grant grant) {
        Intrinsics.checkNotNullParameter(grant, "<this>");
        String assertion = grant.getAssertion();
        String grantType = grant.getGrantType();
        String deviceID = getDeviceID(grant);
        if (deviceID == null) {
            deviceID = C4Constants.LogDomain.DEFAULT;
        }
        return new RegisteredDevice(assertion, grantType, "mobile", deviceID, null, null, IdentityBridge.BIOMETRICS_AUTH_TYPE, false, 0, null);
    }

    private static final JWT getAssertionJWT(Grant grant) {
        return JWTBuilder.jwtFromString$IdentitySDK_release$default(new JWTBuilder(), grant.getAssertion(), null, 2, null);
    }

    @Nullable
    public static final String getDeviceID(@NotNull Grant grant) {
        Intrinsics.checkNotNullParameter(grant, "<this>");
        JWT assertionJWT = getAssertionJWT(grant);
        if (assertionJWT != null) {
            return assertionJWT.getSubject();
        }
        return null;
    }

    public static final boolean isLegacy(@NotNull Grant grant) {
        String issuer;
        Intrinsics.checkNotNullParameter(grant, "<this>");
        JWT assertionJWT = getAssertionJWT(grant);
        if (assertionJWT == null || (issuer = assertionJWT.getIssuer()) == null) {
            return false;
        }
        return StringsKt.contains(issuer, "bamtech", true);
    }
}
