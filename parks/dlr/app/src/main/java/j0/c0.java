package j0;

import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.j4;
import p008n1.v4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a6\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState;", "state", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/grid/LazyGridScope;", "", "Lkotlin/ExtensionFunctionType;", "content", "Lkotlin/Function0;", "Lj0/x;", "c", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;Lkotlin/jvm/functions/Function1;Ln1/m;I)Lkotlin/jvm/functions/Function0;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridItemProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridItemProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridItemProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,106:1\n1282#2,6:107\n*S KotlinDebug\n*F\n+ 1 LazyGridItemProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridItemProviderKt\n*L\n43#1:107,6\n*E\n"})
public final class c0 {
    @NotNull
    public static final Function0<x> c(@NotNull final LazyGridState lazyGridState, @NotNull Function1<? super LazyGridScope, Unit> function1, @Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(-1898306282, i6, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridItemProviderLambda (LazyGridItemProvider.kt:40)");
        }
        final v4 v4VarO = j4.o(function1, mVar, (i6 >> 3) & 14);
        boolean z5 = (((i6 & 14) ^ 6) > 4 && mVar.changed(lazyGridState)) || (i6 & 6) == 4;
        Object objN = mVar.N();
        if (z5 || objN == p008n1.m.INSTANCE.a()) {
            final v4 v4VarE = j4.e(j4.n(), new Function0() { // from class: j0.a0
                public final Object invoke() {
                    return c0.d(v4VarO);
                }
            });
            objN = new PropertyReference0Impl(j4.e(j4.n(), new Function0() { // from class: j0.b0
                public final Object invoke() {
                    return c0.e(v4VarE, lazyGridState);
                }
            })) { // from class: j0.c0.a
                public Object get() {
                    return ((v4) ((CallableReference) this).receiver).getValue();
                }
            };
            mVar.G(objN);
        }
        KProperty0 kProperty0 = (KProperty0) objN;
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return kProperty0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u d(v4 v4Var) {
        return new u((Function1) v4Var.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z e(v4 v4Var, LazyGridState lazyGridState) {
        u uVar = (u) v4Var.getValue();
        return new z(lazyGridState, uVar, new p005k0.l1(lazyGridState.getNearestRange$foundation_release(), uVar));
    }
}
