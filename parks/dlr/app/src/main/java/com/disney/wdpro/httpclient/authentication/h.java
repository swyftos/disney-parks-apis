package com.disney.wdpro.httpclient.authentication;

import android.content.Context;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.httpclient.authentication.model.DisneyToken;
import com.disney.wdpro.httpclient.authentication.model.DisneyUser;
import com.newrelic.agent.android.instrumentation.Instrumented;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001%B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001d\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u00132\b\u0010\u001c\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b$\u0010#J\r\u0010%\u001a\u00020\u0010¢\u0006\u0004\b%\u0010&J!\u0010(\u001a\u00020\u00102\b\u0010'\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020,2\u0006\u0010'\u001a\u00020\u0013¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u0004\u0018\u00010\u00132\u0006\u0010/\u001a\u00020\u0013¢\u0006\u0004\b0\u00101J!\u00103\u001a\u00020\u00102\b\u0010/\u001a\u0004\u0018\u00010\u00132\b\u00102\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b3\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00104R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00106R\u0013\u00109\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b7\u00108R\u0013\u0010=\u001a\u0004\u0018\u00010:8F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006?"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/h;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/httpclient/authentication/a;", "authConfig", "Lcom/disney/wdpro/httpclient/authentication/g;", "authenticatorListener", "Lcom/disney/wdpro/httpclient/a;", "authenticationAnalyticsHelper", "Lcom/disney/wdpro/httpclient/authentication/o;", "userDataStorage", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/httpclient/authentication/a;Lcom/disney/wdpro/httpclient/authentication/g;Lcom/disney/wdpro/httpclient/a;Lcom/disney/wdpro/httpclient/authentication/o;)V", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "user", "", "l", "(Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;)V", "", DineCrashHelper.DINE_APP_CLIENT_ID, "Lcom/disney/wdpro/httpclient/authentication/model/d;", "disneyToken", "j", "(Ljava/lang/String;Lcom/disney/wdpro/httpclient/authentication/model/d;)V", "T", "swid", "email", "data", "m", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "k", "(Ljava/lang/Object;)Ljava/lang/Object;", "authTokenType", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "i", "a", "()V", "appId", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "g", "(Ljava/lang/String;)V", "", "h", "(Ljava/lang/String;)Z", f0.NAME_PROPERTY, "e", "(Ljava/lang/String;)Ljava/lang/String;", "value", "n", "Lcom/disney/wdpro/httpclient/authentication/g;", "Lcom/disney/wdpro/httpclient/a;", "Lcom/disney/wdpro/httpclient/authentication/o;", "f", "()Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "userData", "Lcom/disney/wdpro/httpclient/authentication/model/c;", "c", "()Lcom/disney/wdpro/httpclient/authentication/model/c;", "applications", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class h {

    @NotNull
    public static final String KEY_CLIENT_ID = "KEY_CLIENT_ID";

    @NotNull
    private final com.disney.wdpro.httpclient.a authenticationAnalyticsHelper;

    @NotNull
    private final g authenticatorListener;

    @NotNull
    private final o userDataStorage;

    @Inject
    public h(@NotNull Context context, @NotNull a aVar, @NotNull g gVar, @NotNull com.disney.wdpro.httpclient.a aVar2, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "authConfig");
        Intrinsics.checkNotNullParameter(gVar, "authenticatorListener");
        Intrinsics.checkNotNullParameter(aVar2, "authenticationAnalyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "userDataStorage");
        this.authenticatorListener = gVar;
        this.userDataStorage = oVar;
        this.authenticationAnalyticsHelper = aVar2;
    }

    private final synchronized void l(DisneyUser user) {
        this.userDataStorage.k(user);
        this.authenticationAnalyticsHelper.c(null, "com.disney.account.user", false);
    }

    public final synchronized void a() {
        this.userDataStorage.e("com.disney.account.applications_data");
        this.userDataStorage.c();
    }

    public final synchronized void b(@Nullable String appId, @Nullable String clientId) {
        a();
    }

    @Nullable
    public final com.disney.wdpro.httpclient.authentication.model.c c() {
        return this.userDataStorage.f("com.disney.account.applications_data");
    }

    @Nullable
    public final String d(@NotNull String clientId, @Nullable String authTokenType) {
        Intrinsics.checkNotNullParameter(clientId, DineCrashHelper.DINE_APP_CLIENT_ID);
        PublicToken publicTokenA = this.userDataStorage.a(clientId);
        this.authenticationAnalyticsHelper.d(com.disney.wdpro.httpclient.a.EVENT_RETRIEVE_TOKENS, clientId, authTokenType, publicTokenA != null ? String.valueOf(publicTokenA.getExpired()) : null, publicTokenA != null, false);
        if (publicTokenA != null && publicTokenA.getExpired() < System.currentTimeMillis()) {
            this.userDataStorage.m(clientId);
            return null;
        }
        if (publicTokenA != null) {
            return publicTokenA.getValue();
        }
        return null;
    }

    @Nullable
    public final String e(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, f0.NAME_PROPERTY);
        DisneyUser disneyUserF = f();
        if (disneyUserF != null) {
            return disneyUserF.c(name);
        }
        return null;
    }

    @Nullable
    public final DisneyUser f() {
        return this.userDataStorage.b();
    }

    public final void g(@NotNull String clientId) {
        Intrinsics.checkNotNullParameter(clientId, DineCrashHelper.DINE_APP_CLIENT_ID);
        this.userDataStorage.m(clientId);
    }

    public final boolean h(@NotNull String appId) {
        com.disney.wdpro.httpclient.authentication.model.b bVarA;
        Intrinsics.checkNotNullParameter(appId, "appId");
        com.disney.wdpro.httpclient.authentication.model.c cVarC = c();
        if (cVarC == null || (bVarA = cVarC.a(appId)) == null) {
            return false;
        }
        return bVarA.getIsInformationRequired();
    }

    @Nullable
    public final String i(@NotNull String clientId, @Nullable String authTokenType) {
        Intrinsics.checkNotNullParameter(clientId, DineCrashHelper.DINE_APP_CLIENT_ID);
        return d(clientId, authTokenType);
    }

    public final void j(@NotNull String clientId, @NotNull DisneyToken disneyToken) {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(clientId, DineCrashHelper.DINE_APP_CLIENT_ID);
        Intrinsics.checkNotNullParameter(disneyToken, "disneyToken");
        String ttl = disneyToken.getTtl();
        if (ttl != null) {
            if (ttl.length() > 0) {
                try {
                    jCurrentTimeMillis = System.currentTimeMillis() + (Long.parseLong(ttl) * ((long) 1000));
                } catch (NumberFormatException unused) {
                    jCurrentTimeMillis = -1;
                }
                o oVar = this.userDataStorage;
                String value = disneyToken.getValue();
                Intrinsics.checkNotNull(value);
                oVar.l(clientId, new PublicToken(value, jCurrentTimeMillis));
            }
            this.authenticationAnalyticsHelper.d(com.disney.wdpro.httpclient.a.EVENT_TOKEN_UPDATE, clientId, disneyToken.getType(), ttl, disneyToken.getValue() != null, false);
        }
    }

    @Nullable
    public final <T> T k(@Nullable T data) {
        if (data == null) {
            return null;
        }
        DisneyUser disneyUserF = f();
        if (disneyUserF != null) {
            disneyUserF.e(data);
            l(disneyUserF);
        }
        return data;
    }

    public final <T> void m(@Nullable String swid, @Nullable String email, @Nullable T data) {
        l(new DisneyUser.a().g(swid).c(email).b(data).a());
        this.authenticatorListener.onNewUserData();
    }

    public final void n(@Nullable String name, @Nullable String value) {
        DisneyUser disneyUserF = f();
        if (disneyUserF != null) {
            Intrinsics.checkNotNull(value);
            disneyUserF.f(name, value);
            l(disneyUserF);
        }
    }
}
