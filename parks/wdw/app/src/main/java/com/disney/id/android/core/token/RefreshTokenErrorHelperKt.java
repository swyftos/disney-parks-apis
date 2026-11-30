package com.disney.id.android.core.token;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"ERRORS_REQUIRING_LOGOUT", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "getERRORS_REQUIRING_LOGOUT", "()Ljava/util/Set;", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class RefreshTokenErrorHelperKt {

    @NotNull
    private static final Set<String> ERRORS_REQUIRING_LOGOUT = SetsKt.setOf(new String[]{"invalid_client", "invalid_grant", "unauthorized_client", "unsupported_grant_type", "invalid_scope", "access_denied", "expired_token", "jwt.invalid", "token-request.invalid", "client_not_found", "authorization_invalid_or_expired_token"});

    @NotNull
    public static final Set<String> getERRORS_REQUIRING_LOGOUT() {
        return ERRORS_REQUIRING_LOGOUT;
    }
}
