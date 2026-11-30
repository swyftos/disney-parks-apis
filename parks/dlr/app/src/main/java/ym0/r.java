package ym0;

import bn0.s0;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\"\b\u0002\u0010\n\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\t¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\r\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u000e8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lym0/r;", "E", "Lym0/e;", "", "capacity", "Lym0/a;", "onBufferOverflow", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILym0/a;Lkotlin/jvm/functions/Function1;)V", "element", "", "isSendOp", "Lym0/k;", "z1", "(Ljava/lang/Object;Z)Ljava/lang/Object;", "y1", "p", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Ljava/lang/Object;)Ljava/lang/Object;", "m", "I", "n", "Lym0/a;", "C0", "()Z", "isConflatedDropOldest", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConflatedBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConflatedBufferedChannel.kt\nkotlinx/coroutines/channels/ConflatedBufferedChannel\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n*L\n1#1,90:1\n1047#2,2:91\n1009#2,2:93\n1009#2,2:95\n1047#2,2:97\n*S KotlinDebug\n*F\n+ 1 ConflatedBufferedChannel.kt\nkotlinx/coroutines/channels/ConflatedBufferedChannel\n*L\n33#1:91,2\n45#1:93,2\n77#1:95,2\n80#1:97,2\n*E\n"})
public class r<E> extends e<E> {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final int capacity;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    private final a onBufferOverflow;

    public r(int i, @NotNull a aVar, @Nullable Function1<? super E, Unit> function1) {
        super(i, function1);
        this.capacity = i;
        this.onBufferOverflow = aVar;
        if (aVar == a.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + Reflection.getOrCreateKotlinClass(e.class).getSimpleName() + " instead").toString());
        }
        if (i >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i + " was specified").toString());
    }

    static /* synthetic */ <E> Object x1(r<E> rVar, E e, Continuation<? super Unit> continuation) throws Throwable {
        s0 s0VarC;
        Object objZ1 = rVar.z1(e, true);
        if (!(objZ1 instanceof k.Closed)) {
            return Unit.INSTANCE;
        }
        k.e(objZ1);
        Function1<E, Unit> function1 = rVar.onUndeliveredElement;
        if (function1 == null || (s0VarC = bn0.x.c(function1, e, null, 2, null)) == null) {
            throw rVar.o0();
        }
        ExceptionsKt.addSuppressed(s0VarC, rVar.o0());
        throw s0VarC;
    }

    private final Object y1(E element, boolean isSendOp) {
        Function1<E, Unit> function1;
        s0 s0VarC;
        Object objE = super.e(element);
        if (k.j(objE) || k.h(objE)) {
            return objE;
        }
        if (!isSendOp || (function1 = this.onUndeliveredElement) == null || (s0VarC = bn0.x.c(function1, element, null, 2, null)) == null) {
            return k.INSTANCE.c(Unit.INSTANCE);
        }
        throw s0VarC;
    }

    private final Object z1(E element, boolean isSendOp) {
        return this.onBufferOverflow == a.DROP_LATEST ? y1(element, isSendOp) : n1(element);
    }

    @Override // ym0.e
    protected boolean C0() {
        return this.onBufferOverflow == a.DROP_OLDEST;
    }

    @Override // ym0.e, ym0.y
    @NotNull
    public Object e(E element) {
        return z1(element, false);
    }

    @Override // ym0.e, ym0.y
    @Nullable
    public Object p(E e, @NotNull Continuation<? super Unit> continuation) {
        return x1(this, e, continuation);
    }
}
