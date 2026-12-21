package com.disney.wdpro.profile_ui.lightbox;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.OneIDCallback;
import com.disney.id.android.OneIDError;
import com.disney.id.android.Token;
import com.disney.id.android.TokenCallbackData;
import com.disney.wdpro.dlog.DLog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LightBoxSession.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\bR6\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nj\u0004\u0018\u0001`\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R6\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nj\u0004\u0018\u0001`\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/profile_ui/lightbox/TokenCallbacks;", "Lcom/disney/id/android/OneIDCallback;", "Lcom/disney/id/android/TokenCallbackData;", "<init>", "()V", "tokenData", "", "onSuccess", "(Lcom/disney/id/android/TokenCallbackData;)V", "onFailure", "Lkotlin/Function1;", "Lcom/disney/id/android/Token;", "Lcom/disney/wdpro/profile_ui/lightbox/OneIdTokenAction;", "onSuccessCallback", "Lkotlin/jvm/functions/Function1;", "getOnSuccessCallback", "()Lkotlin/jvm/functions/Function1;", "setOnSuccessCallback", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/disney/id/android/OneIDError;", "Lcom/disney/wdpro/profile_ui/lightbox/OneIdErrorAction;", "onFailureCallback", "getOnFailureCallback", "setOnFailureCallback", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
final class TokenCallbacks implements OneIDCallback<TokenCallbackData> {
    private Function1<? super OneIDError, Unit> onFailureCallback;
    private Function1<? super Token, Unit> onSuccessCallback;

    public final void setOnSuccessCallback(Function1<? super Token, Unit> function1) {
        this.onSuccessCallback = function1;
    }

    public final void setOnFailureCallback(Function1<? super OneIDError, Unit> function1) {
        this.onFailureCallback = function1;
    }

    @Override // com.disney.id.android.OneIDCallback
    public void onSuccess(TokenCallbackData tokenData) {
        Intrinsics.checkNotNullParameter(tokenData, "tokenData");
        DLog.d("OneId TokenCallbackData onSuccess callback called " + tokenData, new Object[0]);
        Function1<? super Token, Unit> function1 = this.onSuccessCallback;
        if (function1 != null) {
            Token token = tokenData.getToken();
            Intrinsics.checkNotNull(token);
            function1.invoke(token);
        }
    }

    @Override // com.disney.id.android.OneIDCallback
    public void onFailure(TokenCallbackData tokenData) {
        Intrinsics.checkNotNullParameter(tokenData, "tokenData");
        DLog.d("OneId TokenCallbackData onFailure callback called " + tokenData, new Object[0]);
        Function1<? super OneIDError, Unit> function1 = this.onFailureCallback;
        if (function1 != null) {
            OneIDError error = tokenData.getError();
            Intrinsics.checkNotNull(error);
            function1.invoke(error);
        }
    }
}
