package com.disney.id.android.core.recaptcha;

import android.app.Application;
import com.google.android.recaptcha.Recaptcha;
import com.google.android.recaptcha.RecaptchaClient;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/google/android/recaptcha/RecaptchaClient;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/google/android/recaptcha/RecaptchaClient;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.id.android.core.recaptcha.IdentityRecaptchaProvider$getClient$client$1", f = "IdentityRecaptchaProvider.kt", i = {}, l = {308}, m = "invokeSuspend", n = {}, s = {})
final class IdentityRecaptchaProvider$getClient$client$1 extends SuspendLambda implements Function2<p0, Continuation<? super RecaptchaClient>, Object> {
    final /* synthetic */ Application $application;
    final /* synthetic */ String $siteKey;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IdentityRecaptchaProvider$getClient$client$1(Application application, String str, Continuation<? super IdentityRecaptchaProvider$getClient$client$1> continuation) {
        super(2, continuation);
        this.$application = application;
        this.$siteKey = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IdentityRecaptchaProvider$getClient$client$1(this.$application, this.$siteKey, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        Recaptcha recaptcha = Recaptcha.INSTANCE;
        Application application = this.$application;
        String str = this.$siteKey;
        this.label = 1;
        Object objFetchClient = recaptcha.fetchClient(application, str, this);
        return objFetchClient == coroutine_suspended ? coroutine_suspended : objFetchClient;
    }

    public final Object invoke(p0 p0Var, Continuation<? super RecaptchaClient> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
