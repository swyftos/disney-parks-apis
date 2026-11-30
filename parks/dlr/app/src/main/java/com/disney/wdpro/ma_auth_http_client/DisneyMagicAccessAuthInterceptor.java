package com.disney.wdpro.ma_auth_http_client;

import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.v;
import com.disney.wdpro.httpclient.w;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\t\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma_auth_http_client/DisneyMagicAccessAuthInterceptor;", "Lcom/disney/wdpro/httpclient/w;", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;", "authProvider", "<init>", "(Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;)V", "Lcom/disney/wdpro/httpclient/d0;", "request", "", "intercept", "(Lcom/disney/wdpro/httpclient/d0;)V", "Lcom/disney/wdpro/httpclient/f0;", "response", "(Lcom/disney/wdpro/httpclient/f0;)V", "", "statusCode", "", "interceptResponse", "(I)Z", "shouldRetryRequest", "()Z", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;", "Companion", "ma-auth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DisneyMagicAccessAuthInterceptor implements w {

    @NotNull
    private static final String BEARER = "BEARER";

    @NotNull
    private final DisneyMagicAccessAuthProvider authProvider;

    public DisneyMagicAccessAuthInterceptor(@NotNull DisneyMagicAccessAuthProvider disneyMagicAccessAuthProvider) {
        Intrinsics.checkNotNullParameter(disneyMagicAccessAuthProvider, "authProvider");
        this.authProvider = disneyMagicAccessAuthProvider;
    }

    public void intercept(@Nullable f0<?> response) {
    }

    public /* bridge */ /* synthetic */ void interceptException(IOException iOException) {
        super/*com.disney.wdpro.httpclient.g0*/.interceptException(iOException);
    }

    public boolean interceptResponse(int statusCode) {
        return CollectionsKt.listOf(new Integer[]{401, 403}).contains(Integer.valueOf(statusCode));
    }

    public /* bridge */ /* synthetic */ void responseBodyEnd() {
        super/*com.disney.wdpro.httpclient.g0*/.responseBodyEnd();
    }

    public /* bridge */ /* synthetic */ void responseBodyStart() {
        super/*com.disney.wdpro.httpclient.g0*/.responseBodyStart();
    }

    public boolean shouldRetryRequest() {
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.httpclient.v */
    public void intercept(@Nullable d0<?> request) throws v {
        String accessToken = this.authProvider.getAccessToken();
        if (accessToken == null) {
            throw new v("No Token provided.");
        }
        if (request != null) {
            request.k("Authorization", "BEARER " + accessToken);
        }
    }
}
