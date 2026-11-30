package p003d;

import android.annotation.SuppressLint;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.p000activity.BackEventCompat;
import androidx.p000activity.v0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import ln0.i;
import p008k1.Function0;
import p008k1.d3;
import p008k1.g;
import p008k1.k2;
import p008k1.m0;
import p008k1.n0;
import q5.j;
import q5.m;
import q5.n;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a\\\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002A\u0010\f\u001a=\b\u0001\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u000f\u0012\r\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u00050\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "enabled", "Lkotlin/Function2;", "Lln0/i;", "Landroidx/activity/e;", "Lkotlin/jvm/JvmSuppressWildcards;", "Lkotlin/ParameterName;", "name", "progress", "Lkotlin/coroutines/Continuation;", "", "", "onBack", "g", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "activity-compose"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPredictiveBackHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleStartStopEffectScope\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,281:1\n1282#2,6:282\n1282#2,3:295\n1285#2,3:299\n1282#2,6:302\n1282#2,6:308\n1282#2,6:314\n1282#2,6:320\n1282#2,6:326\n1282#2,6:332\n607#3:288\n604#3,6:289\n605#4:298\n390#5,5:338\n390#5,5:348\n66#6,5:343\n*S KotlinDebug\n*F\n+ 1 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt\n*L\n131#1:282,6\n140#1:295,3\n140#1:299,3\n143#1:302,6\n152#1:308,6\n156#1:314,6\n161#1:320,6\n167#1:326,6\n174#1:332,6\n140#1:288\n140#1:289,6\n140#1:298\n158#1:338,5\n176#1:348,5\n163#1:343,5\n*E\n"})
public final class f0 {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"d/f0$a", "Lq5/n;", "", "a", "()V", "lifecycle-runtime-compose_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleStartStopEffectScope$onStopOrDispose$1\n+ 2 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt\n*L\n1#1,393:1\n158#2:394\n*E\n"})
    public static final class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f11594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f11595b;

        public a(m mVar, q qVar) {
            this.f11594a = mVar;
            this.f11595b = qVar;
        }

        @Override // q5.n
        public void a() {
            this.f11595b.h(false);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"d/f0$b", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt\n*L\n1#1,69:1\n163#2:70\n*E\n"})
    public static final class b implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e.b f11596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f11597b;

        public b(e.b bVar, q qVar) {
            this.f11596a = bVar;
            this.f11597b = qVar;
        }

        @Override // p008k1.m0
        public void dispose() throws Exception {
            this.f11596a.b(this.f11597b);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"d/f0$c", "Lq5/n;", "", "a", "()V", "lifecycle-runtime-compose_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleStartStopEffectScope$onStopOrDispose$1\n+ 2 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt\n*L\n1#1,393:1\n176#2:394\n*E\n"})
    public static final class c implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f11598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e.b f11599b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q f11600c;

        public c(m mVar, e.b bVar, q qVar) {
            this.f11598a = mVar;
            this.f11599b = bVar;
            this.f11600c = qVar;
        }

        @Override // q5.n
        public void a() throws Exception {
            this.f11599b.b(this.f11600c);
        }
    }

    @SuppressLint({"RememberReturnType"})
    public static final void g(boolean z6, final Function2<i<BackEventCompat>, ? super Continuation<Unit>, ? extends Object> function2, Composer composer, final int i6, final int i7) {
        boolean z7;
        int i8;
        final boolean z8;
        Composer composerD = composer.D(-642000585);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
            z7 = z6;
        } else if ((i6 & 6) == 0) {
            z7 = z6;
            i8 = (composerD.w(z7) ? 4 : 2) | i6;
        } else {
            z7 = z6;
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i8 |= composerD.R(function2) ? 32 : 16;
        }
        if (composerD.g((i8 & 19) != 18, i8 & 1)) {
            z8 = i9 != 0 ? true : z7;
            if (d.P()) {
                d.Y(-642000585, i8, -1, "androidx.activity.compose.PredictiveBackHandler (PredictiveBackHandler.kt:118)");
            }
            v0 v0VarC = v8.b.a.c(composerD, v8.b.c);
            if (v0VarC == null) {
                composerD.v(1512740606);
                v0VarC = w.f11639a.c(composerD, 6);
            } else {
                composerD.v(1512737723);
            }
            composerD.t();
            if (v0VarC == null) {
                throw new IllegalStateException("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
            }
            boolean zChanged = composerD.changed(v0VarC);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                u8.d dVar = v0VarC instanceof u8.d ? (u8.d) v0VarC : null;
                u8.c navigationEventDispatcher = dVar != null ? dVar.getNavigationEventDispatcher() : null;
                v0 v0Var = v0VarC instanceof v0 ? v0VarC : null;
                objO = new e.b(navigationEventDispatcher, v0Var != null ? v0Var.getOnBackPressedDispatcher() : null);
                composerD.I(objO);
            }
            final e.b bVar = (e.b) objO;
            Object objO2 = composerD.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO2 == companion.a()) {
                objO2 = Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO2);
            }
            p0 p0Var = (p0) objO2;
            long jB = g.b(composerD, 0);
            boolean zChanged2 = composerD.changed(bVar) | composerD.A(jB);
            Object objO3 = composerD.O();
            if (zChanged2 || objO3 == companion.a()) {
                objO3 = new q(p0Var, new PredictiveBackHandlerInfo(v0VarC, jB));
                composerD.I(objO3);
            }
            final q qVar = (q) objO3;
            if (androidx.p000activity.a.isOnBackPressedLifecycleOrderMaintained) {
                composerD.v(-348514256);
                boolean zR = composerD.R(qVar) | composerD.R(function2);
                Object objO4 = composerD.O();
                if (zR || objO4 == companion.a()) {
                    objO4 = new kotlin.jvm.functions.Function0() { // from class: d.z
                        public final Object invoke() {
                            return f0.h(qVar, function2);
                        }
                    };
                    composerD.I(objO4);
                }
                Function0.i((kotlin.jvm.functions.Function0) objO4, composerD, 0);
                Boolean boolValueOf = Boolean.valueOf(z8);
                int i10 = i8 & 14;
                boolean zR2 = composerD.R(qVar) | (i10 == 4);
                Object objO5 = composerD.O();
                if (zR2 || objO5 == companion.a()) {
                    objO5 = new Function1() { // from class: d.a0
                        public final Object invoke(Object obj) {
                            return f0.i(qVar, z8, (m) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                j.o(boolValueOf, qVar, null, (Function1) objO5, composerD, i10, 4);
                boolean zR3 = composerD.R(bVar) | composerD.R(qVar);
                Object objO6 = composerD.O();
                if (zR3 || objO6 == companion.a()) {
                    objO6 = new Function1() { // from class: d.b0
                        public final Object invoke(Object obj) {
                            return f0.j(bVar, qVar, (n0) obj);
                        }
                    };
                    composerD.I(objO6);
                }
                Function0.b(bVar, qVar, (Function1) objO6, composerD, 0);
                composerD.t();
            } else {
                composerD.v(-347849492);
                boolean zR4 = composerD.R(qVar) | ((i8 & 14) == 4) | composerD.R(function2);
                Object objO7 = composerD.O();
                if (zR4 || objO7 == companion.a()) {
                    objO7 = new kotlin.jvm.functions.Function0() { // from class: d.c0
                        public final Object invoke() {
                            return f0.k(qVar, z8, function2);
                        }
                    };
                    composerD.I(objO7);
                }
                Function0.i((kotlin.jvm.functions.Function0) objO7, composerD, 0);
                boolean zR5 = composerD.R(bVar) | composerD.R(qVar);
                Object objO8 = composerD.O();
                if (zR5 || objO8 == companion.a()) {
                    objO8 = new Function1() { // from class: d.d0
                        public final Object invoke(Object obj) {
                            return f0.l(bVar, qVar, (m) obj);
                        }
                    };
                    composerD.I(objO8);
                }
                j.o(bVar, qVar, null, (Function1) objO8, composerD, 0, 4);
                composerD.t();
            }
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
            z8 = z7;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: d.e0
                public final Object invoke(Object obj, Object obj2) {
                    return f0.m(z8, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(q qVar, Function2 function2) {
        qVar.l(function2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n i(q qVar, boolean z6, m mVar) {
        qVar.h(z6);
        return new a(mVar, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 j(e.b bVar, q qVar, n0 n0Var) {
        bVar.a(qVar);
        return new b(bVar, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(q qVar, boolean z6, Function2 function2) {
        qVar.h(z6);
        qVar.l(function2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n l(e.b bVar, q qVar, m mVar) {
        bVar.a(qVar);
        return new c(mVar, bVar, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(boolean z6, Function2 function2, int i6, int i7, Composer composer, int i8) {
        g(z6, function2, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
