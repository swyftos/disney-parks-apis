package kotlin;

import Ka.a;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.p013lifecycle.A;
import androidx.p013lifecycle.AbstractC2328a;
import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.B;
import androidx.p013lifecycle.C2341n;
import androidx.p013lifecycle.E;
import androidx.p013lifecycle.I;
import androidx.p013lifecycle.InterfaceC2334g;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.K;
import androidx.p013lifecycle.M;
import androidx.p013lifecycle.N;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: NavBackStackEntry.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@p144kotlin.Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 `2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u000346<BS\b\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0012\u0010\u0013B\u001d\b\u0017\u0012\u0006\u0010\u0014\u001a\u00020\u0000\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0012\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\tH\u0007¢\u0006\u0004\b*\u0010+J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,H\u0096\u0002¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\"\u0010\b\u001a\u00020\u00078\u0006@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010@R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b8\u0010C\u001a\u0004\bD\u0010ER\u0016\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010=R\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010L\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010KR\u0016\u0010N\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010MR\u001b\u0010R\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010P\u001a\u0004\bA\u0010QR\u001b\u0010W\u001a\u00020S8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bT\u0010P\u001a\u0004\bU\u0010VR*\u0010[\u001a\u00020\u000b2\u0006\u0010X\u001a\u00020\u000b8G@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010@\u001a\u0004\bG\u0010Y\"\u0004\bT\u0010ZR\u0014\u0010_\u001a\u00020\\8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^¨\u0006a"}, d2 = {"LN1/j;", "Landroidx/lifecycle/m;", "Landroidx/lifecycle/N;", "Landroidx/lifecycle/g;", "LR1/c;", "Landroid/content/Context;", "context", "LN1/r;", "destination", "Landroid/os/Bundle;", "arguments", "Landroidx/lifecycle/h$b;", "hostLifecycleState", "LN1/A;", "viewModelStoreProvider", "", "id", "savedState", "<init>", "(Landroid/content/Context;LN1/r;Landroid/os/Bundle;Landroidx/lifecycle/h$b;LN1/A;Ljava/lang/String;Landroid/os/Bundle;)V", "entry", "(LN1/j;Landroid/os/Bundle;)V", "Landroidx/lifecycle/h;", "getLifecycle", "()Landroidx/lifecycle/h;", "Landroidx/lifecycle/h$a;", "event", "Lza/G;", "i", "(Landroidx/lifecycle/h$a;)V", "m", "()V", "Landroidx/lifecycle/M;", "getViewModelStore", "()Landroidx/lifecycle/M;", "Landroidx/lifecycle/K$b;", "getDefaultViewModelProviderFactory", "()Landroidx/lifecycle/K$b;", "LG0/a;", "getDefaultViewModelCreationExtras", "()LG0/a;", "outBundle", "j", "(Landroid/os/Bundle;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Landroid/content/Context;", "b", "LN1/r;", "f", "()LN1/r;", "k", "(LN1/r;)V", "c", "Landroid/os/Bundle;", "d", "()Landroid/os/Bundle;", "Landroidx/lifecycle/h$b;", "e", "LN1/A;", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "Landroidx/lifecycle/n;", "h", "Landroidx/lifecycle/n;", "lifecycle", "LR1/b;", "LR1/b;", "savedStateRegistryController", "Z", "savedStateRegistryAttached", "Landroidx/lifecycle/E;", "Lza/k;", "()Landroidx/lifecycle/E;", "defaultFactory", "Landroidx/lifecycle/A;", "l", "getSavedStateHandle", "()Landroidx/lifecycle/A;", "savedStateHandle", "maxState", "()Landroidx/lifecycle/h$b;", "(Landroidx/lifecycle/h$b;)V", "maxLifecycle", "Landroidx/savedstate/a;", "getSavedStateRegistry", "()Landroidx/savedstate/a;", "savedStateRegistry", "n", "navigation-common_release"}, k = 1, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public final class j implements InterfaceC2340m, N, InterfaceC2334g, R1.c {

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private r destination;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Bundle arguments;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private AbstractC2335h.b hostLifecycleState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final A viewModelStoreProvider;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Bundle savedState;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private C2341n lifecycle;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final R1.b savedStateRegistryController;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean savedStateRegistryAttached;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final k defaultFactory;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final k savedStateHandle;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private AbstractC2335h.b maxLifecycle;

    /* JADX INFO: renamed from: N1.j$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NavBackStackEntry.kt */
    @p144kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LN1/j$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LN1/r;", "destination", "Landroid/os/Bundle;", "arguments", "Landroidx/lifecycle/h$b;", "hostLifecycleState", "LN1/A;", "viewModelStoreProvider", "", "id", "savedState", "LN1/j;", "a", "(Landroid/content/Context;LN1/r;Landroid/os/Bundle;Landroidx/lifecycle/h$b;LN1/A;Ljava/lang/String;Landroid/os/Bundle;)LN1/j;", "navigation-common_release"}, k = 1, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public static /* synthetic */ j b(Companion companion, Context context, r rVar, Bundle bundle, AbstractC2335h.b bVar, A a10, String str, Bundle bundle2, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                bundle = null;
            }
            if ((i10 & 8) != 0) {
                bVar = AbstractC2335h.b.CREATED;
            }
            if ((i10 & 16) != 0) {
                a10 = null;
            }
            if ((i10 & 32) != 0) {
                str = UUID.randomUUID().toString();
                C4448t.e(str, "randomUUID().toString()");
            }
            if ((i10 & 64) != 0) {
                bundle2 = null;
            }
            return companion.a(context, rVar, bundle, bVar, a10, str, bundle2);
        }

        public final j a(Context context, r destination, Bundle arguments, AbstractC2335h.b hostLifecycleState, A viewModelStoreProvider, String id, Bundle savedState) {
            C4448t.f(destination, "destination");
            C4448t.f(hostLifecycleState, "hostLifecycleState");
            C4448t.f(id, "id");
            return new j(context, destination, arguments, hostLifecycleState, viewModelStoreProvider, id, savedState, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: NavBackStackEntry.kt */
    @p144kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LN1/j$b;", "Landroidx/lifecycle/a;", "LR1/c;", "owner", "<init>", "(LR1/c;)V", "Landroidx/lifecycle/I;", "T", "", "key", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/A;", "handle", "e", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/A;)Landroidx/lifecycle/I;", "navigation-common_release"}, k = 1, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    private static final class b extends AbstractC2328a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(R1.c owner) {
            super(owner, null);
            C4448t.f(owner, "owner");
        }

        @Override // androidx.p013lifecycle.AbstractC2328a
        protected <T extends I> T e(String key, Class<T> modelClass, A handle) {
            C4448t.f(key, "key");
            C4448t.f(modelClass, "modelClass");
            C4448t.f(handle, "handle");
            return new c(handle);
        }
    }

    /* JADX INFO: compiled from: NavBackStackEntry.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LN1/j$c;", "Landroidx/lifecycle/I;", "Landroidx/lifecycle/A;", "handle", "<init>", "(Landroidx/lifecycle/A;)V", "d", "Landroidx/lifecycle/A;", "w", "()Landroidx/lifecycle/A;", "navigation-common_release"}, k = 1, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    private static final class c extends I {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final A handle;

        public c(A handle) {
            C4448t.f(handle, "handle");
            this.handle = handle;
        }

        /* JADX INFO: renamed from: w, reason: from getter */
        public final A getHandle() {
            return this.handle;
        }
    }

    /* JADX INFO: compiled from: NavBackStackEntry.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/E;", "a", "()Landroidx/lifecycle/E;"}, k = 3, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class d extends AbstractC4450v implements a<E> {
        d() {
            super(0);
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final E invoke() {
            Context context = j.this.context;
            Context applicationContext = context != null ? context.getApplicationContext() : null;
            Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
            j jVar = j.this;
            return new E(application, jVar, jVar.getArguments());
        }
    }

    /* JADX INFO: compiled from: NavBackStackEntry.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/A;", "a", "()Landroidx/lifecycle/A;"}, k = 3, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class e extends AbstractC4450v implements a<A> {
        e() {
            super(0);
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final A invoke() {
            if (!j.this.savedStateRegistryAttached) {
                throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
            }
            if (j.this.lifecycle.getState() != AbstractC2335h.b.DESTROYED) {
                return ((c) new K(j.this, new b(j.this)).a(c.class)).getHandle();
            }
            throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
        }
    }

    public /* synthetic */ j(Context context, r rVar, Bundle bundle, AbstractC2335h.b bVar, A a10, String str, Bundle bundle2, C4440k c4440k) {
        this(context, rVar, bundle, bVar, a10, str, bundle2);
    }

    private final E e() {
        return (E) this.defaultFactory.getValue();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Bundle getArguments() {
        return this.arguments;
    }

    public boolean equals(Object other) {
        Set<String> setKeySet;
        if (other != null && (other instanceof j)) {
            j jVar = (j) other;
            if (C4448t.a(this.id, jVar.id) && C4448t.a(this.destination, jVar.destination) && C4448t.a(this.lifecycle, jVar.lifecycle) && C4448t.a(getSavedStateRegistry(), jVar.getSavedStateRegistry())) {
                if (C4448t.a(this.arguments, jVar.arguments)) {
                    return true;
                }
                Bundle bundle = this.arguments;
                if (bundle != null && (setKeySet = bundle.keySet()) != null) {
                    if (setKeySet.isEmpty()) {
                        return true;
                    }
                    for (String str : setKeySet) {
                        Object obj = this.arguments.get(str);
                        Bundle bundle2 = jVar.arguments;
                        if (!C4448t.a(obj, bundle2 != null ? bundle2.get(str) : null)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final r getDestination() {
        return this.destination;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Override // androidx.p013lifecycle.InterfaceC2334g
    public G0.a getDefaultViewModelCreationExtras() {
        G0.d dVar = new G0.d(null, 1, null);
        Context context = this.context;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            dVar.c(K.a.f19036h, application);
        }
        dVar.c(B.f18987a, this);
        dVar.c(B.f18988b, this);
        Bundle bundle = this.arguments;
        if (bundle != null) {
            dVar.c(B.f18989c, bundle);
        }
        return dVar;
    }

    @Override // androidx.p013lifecycle.InterfaceC2334g
    public K.b getDefaultViewModelProviderFactory() {
        return e();
    }

    @Override // androidx.p013lifecycle.InterfaceC2340m
    public AbstractC2335h getLifecycle() {
        return this.lifecycle;
    }

    @Override // R1.c
    public androidx.savedstate.a getSavedStateRegistry() {
        return this.savedStateRegistryController.getSavedStateRegistry();
    }

    @Override // androidx.p013lifecycle.N
    public M getViewModelStore() {
        if (!this.savedStateRegistryAttached) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (this.lifecycle.getState() == AbstractC2335h.b.DESTROYED) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
        }
        A a10 = this.viewModelStoreProvider;
        if (a10 != null) {
            return a10.h(this.id);
        }
        throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final AbstractC2335h.b getMaxLifecycle() {
        return this.maxLifecycle;
    }

    public int hashCode() {
        Set<String> setKeySet;
        int iHashCode = (this.id.hashCode() * 31) + this.destination.hashCode();
        Bundle bundle = this.arguments;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i10 = iHashCode * 31;
                Object obj = this.arguments.get((String) it.next());
                iHashCode = i10 + (obj != null ? obj.hashCode() : 0);
            }
        }
        return (((iHashCode * 31) + this.lifecycle.hashCode()) * 31) + getSavedStateRegistry().hashCode();
    }

    public final void i(AbstractC2335h.a event) {
        C4448t.f(event, "event");
        AbstractC2335h.b bVarB = event.b();
        C4448t.e(bVarB, "event.targetState");
        this.hostLifecycleState = bVarB;
        m();
    }

    public final void j(Bundle outBundle) {
        C4448t.f(outBundle, "outBundle");
        this.savedStateRegistryController.e(outBundle);
    }

    public final void k(r rVar) {
        C4448t.f(rVar, "<set-?>");
        this.destination = rVar;
    }

    public final void l(AbstractC2335h.b maxState) {
        C4448t.f(maxState, "maxState");
        this.maxLifecycle = maxState;
        m();
    }

    public final void m() {
        if (!this.savedStateRegistryAttached) {
            this.savedStateRegistryController.c();
            this.savedStateRegistryAttached = true;
            if (this.viewModelStoreProvider != null) {
                B.c(this);
            }
            this.savedStateRegistryController.d(this.savedState);
        }
        if (this.hostLifecycleState.ordinal() < this.maxLifecycle.ordinal()) {
            this.lifecycle.m(this.hostLifecycleState);
        } else {
            this.lifecycle.m(this.maxLifecycle);
        }
    }

    private j(Context context, r rVar, Bundle bundle, AbstractC2335h.b bVar, A a10, String str, Bundle bundle2) {
        this.context = context;
        this.destination = rVar;
        this.arguments = bundle;
        this.hostLifecycleState = bVar;
        this.viewModelStoreProvider = a10;
        this.id = str;
        this.savedState = bundle2;
        this.lifecycle = new C2341n(this);
        this.savedStateRegistryController = R1.b.INSTANCE.a(this);
        this.defaultFactory = l.a(new d());
        this.savedStateHandle = l.a(new e());
        this.maxLifecycle = AbstractC2335h.b.INITIALIZED;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(j entry, Bundle bundle) {
        this(entry.context, entry.destination, bundle, entry.hostLifecycleState, entry.viewModelStoreProvider, entry.id, entry.savedState);
        C4448t.f(entry, "entry");
        this.hostLifecycleState = entry.hostLifecycleState;
        l(entry.maxLifecycle);
    }
}
