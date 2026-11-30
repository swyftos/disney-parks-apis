package h0;

import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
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
import p006j0.l1;
import p008k1.n3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a6\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/LazyListScope;", "", "Lkotlin/ExtensionFunctionType;", "content", "Lkotlin/Function0;", "Lh0/t;", "c", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function0;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListItemProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListItemProvider.kt\nandroidx/compose/foundation/lazy/LazyListItemProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,108:1\n1282#2,6:109\n*S KotlinDebug\n*F\n+ 1 LazyListItemProvider.kt\nandroidx/compose/foundation/lazy/LazyListItemProviderKt\n*L\n44#1:109,6\n*E\n"})
public final class y {
    public static final Function0<t> c(final LazyListState lazyListState, Function1<? super LazyListScope, Unit> function1, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-343736148, i6, -1, "androidx.compose.foundation.lazy.rememberLazyListItemProviderLambda (LazyListItemProvider.kt:41)");
        }
        final n3 n3VarO = androidx.compose.runtime.d0.o(function1, composer, (i6 >> 3) & 14);
        boolean z6 = (((i6 & 14) ^ 6) > 4 && composer.changed(lazyListState)) || (i6 & 6) == 4;
        Object objO = composer.O();
        if (z6 || objO == Composer.INSTANCE.a()) {
            final androidx.compose.foundation.lazy.a aVar = new androidx.compose.foundation.lazy.a();
            final n3 n3VarD = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.n(), new Function0() { // from class: h0.w
                public final Object invoke() {
                    return y.d(n3VarO);
                }
            });
            objO = new PropertyReference0Impl(androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.n(), new Function0() { // from class: h0.x
                public final Object invoke() {
                    return y.e(n3VarD, lazyListState, aVar);
                }
            })) { // from class: h0.y.a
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
    public static final r d(n3 n3Var) {
        return new r((Function1) n3Var.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v e(n3 n3Var, LazyListState lazyListState, androidx.compose.foundation.lazy.a aVar) {
        r rVar = (r) n3Var.getValue();
        return new v(lazyListState, rVar, aVar, new l1(lazyListState.getNearestRange$foundation_release(), rVar));
    }
}
