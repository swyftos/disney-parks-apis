package M8;

import Ka.l;
import L8.C0364e;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import dagger.android.DispatchingAndroidInjector;
import java.io.Serializable;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import w7.U;
import x7.T0;

/* JADX INFO: compiled from: CategorySelectBottomSheetDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 42\u00020\u00012\u00020\u0002:\u000256B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00067"}, d2 = {"LM8/b;", "Lcom/google/android/material/bottomsheet/b;", "Ld7/b;", "<init>", "()V", "Landroid/content/Context;", "context", "Lza/G;", "onAttach", "(Landroid/content/Context;)V", "Ldagger/android/DispatchingAndroidInjector;", "", "V", "()Ldagger/android/DispatchingAndroidInjector;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "r", "Ldagger/android/DispatchingAndroidInjector;", "X", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lx7/T0;", "s", "Lx7/T0;", "binding", "LM8/b$b;", "t", "LM8/b$b;", "listener", "LL8/e;", "u", "LL8/e;", "categorySelectAdapter", "Lw7/U;", "v", "Lw7/U;", "Y", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "w", "a", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class b extends com.google.android.material.bottomsheet.b implements d7.b {

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @o7.a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private T0 binding;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private InterfaceC0030b listener;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private C0364e categorySelectAdapter;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: M8.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CategorySelectBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"LM8/b$a;", "", "<init>", "()V", "LM8/d;", "serviceType", "LM8/b;", "a", "(LM8/d;)LM8/b;", "", "TAG", "Ljava/lang/String;", "KEY_SERVICE_TYPE", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final b a(d serviceType) {
            C1346t.f(serviceType, "serviceType");
            Bundle bundle = new Bundle();
            bundle.putSerializable("KEY_SERVICE_TYPE", serviceType);
            b bVar = new b();
            bVar.setArguments(bundle);
            return bVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: M8.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CategorySelectBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LM8/b$b;", "", "LM8/d;", "serviceType", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "Lza/G;", "O", "(LM8/d;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public interface InterfaceC0030b {
        void O(d serviceType, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z(b bVar, d dVar, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b it) {
        C1346t.f(it, "it");
        InterfaceC0030b interfaceC0030b = bVar.listener;
        if (interfaceC0030b != null) {
            interfaceC0030b.O(dVar, it);
        }
        if (dVar == d.ENTRY_REQUEST) {
            bVar.w();
        }
        return G.a;
    }

    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public DispatchingAndroidInjector<Object> f() {
        return X();
    }

    public final DispatchingAndroidInjector<Object> X() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C1346t.w("androidInjector");
        return null;
    }

    public final U Y() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        C1346t.f(context, "context");
        e7.a.b(this);
        super/*androidx.fragment.app.o*/.onAttach(context);
        InterfaceC0030b interfaceC0030b = context instanceof InterfaceC0030b ? (InterfaceC0030b) context : null;
        this.listener = interfaceC0030b;
        if (interfaceC0030b != null) {
            return;
        }
        throw new ClassCastException(context + " must implement OnFastPassTypeSelectedListener");
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBindingD = T0.D(inflater);
        this.binding = viewDataBindingD;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        return viewDataBindingD.o();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        String strG;
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        RecyclerView.h hVar = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("KEY_SERVICE_TYPE") : null;
        final d dVar = serializable instanceof d ? (d) serializable : null;
        if (dVar != null) {
            C0364e c0364e = new C0364e(dVar);
            c0364e.u(dVar.b());
            c0364e.v(new l() { // from class: M8.a
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return b.Z(this.a, dVar, (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) obj);
                }
            });
            this.categorySelectAdapter = c0364e;
        }
        T0 t0 = this.binding;
        if (t0 == null) {
            C1346t.w("binding");
            t0 = null;
        }
        RecyclerView recyclerView = t0.w;
        RecyclerView.h hVar2 = this.categorySelectAdapter;
        if (hVar2 == null) {
            C1346t.w("categorySelectAdapter");
        } else {
            hVar = hVar2;
        }
        recyclerView.setAdapter(hVar);
        if (dVar == null || (strG = dVar.g()) == null) {
            return;
        }
        Y().w1(strG);
    }
}
