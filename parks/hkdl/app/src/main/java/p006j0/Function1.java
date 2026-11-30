package p006j0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.b0;
import p008k1.d3;
import p008k1.h2;
import p008k1.k2;
import s1.v;
import u1.h;
import u1.k;
import u1.s;
import u1.t;
import u1.w;
import u1.z;

/* JADX INFO: renamed from: j0.i1, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/Function1;", "Lu1/k;", "", "content", "c", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazySaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolderKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,97:1\n75#2:98\n1282#3,6:99\n*S KotlinDebug\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolderKt\n*L\n41#1:98\n47#1:99,6\n*E\n"})
public final class Function1 {

    /* JADX INFO: renamed from: j0.i1$a */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<k, Composer, Integer, Unit> f17447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f1 f17448b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function3<? super k, ? super Composer, ? super Integer, Unit> function3, f1 f1Var) {
            this.f17447a = function3;
            this.f17448b = f1Var;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-412824043, i6, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolderProvider.<anonymous> (LazySaveableStateHolder.kt:49)");
            }
            this.f17447a.invoke(this.f17448b, composer, 0);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void c(final Function3<? super k, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(-709502251);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(function3) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if (composerD.g((i7 & 3) != 2, i7 & 1)) {
            if (d.P()) {
                d.Y(-709502251, i7, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolderProvider (LazySaveableStateHolder.kt:39)");
            }
            final t tVar = (t) composerD.p(w.g());
            final k kVarB = s.b(composerD, 0);
            Object[] objArr = {tVar};
            z<f1, Map<String, List<Object>>> zVarC = f1.INSTANCE.c(tVar, kVarB);
            boolean zR = composerD.R(tVar) | composerD.R(kVarB);
            Object objO = composerD.O();
            if (zR || objO == Composer.INSTANCE.a()) {
                objO = new Function0() { // from class: j0.g1
                    public final Object invoke() {
                        return Function1.d(tVar, kVarB);
                    }
                };
                composerD.I(objO);
            }
            f1 f1Var = (f1) h.i(objArr, zVarC, (Function0) objO, composerD, 0);
            b0.c(w.g().d(f1Var), v.e(-412824043, true, new a(function3, f1Var), composerD, 54), composerD, h2.f19058i | 48);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: j0.h1
                public final Object invoke(Object obj, Object obj2) {
                    return Function1.e(function3, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f1 d(t tVar, k kVar) {
        return new f1(tVar, MapsKt.emptyMap(), kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Function3 function3, int i6, Composer composer, int i7) {
        c(function3, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }
}
