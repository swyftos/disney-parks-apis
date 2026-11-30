package p006j0;

import androidx.compose.foundation.lazy.layout.j;
import androidx.compose.foundation.lazy.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.k2;
import p008k1.m0;
import p008k1.n0;
import p008k1.n3;
import u1.k;
import u2.e0;
import u2.w0;
import u3.b;

/* JADX INFO: renamed from: j0.f0, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a;\u0010\n\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lkotlin/Function0;", "Lj0/x;", "itemProvider", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/lazy/layout/j;", "prefetchState", "Lj0/g0;", "measurePolicy", "", "b", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/layout/j;Lj0/g0;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class Function0 {

    /* JADX INFO: renamed from: j0.f0$a */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutKt$LazyLayout$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n1282#2,6:175\n1282#2,6:181\n1282#2,6:187\n1282#2,6:193\n66#3,5:199\n1#4:204\n*S KotlinDebug\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutKt$LazyLayout$2\n*L\n116#1:175,6\n119#1:181,6\n124#1:187,6\n138#1:193,6\n127#1:199,5\n*E\n"})
    static final class a implements Function3<k, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j f17422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Modifier f17423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g0 f17424c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n3<kotlin.jvm.functions.Function0<x>> f17425d;

        /* JADX INFO: renamed from: j0.f0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"j0/f0$a$a", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutKt$LazyLayout$2\n*L\n1#1,69:1\n129#2,3:70\n*E\n"})
        public static final class C0225a implements m0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j f17426a;

            public C0225a(j jVar) {
                this.f17426a = jVar;
            }

            @Override // p008k1.m0
            public void dispose() {
                v prefetchHandleProvider = this.f17426a.getPrefetchHandleProvider();
                if (prefetchHandleProvider != null) {
                    prefetchHandleProvider.g();
                }
                this.f17426a.k(null);
            }
        }

        a(j jVar, Modifier modifier, g0 g0Var, n3<? extends kotlin.jvm.functions.Function0<? extends x>> n3Var) {
            this.f17422a = jVar;
            this.f17423b = modifier;
            this.f17424c = g0Var;
            this.f17425d = n3Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final x e(n3 n3Var) {
            return (x) ((kotlin.jvm.functions.Function0) n3Var.getValue()).invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final m0 f(j jVar, u uVar, g0 g0Var, r1 r1Var, n0 n0Var) {
            jVar.k(new v(uVar, g0Var, r1Var));
            return new C0225a(jVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final e0 g(u uVar, g0 g0Var, w0 w0Var, b bVar) {
            return g0Var.a(new i0(uVar, w0Var), bVar.getValue());
        }

        public final void d(k kVar, Composer composer, int i6) {
            if (d.P()) {
                d.Y(-933153643, i6, -1, "androidx.compose.foundation.lazy.layout.LazyLayout.<anonymous> (LazyLayout.kt:115)");
            }
            final n3<kotlin.jvm.functions.Function0<x>> n3Var = this.f17425d;
            Object objO = composer.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = new u(kVar, new kotlin.jvm.functions.Function0() { // from class: j0.c0
                    public final Object invoke() {
                        return Function0.a.e(n3Var);
                    }
                });
                composer.I(objO);
            }
            final u uVar = (u) objO;
            Object objO2 = composer.O();
            if (objO2 == companion.a()) {
                objO2 = new g0(new z(uVar));
                composer.I(objO2);
            }
            final g0 g0Var = (g0) objO2;
            if (this.f17422a != null) {
                composer.v(1743490539);
                final r1 prefetchScheduler = this.f17422a.getPrefetchScheduler();
                if (prefetchScheduler == null) {
                    composer.v(887527095);
                    prefetchScheduler = s1.a(composer, 0);
                } else {
                    composer.v(887526010);
                }
                composer.t();
                Object obj = this.f17422a;
                Object[] objArr = {obj, uVar, g0Var, prefetchScheduler};
                boolean zChanged = composer.changed(obj) | composer.R(uVar) | composer.R(g0Var) | composer.R(prefetchScheduler);
                final j jVar = this.f17422a;
                Object objO3 = composer.O();
                if (zChanged || objO3 == companion.a()) {
                    objO3 = new Function1() { // from class: j0.d0
                        public final Object invoke(Object obj2) {
                            return Function0.a.f(jVar, uVar, g0Var, prefetchScheduler, (n0) obj2);
                        }
                    };
                    composer.I(objO3);
                }
                p008k1.Function0.d(objArr, (Function1) objO3, composer, 0);
                composer.t();
            } else {
                composer.v(1744076749);
                composer.t();
            }
            Modifier modifierA = androidx.compose.foundation.lazy.layout.k.a(this.f17423b, this.f17422a);
            boolean zChanged2 = composer.changed(uVar) | composer.changed(this.f17424c);
            final g0 g0Var2 = this.f17424c;
            Object objO4 = composer.O();
            if (zChanged2 || objO4 == companion.a()) {
                objO4 = new Function2() { // from class: j0.e0
                    public final Object invoke(Object obj2, Object obj3) {
                        return Function0.a.g(uVar, g0Var2, (w0) obj2, (b) obj3);
                    }
                };
                composer.I(objO4);
            }
            f0.b(g0Var, modifierA, (Function2) objO4, composer, g0.f5323f, 0);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            d((k) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void b(final kotlin.jvm.functions.Function0<? extends x> function0, Modifier modifier, j jVar, final g0 g0Var, Composer composer, final int i6, final int i7) {
        int i8;
        Composer composerD = composer.D(1055276397);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.R(function0) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i9 = i7 & 2;
        if (i9 != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.changed(modifier) ? 32 : 16;
        }
        int i10 = i7 & 4;
        if (i10 != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= composerD.changed(jVar) ? 256 : 128;
        }
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            i8 |= (i6 & 4096) == 0 ? composerD.changed(g0Var) : composerD.R(g0Var) ? 2048 : 1024;
        }
        if (composerD.g((i8 & 1171) != 1170, i8 & 1)) {
            if (i9 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i10 != 0) {
                jVar = null;
            }
            if (d.P()) {
                d.Y(1055276397, i8, -1, "androidx.compose.foundation.lazy.layout.LazyLayout (LazyLayout.kt:111)");
            }
            Function1.c(s1.v.e(-933153643, true, new a(jVar, modifier, g0Var, d0.o(function0, composerD, i8 & 14)), composerD, 54), composerD, 6);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        final Modifier modifier2 = modifier;
        final j jVar2 = jVar;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: j0.b0
                public final Object invoke(Object obj, Object obj2) {
                    return Function0.c(function0, modifier2, jVar2, g0Var, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(kotlin.jvm.functions.Function0 function0, Modifier modifier, j jVar, g0 g0Var, int i6, int i7, Composer composer, int i8) {
        b(function0, modifier, jVar, g0Var, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
