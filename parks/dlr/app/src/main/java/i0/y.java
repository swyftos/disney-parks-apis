package i0;

import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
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
import p005k0.l1;
import p008n1.j4;
import p008n1.v4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a6\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "state", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/LazyListScope;", "", "Lkotlin/ExtensionFunctionType;", "content", "Lkotlin/Function0;", "Li0/t;", "c", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Ln1/m;I)Lkotlin/jvm/functions/Function0;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListItemProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListItemProvider.kt\nandroidx/compose/foundation/lazy/LazyListItemProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,108:1\n1282#2,6:109\n*S KotlinDebug\n*F\n+ 1 LazyListItemProvider.kt\nandroidx/compose/foundation/lazy/LazyListItemProviderKt\n*L\n44#1:109,6\n*E\n"})
public final class y {
    @NotNull
    public static final Function0<t> c(@NotNull final LazyListState lazyListState, @NotNull Function1<? super LazyListScope, Unit> function1, @Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(-343736148, i6, -1, "androidx.compose.foundation.lazy.rememberLazyListItemProviderLambda (LazyListItemProvider.kt:41)");
        }
        final v4 v4VarO = j4.o(function1, mVar, (i6 >> 3) & 14);
        boolean z5 = (((i6 & 14) ^ 6) > 4 && mVar.changed(lazyListState)) || (i6 & 6) == 4;
        Object objN = mVar.N();
        if (z5 || objN == p008n1.m.INSTANCE.a()) {
            final androidx.compose.foundation.lazy.a aVar = new androidx.compose.foundation.lazy.a();
            final v4 v4VarE = j4.e(j4.n(), new Function0() { // from class: i0.w
                public final Object invoke() {
                    return y.d(v4VarO);
                }
            });
            objN = new PropertyReference0Impl(j4.e(j4.n(), new Function0() { // from class: i0.x
                public final Object invoke() {
                    return y.e(v4VarE, lazyListState, aVar);
                }
            })) { // from class: i0.y.a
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
    public static final r d(v4 v4Var) {
        return new r((Function1) v4Var.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v e(v4 v4Var, LazyListState lazyListState, androidx.compose.foundation.lazy.a aVar) {
        r rVar = (r) v4Var.getValue();
        return new v(lazyListState, rVar, aVar, new l1(lazyListState.getNearestRange$foundation_release(), rVar));
    }
}
