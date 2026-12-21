package androidx.fragment.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.p013lifecycle.C2327P;
import androidx.p013lifecycle.InterfaceC2340m;

/* JADX INFO: renamed from: androidx.fragment.app.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogFragment.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class DialogInterfaceOnCancelListenerC2316o extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f18929a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f18938j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Dialog f18940l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f18941m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f18942n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f18943o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f18930b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DialogInterface.OnCancelListener f18931c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DialogInterface.OnDismissListener f18932d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f18933e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f18934f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f18935g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f18936h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f18937i = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private androidx.p013lifecycle.u<InterfaceC2340m> f18939k = new d();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f18944p = false;

    /* JADX INFO: renamed from: androidx.fragment.app.o$a */
    /* JADX INFO: compiled from: DialogFragment.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DialogInterfaceOnCancelListenerC2316o.this.f18932d.onDismiss(DialogInterfaceOnCancelListenerC2316o.this.f18940l);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$b */
    /* JADX INFO: compiled from: DialogFragment.java */
    class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC2316o.this.f18940l != null) {
                DialogInterfaceOnCancelListenerC2316o dialogInterfaceOnCancelListenerC2316o = DialogInterfaceOnCancelListenerC2316o.this;
                dialogInterfaceOnCancelListenerC2316o.onCancel(dialogInterfaceOnCancelListenerC2316o.f18940l);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$c */
    /* JADX INFO: compiled from: DialogFragment.java */
    class c implements DialogInterface.OnDismissListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC2316o.this.f18940l != null) {
                DialogInterfaceOnCancelListenerC2316o dialogInterfaceOnCancelListenerC2316o = DialogInterfaceOnCancelListenerC2316o.this;
                dialogInterfaceOnCancelListenerC2316o.onDismiss(dialogInterfaceOnCancelListenerC2316o.f18940l);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$d */
    /* JADX INFO: compiled from: DialogFragment.java */
    class d implements androidx.p013lifecycle.u<InterfaceC2340m> {
        d() {
        }

        @Override // androidx.p013lifecycle.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(InterfaceC2340m interfaceC2340m) {
            if (interfaceC2340m == null || !DialogInterfaceOnCancelListenerC2316o.this.f18936h) {
                return;
            }
            View viewRequireView = DialogInterfaceOnCancelListenerC2316o.this.requireView();
            if (viewRequireView.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
            if (DialogInterfaceOnCancelListenerC2316o.this.f18940l != null) {
                if (FragmentManager.P0(3)) {
                    Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + DialogInterfaceOnCancelListenerC2316o.this.f18940l);
                }
                DialogInterfaceOnCancelListenerC2316o.this.f18940l.setContentView(viewRequireView);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$e */
    /* JADX INFO: compiled from: DialogFragment.java */
    class e extends AbstractC2323w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC2323w f18949a;

        e(AbstractC2323w abstractC2323w) {
            this.f18949a = abstractC2323w;
        }

        @Override // androidx.fragment.app.AbstractC2323w
        public View c(int i10) {
            return this.f18949a.d() ? this.f18949a.c(i10) : DialogInterfaceOnCancelListenerC2316o.this.D(i10);
        }

        @Override // androidx.fragment.app.AbstractC2323w
        public boolean d() {
            return this.f18949a.d() || DialogInterfaceOnCancelListenerC2316o.this.E();
        }
    }

    private void F(Bundle bundle) {
        if (this.f18936h && !this.f18944p) {
            try {
                this.f18938j = true;
                Dialog dialogC = C(bundle);
                this.f18940l = dialogC;
                if (this.f18936h) {
                    K(dialogC, this.f18933e);
                    Context context = getContext();
                    if (context instanceof Activity) {
                        this.f18940l.setOwnerActivity((Activity) context);
                    }
                    this.f18940l.setCancelable(this.f18935g);
                    this.f18940l.setOnCancelListener(this.f18931c);
                    this.f18940l.setOnDismissListener(this.f18932d);
                    this.f18944p = true;
                } else {
                    this.f18940l = null;
                }
            } finally {
                this.f18938j = false;
            }
        }
    }

    private void y(boolean z10, boolean z11, boolean z12) {
        if (this.f18942n) {
            return;
        }
        this.f18942n = true;
        this.f18943o = false;
        Dialog dialog = this.f18940l;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f18940l.dismiss();
            if (!z11) {
                if (Looper.myLooper() == this.f18929a.getLooper()) {
                    onDismiss(this.f18940l);
                } else {
                    this.f18929a.post(this.f18930b);
                }
            }
        }
        this.f18941m = true;
        if (this.f18937i >= 0) {
            if (z12) {
                getParentFragmentManager().f1(this.f18937i, 1);
            } else {
                getParentFragmentManager().c1(this.f18937i, 1, z10);
            }
            this.f18937i = -1;
            return;
        }
        Q qR = getParentFragmentManager().r();
        qR.u(true);
        qR.o(this);
        if (z12) {
            qR.k();
        } else if (z10) {
            qR.j();
        } else {
            qR.i();
        }
    }

    public int A() {
        return this.f18934f;
    }

    public Dialog C(Bundle bundle) {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new androidx.view.q(requireContext(), A());
    }

    View D(int i10) {
        Dialog dialog = this.f18940l;
        if (dialog != null) {
            return dialog.findViewById(i10);
        }
        return null;
    }

    boolean E() {
        return this.f18944p;
    }

    public final Dialog G() {
        Dialog dialogZ = z();
        if (dialogZ != null) {
            return dialogZ;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void H(boolean z10) {
        this.f18935g = z10;
        Dialog dialog = this.f18940l;
        if (dialog != null) {
            dialog.setCancelable(z10);
        }
    }

    public void I(boolean z10) {
        this.f18936h = z10;
    }

    public void J(int i10, int i11) {
        if (FragmentManager.P0(2)) {
            Log.d("FragmentManager", "Setting style and theme for DialogFragment " + this + " to " + i10 + ", " + i11);
        }
        this.f18933e = i10;
        if (i10 == 2 || i10 == 3) {
            this.f18934f = R.style.Theme.Panel;
        }
        if (i11 != 0) {
            this.f18934f = i11;
        }
    }

    public void K(Dialog dialog, int i10) {
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void L(FragmentManager fragmentManager, String str) {
        this.f18942n = false;
        this.f18943o = true;
        Q qR = fragmentManager.r();
        qR.u(true);
        qR.e(this, str);
        qR.i();
    }

    @Override // androidx.fragment.app.Fragment
    AbstractC2323w createFragmentContainer() {
        return new e(super.createFragmentContainer());
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        getViewLifecycleOwnerLiveData().j(this.f18939k);
        if (this.f18943o) {
            return;
        }
        this.f18942n = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f18929a = new Handler();
        this.f18936h = this.mContainerId == 0;
        if (bundle != null) {
            this.f18933e = bundle.getInt("android:style", 0);
            this.f18934f = bundle.getInt("android:theme", 0);
            this.f18935g = bundle.getBoolean("android:cancelable", true);
            this.f18936h = bundle.getBoolean("android:showsDialog", this.f18936h);
            this.f18937i = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Dialog dialog = this.f18940l;
        if (dialog != null) {
            this.f18941m = true;
            dialog.setOnDismissListener(null);
            this.f18940l.dismiss();
            if (!this.f18942n) {
                onDismiss(this.f18940l);
            }
            this.f18940l = null;
            this.f18944p = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        if (!this.f18943o && !this.f18942n) {
            this.f18942n = true;
        }
        getViewLifecycleOwnerLiveData().n(this.f18939k);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f18941m) {
            return;
        }
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        y(true, true, false);
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        if (this.f18936h && !this.f18938j) {
            F(bundle);
            if (FragmentManager.P0(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f18940l;
            if (dialog != null) {
                return layoutInflaterOnGetLayoutInflater.cloneInContext(dialog.getContext());
            }
        } else if (FragmentManager.P0(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.f18936h) {
                Log.d("FragmentManager", "mShowsDialog = false: " + str);
                return layoutInflaterOnGetLayoutInflater;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: " + str);
        }
        return layoutInflaterOnGetLayoutInflater;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Dialog dialog = this.f18940l;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i10 = this.f18933e;
        if (i10 != 0) {
            bundle.putInt("android:style", i10);
        }
        int i11 = this.f18934f;
        if (i11 != 0) {
            bundle.putInt("android:theme", i11);
        }
        boolean z10 = this.f18935g;
        if (!z10) {
            bundle.putBoolean("android:cancelable", z10);
        }
        boolean z11 = this.f18936h;
        if (!z11) {
            bundle.putBoolean("android:showsDialog", z11);
        }
        int i12 = this.f18937i;
        if (i12 != -1) {
            bundle.putInt("android:backStackId", i12);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = this.f18940l;
        if (dialog != null) {
            this.f18941m = false;
            dialog.show();
            View decorView = this.f18940l.getWindow().getDecorView();
            androidx.p013lifecycle.View.a(decorView, this);
            C2327P.a(decorView, this);
            R1.d.a(decorView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Dialog dialog = this.f18940l;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        Bundle bundle2;
        super.onViewStateRestored(bundle);
        if (this.f18940l == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f18940l.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.Fragment
    void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.performCreateView(layoutInflater, viewGroup, bundle);
        if (this.mView != null || this.f18940l == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f18940l.onRestoreInstanceState(bundle2);
    }

    public void w() {
        y(false, false, false);
    }

    public void x() {
        y(true, false, false);
    }

    public Dialog z() {
        return this.f18940l;
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
