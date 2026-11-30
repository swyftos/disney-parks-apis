package p004q8;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.platform.x1;
import androidx.lifecycle.b0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u;
import androidx.view.f0;
import androidx.view.k1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import k1.d3;
import k1.k2;
import k1.m0;
import k1.n0;
import k1.n3;
import k1.q0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import s1.v;
import u1.k;
import u1.s;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\t\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007H\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u0012²\u0006\u0012\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e8\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108\nX\u008a\u0084\u0002"}, d2 = {"Lq8/n;", "dialogNavigator", "", "f", "(Lq8/n;Landroidx/compose/runtime/Composer;I)V", "", "Landroidx/navigation/f0;", "", "backStack", "k", "(Ljava/util/List;Ljava/util/Collection;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "p", "(Ljava/util/Collection;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/snapshots/SnapshotStateList;", "", "dialogBackStack", "", "transitionInProgress", "navigation-compose_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDialogHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,137:1\n1225#2,6:138\n1225#2,6:145\n1225#2,6:152\n1225#2,6:160\n1225#2,3:168\n1228#2,3:174\n1863#3:144\n1864#3:151\n1863#3:159\n1864#3:166\n774#3:171\n865#3,2:172\n77#4:158\n77#4:167\n81#5:177\n81#5:178\n64#6,5:179\n*S KotlinDebug\n*F\n+ 1 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt\n*L\n48#1:138,6\n53#1:145,6\n74#1:152,6\n92#1:160,6\n123#1:168,3\n123#1:174,3\n50#1:144\n50#1:151\n91#1:159\n91#1:166\n126#1:171\n126#1:172,2\n90#1:158\n122#1:167\n43#1:177\n47#1:178\n112#1:179,5\n*E\n"})
public final class m {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDialogHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt$DialogHost$1$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,137:1\n1225#2,6:138\n64#3,5:144\n*S KotlinDebug\n*F\n+ 1 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt$DialogHost$1$2\n*L\n56#1:138,6\n58#1:144,5\n*E\n"})
    static final class a implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ f0 a;
        final /* synthetic */ n b;
        final /* synthetic */ k c;
        final /* synthetic */ SnapshotStateList<f0> d;
        final /* synthetic */ n.b e;

        /* JADX INFO: renamed from: q8.m$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0235a implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ n.b a;
            final /* synthetic */ f0 b;

            C0235a(n.b bVar, f0 f0Var) {
                this.a = bVar;
                this.b = f0Var;
            }

            public final void a(Composer composer, int i) {
                if ((i & 3) == 2 && composer.c()) {
                    composer.r();
                    return;
                }
                if (d.P()) {
                    d.Y(-497631156, i, -1, "androidx.navigation.compose.DialogHost.<anonymous>.<anonymous>.<anonymous> (DialogHost.kt:66)");
                }
                this.a.G().invoke(this.b, composer, 0);
                if (d.P()) {
                    d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"q8/m$a$b", "Lk1/m0;", "", "dispose", "()V", "runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt$DialogHost$1$2\n*L\n1#1,490:1\n59#2,3:491\n*E\n"})
        public static final class b implements m0 {
            final /* synthetic */ n a;
            final /* synthetic */ f0 b;
            final /* synthetic */ SnapshotStateList c;

            public b(n nVar, f0 f0Var, SnapshotStateList snapshotStateList) {
                this.a = nVar;
                this.b = f0Var;
                this.c = snapshotStateList;
            }

            public void dispose() {
                this.a.g(this.b);
                this.c.remove(this.b);
            }
        }

