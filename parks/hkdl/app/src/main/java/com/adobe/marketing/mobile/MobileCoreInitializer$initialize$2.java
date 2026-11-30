package com.adobe.marketing.mobile;

import android.app.Application;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.adobe.marketing.mobile.MobileCoreInitializer$initialize$2", f = "MobileCoreInitializer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MobileCoreInitializer$initialize$2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    int j;
    final /* synthetic */ MobileCoreInitializer k;
    final /* synthetic */ Application l;
    final /* synthetic */ AdobeCallback<?> m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MobileCoreInitializer$initialize$2(MobileCoreInitializer mobileCoreInitializer, Application application, AdobeCallback<?> adobeCallback, Continuation<? super MobileCoreInitializer$initialize$2> continuation) {
        super(2, continuation);
        this.k = mobileCoreInitializer;
        this.l = application;
        this.m = adobeCallback;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MobileCoreInitializer$initialize$2(this.k, this.l, this.m, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.j != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.k.f(this.k.extensionDiscovery.a(this.l), this.m);
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
