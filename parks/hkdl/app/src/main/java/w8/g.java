package w8;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lw8/g;", "T", "Lln0/j;", "Lkn0/y;", "channel", "<init>", "(Lkn0/y;)V", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkn0/y;", "getChannel", "()Lkn0/y;", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class g<T> implements ln0.j<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final kn0.y<T> channel;

    /* JADX WARN: Multi-variable type inference failed */
    public g(kn0.y<? super T> yVar) {
        Intrinsics.checkNotNullParameter(yVar, "channel");
        this.channel = yVar;
    }

    public Object emit(T t, Continuation<? super Unit> continuation) {
        Object objO = this.channel.o(t, continuation);
        return objO == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objO : Unit.INSTANCE;
    }
}
