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
import androidx.p005lifecycle.C0854P;
import androidx.p005lifecycle.InterfaceC0867m;

/* JADX INFO: renamed from: androidx.fragment.app.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogFragment.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class DialogInterfaceOnCancelListenerC0843o extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f9577a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f9586j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Dialog f9588l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f9589m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f9590n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f9591o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f9578b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DialogInterface.OnCancelListener f9579c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DialogInterface.OnDismissListener f9580d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9581e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9582f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f9583g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f9584h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f9585i = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private androidx.p005lifecycle.u<InterfaceC0867m> f9587k = new d();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f9592p = false;

    /* JADX INFO: renamed from: androidx.fragment.app.o$a */
    /* JADX INFO: compiled from: DialogFragment.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DialogInterfaceOnCancelListenerC0843o.this.f9580d.onDismiss(DialogInterfaceOnCancelListenerC0843o.this.f9588l);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$b */
    /* JADX INFO: compiled from: DialogFragment.java */
    class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC0843o.this.f9588l != null) {
                DialogInterfaceOnCancelListenerC0843o dialogInterfaceOnCancelListenerC0843o = DialogInterfaceOnCancelListenerC0843o.this;
                dialogInterfaceOnCancelListenerC0843o.onCancel(dialogInterfaceOnCancelListenerC0843o.f9588l);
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
            if (DialogInterfaceOnCancelListenerC0843o.this.f9588l != null) {
                DialogInterfaceOnCancelListenerC0843o dialogInterfaceOnCancelListenerC0843o = DialogInterfaceOnCancelListenerC0843o.this;
                dialogInterfaceOnCancelListenerC0843o.onDismiss(dialogInterfaceOnCancelListenerC0843o.f9588l);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$d */
    /* JADX INFO: compiled from: DialogFragment.java */
    class d implements androidx.p005lifecycle.u<InterfaceC0867m> {
        d() {
        }

        @Override // androidx.p005lifecycle.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(InterfaceC0867m interfaceC0867m) {
            if (interfaceC0867m == null || !DialogInterfaceOnCancelListenerC0843o.this.f9584h) {
                return;
            }
            View viewRequireView = DialogInterfaceOnCancelListenerC0843o.this.requireView();
            if (viewRequireView.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
            if (DialogInterfaceOnCancelListenerC0843o.this.f9588l != null) {
                if (FragmentManager.P0(3)) {
                    Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + DialogInterfaceOnCancelListenerC0843o.this.f9588l);
                }
                DialogInterfaceOnCancelListenerC0843o.this.f9588l.setContentView(viewRequireView);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$e */
    /* JADX INFO: compiled from: DialogFragment.java */
    class e extends AbstractC0850w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC0850w f9597a;

        e(AbstractC0850w abstractC0850w) {
            this.f9597a = abstractC0850w;
        }

        @Override // androidx.fragment.app.AbstractC0850w
        public View c(int i5) {
            return this.f9597a.d() ? this.f9597a.c(i5) : DialogInterfaceOnCancelListenerC0843o.this.D(i5);
        }

        @Override // androidx.fragment.app.AbstractC0850w
        public boolean d() {
            return this.f9597a.d() || DialogInterfaceOnCancelListenerC0843o.this.F();
        }
    }

    private void G(Bundle bundle) {
        if (this.f9584h && !this.f9592p) {
            try {
                this.f9586j = true;
                Dialog dialogC = C(bundle);
                this.f9588l = dialogC;
                if (this.f9584h) {
                    M(dialogC, this.f9581e);
                    Context context = getContext();
                    if (context instanceof Activity) {
                        this.f9588l.setOwnerActivity((Activity) context);
                    }
                    this.f9588l.setCancelable(this.f9583g);
                    this.f9588l.setOnCancelListener(this.f9579c);
                    this.f9588l.setOnDismissListener(this.f9580d);
                    this.f9592p = true;
                } else {
                    this.f9588l = null;
                }
            } finally {
                this.f9586j = false;
            }
        }
    }

    private void y(boolean z4, boolean z5, boolean z6) {
        if (this.f9590n) {
            return;
        }
        this.f9590n = true;
        this.f9591o = false;
        Dialog dialog = this.f9588l;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f9588l.dismiss();
            if (!z5) {
                if (Looper.myLooper() == this.f9577a.getLooper()) {
                    onDismiss(this.f9588l);
                } else {
                    this.f9577a.post(this.f9578b);
                }
            }
        }
        this.f9589m = true;
        if (this.f9585i >= 0) {
            if (z6) {
                getParentFragmentManager().f1(this.f9585i, 1);
            } else {
                getParentFragmentManager().c1(this.f9585i, 1, z4);
            }
            this.f9585i = -1;
            return;
        }
        Q qR = getParentFragmentManager().r();
        qR.u(true);
        qR.o(this);
        if (z6) {
            qR.k();
        } else if (z4) {
            qR.j();
        } else {
            qR.i();
        }
    }

    public Dialog A() {
        return this.f9588l;
    }

    public int B() {
        return this.f9582f;
    }

    public Dialog C(Bundle bundle) {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new androidx.view.q(requireContext(), B());
    }

    View D(int i5) {
        Dialog dialog = this.f9588l;
        if (dialog != null) {
            return dialog.findViewById(i5);
        }
        return null;
    }

    boolean F() {
        return this.f9592p;
    }

    public final Dialog H() {
        Dialog dialogA = A();
        if (dialogA != null) {
            return dialogA;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void J(boolean z4) {
        this.f9583g = z4;
        Dialog dialog = this.f9588l;
        if (dialog != null) {
            dialog.setCancelable(z4);
        }
    }

    public void K(boolean z4) {
        this.f9584h = z4;
    }

    public void L(int i5, int i6) {
        if (FragmentManager.P0(2)) {
            Log.d("FragmentManager", "Setting style and theme for DialogFragment " + this + " to " + i5 + ", " + i6);
        }
        this.f9581e = i5;
        if (i5 == 2 || i5 == 3) {
            this.f9582f = R.style.Theme.Panel;
        }
        if (i6 != 0) {
            this.f9582f = i6;
        }
    }

    public void M(Dialog dialog, int i5) {
        if (i5 != 1 && i5 != 2) {
            if (i5 != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void N(FragmentManager fragmentManager, String str) {
        this.f9590n = false;
        this.f9591o = true;
        Q qR = fragmentManager.r();
        qR.u(true);
        qR.e(this, str);
        qR.i();
    }

    @Override // androidx.fragment.app.Fragment
    AbstractC0850w createFragmentContainer() {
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
        getViewLifecycleOwnerLiveData().j(this.f9587k);
        if (this.f9591o) {
            return;
        }
        this.f9590n = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f9577a = new Handler();
        this.f9584h = this.mContainerId == 0;
        if (bundle != null) {
            this.f9581e = bundle.getInt("android:style", 0);
            this.f9582f = bundle.getInt("android:theme", 0);
            this.f9583g = bundle.getBoolean("android:cancelable", true);
            this.f9584h = bundle.getBoolean("android:showsDialog", this.f9584h);
            this.f9585i = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Dialog dialog = this.f9588l;
        if (dialog != null) {
            this.f9589m = true;
            dialog.setOnDismissListener(null);
            this.f9588l.dismiss();
            if (!this.f9590n) {
                onDismiss(this.f9588l);
            }
            this.f9588l = null;
            this.f9592p = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        if (!this.f9591o && !this.f9590n) {
            this.f9590n = true;
        }
        getViewLifecycleOwnerLiveData().n(this.f9587k);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f9589m) {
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
        if (this.f9584h && !this.f9586j) {
            G(bundle);
            if (FragmentManager.P0(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f9588l;
            if (dialog != null) {
                return layoutInflaterOnGetLayoutInflater.cloneInContext(dialog.getContext());
            }
        } else if (FragmentManager.P0(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.f9584h) {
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
        Dialog dialog = this.f9588l;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i5 = this.f9581e;
        if (i5 != 0) {
            bundle.putInt("android:style", i5);
        }
        int i6 = this.f9582f;
        if (i6 != 0) {
            bundle.putInt("android:theme", i6);
        }
        boolean z4 = this.f9583g;
        if (!z4) {
            bundle.putBoolean("android:cancelable", z4);
        }
        boolean z5 = this.f9584h;
        if (!z5) {
            bundle.putBoolean("android:showsDialog", z5);
        }
        int i7 = this.f9585i;
        if (i7 != -1) {
            bundle.putInt("android:backStackId", i7);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = this.f9588l;
        if (dialog != null) {
            this.f9589m = false;
            dialog.show();
            View decorView = this.f9588l.getWindow().getDecorView();
            androidx.p005lifecycle.View.a(decorView, this);
            C0854P.a(decorView, this);
            S1.d.a(decorView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Dialog dialog = this.f9588l;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        Bundle bundle2;
        super.onViewStateRestored(bundle);
        if (this.f9588l == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f9588l.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.Fragment
    void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.performCreateView(layoutInflater, viewGroup, bundle);
        if (this.mView != null || this.f9588l == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f9588l.onRestoreInstanceState(bundle2);
    }

    public void w() {
        y(false, false, false);
    }

    public void x() {
        y(true, false, false);
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
