package com.disney.wdpro.dash.dash_secure;

import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dash/dash_secure/c;", "Lcom/disney/wdpro/dash/dash_secure/a;", "Lcom/disney/wdpro/dash/couchbase/j;", "couchBaseEnvironment", "Lcom/disney/wdpro/httpclient/l;", "httpApiClient", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/dash/couchbase/j;Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/httpclient/authentication/f;)V", "", "getSessionId", "()Ljava/lang/String;", "Lcom/disney/wdpro/dash/couchbase/j;", "Lcom/disney/wdpro/httpclient/l;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Companion", "a", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements a {

    @NotNull
    private static final String SESSION_ERROR_MESSAGE = "Set-Cookie is required, Got expired token when Authenticating";

    @NotNull
    private static final String SESSION_ID_HEADER_KEY = "Set-Cookie";

    @NotNull
    private static final String SESSION_PATH = "_session";

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.j couchBaseEnvironment;

    @NotNull
    private final com.disney.wdpro.httpclient.l httpApiClient;

    @Inject
    public c(@NotNull com.disney.wdpro.dash.couchbase.j jVar, @NotNull com.disney.wdpro.httpclient.l lVar, @NotNull com.disney.wdpro.httpclient.authentication.f fVar) {
        Intrinsics.checkNotNullParameter(jVar, "couchBaseEnvironment");
        Intrinsics.checkNotNullParameter(lVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.couchBaseEnvironment = jVar;
        this.httpApiClient = lVar;
        this.authenticationManager = fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(String str, com.disney.wdpro.httpclient.d0 d0Var) {
        if (d0Var != null) {
            d0Var.k("Authorization", "Bearer " + str);
        }
    }

    @Override // com.disney.wdpro.dash.dash_secure.a
    @NotNull
    public String getSessionId() throws IOException {
        String str;
        final String strN = this.authenticationManager.n();
        List<String> list = this.httpApiClient.i(this.couchBaseEnvironment.getPrivateSessionUrl(), Void.class).x(new com.disney.wdpro.httpclient.e0() { // from class: com.disney.wdpro.dash.dash_secure.b
            @Override // com.disney.wdpro.httpclient.e0
            public final void intercept(com.disney.wdpro.httpclient.d0 d0Var) {
                c.b(strN, d0Var);
            }
        }).f(SESSION_PATH).c().m().i().b().get(SESSION_ID_HEADER_KEY);
        if (list == null || (str = (String) CollectionsKt.firstOrNull(list)) == null) {
            throw new IOException(SESSION_ERROR_MESSAGE);
        }
        try {
            return (String) StringsKt.split$default((CharSequence) StringsKt.split$default((CharSequence) str, new String[]{AnalyticsContextData.SEMICOLON_SYMBOL}, false, 0, 6, (Object) null).get(0), new String[]{AnalyticsContextData.EQUALS_SYMBOL}, false, 0, 6, (Object) null).get(1);
        } catch (IndexOutOfBoundsException e) {
            throw new IOException(e.getMessage());
        }
    }
}
