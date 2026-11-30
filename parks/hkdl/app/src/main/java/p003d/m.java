package p003d;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.p000activity.v0;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.g;
import p008k1.k2;
import p008k1.m0;
import p008k1.n0;
import q5.j;
import q5.m;
import q5.n;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "enabled", "Lkotlin/Function0;", "", "onBack", "g", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "activity-compose"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBackHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackHandler.kt\nandroidx/activity/compose/BackHandlerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleStartStopEffectScope\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,176:1\n1282#2,6:177\n1282#2,6:183\n1282#2,6:189\n1282#2,6:195\n1282#2,6:201\n1282#2,6:207\n1282#2,6:213\n390#3,5:219\n390#3,5:229\n66#4,5:224\n*S KotlinDebug\n*F\n+ 1 BackHandler.kt\nandroidx/activity/compose/BackHandlerKt\n*L\n120#1:177,6\n131#1:183,6\n137#1:189,6\n141#1:195,6\n146#1:201,6\n152#1:207,6\n159#1:213,6\n143#1:219,5\n161#1:229,5\n148#1:224,5\n*E\n"})
public final class m {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"d/m$a", "Lq5/n;", "", "a", "()V", "lifecycle-runtime-compose_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleStartStopEffectScope$onStopOrDispose$1\n+ 2 BackHandler.kt\nandroidx/activity/compose/BackHandlerKt\n*L\n1#1,393:1\n143#2:394\n*E\n"})
    public static final class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q5.m f11616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p f11617b;

        public a(q5.m mVar, p pVar) {
            this.f11616a = mVar;
            this.f11617b = pVar;
        }

        @Override // q5.n
        public void a() {
            this.f11617b.h(false);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"d/m$b", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 BackHandler.kt\nandroidx/activity/compose/BackHandlerKt\n*L\n1#1,69:1\n148#2:70\n*E\n"})
    public static final class b implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e.b f11618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p f11619b;

        public b(e.b bVar, p pVar) {
            this.f11618a = bVar;
            this.f11619b = pVar;
        }

        @Override // p008k1.m0
        public void dispose() throws Exception {
            this.f11618a.b(this.f11619b);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"d/m$c", "Lq5/n;", "", "a", "()V", "lifecycle-runtime-compose_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleStartStopEffectScope$onStopOrDispose$1\n+ 2 BackHandler.kt\nandroidx/activity/compose/BackHandlerKt\n*L\n1#1,393:1\n161#2:394\n*E\n"})
    public static final class c implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q5.m f11620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e.b f11621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p f11622c;

        public c(q5.m mVar, e.b bVar, p pVar) {
            this.f11620a = mVar;
            this.f11621b = bVar;
            this.f11622c = pVar;
        }

        @Override // q5.n
        public void a() throws Exception {
            this.f11621b.b(this.f11622c);
        }
    }

    public static final void g(boolean z6, final Function0<Unit> function0, Composer composer, final int i6, final int i7) {
        int i8;
        final boolean z7;
        Composer composerD = composer.D(-361453782);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.w(z6) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i8 |= composerD.R(function0) ? 32 : 16;
        }
        if (composerD.g((i8 & 19) != 18, i8 & 1)) {
            z7 = i9 != 0 ? true : z6;
            if (d.P()) {
                d.Y(-361453782, i8, -1, "androidx.activity.compose.BackHandler (BackHandler.kt:107)");
            }
            v0 v0VarC = v8.b.a.c(composerD, v8.b.c);
            if (v0VarC == null) {
                composerD.v(535274673);
                v0VarC = w.f11639a.c(composerD, 6);
            } else {
                composerD.v(535271790);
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
            long jB = g.b(composerD, 0);
            boolean zChanged2 = composerD.changed(bVar) | composerD.A(jB);
            Object objO2 = composerD.O();
            if (zChanged2 || objO2 == Composer.INSTANCE.a()) {
                objO2 = new p(new BackHandlerInfo(v0VarC, jB));
                composerD.I(objO2);
            }
            final p pVar = (p) objO2;
            if (androidx.p000activity.a.isOnBackPressedLifecycleOrderMaintained) {
                composerD.v(-585307852);
                boolean zR = composerD.R(pVar) | ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                Object objO3 = composerD.O();
                if (zR || objO3 == Composer.INSTANCE.a()) {
                    objO3 = new Function0() { // from class: d.g
                        public final Object invoke() {
                            return m.h(pVar, function0);
                        }
                    };
                    composerD.I(objO3);
                }
                p008k1.Function0.i((Function0) objO3, composerD, 0);
                Boolean boolValueOf = Boolean.valueOf(z7);
                int i10 = i8 & 14;
                boolean zR2 = composerD.R(pVar) | (i10 == 4);
                Object objO4 = composerD.O();
                if (zR2 || objO4 == Composer.INSTANCE.a()) {
                    objO4 = new Function1() { // from class: d.h
                        public final Object invoke(Object obj) {
                            return m.i(pVar, z7, (m) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                j.o(boolValueOf, pVar, null, (Function1) objO4, composerD, i10, 4);
                boolean zR3 = composerD.R(bVar) | composerD.R(pVar);
                Object objO5 = composerD.O();
                if (zR3 || objO5 == Composer.INSTANCE.a()) {
                    objO5 = new Function1() { // from class: d.i
                        public final Object invoke(Object obj) {
                            return m.j(bVar, pVar, (n0) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                p008k1.Function0.b(bVar, pVar, (Function1) objO5, composerD, 0);
                composerD.t();
            } else {
                composerD.v(-584634160);
                boolean zR4 = composerD.R(pVar) | ((i8 & 14) == 4) | ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                Object objO6 = composerD.O();
                if (zR4 || objO6 == Composer.INSTANCE.a()) {
                    objO6 = new Function0() { // from class: d.j
                        public final Object invoke() {
                            return m.k(pVar, z7, function0);
                        }
                    };
                    composerD.I(objO6);
                }
                p008k1.Function0.i((Function0) objO6, composerD, 0);
                boolean zR5 = composerD.R(bVar) | composerD.R(pVar);
                Object objO7 = composerD.O();
                if (zR5 || objO7 == Composer.INSTANCE.a()) {
                    objO7 = new Function1() { // from class: d.k
                        public final Object invoke(Object obj) {
                            return m.l(bVar, pVar, (m) obj);
                        }
                    };
                    composerD.I(objO7);
                }
                j.o(bVar, pVar, null, (Function1) objO7, composerD, 0, 4);
                composerD.t();
            }
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
            z7 = z6;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: d.l
                public final Object invoke(Object obj, Object obj2) {
                    return m.m(z7, function0, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(p pVar, Function0 function0) {
        pVar.k(function0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n i(p pVar, boolean z6, q5.m mVar) {
        pVar.h(z6);
        return new a(mVar, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 j(e.b bVar, p pVar, n0 n0Var) {
        bVar.a(pVar);
        return new b(bVar, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(p pVar, boolean z6, Function0 function0) {
        pVar.h(z6);
        pVar.k(function0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n l(e.b bVar, p pVar, q5.m mVar) {
        bVar.a(pVar);
        return new c(mVar, bVar, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(boolean z6, Function0 function0, int i6, int i7, Composer composer, int i8) {
        g(z6, function0, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