        a(f0 f0Var, n nVar, k kVar, SnapshotStateList<f0> snapshotStateList, n.b bVar) {
            this.a = f0Var;
            this.b = nVar;
            this.c = kVar;
            this.d = snapshotStateList;
            this.e = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final m0 c(SnapshotStateList snapshotStateList, f0 f0Var, n nVar, n0 n0Var) {
            snapshotStateList.add(f0Var);
            return new b(nVar, f0Var, snapshotStateList);
        }

        public final void b(Composer composer, int i) {
            if ((i & 3) == 2 && composer.c()) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(1129586364, i, -1, "androidx.navigation.compose.DialogHost.<anonymous>.<anonymous> (DialogHost.kt:55)");
            }
            f0 f0Var = this.a;
            boolean zR = composer.R(f0Var) | composer.R(this.b);
            final SnapshotStateList<f0> snapshotStateList = this.d;
            final f0 f0Var2 = this.a;
            final n nVar = this.b;
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function1() { // from class: q8.l
                    public final Object invoke(Object obj) {
                        return m.a.c(snapshotStateList, f0Var2, nVar, (n0) obj);
                    }
                };
                composer.I(objO);
            }
            q0.c(f0Var, (Function1) objO, composer, 0);
            f0 f0Var3 = this.a;
            r.d(f0Var3, this.c, v.e(-497631156, true, new C0235a(this.e, f0Var3), composer, 54), composer, 384);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.navigation.compose.DialogHostKt$DialogHost$2$1", f = "DialogHost.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nDialogHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt$DialogHost$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n1863#2,2:138\n*S KotlinDebug\n*F\n+ 1 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt$DialogHost$2$1\n*L\n75#1:138,2\n*E\n"})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ n3<Set<f0>> k;
        final /* synthetic */ n l;
        final /* synthetic */ SnapshotStateList<f0> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(n3<? extends Set<f0>> n3Var, n nVar, SnapshotStateList<f0> snapshotStateList, Continuation<? super b> continuation) {
            super(2, continuation);
            this.k = n3Var;
            this.l = nVar;
            this.m = snapshotStateList;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.k, this.l, this.m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Set<f0> setH = m.h(this.k);
            n nVar = this.l;
            SnapshotStateList<f0> snapshotStateList = this.m;
            for (f0 f0Var : setH) {
                if (!((List) nVar.e().getValue()).contains(f0Var) && !snapshotStateList.contains(f0Var)) {
                    nVar.g(f0Var);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"q8/m$c", "Lk1/m0;", "", "dispose", "()V", "runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt\n*L\n1#1,490:1\n112#2:491\n*E\n"})
    public static final class c implements m0 {
        final /* synthetic */ f0 a;
        final /* synthetic */ b0 b;

        public c(f0 f0Var, b0 b0Var) {
            this.a = f0Var;
            this.b = b0Var;
        }

        public void dispose() {
            this.a.getLifecycle().d(this.b);
        }
    }

    public static final void f(final n nVar, Composer composer, final int i) {
        final n nVar2;
        Composer composerD = composer.D(294589392);
        int i2 = (i & 6) == 0 ? (composerD.R(nVar) ? 4 : 2) | i : i;
        if ((i2 & 3) == 2 && composerD.c()) {
            composerD.r();
            nVar2 = nVar;
        } else {
            if (d.P()) {
                d.Y(294589392, i2, -1, "androidx.navigation.compose.DialogHost (DialogHost.kt:40)");
            }
            k kVarB = s.b(composerD, 0);
            n3 n3VarA = d0.a(nVar.e(), (CoroutineContext) null, composerD, 0, 1);
            SnapshotStateList<f0> snapshotStateListP = p(g(n3VarA), composerD, 0);
            k(snapshotStateListP, g(n3VarA), composerD, 0);
            n3 n3VarA2 = d0.a(nVar.f(), (CoroutineContext) null, composerD, 0, 1);
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = d0.f();
                composerD.I(objO);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objO;
            composerD.v(-367418626);
            for (final f0 f0Var : snapshotStateListP) {
                k1 destination = f0Var.getDestination();
                Intrinsics.checkNotNull(destination, "null cannot be cast to non-null type androidx.navigation.compose.DialogNavigator.Destination");
                n.b bVar = (n.b) destination;
                boolean zR = composerD.R(nVar) | composerD.R(f0Var);
                Object objO2 = composerD.O();
                if (zR || objO2 == Composer.a.a()) {
                    objO2 = new Function0() { // from class: q8.g
                        public final Object invoke() {
                            return m.i(nVar, f0Var);
                        }
                    };
                    composerD.I(objO2);
                }
                n nVar3 = nVar;
                androidx.compose.ui.window.a.a((Function0) objO2, bVar.getDialogProperties(), v.e(1129586364, true, new a(f0Var, nVar3, kVarB, snapshotStateList, bVar), composerD, 54), composerD, 384, 0);
                nVar = nVar3;
            }
            nVar2 = nVar;
            composerD.t();
            Set<f0> setH = h(n3VarA2);
            boolean zChanged = composerD.changed(n3VarA2) | composerD.R(nVar2);
            Object objO3 = composerD.O();
            if (zChanged || objO3 == Composer.a.a()) {
                objO3 = new b(n3VarA2, nVar2, snapshotStateList, null);
                composerD.I(objO3);
            }
            q0.f(setH, snapshotStateList, (Function2) objO3, composerD, 48);
            if (d.P()) {
                d.X();
            }
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: q8.h
                public final Object invoke(Object obj, Object obj2) {
                    return m.j(nVar2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<f0> g(n3<? extends List<f0>> n3Var) {
        return (List) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<f0> h(n3<? extends Set<f0>> n3Var) {
        return (Set) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(n nVar, f0 f0Var) {
        nVar.d(f0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(n nVar, int i, Composer composer, int i2) {
        f(nVar, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void k(final List<f0> list, final Collection<f0> collection, Composer composer, final int i) {
        Composer composerD = composer.D(1537894851);
        int i2 = (i & 6) == 0 ? (composerD.R(list) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerD.R(collection) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerD.c()) {
            composerD.r();
        } else {
            if (d.P()) {
                d.Y(1537894851, i2, -1, "androidx.navigation.compose.PopulateVisibleList (DialogHost.kt:88)");
            }
            final boolean zBooleanValue = ((Boolean) composerD.p(x1.a())).booleanValue();
            for (final f0 f0Var : collection) {
                u lifecycle = f0Var.getLifecycle();
                boolean zW = composerD.w(zBooleanValue) | composerD.R(list) | composerD.R(f0Var);
                Object objO = composerD.O();
                if (zW || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: q8.i
                        public final Object invoke(Object obj) {
                            return m.l(f0Var, zBooleanValue, list, (n0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                q0.c(lifecycle, (Function1) objO, composerD, 0);
            }
            if (d.P()) {
                d.X();
            }
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: q8.j
                public final Object invoke(Object obj, Object obj2) {
                    return m.n(list, collection, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 l(final f0 f0Var, final boolean z, final List list, n0 n0Var) {
        b0 b0Var = new b0() { // from class: q8.k
            public final void onStateChanged(e0 e0Var, u.a aVar) {
                m.m(z, list, f0Var, e0Var, aVar);
            }
        };
        f0Var.getLifecycle().a(b0Var);
        return new c(f0Var, b0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(boolean z, List list, f0 f0Var, e0 e0Var, u.a aVar) {
        if (z && !list.contains(f0Var)) {
            list.add(f0Var);
        }
        if (aVar == u.a.ON_START && !list.contains(f0Var)) {
            list.add(f0Var);
        }
        if (aVar == u.a.ON_STOP) {
            list.remove(f0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(List list, Collection collection, int i, Composer composer, int i2) {
        k(list, collection, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final SnapshotStateList<f0> p(Collection<f0> collection, Composer composer, int i) {
        Object obj;
        if (d.P()) {
            d.Y(467378629, i, -1, "androidx.navigation.compose.rememberVisibleList (DialogHost.kt:119)");
        }
        boolean zBooleanValue = ((Boolean) composer.p(x1.a())).booleanValue();
        boolean zChanged = composer.changed(collection);
        Object objO = composer.O();
        if (zChanged || objO == Composer.a.a()) {
            obj = objO;
            SnapshotStateList snapshotStateListF = d0.f();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : collection) {
                if (zBooleanValue ? true : ((f0) obj2).getLifecycle().b().isAtLeast(u.b.STARTED)) {
                    arrayList.add(obj2);
                }
            }
            snapshotStateListF.addAll(arrayList);
            composer.I(snapshotStateListF);
            obj = snapshotStateListF;
        }
        obj = objO;
        SnapshotStateList<f0> snapshotStateList = (SnapshotStateList) obj;
        if (d.P()) {
            d.X();
        }
        return snapshotStateList;
    }
}
