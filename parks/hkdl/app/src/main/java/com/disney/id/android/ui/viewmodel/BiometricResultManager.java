package com.disney.id.android.ui.viewmodel;

import com.disney.id.android.uxproxy.UXProxyConstants;
import kn0.a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import ln0.c0;
import ln0.j0;
import ln0.k;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/id/android/ui/viewmodel/BiometricResultManager;", "", "<init>", "()V", "", UXProxyConstants.Telemetry.RESULT_KEY, "", "setAuthenticationResult", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitAuthenticationResult", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lln0/c0;", "authenticationResult", "Lln0/c0;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BiometricResultManager {
    public static final BiometricResultManager INSTANCE = new BiometricResultManager();
    private static final c0<Boolean> authenticationResult = j0.b(0, 0, (a) null, 6, (Object) null);
    public static final int $stable = 8;

    private BiometricResultManager() {
    }

    public final Object awaitAuthenticationResult(Continuation<? super Boolean> continuation) {
        return k.B(authenticationResult, continuation);
    }

    public final Object setAuthenticationResult(boolean z, Continuation<? super Unit> continuation) {
        Object objEmit = authenticationResult.emit(Boxing.boxBoolean(z), continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }
}
