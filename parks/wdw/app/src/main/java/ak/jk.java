package ak;

import com.contentsquare.android.internal.features.srm.SrmKeysCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.features.srm.SrmKeysCache$load$1", f = "SrmKeysCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class jk extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SrmKeysCache o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk(SrmKeysCache srmKeysCache, Continuation<? super jk> continuation) {
        super(2, continuation);
        this.o = srmKeysCache;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new jk(this.o, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new jk(this.o, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        SrmKeysCache.b(this.o);
        return Unit.INSTANCE;
    }
}
