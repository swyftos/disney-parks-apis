package com.allegion.accesssdk.interfaces;

import com.allegion.accesssdk.delegates.AuthenticateDelegate;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u000e"}, d2 = {"Lcom/allegion/accesssdk/interfaces/AuthenticationManagement;", "", "isAuthenticated", "", "()Z", "authenticate", "", "request", "Lcom/allegion/accesssdk/interfaces/BaseAuthenticateRequest;", "completion", "Lcom/allegion/accesssdk/delegates/AuthenticateDelegate;", "updateConnectedAccountAccessToken", "accessToken", "", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface AuthenticationManagement {
    void authenticate(@NotNull BaseAuthenticateRequest request, @NotNull AuthenticateDelegate completion) throws MobileAccessException;

    boolean isAuthenticated();

    void updateConnectedAccountAccessToken(@NotNull String accessToken) throws MobileAccessException;
}
