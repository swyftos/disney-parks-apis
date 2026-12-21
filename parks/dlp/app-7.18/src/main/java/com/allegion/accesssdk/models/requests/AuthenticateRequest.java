package com.allegion.accesssdk.models.requests;

import com.allegion.accesssdk.interfaces.BaseAuthenticateRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/allegion/accesssdk/models/requests/AuthenticateRequest;", "Lcom/allegion/accesssdk/interfaces/BaseAuthenticateRequest;", "idToken", "", "accessToken", "(Ljava/lang/String;Ljava/lang/String;)V", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AuthenticateRequest extends BaseAuthenticateRequest {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticateRequest(@NotNull String str, @NotNull String str2) {
        super(str, str2);
        Intrinsics.checkNotNullParameter(str, "idToken");
        Intrinsics.checkNotNullParameter(str2, "accessToken");
    }
}
