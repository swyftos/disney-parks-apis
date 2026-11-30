package androidx.compose.material3;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.foundation.layout.q;
import androidx.compose.material3.m;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.core.app.NotificationCompat;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.d0;
import p002g3.g0;
import p002g3.u;
import p004i1.o9;
import p008n1.b3;
import p008n1.i0;
import p008n1.j4;
import p008n1.v0;
import p008n1.v4;
import p008n1.w;
import p008n1.w0;
import p008n1.w3;
import p008n1.y;
import p008n1.z4;
import v1.v;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001aO\u0010\f\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\u000f*\u00020\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015²\u0006\u0012\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/graphics/i0;", "contentColor", "Li1/o9;", "properties", "La0/b;", "", "La0/o;", "predictiveBackProgress", "content", "e", "(Lkotlin/jvm/functions/Function0;JLi1/o9;La0/b;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "Landroid/view/View;", "", "m", "(Landroid/view/View;)Z", "l", "(J)Z", "currentContent", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModalBottomSheet.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheet_androidKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,655:1\n113#2:656\n75#3:657\n75#3:658\n75#3:659\n1282#4,6:660\n1282#4,3:673\n1285#4,3:677\n1282#4,6:680\n1282#4,6:686\n1282#4,6:692\n607#5:666\n604#5,6:667\n605#6:676\n85#7:698\n66#8,5:699\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheet_androidKt\n*L\n337#1:656\n371#1:657\n372#1:658\n373#1:659\n376#1:660,6\n377#1:673,3\n377#1:677,3\n379#1:680,6\n398#1:686,6\n407#1:692,6\n377#1:666\n377#1:667,6\n377#1:676\n375#1:698\n401#1:699,5\n*E\n"})
public final class m {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nModalBottomSheet.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheetDialog$dialog$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,655:1\n1282#2,6:656\n70#3:662\n67#3,9:663\n77#3:702\n79#4,6:672\n86#4,3:687\n89#4,2:696\n93#4:701\n347#5,9:678\n356#5,3:698\n4206#6,6:690\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheetDialog$dialog$1$1$1\n*L\n393#1:656,6\n393#1:662\n393#1:663,9\n393#1:702\n393#1:672,6\n393#1:687,3\n393#1:696,2\n393#1:701\n393#1:678,9\n393#1:698,3\n393#1:690,6\n*E\n"})
    static final class a implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v4<Function2<p008n1.m, Integer, Unit>> f4766a;

        a(v4<? extends Function2<? super p008n1.m, ? super Integer, Unit>> v4Var) {
            this.f4766a = v4Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(g0 g0Var) {
            d0.j(g0Var);
            return Unit.INSTANCE;
        }

        public final void b(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1051373467, i6, -1, "androidx.compose.material3.ModalBottomSheetDialog.<anonymous>.<anonymous>.<anonymous> (ModalBottomSheet.android.kt:392)");
            }
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            Object objN = mVar.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: androidx.compose.material3.l
                    public final Object invoke(Object obj) {
                        return m.a.c((g0) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarF = u.f(companion, false, (Function1) objN, 1, null);
            v4<Function2<p008n1.m, Integer, Unit>> v4Var = this.f4766a;
            x2.d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            m.f(v4Var).invoke(mVar, 0);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/material3/m$b", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheet_androidKt\n*L\n1#1,69:1\n402#2,3:70\n*E\n"})
    public static final class b implements v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f4767a;

        public b(i iVar) {
            this.f4767a = iVar;
        }

        @Override // p008n1.v0
        public void dispose() {
            this.f4767a.dismiss();
            this.f4767a.f();
        }
    }

    public static final void e(@NotNull final Function0<Unit> function0, final long j6, @NotNull final o9 o9Var, @NotNull final a0.b<Float, a0.o> bVar, @NotNull final Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable p008n1.m mVar, final int i6) {
        int i7;
        o9 o9Var2;
        int i8;
        final t tVar;
        boolean z5;
        Object obj;
        p008n1.m mVarA = mVar.A(766784632);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.P(function0) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.x(j6) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            o9Var2 = o9Var;
            i7 |= mVarA.changed(o9Var2) ? 256 : 128;
        } else {
            o9Var2 = o9Var;
        }
        if ((i6 & 3072) == 0) {
            i7 |= (i6 & NotificationCompat.FLAG_BUBBLE) == 0 ? mVarA.changed(bVar) : mVarA.P(bVar) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.P(function2) ? 16384 : 8192;
        }
        if (mVarA.e((i7 & 9363) != 9362, i7 & 1)) {
            if (w.P()) {
                w.Y(766784632, i7, -1, "androidx.compose.material3.ModalBottomSheetDialog (ModalBottomSheet.android.kt:369)");
            }
            View view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
            x3.d dVar = (x3.d) mVarA.l(g1.f());
            t tVar2 = (t) mVarA.l(g1.l());
            y yVarE = p008n1.h.e(mVarA, 0);
            v4 v4VarO = j4.o(function2, mVarA, (i7 >> 12) & 14);
            Object[] objArr = new Object[0];
            Object objN = mVarA.N();
            p008n1.m.Companion companion = p008n1.m.INSTANCE;
            if (objN == companion.a()) {
                objN = new Function0() { // from class: i1.p9
                    public final Object invoke() {
                        return m.i();
                    }
                };
                mVarA.G(objN);
            }
            UUID uuid = (UUID) x1.h.g(objArr, (Function0) objN, mVarA, 48);
            Object objN2 = mVarA.N();
            if (objN2 == companion.a()) {
                objN2 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN2);
            }
            p0 p0Var = (p0) objN2;
            boolean zChanged = mVarA.changed(view) | mVarA.changed(dVar);
            Object objN3 = mVarA.N();
            if (zChanged || objN3 == companion.a()) {
                i8 = 256;
                i iVar = new i(function0, o9Var2, j6, view, tVar2, dVar, uuid, bVar, p0Var, null);
                tVar = tVar2;
                z5 = true;
                iVar.g(yVarE, v.c(-1051373467, true, new a(v4VarO)));
                mVarA.G(iVar);
                obj = iVar;
            } else {
                tVar = tVar2;
                z5 = true;
                i8 = 256;
                obj = objN3;
            }
            final i iVar2 = (i) obj;
            boolean zP = mVarA.P(iVar2);
            Object objN4 = mVarA.N();
            if (zP || objN4 == companion.a()) {
                objN4 = new Function1() { // from class: androidx.compose.material3.j
                    public final Object invoke(Object obj2) {
                        return m.j(iVar2, (w0) obj2);
                    }
                };
                mVarA.G(objN4);
            }
            p008n1.Function0.c(iVar2, (Function1) objN4, mVarA, 0);
            int i9 = i7;
            boolean zP2 = mVarA.P(iVar2) | ((i9 & 14) == 4 ? z5 : false) | ((i9 & 896) == i8 ? z5 : false) | ((i9 & 112) == 32 ? z5 : false) | mVarA.w(tVar.ordinal());
            Object objN5 = mVarA.N();
            if (zP2 || objN5 == companion.a()) {
                objN5 = new Function0() { // from class: androidx.compose.material3.k
                    public final Object invoke() {
                        return m.g(iVar2, function0, o9Var, j6, tVar);
                    }
                };
                mVarA.G(objN5);
            }
            p008n1.Function0.i((Function0) objN5, mVarA, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.q9
                public final Object invoke(Object obj2, Object obj3) {
                    return m.h(function0, j6, o9Var, bVar, function2, i6, (p008n1.m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Function2<p008n1.m, Integer, Unit> f(v4<? extends Function2<? super p008n1.m, ? super Integer, Unit>> v4Var) {
        return v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit g(i iVar, Function0 function0, o9 o9Var, long j6, t tVar) throws NoWhenBranchMatchedException {
        iVar.j(function0, o9Var, j6, tVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function0 function0, long j6, o9 o9Var, a0.b bVar, Function2 function2, int i6, p008n1.m mVar, int i7) {
        e(function0, j6, o9Var, bVar, function2, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UUID i() {
        return UUID.randomUUID();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v0 j(i iVar, w0 w0Var) {
        iVar.show();
        return new b(iVar);
    }

    public static final boolean l(long j6) {
        return !androidx.compose.ui.graphics.i0.s(j6, androidx.compose.ui.graphics.i0.INSTANCE.i()) && ((double) k0.i(j6)) <= 0.5d;
    }

    public static final boolean m(@NotNull View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
