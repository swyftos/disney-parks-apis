package androidx.view;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.b1;
import androidx.lifecycle.e0;
import androidx.lifecycle.s;
import androidx.lifecycle.u;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.lifecycle.x1;
import com.baidu.mapsdkplatform.comapi.d;
import g9.g;
import g9.j;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import s8.f;
import s8.h;
import t5.a;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 @2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001,B_\b\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n¢\u0006\u0004\b\u0013\u0010\u0014B#\b\u0017\u0012\u0006\u0010\u0015\u001a\u00020\u0000\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n¢\u0006\u0004\b\u0013\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010 \u001a\u00020\u001a2\n\u0010\u001f\u001a\u00060\tj\u0002`\nH\u0007¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0096\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0010H\u0016¢\u0006\u0004\b*\u0010+R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R*\u0010\b\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u00078\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u00107\u001a\u0004\b8\u00109R\"\u0010\r\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bB\u0010+R\"\u0010\u0012\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u00107\u001a\u0004\bD\u00109R\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001b\u0010M\u001a\u00020I8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bD\u0010J\u001a\u0004\bK\u0010LR#\u0010\u0016\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n8FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b1\u00109*\u0004\bN\u0010OR\u001b\u0010T\u001a\u00020P8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\bQ\u0010R*\u0004\bS\u0010OR$\u0010V\u001a\u00020\f2\u0006\u00100\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bF\u0010<\"\u0004\bU\u0010>R\u001b\u0010[\u001a\u00020W8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\bX\u0010Y*\u0004\bZ\u0010OR\u001b\u0010`\u001a\u00020\\8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\b]\u0010^*\u0004\b_\u0010OR\u0014\u0010d\u001a\u00020a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bb\u0010cR\u001b\u0010i\u001a\u00020e8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\bf\u0010g*\u0004\bh\u0010O¨\u0006j"}, d2 = {"Landroidx/navigation/f0;", "Landroidx/lifecycle/e0;", "Landroidx/lifecycle/x1;", "Landroidx/lifecycle/s;", "Lg9/j;", "Ls8/h;", "context", "Landroidx/navigation/k1;", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "immutableArgs", "Landroidx/lifecycle/u$b;", "hostLifecycleState", "Landroidx/navigation/g2;", "viewModelStoreProvider", "", "id", "savedState", "<init>", "(Ls8/h;Landroidx/navigation/k1;Landroid/os/Bundle;Landroidx/lifecycle/u$b;Landroidx/navigation/g2;Ljava/lang/String;Landroid/os/Bundle;)V", "entry", "arguments", "(Landroidx/navigation/f0;Landroid/os/Bundle;)V", "Landroidx/lifecycle/u$a;", "event", "", "k", "(Landroidx/lifecycle/u$a;)V", "q", "()V", "outBundle", "l", "(Landroid/os/Bundle;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ls8/h;", "c", "()Ls8/h;", "value", "b", "Landroidx/navigation/k1;", d.a, "()Landroidx/navigation/k1;", "n", "(Landroidx/navigation/k1;)V", "Landroid/os/Bundle;", "g", "()Landroid/os/Bundle;", "Landroidx/lifecycle/u$b;", "e", "()Landroidx/lifecycle/u$b;", "o", "(Landroidx/lifecycle/u$b;)V", "Landroidx/navigation/g2;", "j", "()Landroidx/navigation/g2;", "f", "Ljava/lang/String;", "i", "Ls8/f;", "h", "Ls8/f;", "impl", "Landroidx/lifecycle/b1;", "Lkotlin/Lazy;", "getSavedStateHandle", "()Landroidx/lifecycle/b1;", "savedStateHandle", "getArguments$delegate", "(Landroidx/navigation/f0;)Ljava/lang/Object;", "Landroidx/lifecycle/u;", "getLifecycle", "()Landroidx/lifecycle/u;", "getLifecycle$delegate", "lifecycle", "p", "maxLifecycle", "Landroidx/lifecycle/w1;", "getViewModelStore", "()Landroidx/lifecycle/w1;", "getViewModelStore$delegate", "viewModelStore", "Landroidx/lifecycle/u1$c;", "getDefaultViewModelProviderFactory", "()Landroidx/lifecycle/u1$c;", "getDefaultViewModelProviderFactory$delegate", "defaultViewModelProviderFactory", "Lt5/a;", "getDefaultViewModelCreationExtras", "()Lt5/a;", "defaultViewModelCreationExtras", "Lg9/g;", "getSavedStateRegistry", "()Lg9/g;", "getSavedStateRegistry$delegate", "savedStateRegistry", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavBackStackEntry.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntry.android.kt\nandroidx/navigation/NavBackStackEntry\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,172:1\n1734#2,3:173\n1863#2,2:176\n*S KotlinDebug\n*F\n+ 1 NavBackStackEntry.android.kt\nandroidx/navigation/NavBackStackEntry\n*L\n153#1:173,3\n162#1:176,2\n*E\n"})
public final class f0 implements e0, x1, s, j {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final h context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private k1 destination;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Bundle immutableArgs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private u.b hostLifecycleState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final g2 viewModelStoreProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Bundle savedState;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final f impl;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Lazy savedStateHandle;

