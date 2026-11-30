package z;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u001a;\u0010\u0005\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a9\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00018\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a:\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b\"\u0004\b\u0000\u0010\u00002\u001d\u0010\u001a\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0017\u0012\u0004\u0012\u00020\u00180\u0016¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a=\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$\"\u0004\b\u0000\u0010\u00002\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b%\u0010&\u001a%\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000'\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b(\u0010)\u001a1\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000*\"\u0004\b\u0000\u0010\u00002\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*2\u0006\u0010-\u001a\u00020,H\u0001¢\u0006\u0004\b.\u0010/¨\u00060"}, d2 = {"T", "Lz/s;", "V", "Lz/v2;", "data", "b", "(Lz/v2;Ljava/lang/Object;)Lz/s;", "", "durationMillis", "delayMillis", "Lz/e0;", "easing", "Lz/u2;", "k", "(IILz/e0;)Lz/u2;", "", "dampingRatio", "stiffness", "visibilityThreshold", "Lz/n1;", "i", "(FFLjava/lang/Object;)Lz/n1;", "Lkotlin/Function1;", "Lz/x0$b;", "", "Lkotlin/ExtensionFunctionType;", "init", "Lz/x0;", "f", "(Lkotlin/jvm/functions/Function1;)Lz/x0;", "Lz/d0;", "animation", "Lz/f1;", "repeatMode", "Lz/q1;", "initialStartOffset", "Lz/o0;", "d", "(Lz/d0;Lz/f1;J)Lz/o0;", "Lz/k1;", "g", "(I)Lz/k1;", "Lz/k;", "animationSpec", "", "startDelayNanos", "c", "(Lz/k;J)Lz/k;", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class l {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T, V extends s> V b(v2<T, V> v2Var, T t6) {
        if (t6 == null) {
            return null;
        }
        return (V) v2Var.a().invoke(t6);
    }

    public static final <T> k<T> c(k<T> kVar, long j6) {
        return new o1(kVar, j6);
    }

    public static final <T> o0<T> d(d0<T> d0Var, f1 f1Var, long j6) {
        return new o0<>(d0Var, f1Var, j6, null);
    }

    public static /* synthetic */ o0 e(d0 d0Var, f1 f1Var, long j6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            f1Var = f1.Restart;
        }
        if ((i6 & 4) != 0) {
            j6 = q1.c(0, 0, 2, null);
        }
        return d(d0Var, f1Var, j6);
    }

    public static final <T> x0<T> f(Function1<? super x0.b<T>, Unit> function1) {
        x0.b bVar = new x0.b();
        function1.invoke(bVar);
        return new x0<>(bVar);
    }

    public static final <T> k1<T> g(int i6) {
        return new k1<>(i6);
    }

    public static /* synthetic */ k1 h(int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i6 = 0;
        }
        return g(i6);
    }

    public static final <T> n1<T> i(float f6, float f7, T t6) {
        return new n1<>(f6, f7, t6);
    }

    public static /* synthetic */ n1 j(float f6, float f7, Object obj, int i6, Object obj2) {
        if ((i6 & 1) != 0) {
            f6 = 1.0f;
        }
        if ((i6 & 2) != 0) {
            f7 = 1500.0f;
        }
        if ((i6 & 4) != 0) {
            obj = null;
        }
        return i(f6, f7, obj);
    }

    public static final <T> u2<T> k(int i6, int i7, e0 e0Var) {
        return new u2<>(i6, i7, e0Var);
    }

    public static /* synthetic */ u2 l(int i6, int i7, e0 e0Var, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = 300;
        }
        if ((i8 & 2) != 0) {
            i7 = 0;
        }
        if ((i8 & 4) != 0) {
            e0Var = g0.d();
        }
        return k(i6, i7, e0Var);
    }
}
