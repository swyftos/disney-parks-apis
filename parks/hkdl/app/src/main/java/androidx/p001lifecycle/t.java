package androidx.p001lifecycle;

import android.os.Bundle;
import g9.g;
import g9.j;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/lifecycle/t;", "", "<init>", "()V", "Lg9/g;", "registry", "Landroidx/lifecycle/u;", "lifecycle", "", "key", "Landroid/os/Bundle;", "defaultArgs", "Landroidx/lifecycle/d1;", "b", "(Lg9/g;Landroidx/lifecycle/u;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/d1;", "Landroidx/lifecycle/r1;", "viewModel", "", "a", "(Landroidx/lifecycle/r1;Lg9/g;Landroidx/lifecycle/u;)V", "c", "(Lg9/g;Landroidx/lifecycle/u;)V", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f8538a = new t();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/lifecycle/t$a;", "Lg9/g$a;", "<init>", "()V", "Lg9/j;", "owner", "", "a", "(Lg9/j;)V", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements g.a {
        public void a(j owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            if (!(owner instanceof x1)) {
                throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + owner).toString());
            }
            w1 viewModelStore = ((x1) owner).getViewModelStore();
            g savedStateRegistry = owner.getSavedStateRegistry();
            Iterator<String> it = viewModelStore.c().iterator();
            while (it.hasNext()) {
                r1 r1VarB = viewModelStore.b(it.next());
                if (r1VarB != null) {
                    t.a(r1VarB, savedStateRegistry, owner.getLifecycle());
                }
            }
            if (viewModelStore.c().isEmpty()) {
                return;
            }
            savedStateRegistry.d(a.class);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/lifecycle/t$b", "Landroidx/lifecycle/b0;", "Landroidx/lifecycle/e0;", "source", "Landroidx/lifecycle/u$a;", "event", "", "onStateChanged", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/u$a;)V", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f8539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g f8540b;

        b(u uVar, g gVar) {
            this.f8539a = uVar;
            this.f8540b = gVar;
        }

        @Override // androidx.p001lifecycle.b0
        public void onStateChanged(e0 source, u.a event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event == u.a.ON_START) {
                this.f8539a.d(this);
                this.f8540b.d(a.class);
            }
        }
    }

    private t() {
    }

    @JvmStatic
    public static final void a(r1 viewModel, g registry, u lifecycle) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        d1 d1Var = (d1) viewModel.getCloseable("androidx.lifecycle.savedstate.vm.tag");
        if (d1Var == null || d1Var.getIsAttached()) {
            return;
        }
        d1Var.a(registry, lifecycle);
        f8538a.c(registry, lifecycle);
    }

    @JvmStatic
    public static final d1 b(g registry, u lifecycle, String key, Bundle defaultArgs) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNull(key);
        d1 d1Var = new d1(key, b1.INSTANCE.a(registry.a(key), defaultArgs));
        d1Var.a(registry, lifecycle);
        f8538a.c(registry, lifecycle);
        return d1Var;
    }

    private final void c(g registry, u lifecycle) {
        u.b bVar = lifecycle.getCom.baidu.location.LocationConst.HDYawConst.KEY_HD_YAW_STATE java.lang.String();
        if (bVar == u.b.INITIALIZED || bVar.isAtLeast(u.b.STARTED)) {
            registry.d(a.class);
        } else {
            lifecycle.a(new b(lifecycle, registry));
        }
    }
}
