package p008k1;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\b\u0010\t\u001a2\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a9\u0010\u0015\u001a\u00020\u00132\u001a\u0010\u0012\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00110\u0010\"\u0006\u0012\u0002\b\u00030\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a)\u0010\u0018\u001a\u00020\u00132\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"T", "Lk1/l3;", "policy", "Lkotlin/Function0;", "defaultFactory", "Lk1/g2;", "g", "(Lk1/l3;Lkotlin/jvm/functions/Function0;)Lk1/g2;", "j", "(Lkotlin/jvm/functions/Function0;)Lk1/g2;", "Lkotlin/Function1;", "Lk1/y;", "Lkotlin/ExtensionFunctionType;", "defaultComputation", "i", "(Lkotlin/jvm/functions/Function1;)Lk1/g2;", "", "Lk1/h2;", "values", "", "content", "d", "([Lk1/h2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "value", "c", "(Lk1/h2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCompositionLocal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocalKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,415:1\n126#2:416\n153#2,3:417\n37#3,2:420\n*S KotlinDebug\n*F\n+ 1 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocalKt\n*L\n411#1:416\n411#1:417,3\n411#1:420,2\n*E\n"})
public final class b0 {
    public static final void c(final h2<?> h2Var, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6) {
        Composer composerD = composer.D(-149765515);
        if (d.P()) {
            d.Y(-149765515, i6, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:387)");
        }
        composerD.o(h2Var);
        function2.invoke(composerD, Integer.valueOf((i6 >> 3) & 14));
        composerD.k();
        if (d.P()) {
            d.X();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: k1.z
                public final Object invoke(Object obj, Object obj2) {
                    return b0.f(h2Var, function2, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void d(final h2<?>[] h2VarArr, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6) {
        Composer composerD = composer.D(415205898);
        if (d.P()) {
            d.Y(415205898, i6, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:367)");
        }
        composerD.d(h2VarArr);
        function2.invoke(composerD, Integer.valueOf((i6 >> 3) & 14));
        composerD.W();
        if (d.P()) {
            d.X();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: k1.a0
                public final Object invoke(Object obj, Object obj2) {
                    return b0.e(h2VarArr, function2, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(h2[] h2VarArr, Function2 function2, int i6, Composer composer, int i7) {
        d(h2VarArr, function2, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(h2 h2Var, Function2 function2, int i6, Composer composer, int i7) {
        c(h2Var, function2, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final <T> g2<T> g(l3<T> l3Var, Function0<? extends T> function0) {
        return new o0(l3Var, function0);
    }

    public static /* synthetic */ g2 h(l3 l3Var, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            l3Var = d0.q();
        }
        return g(l3Var, function0);
    }

    public static final <T> g2<T> i(Function1<? super y, ? extends T> function1) {
        return new h0(function1);
    }

    public static final <T> g2<T> j(Function0<? extends T> function0) {
        return new o3(function0);
    }
}
