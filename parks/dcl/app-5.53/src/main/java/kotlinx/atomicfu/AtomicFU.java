package kotlinx.atomicfu;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: AtomicFU.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0007\u001a\u001f\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\b2\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\n\u001a\u0015\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\u000b\u001a\u001f\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\f2\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u000e\u001a\u0015\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\f¢\u0006\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, d2 = {"T", "initial", "Lkotlinx/atomicfu/TraceBase;", "trace", "Lkotlinx/atomicfu/AtomicRef;", "atomic", "(Ljava/lang/Object;Lkotlinx/atomicfu/TraceBase;)Lkotlinx/atomicfu/AtomicRef;", "(Ljava/lang/Object;)Lkotlinx/atomicfu/AtomicRef;", HttpUrl.FRAGMENT_ENCODE_SET, "Lkotlinx/atomicfu/AtomicInt;", "(ILkotlinx/atomicfu/TraceBase;)Lkotlinx/atomicfu/AtomicInt;", "(I)Lkotlinx/atomicfu/AtomicInt;", HttpUrl.FRAGMENT_ENCODE_SET, "Lkotlinx/atomicfu/AtomicLong;", "(JLkotlinx/atomicfu/TraceBase;)Lkotlinx/atomicfu/AtomicLong;", "(J)Lkotlinx/atomicfu/AtomicLong;", "atomicfu"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "AtomicFU")
public final class AtomicFU {
    public static final <T> AtomicRef<T> atomic(T t, TraceBase traceBase) {
        Intrinsics.checkNotNullParameter(traceBase, "trace");
        return new AtomicRef<>(t, traceBase);
    }

    public static final <T> AtomicRef<T> atomic(T t) {
        return atomic(t, TraceBase.None.INSTANCE);
    }

    public static final AtomicInt atomic(int i, TraceBase traceBase) {
        Intrinsics.checkNotNullParameter(traceBase, "trace");
        return new AtomicInt(i, traceBase);
    }

    public static final AtomicInt atomic(int i) {
        return atomic(i, (TraceBase) TraceBase.None.INSTANCE);
    }

    public static final AtomicLong atomic(long j, TraceBase traceBase) {
        Intrinsics.checkNotNullParameter(traceBase, "trace");
        return new AtomicLong(j, traceBase);
    }

    public static final AtomicLong atomic(long j) {
        return atomic(j, TraceBase.None.INSTANCE);
    }
}
