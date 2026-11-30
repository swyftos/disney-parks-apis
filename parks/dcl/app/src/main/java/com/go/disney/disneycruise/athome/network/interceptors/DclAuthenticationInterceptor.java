package com.go.disney.disneycruise.athome.network.interceptors;

import android.accounts.AuthenticatorException;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.InterceptException;
import com.disney.wdpro.httpclient.Interceptor;
import com.disney.wdpro.httpclient.Request;
import com.disney.wdpro.httpclient.Response;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.google.common.base.Strings;
import com.google.common.primitives.Ints;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.sasl.packet.SaslNonza;

/* JADX INFO: compiled from: DclAuthenticationInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\u000e\u001a\u00020\u000f2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016J\u001a\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\u0014\u0010\u000e\u001a\u00020\u000f2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/athome/network/interceptors/DclAuthenticationInterceptor;", "Lcom/disney/wdpro/httpclient/Interceptor;", "authManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationType", "", "requesterSwId", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Ljava/lang/String;Ljava/lang/String;)V", "request", "Lcom/disney/wdpro/httpclient/Request;", "requiresSecureScope", "", "stopRetry", "intercept", "", "getToken", SaslNonza.Response.ELEMENT, "Lcom/disney/wdpro/httpclient/Response;", "interceptResponse", AnalyticsAttribute.STATUS_CODE_ATTRIBUTE, "", "shouldRetryRequest", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DclAuthenticationInterceptor implements Interceptor {
    public static final int $stable = 8;
    private final AuthenticationManager authManager;
    private final String authenticationType;
    private Request<?> request;
    private final String requesterSwId;
    private boolean requiresSecureScope;
    private final boolean stopRetry;

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public /* bridge */ /* synthetic */ void interceptException(IOException iOException) {
        super.interceptException(iOException);
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public /* bridge */ /* synthetic */ void responseBodyEnd() {
        super.responseBodyEnd();
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public /* bridge */ /* synthetic */ void responseBodyStart() {
        super.responseBodyStart();
    }

    public DclAuthenticationInterceptor(AuthenticationManager authManager, String authenticationType, String requesterSwId) {
        Intrinsics.checkNotNullParameter(authManager, "authManager");
        Intrinsics.checkNotNullParameter(authenticationType, "authenticationType");
        Intrinsics.checkNotNullParameter(requesterSwId, "requesterSwId");
        this.authManager = authManager;
        this.authenticationType = authenticationType;
        this.requesterSwId = requesterSwId;
    }

    @Override // com.disney.wdpro.httpclient.RequestInterceptor
    public void intercept(Request<?> request) throws InterceptException {
        Intrinsics.checkNotNullParameter(request, "request");
        this.request = request;
        if (Strings.isNullOrEmpty(this.authenticationType)) {
            return;
        }
        try {
            request.putHeader(AbstractCBLWebSocket.HEADER_AUTH, "BEARER " + getToken(this.authenticationType, this.requesterSwId));
        } catch (AuthenticatorException e) {
            DLog.e(e, "AuthenticationFailure while fetching token", new Object[0]);
            throw new InterceptException(e);
        }
    }

    private final String getToken(String authenticationType, String requesterSwId) throws AuthenticatorException {
        try {
            try {
                String authToken = this.authManager.getAuthToken(authenticationType, requesterSwId, this.requiresSecureScope);
                if (authToken == null) {
                    authToken = "";
                }
                this.requiresSecureScope = false;
                return authToken;
            } catch (AuthenticatorException e) {
                DLog.e(e, "Trying to get the authToken type %s", authenticationType);
                throw e;
            }
        } catch (Throwable th) {
            this.requiresSecureScope = false;
            throw th;
        }
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public void intercept(Response<?> response) throws InterceptException {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getStatusCode() == 401) {
            this.authManager.invalidateAuthToken(this.authenticationType);
        }
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public boolean interceptResponse(int statusCode) {
        return Ints.asList(C4Constants.HttpError.AUTH_REQUIRED).contains(Integer.valueOf(statusCode));
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public boolean shouldRetryRequest() {
        Request<?> request = this.request;
        if (request == null || this.stopRetry) {
            return false;
        }
        request.getRetryCount();
        return false;
    }
}
