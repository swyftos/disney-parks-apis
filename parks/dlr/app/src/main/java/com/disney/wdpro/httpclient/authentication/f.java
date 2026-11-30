package com.disney.wdpro.httpclient.authentication;

import android.accounts.AuthenticatorException;
import android.accounts.NetworkErrorException;
import com.disney.wdpro.dine.util.DineCrashHelper;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0005H&¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0005H&¢\u0006\u0004\b\u0012\u0010\rJ!\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010 \u001a\u00020\u000f\"\u0004\b\u0000\u0010\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\u0010\u001f\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00182\b\u0010\u001f\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH&¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000fH&¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020\u000fH&¢\u0006\u0004\b'\u0010%J\u0017\u0010(\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0018H&¢\u0006\u0004\b(\u0010)J\u0011\u0010+\u001a\u0004\u0018\u00010*H&¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0005H&¢\u0006\u0004\b-\u0010\rJ\u001b\u00100\u001a\u0004\u0018\u00010/2\b\u0010.\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u0005H&¢\u0006\u0004\b3\u0010\u0017R\u0016\u00106\u001a\u0004\u0018\u00010\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0016\u00108\u001a\u0004\u0018\u00010\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u00105R\u0014\u00109\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u0004R\u0014\u0010=\u001a\u00020:8&X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020/8&X¦\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0016\u0010B\u001a\u0004\u0018\u00010\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u00105R\u0016\u0010.\u001a\u0004\u0018\u00010\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u00105R\u0016\u0010E\u001a\u0004\u0018\u00010\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\bD\u00105ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006FÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/f;", "", "", "t", "()Z", "", "authTokenType", "requesterSwid", "requiresSecureScope", "i", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "jwtTokenName", "j", "(Ljava/lang/String;)Ljava/lang/String;", "jwtToken", "", "g", "(Ljava/lang/String;Ljava/lang/String;)V", "f", DineCrashHelper.DINE_APP_CLIENT_ID, "l", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "d", "(Ljava/lang/String;)V", "T", "Lcom/disney/wdpro/httpclient/authentication/model/h;", "baseProfile", "o", "(Lcom/disney/wdpro/httpclient/authentication/model/h;)Ljava/lang/Object;", "swid", "email", "data", "r", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "k", "(Ljava/lang/Object;)Ljava/lang/Object;", "u", "()V", "q", "logout", "b", "()Ljava/lang/Object;", "Lcom/disney/wdpro/httpclient/authentication/model/e;", "c", "()Lcom/disney/wdpro/httpclient/authentication/model/e;", "a", "accessToken", "Lcom/disney/wdpro/httpclient/authentication/model/a;", "p", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/a;", "applicationId", "s", "getUserSwid", "()Ljava/lang/String;", "userSwid", "m", "userEmail", "isUserAuthenticated", "Lcom/disney/wdpro/httpclient/authentication/model/g;", "getTrustLevel", "()Lcom/disney/wdpro/httpclient/authentication/model/g;", "trustLevel", "h", "()Lcom/disney/wdpro/httpclient/authentication/model/a;", "guestAuthTokenStatus", "n", "authZJwtToken", "getAccessToken", "e", "guestData", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface f {
    @Nullable
    String a(@NotNull String clientId) throws JSONException, IOException;

    @Nullable
    <T> T b();

    @Nullable
    com.disney.wdpro.httpclient.authentication.model.e c() throws JSONException, IOException, AuthenticatorException;

    void d(@Nullable String authTokenType);

    @Nullable
    String e();

    @Nullable
    String f(@NotNull String jwtTokenName) throws NetworkErrorException, AuthenticatorException;

    void g(@Nullable String jwtTokenName, @Nullable String jwtToken);

    @Nullable
    String getAccessToken();

    @NotNull
    com.disney.wdpro.httpclient.authentication.model.g getTrustLevel();

    @Nullable
    String getUserSwid();

    @NotNull
    com.disney.wdpro.httpclient.authentication.model.a h() throws IOException;

    @Nullable
    String i(@NotNull String authTokenType, @Nullable String requesterSwid, boolean requiresSecureScope) throws AuthenticatorException;

    boolean isUserAuthenticated();

    @Nullable
    String j(@NotNull String jwtTokenName);

    @Nullable
    <T> T k(@Nullable T data);

    @Nullable
    String l(@NotNull String clientId, @NotNull String authTokenType);

    void logout();

    @Nullable
    String m();

    @Nullable
    String n();

    @Nullable
    <T> T o(@Nullable com.disney.wdpro.httpclient.authentication.model.h baseProfile) throws IOException, AuthenticatorException;

    @Nullable
    com.disney.wdpro.httpclient.authentication.model.a p(@Nullable String accessToken) throws IOException;

    void q();

    <T> void r(@Nullable String swid, @Nullable String email, @Nullable T data);

    void s(@NotNull String applicationId);

    boolean t();

    void u();
}
