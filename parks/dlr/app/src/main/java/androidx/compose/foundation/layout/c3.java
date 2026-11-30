package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\" \u0010\u0016\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0011\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/layout/j$e;", "horizontalArrangement", "Lb2/e$c;", "verticalAlignment", "Lx2/d0;", "b", "(Landroidx/compose/foundation/layout/j$e;Lb2/e$c;Ln1/m;I)Lx2/d0;", "", "isPrioritizing", "", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "Lx3/b;", "a", "(ZIIII)J", "Lx2/d0;", "getDefaultRowMeasurePolicy", "()Lx2/d0;", "getDefaultRowMeasurePolicy$annotations", "()V", "DefaultRowMeasurePolicy", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/Updater\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,405:1\n80#2,6:406\n87#2,3:421\n90#2,2:430\n94#2:435\n391#3,9:412\n400#3,3:432\n4360#4,6:424\n1282#5,6:436\n*S KotlinDebug\n*F\n+ 1 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n101#1:406,6\n101#1:421,3\n101#1:430,2\n101#1:435\n101#1:412,9\n101#1:432,3\n101#1:424,6\n122#1:436,6\n*E\n"})
public final class c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final x2.d0 f3526a = new RowMeasurePolicy(j.f3637a.j(), b2.e.INSTANCE.l());

    public static final long a(boolean z5, int i6, int i7, int i8, int i9) {
        return !z5 ? x3.c.a(i6, i8, i7, i9) : x3.b.INSTANCE.b(i6, i8, i7, i9);
    }

    @PublishedApi
    @NotNull
    public static final x2.d0 b(@NotNull j.e eVar, @NotNull b2.e.c cVar, @Nullable p008n1.m mVar, int i6) {
        x2.d0 d0Var;
        if (p008n1.w.P()) {
            p008n1.w.Y(-837807694, i6, -1, "androidx.compose.foundation.layout.rowMeasurePolicy (Row.kt:118)");
        }
        if (Intrinsics.areEqual(eVar, j.f3637a.j()) && Intrinsics.areEqual(cVar, b2.e.INSTANCE.l())) {
            mVar.s(-1073795767);
            mVar.q();
            d0Var = f3526a;
        } else {
            mVar.s(-1073744896);
            boolean z5 = ((((i6 & 14) ^ 6) > 4 && mVar.changed(eVar)) || (i6 & 6) == 4) | ((((i6 & 112) ^ 48) > 32 && mVar.changed(cVar)) || (i6 & 48) == 32);
            Object objN = mVar.N();
            if (z5 || objN == p008n1.m.INSTANCE.a()) {
                objN = new RowMeasurePolicy(eVar, cVar);
                mVar.G(objN);
            }
            d0Var = (RowMeasurePolicy) objN;
            mVar.q();
        }
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return d0Var;
    }
}
