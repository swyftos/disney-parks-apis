package s8;

import android.os.Bundle;
import androidx.lifecycle.b1;
import androidx.lifecycle.e1;
import androidx.lifecycle.g0;
import androidx.lifecycle.i1;
import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.view.f0;
import androidx.view.g2;
import androidx.view.k1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010+\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u00109\u001a\u0004\u0018\u0001048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001a\u0010=\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010\u0014R\"\u0010@\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010(\u001a\u0004\b?\u0010*R\u001a\u0010F\u001a\u00020A8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\"\u0010N\u001a\u00020G8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001b\u0010S\u001a\u00020O8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\b5\u0010RR\u001a\u0010X\u001a\u00020T8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bB\u0010WR*\u0010\\\u001a\u00020,2\u0006\u0010Y\u001a\u00020,8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\bZ\u0010.\u001a\u0004\bH\u00100\"\u0004\b[\u00102R\u001a\u0010a\u001a\u00020]8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b>\u0010`R\u001b\u0010b\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010Q\u001a\u0004\bP\u0010`R\u001c\u0010c\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u0010*R\u0014\u0010f\u001a\u00020d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bU\u0010eR\u0014\u0010i\u001a\u00020g8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b^\u0010hR\u0014\u0010l\u001a\u00020j8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010kR\u0014\u0010o\u001a\u00020m8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010n¨\u0006p"}, d2 = {"Ls8/f;", "", "Landroidx/navigation/f0;", "entry", "<init>", "(Landroidx/navigation/f0;)V", "Landroidx/lifecycle/u$a;", "event", "", "o", "(Landroidx/lifecycle/u$a;)V", "u", "()V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "outBundle", "r", "(Landroid/os/Bundle;)V", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/navigation/f0;", "getEntry", "()Landroidx/navigation/f0;", "Ls8/h;", "b", "Ls8/h;", "getContext$navigation_common_release", "()Ls8/h;", "context", "Landroidx/navigation/k1;", "c", "Landroidx/navigation/k1;", "getDestination$navigation_common_release", "()Landroidx/navigation/k1;", "setDestination$navigation_common_release", "(Landroidx/navigation/k1;)V", "destination", com.baidu.mapsdkplatform.comapi.d.a, "Landroid/os/Bundle;", "getImmutableArgs$navigation_common_release", "()Landroid/os/Bundle;", "immutableArgs", "Landroidx/lifecycle/u$b;", "e", "Landroidx/lifecycle/u$b;", "getHostLifecycleState$navigation_common_release", "()Landroidx/lifecycle/u$b;", "s", "(Landroidx/lifecycle/u$b;)V", "hostLifecycleState", "Landroidx/navigation/g2;", "f", "Landroidx/navigation/g2;", "getViewModelStoreProvider$navigation_common_release", "()Landroidx/navigation/g2;", "viewModelStoreProvider", "g", "Ljava/lang/String;", "getId$navigation_common_release", "id", "h", "getSavedState$navigation_common_release", "savedState", "Lg9/i;", "i", "Lg9/i;", "getSavedStateRegistryController$navigation_common_release", "()Lg9/i;", "savedStateRegistryController", "", "j", "Z", "getSavedStateRegistryAttached$navigation_common_release", "()Z", "setSavedStateRegistryAttached$navigation_common_release", "(Z)V", "savedStateRegistryAttached", "Landroidx/lifecycle/i1;", "k", "Lkotlin/Lazy;", "()Landroidx/lifecycle/i1;", "defaultFactory", "Landroidx/lifecycle/g0;", "l", "Landroidx/lifecycle/g0;", "()Landroidx/lifecycle/g0;", "lifecycle", "maxState", "m", "t", "maxLifecycle", "Landroidx/lifecycle/u1$c;", "n", "Landroidx/lifecycle/u1$c;", "()Landroidx/lifecycle/u1$c;", "defaultViewModelProviderFactory", "navResultSavedStateFactory", "arguments", "Landroidx/lifecycle/b1;", "()Landroidx/lifecycle/b1;", "savedStateHandle", "Landroidx/lifecycle/w1;", "()Landroidx/lifecycle/w1;", "viewModelStore", "Lt5/d;", "()Lt5/d;", "defaultViewModelCreationExtras", "Lg9/g;", "()Lg9/g;", "savedStateRegistry", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavBackStackEntryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntryImpl.kt\nandroidx/navigation/internal/NavBackStackEntryImpl\n+ 2 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,166:1\n27#2:167\n46#2:168\n32#2,4:169\n31#2,7:179\n126#3:173\n153#3,3:174\n37#4,2:177\n1#5:186\n1#5:188\n106#6:187\n32#7:189\n69#7,2:190\n*S KotlinDebug\n*F\n+ 1 NavBackStackEntryImpl.kt\nandroidx/navigation/internal/NavBackStackEntryImpl\n*L\n62#1:167\n62#1:168\n62#1:169,4\n62#1:179,7\n62#1:173\n62#1:174,3\n62#1:177,2\n62#1:186\n62#1:187\n161#1:189\n161#1:190,2\n*E\n"})
public final class f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final f0 entry;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final h context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private k1 destination;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Bundle immutableArgs;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private androidx.lifecycle.u.b hostLifecycleState;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final g2 viewModelStoreProvider;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Bundle savedState;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final g9.i savedStateRegistryController;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean savedStateRegistryAttached;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Lazy defaultFactory;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final g0 lifecycle;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private androidx.lifecycle.u.b maxLifecycle;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final u1.c defaultViewModelProviderFactory;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Lazy navResultSavedStateFactory;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ls8/f$a;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/b1;", "handle", "<init>", "(Landroidx/lifecycle/b1;)V", "a", "Landroidx/lifecycle/b1;", "E", "()Landroidx/lifecycle/b1;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class a extends r1 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final b1 handle;

        public a(b1 b1Var) {
            Intrinsics.checkNotNullParameter(b1Var, "handle");
            this.handle = b1Var;
        }

        /* JADX INFO: renamed from: E, reason: from getter */
        public final b1 getHandle() {
            return this.handle;
        }
    }

    public f(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "entry");
        this.entry = f0Var;
        this.context = f0Var.getContext();
        this.destination = f0Var.getDestination();
        this.immutableArgs = f0Var.getImmutableArgs();
        this.hostLifecycleState = f0Var.getHostLifecycleState();
        this.viewModelStoreProvider = f0Var.getViewModelStoreProvider();
        this.id = f0Var.getId();
        this.savedState = f0Var.getSavedState();
        this.savedStateRegistryController = g9.i.INSTANCE.b(f0Var);
        this.defaultFactory = LazyKt.lazy(new Function0() { // from class: s8.c
            public final Object invoke() {
                return f.d();
            }
        });
        this.lifecycle = new g0(f0Var);
        this.maxLifecycle = androidx.lifecycle.u.b.INITIALIZED;
        this.defaultViewModelProviderFactory = f();
        this.navResultSavedStateFactory = LazyKt.lazy(new Function0() { // from class: s8.d
            public final Object invoke() {
                return f.p();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i1 d() {
        return new i1();
    }

    private final u1.c k() {
        return (u1.c) this.navResultSavedStateFactory.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c p() {
        t5.c cVar = new t5.c();
        cVar.a(Reflection.getOrCreateKotlinClass(a.class), new Function1() { // from class: s8.e
            public final Object invoke(Object obj) {
                return f.q((t5.a) obj);
            }
        });
        return cVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a q(t5.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
        return new a(e1.b(aVar));
    }

    public final Bundle e() {
        Pair[] pairArr;
        if (this.immutableArgs == null) {
            return null;
        }
        Map mapEmptyMap = MapsKt.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                arrayList.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleA = p4.e.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        g9.k.b(g9.k.a(bundleA), this.immutableArgs);
        return bundleA;
    }

    public final i1 f() {
        return (i1) this.defaultFactory.getValue();
    }

    public final t5.d g() {
        t5.d dVar = new t5.d((t5.a) null, 1, (DefaultConstructorMarker) null);
        dVar.c(e1.a, this.entry);
        dVar.c(e1.b, this.entry);
        Bundle bundleE = e();
        if (bundleE != null) {
            dVar.c(e1.c, bundleE);
        }
        return dVar;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final u1.c getDefaultViewModelProviderFactory() {
        return this.defaultViewModelProviderFactory;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final g0 getLifecycle() {
        return this.lifecycle;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final androidx.lifecycle.u.b getMaxLifecycle() {
        return this.maxLifecycle;
    }

    public final b1 l() {
        if (!this.savedStateRegistryAttached) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (this.lifecycle.b() != androidx.lifecycle.u.b.DESTROYED) {
            return ((a) u1.b.d(u1.b, this.entry, k(), (t5.a) null, 4, (Object) null).c(Reflection.getOrCreateKotlinClass(a.class))).getHandle();
        }
        throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
    }

    public final g9.g m() {
        return this.savedStateRegistryController.getSavedStateRegistry();
    }

    public final w1 n() {
        if (!this.savedStateRegistryAttached) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (this.lifecycle.b() == androidx.lifecycle.u.b.DESTROYED) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
        }
        g2 g2Var = this.viewModelStoreProvider;
        if (g2Var != null) {
            return g2Var.p(this.id);
        }
        throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
    }

    public final void o(androidx.lifecycle.u.a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.entry.o(event.getTargetState());
        this.hostLifecycleState = event.getTargetState();
        u();
    }

    public final void r(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        this.savedStateRegistryController.e(outBundle);
    }

    public final void s(androidx.lifecycle.u.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.hostLifecycleState = bVar;
    }

    public final void t(androidx.lifecycle.u.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "maxState");
        this.maxLifecycle = bVar;
        u();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Reflection.getOrCreateKotlinClass(this.entry.getClass()).getSimpleName());
        sb.append('(' + this.id + ')');
        sb.append(" destination=");
        sb.append(this.destination);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void u() {
        if (!this.savedStateRegistryAttached) {
            this.savedStateRegistryController.c();
            this.savedStateRegistryAttached = true;
            if (this.viewModelStoreProvider != null) {
                e1.c(this.entry);
            }
            this.savedStateRegistryController.d(this.savedState);
        }
        if (this.hostLifecycleState.ordinal() < this.maxLifecycle.ordinal()) {
            this.lifecycle.n(this.hostLifecycleState);
        } else {
            this.lifecycle.n(this.maxLifecycle);
        }
    }
}
