package q5;

import androidx.compose.runtime.Composer;
import androidx.p001lifecycle.b0;
import androidx.p001lifecycle.e0;
import androidx.p001lifecycle.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.Function0;
import p008k1.d3;
import p008k1.k2;
import p008k1.m0;
import p008k1.n0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aF\u0010\u000b\u001a\u00020\n2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a8\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00062\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a<\u0010\u0012\u001a\u00020\n2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0005¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a8\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00102\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0005¢\u0006\u0002\b\bH\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018²\u0006\u0012\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u00168\nX\u008a\u0084\u0002"}, d2 = {"", "key1", "key2", "Landroidx/lifecycle/e0;", "lifecycleOwner", "Lkotlin/Function1;", "Lq5/m;", "Lq5/n;", "Lkotlin/ExtensionFunctionType;", "effects", "", "o", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/e0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "scope", "q", "(Landroidx/lifecycle/e0;Lq5/m;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Lq5/l;", "Lq5/k;", "i", "(Ljava/lang/Object;Landroidx/lifecycle/e0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "k", "(Landroidx/lifecycle/e0;Lq5/l;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function0;", "currentOnEvent", "lifecycle-runtime-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,719:1\n75#2:720\n75#2:727\n75#2:734\n75#2:741\n75#2:748\n75#2:759\n75#2:766\n75#2:773\n75#2:780\n75#2:787\n75#2:798\n1282#3,6:721\n1282#3,6:728\n1282#3,6:735\n1282#3,6:742\n1282#3,6:753\n1282#3,6:760\n1282#3,6:767\n1282#3,6:774\n1282#3,6:781\n1282#3,6:792\n1282#3,6:799\n85#4,4:749\n85#4,4:788\n85#5:805\n66#6,5:806\n66#6,5:811\n66#6,5:817\n1#7:816\n*S KotlinDebug\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n*L\n54#1:720\n128#1:727\n186#1:734\n249#1:741\n307#1:748\n332#1:759\n446#1:766\n505#1:773\n569#1:780\n628#1:787\n655#1:798\n67#1:721,6\n132#1:728,6\n190#1:735,6\n253#1:742,6\n311#1:753,6\n342#1:760,6\n450#1:767,6\n509#1:774,6\n573#1:781,6\n632#1:792,6\n665#1:799,6\n311#1:749,4\n632#1:788,4\n66#1:805\n76#1:806,5\n357#1:811,5\n680#1:817,5\n*E\n"})
public final class j {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"q5/j$a", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n*L\n1#1,69:1\n681#2,3:70\n*E\n"})
    public static final class a implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e0 f21216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b0 f21217b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f21218c;

        public a(e0 e0Var, b0 b0Var, Ref.ObjectRef objectRef) {
            this.f21216a = e0Var;
            this.f21217b = b0Var;
            this.f21218c = objectRef;
        }

