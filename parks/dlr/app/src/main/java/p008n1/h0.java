package p008n1;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\b\u0010\t\u001a2\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a9\u0010\u0015\u001a\u00020\u00132\u001a\u0010\u0012\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00110\u0010\"\u0006\u0012\u0002\b\u00030\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a)\u0010\u0018\u001a\u00020\u00132\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"T", "Ln1/i4;", "policy", "Lkotlin/Function0;", "defaultFactory", "Ln1/w2;", "g", "(Ln1/i4;Lkotlin/jvm/functions/Function0;)Ln1/w2;", "j", "(Lkotlin/jvm/functions/Function0;)Ln1/w2;", "Lkotlin/Function1;", "Ln1/e0;", "Lkotlin/ExtensionFunctionType;", "defaultComputation", "i", "(Lkotlin/jvm/functions/Function1;)Ln1/w2;", "", "Ln1/x2;", "values", "", "content", "d", "([Ln1/x2;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "value", "c", "(Ln1/x2;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCompositionLocal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocalKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,415:1\n126#2:416\n153#2,3:417\n37#3,2:420\n*S KotlinDebug\n*F\n+ 1 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocalKt\n*L\n411#1:416\n411#1:417,3\n411#1:420,2\n*E\n"})
public final class h0 {
    public static final void c(@NotNull final x2<?> x2Var, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i6) {
        m mVarA = mVar.A(-149765515);
        if (w.P()) {
            w.Y(-149765515, i6, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:387)");
        }
        mVarA.o(x2Var);
        function2.invoke(mVarA, Integer.valueOf((i6 >> 3) & 14));
        mVarA.h();
        if (w.P()) {
            w.X();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: n1.f0
                public final Object invoke(Object obj, Object obj2) {
                    return h0.f(x2Var, function2, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void d(@NotNull final x2<?>[] x2VarArr, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i6) {
        m mVarA = mVar.A(415205898);
        if (w.P()) {
            w.Y(415205898, i6, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:367)");
        }
        mVarA.E(x2VarArr);
        function2.invoke(mVarA, Integer.valueOf((i6 >> 3) & 14));
        mVarA.U();
        if (w.P()) {
            w.X();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: n1.g0
                public final Object invoke(Object obj, Object obj2) {
                    return h0.e(x2VarArr, function2, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(x2[] x2VarArr, Function2 function2, int i6, m mVar, int i7) {
        d(x2VarArr, function2, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(x2 x2Var, Function2 function2, int i6, m mVar, int i7) {
        c(x2Var, function2, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    @NotNull
    public static final <T> w2<T> g(@NotNull i4<T> i4Var, @NotNull Function0<? extends T> function0) {
        return new x0(i4Var, function0);
    }

    public static /* synthetic */ w2 h(i4 i4Var, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i4Var = j4.q();
        }
        return g(i4Var, function0);
    }

    @NotNull
    public static final <T> w2<T> i(@NotNull Function1<? super e0, ? extends T> function1) {
        return new n0(function1);
    }

    @NotNull
    public static final <T> w2<T> j(@NotNull Function0<? extends T> function0) {
        return new w4(function0);
    }
}
