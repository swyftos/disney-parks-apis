package com.disney.id.android.network.interceptors;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.session.Session;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AuthorizationInterceptor.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@DebugMetadata(c = "com.disney.id.android.network.interceptors.AuthorizationInterceptor$addAuthorizationHeader$authorizationValue$1$1", f = "AuthorizationInterceptor.kt", i = {0}, l = {88}, m = "invokeSuspend", n = {"$this$runBlocking"}, s = {"L$0"})
final class AuthorizationInterceptor$addAuthorizationHeader$authorizationValue$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AuthorizationInterceptor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthorizationInterceptor$addAuthorizationHeader$authorizationValue$1$1(AuthorizationInterceptor authorizationInterceptor, Continuation<? super AuthorizationInterceptor$addAuthorizationHeader$authorizationValue$1$1> continuation) {
        super(2, continuation);
        this.this$0 = authorizationInterceptor;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> authorizationInterceptor$addAuthorizationHeader$authorizationValue$1$1 = new AuthorizationInterceptor$addAuthorizationHeader$authorizationValue$1$1(this.this$0, continuation);
        authorizationInterceptor$addAuthorizationHeader$authorizationValue$1$1.L$0 = obj;
        return authorizationInterceptor$addAuthorizationHeader$authorizationValue$1$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws IOException {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = coroutineScope;
            this.label = 1;
            if (Session.refreshToken$default((Session) this.this$0.sessionProvider.get(), null, null, (Continuation) this, 3, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Guest guest = this.this$0.getGuestHolder$IdentitySDK_release().get();
        Token token = guest != null ? guest.getToken() : null;
        if (token != null) {
            String str = "BEARER " + token.getAccessToken();
            if (str != null) {
                return str;
            }
        }
        Stumper.e$default(this.this$0.getStumper$IdentitySDK_release(), "AuthorizationInterceptor", "Failed to retrieve token during the interceptor process.", null, null, 12, null);
        throw new IOException("Failed to retrieve token during the interceptor process.");
    }
}
