package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: FragmentLifecycleCallbacksDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0013J'\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u0018J'\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u0018J/\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\u0013J\u001d\u0010 \u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b \u0010\u0013J\u001d\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0013J\u001d\u0010!\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b!\u0010\u0013J%\u0010#\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b#\u0010\u0018J\u001d\u0010$\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b$\u0010\u0013J\u001d\u0010%\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b%\u0010\u0013J\u001d\u0010&\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b&\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010'R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010*¨\u0006,"}, d2 = {"Landroidx/fragment/app/B;", "", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "<init>", "(Landroidx/fragment/app/FragmentManager;)V", "Landroidx/fragment/app/FragmentManager$k;", "cb", "", "recursive", "Lza/G;", "o", "(Landroidx/fragment/app/FragmentManager$k;Z)V", "p", "(Landroidx/fragment/app/FragmentManager$k;)V", "Landroidx/fragment/app/Fragment;", "f", "onlyRecursive", "g", "(Landroidx/fragment/app/Fragment;Z)V", "b", "Landroid/os/Bundle;", "savedInstanceState", "h", "(Landroidx/fragment/app/Fragment;Landroid/os/Bundle;Z)V", "c", "a", "Landroid/view/View;", "v", "m", "(Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;Z)V", "k", "i", "l", "outState", "j", "n", "d", "e", "Landroidx/fragment/app/FragmentManager;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroidx/fragment/app/B$a;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "lifecycleCallbacks", "fragment_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FragmentManager fragmentManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final CopyOnWriteArrayList<a> lifecycleCallbacks;

    /* JADX INFO: compiled from: FragmentLifecycleCallbacksDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/fragment/app/B$a;", "", "Landroidx/fragment/app/FragmentManager$k;", "callback", "", "recursive", "<init>", "(Landroidx/fragment/app/FragmentManager$k;Z)V", "a", "Landroidx/fragment/app/FragmentManager$k;", "()Landroidx/fragment/app/FragmentManager$k;", "b", "Z", "()Z", "fragment_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final FragmentManager.k callback;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean recursive;

        public a(FragmentManager.k kVar, boolean z4) {
            kotlin.jvm.internal.t.f(kVar, "callback");
            this.callback = kVar;
            this.recursive = z4;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final FragmentManager.k getCallback() {
            return this.callback;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getRecursive() {
            return this.recursive;
        }
    }

    public B(FragmentManager fragmentManager) {
        kotlin.jvm.internal.t.f(fragmentManager, "fragmentManager");
        this.fragmentManager = fragmentManager;
        this.lifecycleCallbacks = new CopyOnWriteArrayList<>();
    }

    public final void a(Fragment f5, Bundle savedInstanceState, boolean onlyRecursive) {
        kotlin.jvm.internal.t.f(f5, "f");
        Fragment fragmentF0 = this.fragmentManager.F0();
        if (fragmentF0 != null) {
            FragmentManager parentFragmentManager = fragmentF0.getParentFragmentManager();
            kotlin.jvm.internal.t.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.E0().a(f5, savedInstanceState, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().a(this.fragmentManager, f5, savedInstanceState);
            }
        }
    }

    public final void b(Fragment f5, boolean onlyRecursive) {
        kotlin.jvm.internal.t.f(f5, "f");
        Context context = this.fragmentManager.C0().getContext();
        Fragment fragmentF0 = this.fragmentManager.F0();
        if (fragmentF0 != null) {
            FragmentManager parentFragmentManager = fragmentF0.getParentFragmentManager();
            kotlin.jvm.internal.t.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.E0().b(f5, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().b(this.fragmentManager, f5, context);
            }
        }
    }

    public final void c(Fragment f5, Bundle savedInstanceState, boolean onlyRecursive) {
        kotlin.jvm.internal.t.f(f5, "f");
        Fragment fragmentF0 = this.fragmentManager.F0();
        if (fragmentF0 != null) {
            FragmentManager parentFragmentManager = fragmentF0.getParentFragmentManager();
            kotlin.jvm.internal.t.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.E0().c(f5, savedInstanceState, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().c(this.fragmentManager, f5, savedInstanceState);
            }
        }
    }

    public final void d(Fragment f5, boolean onlyRecursive) {
        kotlin.jvm.internal.t.f(f5, "f");
        Fragment fragmentF0 = this.fragmentManager.F0();
        if (fragmentF0 != null) {
            FragmentManager parentFragmentManager = fragmentF0.getParentFragmentManager();
            kotlin.jvm.internal.t.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.E0().d(f5, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().d(this.fragmentManager, f5);
            }
        }
    }

    public final void e(Fragment f5, boolean onlyRecursive) {
        kotlin.jvm.internal.t.f(f5, "f");
        Fragment fragmentF0 = this.fragmentManager.F0();
        if (fragmentF0 != null) {
            FragmentManager parentFragmentManager = fragmentF0.getParentFragmentManager();
            kotlin.jvm.internal.t.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.E0().e(f5, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().e(this.fragmentManager, f5);
            }
        }
    }

    public final void f(Fragment f5, boolean onlyRecursive) {
        kotlin.jvm.internal.t.f(f5, "f");
        Fragment fragmentF0 = this.fragmentManager.F0();
        if (fragmentF0 != null) {
            FragmentManager parentFragmentManager = fragmentF0.getParentFragmentManager();
            kotlin.jvm.internal.t.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.E0().f(f5, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().f(this.fragmentManager, f5);
            }
        }
    }

    public final void g(Fragment f5, boolean onlyRecursive) {
        kotlin.jvm.internal.t.f(f5, "f");
        Context context = this.fragmentManager.C0().getContext();
        Fragment fragmentF0 = this.fragmentManager.F0();
        if (fragmentF0 != null) {
            FragmentManager parentFragmentManager = fragmentF0.getParentFragmentManager();
            kotlin.jvm.internal.t.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.E0().g(f5, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().g(this.fragmentManager, f5, context);
            }
        }
    }

    public final void h(Fragment f5, Bundle savedInstanceState, boolean onlyRecursive) {
        kotlin.jvm.internal.t.f(f5, "f");
        Fragment fragmentF0 = this.fragmentManager.F0();
        if (fragmentF0 != null) {
            FragmentManager parentFragmentManager = fragmentF0.getParentFragmentManager();
            kotlin.jvm.internal.t.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.E0().h(f5, savedInstanceState, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().h(this.fragmentManager, f5, savedInstanceState);
            }
        }
    }

    public final void i(Fragment f5, boolean onlyRecursive) {
        kotlin.jvm.internal.t.f(f5, "f");
        Fragment fragmentF0 = this.fragmentManager.F0();
        if (fragmentF0 != null) {
            FragmentManager parentFragmentManager = fragmentF0.getParentFragmentManager();
            kotlin.jvm.internal.t.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.E0().i(f5, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().i(this.fragmentManager, f5);
            }
        }
    }

    public final void j(Fragment f5, Bundle outState, boolean onlyRecursive) {
        kotlin.jvm.internal.t.f(f5, "f");
        kotlin.jvm.internal.t.f(outState, "outState");
        Fragment fragmentF0 = this.fragmentManager.F0();
        if (fragmentF0 != null) {
            FragmentManager parentFragmentManager = fragmentF0.getParentFragmentManager();
            kotlin.jvm.internal.t.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.E0().j(f5, outState, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().j(this.fragmentManager, f5, outState);
            }
        }
    }

    public final void k(Fragment f5, boolean onlyRecursive) {
        kotlin.jvm.internal.t.f(f5, "f");
        Fragment fragmentF0 = this.fragmentManager.F0();
        if (fragmentF0 != null) {
            FragmentManager parentFragmentManager = fragmentF0.getParentFragmentManager();
            kotlin.jvm.internal.t.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.E0().k(f5, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().k(this.fragmentManager, f5);
            }
        }
    }

    public final void l(Fragment f5, boolean onlyRecursive) {
        kotlin.jvm.internal.t.f(f5, "f");
        Fragment fragmentF0 = this.fragmentManager.F0();
        if (fragmentF0 != null) {
            FragmentManager parentFragmentManager = fragmentF0.getParentFragmentManager();
            kotlin.jvm.internal.t.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.E0().l(f5, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().l(this.fragmentManager, f5);
            }
        }
    }

    public final void m(Fragment f5, View v4, Bundle savedInstanceState, boolean onlyRecursive) {
        kotlin.jvm.internal.t.f(f5, "f");
        kotlin.jvm.internal.t.f(v4, "v");
        Fragment fragmentF0 = this.fragmentManager.F0();
        if (fragmentF0 != null) {
            FragmentManager parentFragmentManager = fragmentF0.getParentFragmentManager();
            kotlin.jvm.internal.t.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.E0().m(f5, v4, savedInstanceState, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().m(this.fragmentManager, f5, v4, savedInstanceState);
            }
        }
    }

    public final void n(Fragment f5, boolean onlyRecursive) {
        kotlin.jvm.internal.t.f(f5, "f");
        Fragment fragmentF0 = this.fragmentManager.F0();
        if (fragmentF0 != null) {
            FragmentManager parentFragmentManager = fragmentF0.getParentFragmentManager();
            kotlin.jvm.internal.t.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.E0().n(f5, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().n(this.fragmentManager, f5);
            }
        }
    }

    public final void o(FragmentManager.k cb, boolean recursive) {
        kotlin.jvm.internal.t.f(cb, "cb");
        this.lifecycleCallbacks.add(new a(cb, recursive));
    }

    public final void p(FragmentManager.k cb) {
        kotlin.jvm.internal.t.f(cb, "cb");
        synchronized (this.lifecycleCallbacks) {
            try {
                int size = this.lifecycleCallbacks.size();
                for (int i5 = 0; i5 < size; i5++) {
                    if (this.lifecycleCallbacks.get(i5).getCallback() == cb) {
                        this.lifecycleCallbacks.remove(i5);
                        break;
                    }
                }
                za.G g5 = za.G.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
