package i0;

import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty0;
import p008k1.n3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a6\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/grid/LazyGridScope;", "", "Lkotlin/ExtensionFunctionType;", "content", "Lkotlin/Function0;", "Li0/x;", "c", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function0;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridItemProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridItemProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridItemProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,106:1\n1282#2,6:107\n*S KotlinDebug\n*F\n+ 1 LazyGridItemProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridItemProviderKt\n*L\n43#1:107,6\n*E\n"})
public final class c0 {
    public static final Function0<x> c(final LazyGridState lazyGridState, Function1<? super LazyGridScope, Unit> function1, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1898306282, i6, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridItemProviderLambda (LazyGridItemProvider.kt:40)");
        }
        final n3 n3VarO = androidx.compose.runtime.d0.o(function1, composer, (i6 >> 3) & 14);
        boolean z6 = (((i6 & 14) ^ 6) > 4 && composer.changed(lazyGridState)) || (i6 & 6) == 4;
        Object objO = composer.O();
        if (z6 || objO == Composer.INSTANCE.a()) {
            final n3 n3VarD = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.n(), new Function0() { // from class: i0.a0
                public final Object invoke() {
                    return c0.d(n3VarO);
                }
            });
            objO = new PropertyReference0Impl(androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.n(), new Function0() { // from class: i0.b0
                public final Object invoke() {
                    return c0.e(n3VarD, lazyGridState);
                }
            })) { // from class: i0.c0.a
                public Object get() {
                    return ((n3) ((CallableReference) this).receiver).getValue();
                }
            };
            composer.I(objO);
        }
        KProperty0 kProperty0 = (KProperty0) objO;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return kProperty0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u d(n3 n3Var) {
        return new u((Function1) n3Var.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z e(n3 n3Var, LazyGridState lazyGridState) {
        u uVar = (u) n3Var.getValue();
        return new z(lazyGridState, uVar, new p006j0.l1(lazyGridState.getNearestRange$foundation_release(), uVar));
    }
}
