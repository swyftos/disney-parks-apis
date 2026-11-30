package com.disney.commerce.hkdlcommercelib.extensions;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import retrofit2.Response;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n"}, d2 = {"<anonymous>", "Lretrofit2/Response;", "T"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.extensions.CommerceXKt$dpaSafeApiCall$response$1", f = "CommerceX.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class CommerceXKt$dpaSafeApiCall$response$1<T> extends SuspendLambda implements Function1<Continuation<? super Response<T>>, Object> {
    final /* synthetic */ Function1<Continuation<? super Response<T>>, Object> $block;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CommerceXKt$dpaSafeApiCall$response$1(Function1<? super Continuation<? super Response<T>>, ? extends Object> function1, Continuation<? super CommerceXKt$dpaSafeApiCall$response$1> continuation) {
        super(1, continuation);
        this.$block = function1;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CommerceXKt$dpaSafeApiCall$response$1(this.$block, continuation);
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
        Function1<Continuation<? super Response<T>>, Object> function1 = this.$block;
        this.label = 1;
        Object objInvoke = function1.invoke(this);
        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
    }

    public final Object invoke(Continuation<? super Response<T>> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }
}
