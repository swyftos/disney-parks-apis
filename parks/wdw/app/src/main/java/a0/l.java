package a0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u001a;\u0010\u0005\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a9\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00018\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a:\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b\"\u0004\b\u0000\u0010\u00002\u001d\u0010\u001a\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0017\u0012\u0004\u0012\u00020\u00180\u0016¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a=\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$\"\u0004\b\u0000\u0010\u00002\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b%\u0010&\u001a%\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000'\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b(\u0010)\u001a1\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000*\"\u0004\b\u0000\u0010\u00002\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*2\u0006\u0010-\u001a\u00020,H\u0001¢\u0006\u0004\b.\u0010/¨\u00060"}, d2 = {"T", "La0/s;", "V", "La0/w2;", "data", "b", "(La0/w2;Ljava/lang/Object;)La0/s;", "", "durationMillis", "delayMillis", "La0/e0;", "easing", "La0/v2;", "k", "(IILa0/e0;)La0/v2;", "", "dampingRatio", "stiffness", "visibilityThreshold", "La0/o1;", "i", "(FFLjava/lang/Object;)La0/o1;", "Lkotlin/Function1;", "La0/x0$b;", "", "Lkotlin/ExtensionFunctionType;", "init", "La0/x0;", "f", "(Lkotlin/jvm/functions/Function1;)La0/x0;", "La0/d0;", "animation", "La0/g1;", "repeatMode", "La0/r1;", "initialStartOffset", "La0/o0;", "d", "(La0/d0;La0/g1;J)La0/o0;", "La0/l1;", "g", "(I)La0/l1;", "La0/k;", "animationSpec", "", "startDelayNanos", "c", "(La0/k;J)La0/k;", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class l {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T, V extends s> V b(w2<T, V> w2Var, T t5) {
        if (t5 == null) {
            return null;
        }
        return (V) w2Var.a().invoke(t5);
    }

    @NotNull
    public static final <T> k<T> c(@NotNull k<T> kVar, long j6) {
        return new p1(kVar, j6);
    }

    @NotNull
    public static final <T> o0<T> d(@NotNull d0<T> d0Var, @NotNull g1 g1Var, long j6) {
        return new o0<>(d0Var, g1Var, j6, null);
    }

    public static /* synthetic */ o0 e(d0 d0Var, g1 g1Var, long j6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            g1Var = g1.Restart;
        }
        if ((i6 & 4) != 0) {
            j6 = r1.c(0, 0, 2, null);
        }
        return d(d0Var, g1Var, j6);
    }

    @NotNull
    public static final <T> x0<T> f(@NotNull Function1<? super x0.b<T>, Unit> function1) {
        x0.b bVar = new x0.b();
        function1.invoke(bVar);
        return new x0<>(bVar);
    }

    @NotNull
    public static final <T> l1<T> g(int i6) {
        return new l1<>(i6);
    }

    public static /* synthetic */ l1 h(int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i6 = 0;
        }
        return g(i6);
    }

    @NotNull
    public static final <T> o1<T> i(float f6, float f7, @Nullable T t5) {
        return new o1<>(f6, f7, t5);
    }

    public static /* synthetic */ o1 j(float f6, float f7, Object obj, int i6, Object obj2) {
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

    @NotNull
    public static final <T> v2<T> k(int i6, int i7, @NotNull e0 e0Var) {
        return new v2<>(i6, i7, e0Var);
    }

    public static /* synthetic */ v2 l(int i6, int i7, e0 e0Var, int i8, Object obj) {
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
