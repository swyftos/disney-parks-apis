package yj;

import com.contentsquare.android.internal.features.srm.SrmKeysCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.features.srm.SrmKeysCache$load$1", f = "SrmKeysCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class jk extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SrmKeysCache j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk(SrmKeysCache srmKeysCache, Continuation<? super jk> continuation) {
        super(2, continuation);
        this.j = srmKeysCache;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new jk(this.j, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new jk(this.j, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        SrmKeysCache.b(this.j);
        return Unit.INSTANCE;
    }
}
