package p005k0;

import androidx.compose.foundation.lazy.layout.j;
import androidx.compose.foundation.lazy.layout.v;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.g0;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.j4;
import p008n1.m;
import p008n1.v0;
import p008n1.v4;
import p008n1.w;
import p008n1.w0;
import p008n1.w3;
import x1.k;
import x2.e0;
import x3.b;

/* JADX INFO: renamed from: k0.f0, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a;\u0010\n\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lkotlin/Function0;", "Lk0/x;", "itemProvider", "Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/foundation/lazy/layout/j;", "prefetchState", "Lk0/g0;", "measurePolicy", "", "b", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Landroidx/compose/foundation/lazy/layout/j;Lk0/g0;Ln1/m;II)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class Function0 {

    /* JADX INFO: renamed from: k0.f0$a */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutKt$LazyLayout$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n1282#2,6:175\n1282#2,6:181\n1282#2,6:187\n1282#2,6:193\n66#3,5:199\n1#4:204\n*S KotlinDebug\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutKt$LazyLayout$2\n*L\n116#1:175,6\n119#1:181,6\n124#1:187,6\n138#1:193,6\n127#1:199,5\n*E\n"})
    static final class a implements Function3<k, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j f17293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f17294b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g0 f17295c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ v4<kotlin.jvm.functions.Function0<x>> f17296d;

        /* JADX INFO: renamed from: k0.f0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"k0/f0$a$a", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutKt$LazyLayout$2\n*L\n1#1,69:1\n129#2,3:70\n*E\n"})
        public static final class C0212a implements v0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j f17297a;

            public C0212a(j jVar) {
                this.f17297a = jVar;
            }

            @Override // p008n1.v0
            public void dispose() {
                v prefetchHandleProvider = this.f17297a.getPrefetchHandleProvider();
                if (prefetchHandleProvider != null) {
                    prefetchHandleProvider.g();
                }
                this.f17297a.k(null);
            }
        }

        a(j jVar, e eVar, g0 g0Var, v4<? extends kotlin.jvm.functions.Function0<? extends x>> v4Var) {
            this.f17293a = jVar;
            this.f17294b = eVar;
            this.f17295c = g0Var;
            this.f17296d = v4Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final x e(v4 v4Var) {
            return (x) ((kotlin.jvm.functions.Function0) v4Var.getValue()).invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final v0 f(j jVar, u uVar, g0 g0Var, r1 r1Var, w0 w0Var) {
            jVar.k(new v(uVar, g0Var, r1Var));
            return new C0212a(jVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final e0 g(u uVar, g0 g0Var, x2.w0 w0Var, b bVar) {
            return g0Var.a(new i0(uVar, w0Var), bVar.getValue());
        }

        public final void d(k kVar, m mVar, int i6) {
            if (w.P()) {
                w.Y(-933153643, i6, -1, "androidx.compose.foundation.lazy.layout.LazyLayout.<anonymous> (LazyLayout.kt:115)");
            }
            final v4<kotlin.jvm.functions.Function0<x>> v4Var = this.f17296d;
            Object objN = mVar.N();
            m.Companion companion = m.INSTANCE;
            if (objN == companion.a()) {
                objN = new u(kVar, new kotlin.jvm.functions.Function0() { // from class: k0.c0
                    public final Object invoke() {
                        return Function0.a.e(v4Var);
                    }
                });
                mVar.G(objN);
            }
            final u uVar = (u) objN;
            Object objN2 = mVar.N();
            if (objN2 == companion.a()) {
                objN2 = new g0(new z(uVar));
                mVar.G(objN2);
            }
            final g0 g0Var = (g0) objN2;
            if (this.f17293a != null) {
                mVar.s(1743490539);
                final r1 prefetchScheduler = this.f17293a.getPrefetchScheduler();
                if (prefetchScheduler == null) {
                    mVar.s(887527095);
                    prefetchScheduler = s1.a(mVar, 0);
                } else {
                    mVar.s(887526010);
                }
                mVar.q();
                Object obj = this.f17293a;
                Object[] objArr = {obj, uVar, g0Var, prefetchScheduler};
                boolean zChanged = mVar.changed(obj) | mVar.P(uVar) | mVar.P(g0Var) | mVar.P(prefetchScheduler);
                final j jVar = this.f17293a;
                Object objN3 = mVar.N();
                if (zChanged || objN3 == companion.a()) {
                    objN3 = new Function1() { // from class: k0.d0
                        public final Object invoke(Object obj2) {
                            return Function0.a.f(jVar, uVar, g0Var, prefetchScheduler, (w0) obj2);
                        }
                    };
                    mVar.G(objN3);
                }
                p008n1.Function0.d(objArr, (Function1) objN3, mVar, 0);
                mVar.q();
            } else {
                mVar.s(1744076749);
                mVar.q();
            }
            e eVarA = androidx.compose.foundation.lazy.layout.k.a(this.f17294b, this.f17293a);
            boolean zChanged2 = mVar.changed(uVar) | mVar.changed(this.f17295c);
            final g0 g0Var2 = this.f17295c;
            Object objN4 = mVar.N();
            if (zChanged2 || objN4 == companion.a()) {
                objN4 = new Function2() { // from class: k0.e0
                    public final Object invoke(Object obj2, Object obj3) {
                        return Function0.a.g(uVar, g0Var2, (x2.w0) obj2, (b) obj3);
                    }
                };
                mVar.G(objN4);
            }
            f0.b(g0Var, eVarA, (Function2) objN4, mVar, g0.f5376f, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            d((k) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void b(@NotNull final kotlin.jvm.functions.Function0<? extends x> function0, @Nullable e eVar, @Nullable j jVar, @NotNull final g0 g0Var, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        m mVarA = mVar.A(1055276397);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.P(function0) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i9 = i7 & 2;
        if (i9 != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.changed(eVar) ? 32 : 16;
        }
        int i10 = i7 & 4;
        if (i10 != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= mVarA.changed(jVar) ? 256 : 128;
        }
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            i8 |= (i6 & NotificationCompat.FLAG_BUBBLE) == 0 ? mVarA.changed(g0Var) : mVarA.P(g0Var) ? 2048 : 1024;
        }
        if (mVarA.e((i8 & 1171) != 1170, i8 & 1)) {
            if (i9 != 0) {
                eVar = e.INSTANCE;
            }
            if (i10 != 0) {
                jVar = null;
            }
            if (w.P()) {
                w.Y(1055276397, i8, -1, "androidx.compose.foundation.lazy.layout.LazyLayout (LazyLayout.kt:111)");
            }
            Function1.c(v1.v.e(-933153643, true, new a(jVar, eVar, g0Var, j4.o(function0, mVarA, i8 & 14)), mVarA, 54), mVarA, 6);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        final e eVar2 = eVar;
        final j jVar2 = jVar;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: k0.b0
                public final Object invoke(Object obj, Object obj2) {
                    return Function0.c(function0, eVar2, jVar2, g0Var, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(kotlin.jvm.functions.Function0 function0, e eVar, j jVar, g0 g0Var, int i6, int i7, m mVar, int i8) {
        b(function0, eVar, jVar, g0Var, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
