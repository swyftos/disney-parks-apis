package com.disney.wdpro.httpclient.authentication;

import com.disney.wdpro.httpclient.authentication.model.UserBaseProfile;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001d\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¢\u0006\u0002\u0010\bJ \u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/UserDataProvider;", "T", "", "provideUserData", "baseProfile", "Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile;", "authToken", "", "(Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile;Ljava/lang/String;)Ljava/lang/Object;", "refreshJwtToken", "swid", "accessToken", "jwtTokenName", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface UserDataProvider<T> {
    T provideUserData(UserBaseProfile baseProfile, String authToken) throws IOException;

    String refreshJwtToken(String swid, String accessToken, String jwtTokenName) throws IOException;
}
