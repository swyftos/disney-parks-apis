package com.disney.wdpro.httpclient.authentication;

import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.httpclient.authentication.model.DisneyUser;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u0004\"\b\b\u0000\u0010\t*\u00020\u00012\u0006\u0010\n\u001a\u00028\u0000H&¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\t*\u00020\u00012\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H&¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u0014H&¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0014H&¢\u0006\u0004\b\"\u0010\u001aJ\u0017\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H&¢\u0006\u0004\b'\u0010\u0012J\u000f\u0010(\u001a\u00020#H&¢\u0006\u0004\b(\u0010)ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006*À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/o;", "", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "user", "", "k", "(Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;)V", "b", "()Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "T", "compactProfile", "g", "(Ljava/lang/Object;)V", "Ljava/lang/Class;", DineCrashHelper.DINE_RESERVATION_TYPE, "j", "(Ljava/lang/Class;)Ljava/lang/Object;", "h", "()V", "c", "", "appName", "Lcom/disney/wdpro/httpclient/authentication/model/c;", "f", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/c;", "e", "(Ljava/lang/String;)V", DineCrashHelper.DINE_APP_CLIENT_ID, "Lcom/disney/wdpro/httpclient/authentication/l;", "token", "l", "(Ljava/lang/String;Lcom/disney/wdpro/httpclient/authentication/l;)V", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/l;", "m", "Lcom/disney/wdpro/httpclient/g;", "sessionEvent", "d", "(Lcom/disney/wdpro/httpclient/g;)V", "n", "i", "()Lcom/disney/wdpro/httpclient/g;", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface o {
    @Nullable
    PublicToken a(@NotNull String clientId);

    @Nullable
    DisneyUser b();

    void c();

    void d(@NotNull com.disney.wdpro.httpclient.g sessionEvent);

    void e(@NotNull String appName);

    @Nullable
    com.disney.wdpro.httpclient.authentication.model.c f(@NotNull String appName);

    <T> void g(@NotNull T compactProfile);

    void h();

    @NotNull
    com.disney.wdpro.httpclient.g i();

    @Nullable
    <T> T j(@NotNull Class<?> type);

    void k(@NotNull DisneyUser user);

    void l(@NotNull String clientId, @NotNull PublicToken token);

    void m(@NotNull String clientId);

    void n();
}
