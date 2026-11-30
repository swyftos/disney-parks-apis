package androidx.compose.material3;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.material3.m;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import com.baidu.location.LocationConst;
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
import p004d3.d0;
import p004d3.f0;
import p004d3.u;
import p005g1.j9;
import p008k1.c0;
import p008k1.d3;
import p008k1.k2;
import p008k1.m0;
import p008k1.n0;
import p008k1.n3;
import p008k1.q3;
import u3.t;
import z.o;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001aO\u0010\f\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\u000f*\u00020\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015²\u0006\u0012\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/graphics/i0;", "contentColor", "Lg1/j9;", "properties", "Lz/b;", "", "Lz/o;", "predictiveBackProgress", "content", "e", "(Lkotlin/jvm/functions/Function0;JLg1/j9;Lz/b;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroid/view/View;", "", "m", "(Landroid/view/View;)Z", "l", "(J)Z", "currentContent", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModalBottomSheet.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheet_androidKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,655:1\n113#2:656\n75#3:657\n75#3:658\n75#3:659\n1282#4,6:660\n1282#4,3:673\n1285#4,3:677\n1282#4,6:680\n1282#4,6:686\n1282#4,6:692\n607#5:666\n604#5,6:667\n605#6:676\n85#7:698\n66#8,5:699\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheet_androidKt\n*L\n337#1:656\n371#1:657\n372#1:658\n373#1:659\n376#1:660,6\n377#1:673,3\n377#1:677,3\n379#1:680,6\n398#1:686,6\n407#1:692,6\n377#1:666\n377#1:667,6\n377#1:676\n375#1:698\n401#1:699,5\n*E\n"})
public final class m {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nModalBottomSheet.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheetDialog$dialog$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,655:1\n1282#2,6:656\n70#3:662\n67#3,9:663\n77#3:702\n79#4,6:672\n86#4,3:687\n89#4,2:696\n93#4:701\n347#5,9:678\n356#5,3:698\n4206#6,6:690\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheetDialog$dialog$1$1$1\n*L\n393#1:656,6\n393#1:662\n393#1:663,9\n393#1:702\n393#1:672,6\n393#1:687,3\n393#1:696,2\n393#1:701\n393#1:678,9\n393#1:698,3\n393#1:690,6\n*E\n"})
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3<Function2<Composer, Integer, Unit>> f4513a;

        a(n3<? extends Function2<? super Composer, ? super Integer, Unit>> n3Var) {
            this.f4513a = n3Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(f0 f0Var) {
            d0.i(f0Var);
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1051373467, i6, -1, "androidx.compose.material3.ModalBottomSheetDialog.<anonymous>.<anonymous>.<anonymous> (ModalBottomSheet.android.kt:392)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: androidx.compose.material3.l
                    public final Object invoke(Object obj) {
                        return m.a.c((f0) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierF = u.f(companion, false, (Function1) objO, 1, null);
            n3<Function2<Composer, Integer, Unit>> n3Var = this.f4513a;
            u2.d0 d0VarI = p.i(y1.e.INSTANCE.o(), false);
            int iA = p008k1.g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierF);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            v vVar = v.f3649a;
            m.f(n3Var).invoke(composer, 0);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/material3/m$b", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheet_androidKt\n*L\n1#1,69:1\n402#2,3:70\n*E\n"})
    public static final class b implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f4514a;

        public b(i iVar) {
            this.f4514a = iVar;
        }

        @Override // p008k1.m0
        public void dispose() {
            this.f4514a.dismiss();
            this.f4514a.l();
        }
    }

