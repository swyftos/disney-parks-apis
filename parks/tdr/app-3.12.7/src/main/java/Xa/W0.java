package Xa;

import kotlinx.coroutines.TimeoutCancellationException;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: Timeout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\b\u0010\t\u001aY\u0010\r\u001a\u0004\u0018\u00010\u0006\"\u0004\b\u0000\u0010\n\"\b\b\u0001\u0010\u0000*\u00028\u00002\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b2\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"T", "", "timeMillis", "Lkotlin/Function2;", "LXa/L;", "LCa/e;", "", "block", "c", "(JLKa/p;LCa/e;)Ljava/lang/Object;", "U", "LXa/V0;", "coroutine", "b", "(LXa/V0;LKa/p;)Ljava/lang/Object;", "time", "LXa/V;", "delay", "LXa/y0;", "Lkotlinx/coroutines/TimeoutCancellationException;", "a", "(JLXa/V;LXa/y0;)Lkotlinx/coroutines/TimeoutCancellationException;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class W0 {
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Instruction removed from duplicated block: B:9:0x0018, please report this as an issue */
    public static final TimeoutCancellationException a(long j10, V v10, InterfaceC2085y0 interfaceC2085y0) {
        String strB0;
        X x10 = v10 instanceof X ? (X) v10 : null;
        if (x10 != null) {
            Va.a.Companion companion = Va.a.INSTANCE;
            strB0 = x10.b0(Va.c.s(j10, Va.d.MILLISECONDS));
            if (strB0 == null) {
                strB0 = "Timed out waiting for " + j10 + " ms";
            }
        } else {
            strB0 = "Timed out waiting for " + j10 + " ms";
        }
        return new TimeoutCancellationException(strB0, interfaceC2085y0);
    }

    private static final <U, T extends U> Object b(V0<U, ? super T> v10, Ka.p<? super L, ? super Ca.e<? super T>, ? extends Object> pVar) {
        A0.f(v10, W.b(v10.uCont.getContext()).m0(v10.time, v10, v10.getContext()));
        return p052db.b.c(v10, v10, pVar);
    }

    public static final <T> Object c(long j10, Ka.p<? super L, ? super Ca.e<? super T>, ? extends Object> pVar, Ca.e<? super T> eVar) {
        if (j10 <= 0) {
            throw new TimeoutCancellationException("Timed out immediately");
        }
        Object objB = b(new V0(j10, eVar), pVar);
        if (objB == Da.b.f()) {
            p144kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objB;
    }
}
