package co.ujet.android.api;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "co.ujet.android.api.ApiManager", f = "ApiManager.kt", i = {0, 0}, l = {748}, m = "verifyWebFormUri-gIAlu-s", n = {"this", "verifyApiRequestEvent"}, s = {"L$0", "L$1"})
final class ApiManager$verifyWebFormUri$1 extends ContinuationImpl {
    public /* synthetic */ Object a;
    public final /* synthetic */ ApiManager b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiManager$verifyWebFormUri$1(ApiManager apiManager, Continuation continuation) {
        super(continuation);
        this.b = apiManager;
    }

    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        Object objA = this.b.a((String) null, (Continuation) this);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Result.box-impl(objA);
    }
}
