package L8;

import K8.C0974e;
import Ka.l;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import dagger.android.DispatchingAndroidInjector;
import java.io.Serializable;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.U;
import p256t7.T0;
import p337za.G;

/* JADX INFO: compiled from: CategorySelectBottomSheetDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 42\u00020\u00012\u00020\u0002:\u000256B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00067"}, d2 = {"LL8/b;", "Lcom/google/android/material/bottomsheet/b;", "LZ6/b;", "<init>", "()V", "Landroid/content/Context;", "context", "Lza/G;", "onAttach", "(Landroid/content/Context;)V", "Ldagger/android/DispatchingAndroidInjector;", "", "T", "()Ldagger/android/DispatchingAndroidInjector;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "r", "Ldagger/android/DispatchingAndroidInjector;", "V", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lt7/T0;", "s", "Lt7/T0;", "binding", "LL8/b$b;", "t", "LL8/b$b;", "listener", "LK8/e;", "u", "LK8/e;", "categorySelectAdapter", "Ls7/U;", "v", "Ls7/U;", "W", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "w", "a", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b extends com.google.android.material.bottomsheet.b implements Z6.b {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private T0 binding;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private InterfaceC0077b listener;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private C0974e categorySelectAdapter;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: L8.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CategorySelectBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"LL8/b$a;", "", "<init>", "()V", "LL8/d;", "serviceType", "LL8/b;", "a", "(LL8/d;)LL8/b;", "", "TAG", "Ljava/lang/String;", "KEY_SERVICE_TYPE", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final b a(d serviceType) {
            C4448t.f(serviceType, "serviceType");
            Bundle bundle = new Bundle();
            bundle.putSerializable("KEY_SERVICE_TYPE", serviceType);
            b bVar = new b();
            bVar.setArguments(bundle);
            return bVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: L8.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CategorySelectBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LL8/b$b;", "", "LL8/d;", "serviceType", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "Lza/G;", "g0", "(LL8/d;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface InterfaceC0077b {
        void g0(d serviceType, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y(b bVar, d dVar, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b it) {
        C4448t.f(it, "it");
        InterfaceC0077b interfaceC0077b = bVar.listener;
        if (interfaceC0077b != null) {
            interfaceC0077b.g0(dVar, it);
        }
        if (dVar == d.ENTRY_REQUEST) {
            bVar.w();
        }
        return G.f62060a;
    }

    @Override // Z6.b
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public DispatchingAndroidInjector<Object> f() {
        return V();
    }

    public final DispatchingAndroidInjector<Object> V() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C4448t.w("androidInjector");
        return null;
    }

    public final U W() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C4448t.f(context, "context");
        p008a7.a.b(this);
        super.onAttach(context);
        InterfaceC0077b interfaceC0077b = context instanceof InterfaceC0077b ? (InterfaceC0077b) context : null;
        this.listener = interfaceC0077b;
        if (interfaceC0077b != null) {
            return;
        }
        throw new ClassCastException(context + " must implement OnFastPassTypeSelectedListener");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        T0 t0D = T0.D(inflater);
        this.binding = t0D;
        if (t0D == null) {
            C4448t.w("binding");
            t0D = null;
        }
        return t0D.o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String strG;
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("KEY_SERVICE_TYPE") : null;
        final d dVar = serializable instanceof d ? (d) serializable : null;
        if (dVar != null) {
            C0974e c0974e = new C0974e(dVar);
            c0974e.u(dVar.b());
            c0974e.v(new l() { // from class: L8.a
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return b.Y(this.f7288a, dVar, (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) obj);
                }
            });
            this.categorySelectAdapter = c0974e;
        }
        T0 t10 = this.binding;
        if (t10 == null) {
            C4448t.w("binding");
            t10 = null;
        }
        RecyclerView recyclerView = t10.f52839w;
        C0974e c0974e2 = this.categorySelectAdapter;
        if (c0974e2 == null) {
            C4448t.w("categorySelectAdapter");
            c0974e2 = null;
        }
        recyclerView.setAdapter(c0974e2);
        if (dVar == null || (strG = dVar.g()) == null) {
            return;
        }
        U.x1(W(), strG, null, 2, null);
    }
}
