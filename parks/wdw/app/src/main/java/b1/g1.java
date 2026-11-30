package b1;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.w3;
import p008n1.z4;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "", "content", "b", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSimpleLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleLayout.kt\nandroidx/compose/foundation/text/selection/SimpleLayoutKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,45:1\n1282#2,6:46\n80#3,6:52\n87#3,3:67\n90#3,2:76\n94#3:81\n391#4,9:58\n400#4,3:78\n4360#5,6:70\n*S KotlinDebug\n*F\n+ 1 SimpleLayout.kt\nandroidx/compose/foundation/text/selection/SimpleLayoutKt\n*L\n32#1:46,6\n32#1:52,6\n32#1:67,3\n32#1:76,2\n32#1:81\n32#1:58,9\n32#1:78,3\n32#1:70,6\n*E\n"})
public final class g1 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSimpleLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleLayout.kt\nandroidx/compose/foundation/text/selection/SimpleLayoutKt$SimpleLayout$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,45:1\n151#2,2:46\n35#2,5:48\n153#2:53\n35#2,5:54\n*S KotlinDebug\n*F\n+ 1 SimpleLayout.kt\nandroidx/compose/foundation/text/selection/SimpleLayoutKt$SimpleLayout$1$1\n*L\n36#1:46,2\n36#1:48,5\n36#1:53\n42#1:54,5\n*E\n"})
    static final class a implements x2.d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f7883a = new a();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(List list, androidx.compose.ui.layout.v.a aVar) {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                androidx.compose.ui.layout.v.a.K(aVar, (androidx.compose.ui.layout.v) list.get(i6), 0, 0, 0.0f, 4, null);
            }
            return Unit.INSTANCE;
        }

        @Override // x2.d0
        public final x2.e0 c(androidx.compose.ui.layout.m mVar, List<? extends x2.c0> list, long j6) {
            final ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            int iMax = 0;
            int iMax2 = 0;
            for (int i6 = 0; i6 < size; i6++) {
                androidx.compose.ui.layout.v vVarU0 = list.get(i6).u0(j6);
                iMax = Math.max(iMax, vVarU0.getWidth());
                iMax2 = Math.max(iMax2, vVarU0.getHeight());
                arrayList.add(vVarU0);
            }
            return androidx.compose.ui.layout.m.s1(mVar, iMax, iMax2, null, new Function1() { // from class: b1.f1
                public final Object invoke(Object obj) {
                    return g1.a.b(arrayList, (androidx.compose.ui.layout.v.a) obj);
                }
            }, 4, null);
        }
    }

    public static final void b(@Nullable final androidx.compose.ui.e eVar, @NotNull final Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        p008n1.m mVarA = mVar.A(-1854833411);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.P(function2) ? 32 : 16;
        }
        if (mVarA.e((i8 & 19) != 18, i8 & 1)) {
            if (i9 != 0) {
                eVar = androidx.compose.ui.e.INSTANCE;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1854833411, i8, -1, "androidx.compose.foundation.text.selection.SimpleLayout (SimpleLayout.kt:30)");
            }
            Object objN = mVarA.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = a.f7883a;
                mVarA.G(objN);
            }
            x2.d0 d0Var = (x2.d0) objN;
            int i10 = ((i8 >> 3) & 14) | 384 | ((i8 << 3) & 112);
            int iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
            p008n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVar);
            z2.g.Companion companion = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion.a();
            int i11 = ((i10 << 6) & 896) | 6;
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0Var, companion.e());
            z4.b(mVarA2, i0VarF, companion.g());
            Function2<z2.g, Integer, Unit> function2B = companion.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, companion.f());
            function2.invoke(mVarA, Integer.valueOf((i11 >> 6) & 14));
            mVarA.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: b1.e1
                public final Object invoke(Object obj, Object obj2) {
                    return g1.c(eVar, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(androidx.compose.ui.e eVar, Function2 function2, int i6, int i7, p008n1.m mVar, int i8) {
        b(eVar, function2, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
