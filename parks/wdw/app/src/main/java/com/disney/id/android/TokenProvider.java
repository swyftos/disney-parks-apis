package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.model.Grant;
import com.disney.id.android.model.SIResult;
import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H¦@¢\u0006\u0002\u0010\u0005J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H¦@¢\u0006\u0002\u0010\u0005J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H¦@¢\u0006\u0002\u0010\u0005J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003H¦@¢\u0006\u0002\u0010\u0005J(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/TokenProvider;", C4Constants.LogDomain.DEFAULT, "getGrant", "Lcom/disney/id/android/model/SIResult;", "Lcom/disney/id/android/model/Grant;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProviderTokenWithoutRefresh", "Lcom/disney/id/android/model/Token;", "getProviderToken", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "resetGrant", C4Constants.LogDomain.DEFAULT, "setDevice", "grant", "token", "(Lcom/disney/id/android/model/Grant;Lcom/disney/id/android/model/Token;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setAuthenticatedToken", "(Lcom/disney/id/android/model/Token;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IdentityStreamingInterface"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface TokenProvider {
    @Nullable
    Object getGrant(@NotNull Continuation<? super SIResult<Grant>> continuation);

    @Nullable
    Object getProviderToken(@NotNull Continuation<? super SIResult<com.disney.id.android.model.Token>> continuation);

    @Nullable
    Object getProviderTokenWithoutRefresh(@NotNull Continuation<? super SIResult<com.disney.id.android.model.Token>> continuation);

    @Nullable
    Object refreshToken(@NotNull Continuation<? super SIResult<com.disney.id.android.model.Token>> continuation);

    @Nullable
    Object resetGrant(@NotNull Continuation<? super SIResult<Unit>> continuation);

    @Nullable
    Object setAuthenticatedToken(@Nullable com.disney.id.android.model.Token token, @NotNull Continuation<? super SIResult<Unit>> continuation);

    @Nullable
    Object setDevice(@Nullable Grant grant, @Nullable com.disney.id.android.model.Token token, @NotNull Continuation<? super SIResult<Unit>> continuation);
}
