package com.disney.wdpro.httpclient;

import android.accounts.AuthenticatorException;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010#\n\u0002\b\u0005\b\u0016\u0018\u0000 (2\u00020\u0001:\u0001)B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\u000e2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u000f\u001a\u00020\u000e2\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0016¢\u0006\u0004\b\u000f\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001fR\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u001c\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010!R\u0016\u0010\"\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/disney/wdpro/httpclient/c;", "Lcom/disney/wdpro/httpclient/w;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "", "authenticationType", "requesterSwid", "", "", "ignoredStatusCodes", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Lcom/disney/wdpro/httpclient/d0;", "request", "", "intercept", "(Lcom/disney/wdpro/httpclient/d0;)V", "getToken", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/httpclient/f0;", "response", "(Lcom/disney/wdpro/httpclient/f0;)V", "statusCode", "", "interceptResponse", "(I)Z", "shouldRetryRequest", "()Z", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Ljava/lang/String;", "Ljava/util/List;", "Lcom/disney/wdpro/httpclient/d0;", "requiresSecureScope", "Z", "stopRetry", "", "statusCodes", "Ljava/util/Set;", "Companion", "a", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class c implements w {
    private static final int MAX_AUTH_RETRIES = 2;
    private final AuthenticationManager authenticationManager;
    private final String authenticationType;
    private final List<Integer> ignoredStatusCodes;
    private d0<?> request;
    private final String requesterSwid;
    private boolean requiresSecureScope;
    private final Set<Integer> statusCodes;
    private boolean stopRetry;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public c(AuthenticationManager authenticationManager, String str, String str2) {
        this(authenticationManager, str, str2, null, 8, null);
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(str, "authenticationType");
    }

    protected final AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    protected String getToken(String authenticationType, String requesterSwid) throws AuthenticatorException {
        Intrinsics.checkNotNullParameter(authenticationType, "authenticationType");
        try {
            try {
                String authToken = this.authenticationManager.getAuthToken(authenticationType, requesterSwid, this.requiresSecureScope);
                this.requiresSecureScope = false;
                return authToken;
            } catch (AuthenticatorException e) {
                throw e;
            }
        } catch (Throwable th) {
            this.requiresSecureScope = false;
            throw th;
        }
    }

    @Override // com.disney.wdpro.httpclient.e0
    public void intercept(d0<?> request) throws v {
        Intrinsics.checkNotNullParameter(request, "request");
        this.request = request;
        if (this.authenticationType.length() > 0) {
            try {
                request.k("Authorization", "BEARER " + getToken(this.authenticationType, this.requesterSwid));
            } catch (AuthenticatorException e) {
                throw new v(e);
            }
        }
    }

    @Override // com.disney.wdpro.httpclient.g0
    public boolean interceptResponse(int statusCode) {
        return this.statusCodes.contains(Integer.valueOf(statusCode));
    }

    @Override // com.disney.wdpro.httpclient.g0
    public boolean shouldRetryRequest() {
        if (this.stopRetry) {
            return false;
        }
        d0<?> d0Var = this.request;
        Intrinsics.checkNotNull(d0Var);
        return d0Var.h() < 2;
    }

    @JvmOverloads
    public c(AuthenticationManager authenticationManager, String str, String str2, List<Integer> list) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(str, "authenticationType");
        this.authenticationManager = authenticationManager;
        this.authenticationType = str;
        this.requesterSwid = str2;
        this.ignoredStatusCodes = list;
        Set<Integer> setMutableSetOf = SetsKt.mutableSetOf(new Integer[]{401, 403});
        if (list != null) {
            setMutableSetOf.removeAll(list);
        }
        this.statusCodes = setMutableSetOf;
    }

    @Override // com.disney.wdpro.httpclient.g0
    public void intercept(f0<?> response) throws v {
        Intrinsics.checkNotNullParameter(response, "response");
        int iD = response.d();
        if (iD == 401) {
            this.authenticationManager.invalidateAuthToken(this.authenticationType);
        } else {
            if (iD != 403) {
                return;
            }
            if (Intrinsics.areEqual("com.disney.android.guest", this.authenticationType)) {
                this.requiresSecureScope = true;
            } else {
                this.authenticationManager.invalidateAuthToken("com.disney.android.public");
            }
        }
    }

    public /* synthetic */ c(AuthenticationManager authenticationManager, String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(authenticationManager, str, str2, (i & 8) != 0 ? null : list);
    }
}
