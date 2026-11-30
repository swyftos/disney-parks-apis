package p006j0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.Function0;
import p008k1.b0;
import p008k1.d3;
import p008k1.h2;
import p008k1.k2;
import p008k1.m0;
import p008k1.n0;
import u2.p0;
import u2.q0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a7\u0010\t\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "key", "", "index", "Lj0/s0;", "pinnedItemList", "Lkotlin/Function0;", "", "content", "c", "(Ljava/lang/Object;ILj0/s0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutPinnableItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItemKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,161:1\n1282#2,6:162\n1282#2,6:169\n75#3:168\n66#4,5:175\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItemKt\n*L\n52#1:162,6\n55#1:169,6\n54#1:168\n55#1:175,5\n*E\n"})
public final class r0 {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"j0/r0$a", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItemKt\n*L\n1#1,69:1\n55#2:70\n*E\n"})
    public static final class a implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o0 f17501a;

        public a(o0 o0Var) {
            this.f17501a = o0Var;
        }

        @Override // p008k1.m0
        public void dispose() {
            this.f17501a.d();
        }
    }

    public static final void c(final Object obj, final int i6, final s0 s0Var, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i7) {
        int i8;
        Composer composerD = composer.D(872548579);
        if ((i7 & 6) == 0) {
            i8 = (composerD.R(obj) ? 4 : 2) | i7;
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= composerD.z(i6) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i8 |= composerD.R(s0Var) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i8 |= composerD.R(function2) ? 2048 : 1024;
        }
        if (composerD.g((i8 & 1171) != 1170, i8 & 1)) {
            if (d.P()) {
                d.Y(872548579, i8, -1, "androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem (LazyLayoutPinnableItem.kt:50)");
            }
            boolean zChanged = composerD.changed(obj) | composerD.changed(s0Var);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new o0(obj, s0Var);
                composerD.I(objO);
            }
            final o0 o0Var = (o0) objO;
            o0Var.e(i6);
            o0Var.f((p0) composerD.p(q0.a()));
            boolean zChanged2 = composerD.changed(o0Var);
            Object objO2 = composerD.O();
            if (zChanged2 || objO2 == Composer.INSTANCE.a()) {
                objO2 = new Function1() { // from class: j0.p0
                    public final Object invoke(Object obj2) {
                        return r0.d(o0Var, (n0) obj2);
                    }
                };
                composerD.I(objO2);
            }
            Function0.c(o0Var, (Function1) objO2, composerD, 0);
            b0.c(q0.a().d(o0Var), function2, composerD, ((i8 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | h2.f19058i);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: j0.q0
                public final Object invoke(Object obj2, Object obj3) {
                    return r0.e(obj, i6, s0Var, function2, i7, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 d(o0 o0Var, n0 n0Var) {
        return new a(o0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Object obj, int i6, s0 s0Var, Function2 function2, int i7, Composer composer, int i8) {
        c(obj, i6, s0Var, function2, composer, k2.a(i7 | 1));
        return Unit.INSTANCE;
    }
}