    /* JADX INFO: renamed from: androidx.navigation.f0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Je\u0010\u0013\u001a\u00020\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/navigation/f0$a;", "", "<init>", "()V", "Ls8/h;", "context", "Landroidx/navigation/k1;", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "arguments", "Landroidx/lifecycle/u$b;", "hostLifecycleState", "Landroidx/navigation/g2;", "viewModelStoreProvider", "", "id", "savedState", "Landroidx/navigation/f0;", "a", "(Ls8/h;Landroidx/navigation/k1;Landroid/os/Bundle;Landroidx/lifecycle/u$b;Landroidx/navigation/g2;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/navigation/f0;", "c", "()Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ f0 b(Companion companion, h hVar, k1 k1Var, Bundle bundle, u.b bVar, g2 g2Var, String str, Bundle bundle2, int i, Object obj) {
            if ((i & 4) != 0) {
                bundle = null;
            }
            if ((i & 8) != 0) {
                bVar = u.b.CREATED;
            }
            if ((i & 16) != 0) {
                g2Var = null;
            }
            if ((i & 32) != 0) {
                str = companion.c();
            }
            if ((i & 64) != 0) {
                bundle2 = null;
            }
            return companion.a(hVar, k1Var, bundle, bVar, g2Var, str, bundle2);
        }

        public final f0 a(h context, k1 destination, Bundle arguments, u.b hostLifecycleState, g2 viewModelStoreProvider, String id, Bundle savedState) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            Intrinsics.checkNotNullParameter(hostLifecycleState, "hostLifecycleState");
            Intrinsics.checkNotNullParameter(id, "id");
            return new f0(context, destination, arguments, hostLifecycleState, viewModelStoreProvider, id, savedState, null);
        }

        public final String c() {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        private Companion() {
        }
    }

    public /* synthetic */ f0(h hVar, k1 k1Var, Bundle bundle, u.b bVar, g2 g2Var, String str, Bundle bundle2, DefaultConstructorMarker defaultConstructorMarker) {
        this(hVar, k1Var, bundle, bVar, g2Var, str, bundle2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b1 m(f0 f0Var) {
        return f0Var.impl.l();
    }

    public final Bundle b() {
        return this.impl.e();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final h getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final k1 getDestination() {
        return this.destination;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final u.b getHostLifecycleState() {
        return this.hostLifecycleState;
    }

    public boolean equals(Object other) {
        Set<String> setKeySet;
        if (other != null && (other instanceof f0)) {
            f0 f0Var = (f0) other;
            if (Intrinsics.areEqual(this.id, f0Var.id) && Intrinsics.areEqual(this.destination, f0Var.destination) && Intrinsics.areEqual(getLifecycle(), f0Var.getLifecycle()) && Intrinsics.areEqual(getSavedStateRegistry(), f0Var.getSavedStateRegistry())) {
                if (Intrinsics.areEqual(this.immutableArgs, f0Var.immutableArgs)) {
                    return true;
                }
                Bundle bundle = this.immutableArgs;
                if (bundle != null && (setKeySet = bundle.keySet()) != null) {
                    Set<String> set = setKeySet;
                    if ((set instanceof Collection) && set.isEmpty()) {
                        return true;
                    }
                    for (String str : set) {
                        Object obj = this.immutableArgs.get(str);
                        Bundle bundle2 = f0Var.immutableArgs;
                        if (!Intrinsics.areEqual(obj, bundle2 != null ? bundle2.get(str) : null)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Bundle getImmutableArgs() {
        return this.immutableArgs;
    }

    public a getDefaultViewModelCreationExtras() {
        t5.d dVarG = this.impl.g();
        h hVar = this.context;
        Object objA = hVar != null ? hVar.a() : null;
        Application application = objA instanceof Application ? (Application) objA : null;
        if (application != null) {
            dVarG.c(u1.a.e, application);
        }
        return dVarG;
    }

    public u1.c getDefaultViewModelProviderFactory() {
        return this.impl.getDefaultViewModelProviderFactory();
    }

    public u getLifecycle() {
        return this.impl.getLifecycle();
    }

    @Override // g9.j
    public g getSavedStateRegistry() {
        return this.impl.m();
    }

    public w1 getViewModelStore() {
        return this.impl.n();
    }

    public final u.b h() {
        return this.impl.getMaxLifecycle();
    }

    public int hashCode() {
        Set<String> setKeySet;
        int iHashCode = (this.id.hashCode() * 31) + this.destination.hashCode();
        Bundle bundle = this.immutableArgs;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i = iHashCode * 31;
                Object obj = this.immutableArgs.get((String) it.next());
                iHashCode = i + (obj != null ? obj.hashCode() : 0);
            }
        }
        return (((iHashCode * 31) + getLifecycle().hashCode()) * 31) + getSavedStateRegistry().hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Bundle getSavedState() {
        return this.savedState;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final g2 getViewModelStoreProvider() {
        return this.viewModelStoreProvider;
    }

    public final void k(u.a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.impl.o(event);
    }

    public final void l(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        this.impl.r(outBundle);
    }

    public final void n(k1 k1Var) {
        Intrinsics.checkNotNullParameter(k1Var, "<set-?>");
        this.destination = k1Var;
    }

    public final void o(u.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.hostLifecycleState = bVar;
    }

    public final void p(u.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this.impl.t(bVar);
    }

    public final void q() {
        this.impl.u();
    }

    public String toString() {
        return this.impl.toString();
    }

    private f0(h hVar, k1 k1Var, Bundle bundle, u.b bVar, g2 g2Var, String str, Bundle bundle2) {
        this.context = hVar;
        this.destination = k1Var;
        this.immutableArgs = bundle;
        this.hostLifecycleState = bVar;
        this.viewModelStoreProvider = g2Var;
        this.id = str;
        this.savedState = bundle2;
        this.impl = new f(this);
        this.savedStateHandle = LazyKt.lazy(new Function0() { // from class: androidx.navigation.e0
            public final Object invoke() {
                return f0.m(this.a);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f0(f0 f0Var, Bundle bundle) {
        this(f0Var.context, f0Var.destination, bundle, f0Var.hostLifecycleState, f0Var.viewModelStoreProvider, f0Var.id, f0Var.savedState);
        Intrinsics.checkNotNullParameter(f0Var, "entry");
        this.impl.s(f0Var.hostLifecycleState);
        this.impl.t(f0Var.h());
    }
}