    public static final void e(final Function0<Unit> function0, final long j6, final j9 j9Var, final z.b<Float, o> bVar, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6) {
        int i7;
        j9 j9Var2;
        int i8;
        final t tVar;
        boolean z6;
        Object obj;
        Composer composerD = composer.D(766784632);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(function0) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.A(j6) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            j9Var2 = j9Var;
            i7 |= composerD.changed(j9Var2) ? 256 : 128;
        } else {
            j9Var2 = j9Var;
        }
        if ((i6 & 3072) == 0) {
            i7 |= (i6 & 4096) == 0 ? composerD.changed(bVar) : composerD.R(bVar) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= composerD.R(function2) ? 16384 : 8192;
        }
        if (composerD.g((i7 & 9363) != 9362, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(766784632, i7, -1, "androidx.compose.material3.ModalBottomSheetDialog (ModalBottomSheet.android.kt:369)");
            }
            View view = (View) composerD.p(AndroidCompositionLocals_androidKt.k());
            u3.d dVar = (u3.d) composerD.p(g1.f());
            t tVar2 = (t) composerD.p(g1.l());
            p008k1.t tVarE = p008k1.g.e(composerD, 0);
            n3 n3VarO = androidx.compose.runtime.d0.o(function2, composerD, (i7 >> 12) & 14);
            Object[] objArr = new Object[0];
            Object objO = composerD.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = new Function0() { // from class: g1.k9
                    public final Object invoke() {
                        return m.i();
                    }
                };
                composerD.I(objO);
            }
            UUID uuid = (UUID) u1.h.g(objArr, (Function0) objO, composerD, 48);
            Object objO2 = composerD.O();
            if (objO2 == companion.a()) {
                objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO2);
            }
            p0 p0Var = (p0) objO2;
            boolean zChanged = composerD.changed(view) | composerD.changed(dVar);
            Object objO3 = composerD.O();
            if (zChanged || objO3 == companion.a()) {
                i8 = 256;
                i iVar = new i(function0, j9Var2, j6, view, tVar2, dVar, uuid, bVar, p0Var, null);
                tVar = tVar2;
                z6 = true;
                iVar.m(tVarE, s1.v.c(-1051373467, true, new a(n3VarO)));
                composerD.I(iVar);
                obj = iVar;
            } else {
                tVar = tVar2;
                z6 = true;
                i8 = 256;
                obj = objO3;
            }
            final i iVar2 = (i) obj;
            boolean zR = composerD.R(iVar2);
            Object objO4 = composerD.O();
            if (zR || objO4 == companion.a()) {
                objO4 = new Function1() { // from class: androidx.compose.material3.j
                    public final Object invoke(Object obj2) {
                        return m.j(iVar2, (n0) obj2);
                    }
                };
                composerD.I(objO4);
            }
            p008k1.Function0.c(iVar2, (Function1) objO4, composerD, 0);
            int i9 = i7;
            boolean zR2 = composerD.R(iVar2) | ((i9 & 14) == 4 ? z6 : false) | ((i9 & 896) == i8 ? z6 : false) | ((i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32 ? z6 : false) | composerD.z(tVar.ordinal());
            Object objO5 = composerD.O();
            if (zR2 || objO5 == companion.a()) {
                objO5 = new Function0() { // from class: androidx.compose.material3.k
                    public final Object invoke() {
                        return m.g(iVar2, function0, j9Var, j6, tVar);
                    }
                };
                composerD.I(objO5);
            }
            p008k1.Function0.i((Function0) objO5, composerD, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.l9
                public final Object invoke(Object obj2, Object obj3) {
                    return m.h(function0, j6, j9Var, bVar, function2, i6, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Function2<Composer, Integer, Unit> f(n3<? extends Function2<? super Composer, ? super Integer, Unit>> n3Var) {
        return n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit g(i iVar, Function0 function0, j9 j9Var, long j6, t tVar) throws NoWhenBranchMatchedException {
        iVar.p(function0, j9Var, j6, tVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function0 function0, long j6, j9 j9Var, z.b bVar, Function2 function2, int i6, Composer composer, int i7) {
        e(function0, j6, j9Var, bVar, function2, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UUID i() {
        return UUID.randomUUID();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 j(i iVar, n0 n0Var) {
        iVar.show();
        return new b(iVar);
    }

    public static final boolean l(long j6) {
        return !i0.r(j6, i0.INSTANCE.h()) && ((double) k0.j(j6)) <= 0.5d;
    }

    public static final boolean m(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
