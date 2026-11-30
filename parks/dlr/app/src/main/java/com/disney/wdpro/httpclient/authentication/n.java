package com.disney.wdpro.httpclient.authentication;

import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H&¢\u0006\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/n;", "T", "", "Lcom/disney/wdpro/httpclient/authentication/model/h;", "baseProfile", "", "authToken", "provideUserData", "(Lcom/disney/wdpro/httpclient/authentication/model/h;Ljava/lang/String;)Ljava/lang/Object;", "swid", "accessToken", "jwtTokenName", "refreshJwtToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface n<T> {
    T provideUserData(@NotNull com.disney.wdpro.httpclient.authentication.model.h baseProfile, @NotNull String authToken) throws IOException;

    @NotNull
    String refreshJwtToken(@NotNull String swid, @NotNull String accessToken, @NotNull String jwtTokenName) throws IOException;
}