        @Override // p008k1.m0
        public void dispose() {
            this.f21216a.getLifecycle().d(this.f21217b);
            k kVar = (k) this.f21218c.element;
            if (kVar != null) {
                kVar.runPauseOrOnDisposeEffect();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"q5/j$b", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n*L\n1#1,69:1\n358#2,3:70\n*E\n"})
    public static final class b implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e0 f21219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b0 f21220b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f21221c;

        public b(e0 e0Var, b0 b0Var, Ref.ObjectRef objectRef) {
            this.f21219a = e0Var;
            this.f21220b = b0Var;
            this.f21221c = objectRef;
        }

        @Override // p008k1.m0
        public void dispose() {
            this.f21219a.getLifecycle().d(this.f21220b);
            n nVar = (n) this.f21221c.element;
            if (nVar != null) {
                nVar.a();
            }
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21222a;

        static {
            int[] iArr = new int[u.a.values().length];
            try {
                iArr[u.a.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u.a.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[u.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[u.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f21222a = iArr;
        }
    }

    public static final void i(final Object obj, e0 e0Var, final Function1<? super l, ? extends k> function1, Composer composer, final int i6, final int i7) {
        int i8;
        Composer composerD = composer.D(1220373486);
        if ((i6 & 6) == 0) {
            i8 = (composerD.R(obj) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i8 |= ((i7 & 2) == 0 && composerD.R(e0Var)) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i8 |= composerD.R(function1) ? 256 : 128;
        }
        if (composerD.g((i8 & 147) != 146, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0 && !composerD.s()) {
                composerD.r();
                if ((i7 & 2) != 0) {
                    i8 &= -113;
                }
            } else if ((i7 & 2) != 0) {
                e0Var = (e0) composerD.p(p.c());
                i8 &= -113;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1220373486, i8, -1, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:447)");
            }
            boolean zChanged = composerD.changed(obj) | composerD.changed(e0Var);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new l(e0Var.getLifecycle());
                composerD.I(objO);
            }
            k(e0Var, (l) objO, function1, composerD, ((i8 >> 3) & 14) | (i8 & 896));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        final e0 e0Var2 = e0Var;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: q5.c
                public final Object invoke(Object obj2, Object obj3) {
                    return j.j(obj, e0Var2, function1, i6, i7, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Object obj, e0 e0Var, Function1 function1, int i6, int i7, Composer composer, int i8) {
        i(obj, e0Var, function1, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final void k(final e0 e0Var, final l lVar, final Function1<? super l, ? extends k> function1, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(912823238);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(e0Var) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(lVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(function1) ? 256 : 128;
        }
        if (composerD.g((i7 & 147) != 146, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(912823238, i7, -1, "androidx.lifecycle.compose.LifecycleResumeEffectImpl (LifecycleEffect.kt:663)");
            }
            boolean zR = composerD.R(lVar) | ((i7 & 896) == 256) | composerD.R(e0Var);
            Object objO = composerD.O();
            if (zR || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: q5.d
                    public final Object invoke(Object obj) {
                        return j.l(e0Var, lVar, function1, (n0) obj);
                    }
                };
                composerD.I(objO);
            }
            Function0.b(e0Var, lVar, (Function1) objO, composerD, i7 & 126);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: q5.e
                public final Object invoke(Object obj, Object obj2) {
                    return j.n(e0Var, lVar, function1, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 l(e0 e0Var, final l lVar, final Function1 function1, n0 n0Var) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        b0 b0Var = new b0() { // from class: q5.i
            @Override // androidx.p001lifecycle.b0
            public final void onStateChanged(e0 e0Var2, u.a aVar) {
                j.m(lVar, objectRef, function1, e0Var2, aVar);
            }
        };
        e0Var.getLifecycle().a(b0Var);
        return new a(e0Var, b0Var, objectRef);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(l lVar, Ref.ObjectRef objectRef, Function1 function1, e0 e0Var, u.a aVar) {
        int i6 = c.f21222a[aVar.ordinal()];
        if (i6 == 3) {
            objectRef.element = function1.invoke(lVar);
        } else {
            if (i6 != 4) {
                return;
            }
            k kVar = (k) objectRef.element;
            if (kVar != null) {
                kVar.runPauseOrOnDisposeEffect();
            }
            objectRef.element = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(e0 e0Var, l lVar, Function1 function1, int i6, Composer composer, int i7) {
        k(e0Var, lVar, function1, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final void o(final Object obj, final Object obj2, e0 e0Var, final Function1<? super m, ? extends n> function1, Composer composer, final int i6, final int i7) {
        int i8;
        Composer composerD = composer.D(696924721);
        if ((i6 & 6) == 0) {
            i8 = (composerD.R(obj) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i8 |= composerD.R(obj2) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i8 |= ((i7 & 4) == 0 && composerD.R(e0Var)) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i8 |= composerD.R(function1) ? 2048 : 1024;
        }
        if (composerD.g((i8 & 1171) != 1170, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0 && !composerD.s()) {
                composerD.r();
                if ((i7 & 4) != 0) {
                    i8 &= -897;
                }
            } else if ((i7 & 4) != 0) {
                e0Var = (e0) composerD.p(p.c());
                i8 &= -897;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(696924721, i8, -1, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:187)");
            }
            boolean zChanged = composerD.changed(obj) | composerD.changed(obj2) | composerD.changed(e0Var);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new m(e0Var.getLifecycle());
                composerD.I(objO);
            }
            q(e0Var, (m) objO, function1, composerD, ((i8 >> 6) & 14) | ((i8 >> 3) & 896));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        final e0 e0Var2 = e0Var;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: q5.b
                public final Object invoke(Object obj3, Object obj4) {
                    return j.p(obj, obj2, e0Var2, function1, i6, i7, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(Object obj, Object obj2, e0 e0Var, Function1 function1, int i6, int i7, Composer composer, int i8) {
        o(obj, obj2, e0Var, function1, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final void q(final e0 e0Var, final m mVar, final Function1<? super m, ? extends n> function1, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(228371534);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(e0Var) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(mVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(function1) ? 256 : 128;
        }
        if (composerD.g((i7 & 147) != 146, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(228371534, i7, -1, "androidx.lifecycle.compose.LifecycleStartEffectImpl (LifecycleEffect.kt:340)");
            }
            boolean zR = composerD.R(mVar) | ((i7 & 896) == 256) | composerD.R(e0Var);
            Object objO = composerD.O();
            if (zR || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: q5.f
                    public final Object invoke(Object obj) {
                        return j.r(e0Var, mVar, function1, (n0) obj);
                    }
                };
                composerD.I(objO);
            }
            Function0.b(e0Var, mVar, (Function1) objO, composerD, i7 & 126);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: q5.g
                public final Object invoke(Object obj, Object obj2) {
                    return j.t(e0Var, mVar, function1, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 r(e0 e0Var, final m mVar, final Function1 function1, n0 n0Var) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        b0 b0Var = new b0() { // from class: q5.h
            @Override // androidx.p001lifecycle.b0
            public final void onStateChanged(e0 e0Var2, u.a aVar) {
                j.s(mVar, objectRef, function1, e0Var2, aVar);
            }
        };
        e0Var.getLifecycle().a(b0Var);
        return new b(e0Var, b0Var, objectRef);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(m mVar, Ref.ObjectRef objectRef, Function1 function1, e0 e0Var, u.a aVar) {
        int i6 = c.f21222a[aVar.ordinal()];
        if (i6 == 1) {
            objectRef.element = function1.invoke(mVar);
        } else {
            if (i6 != 2) {
                return;
            }
            n nVar = (n) objectRef.element;
            if (nVar != null) {
                nVar.a();
            }
            objectRef.element = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(e0 e0Var, m mVar, Function1 function1, int i6, Composer composer, int i7) {
        q(e0Var, mVar, function1, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }
}
