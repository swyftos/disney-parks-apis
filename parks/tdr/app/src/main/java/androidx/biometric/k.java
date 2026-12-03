package androidx.biometric;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.ActivityC0848u;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0843o;
import androidx.p005lifecycle.K;
import androidx.p005lifecycle.u;

/* JADX INFO: compiled from: FingerprintDialogFragment.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class k extends DialogInterfaceOnCancelListenerC0843o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Handler f7258q = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final Runnable f7259r = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    androidx.biometric.f f7260s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f7261t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f7262u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ImageView f7263v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    TextView f7264w;

    /* JADX INFO: compiled from: FingerprintDialogFragment.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k.this.S();
        }
    }

    /* JADX INFO: compiled from: FingerprintDialogFragment.java */
    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i5) {
            k.this.f7260s.q0(true);
        }
    }

    /* JADX INFO: compiled from: FingerprintDialogFragment.java */
    class c implements u<Integer> {
        c() {
        }

        @Override // androidx.p005lifecycle.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(Integer num) {
            k kVar = k.this;
            kVar.f7258q.removeCallbacks(kVar.f7259r);
            k.this.X(num.intValue());
            k.this.Y(num.intValue());
            k kVar2 = k.this;
            kVar2.f7258q.postDelayed(kVar2.f7259r, 2000L);
        }
    }

    /* JADX INFO: compiled from: FingerprintDialogFragment.java */
    class d implements u<CharSequence> {
        d() {
        }

        @Override // androidx.p005lifecycle.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(CharSequence charSequence) {
            k kVar = k.this;
            kVar.f7258q.removeCallbacks(kVar.f7259r);
            k.this.Z(charSequence);
            k kVar2 = k.this;
            kVar2.f7258q.postDelayed(kVar2.f7259r, 2000L);
        }
    }

    /* JADX INFO: compiled from: FingerprintDialogFragment.java */
    private static class e {
        static void a(Drawable drawable) {
            if (drawable instanceof AnimatedVectorDrawable) {
                ((AnimatedVectorDrawable) drawable).start();
            }
        }
    }

    /* JADX INFO: compiled from: FingerprintDialogFragment.java */
    private static class f {
        static int a() {
            return R$attr.colorError;
        }
    }

    private void O() {
        ActivityC0848u activity = getActivity();
        if (activity == null) {
            return;
        }
        androidx.biometric.f fVar = (androidx.biometric.f) new K(activity).a(androidx.biometric.f.class);
        this.f7260s = fVar;
        fVar.J().i(this, new c());
        this.f7260s.H().i(this, new d());
    }

    private Drawable P(int i5, int i6) {
        int i7;
        Context context = getContext();
        if (context == null) {
            Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            return null;
        }
        if (i5 == 0 && i6 == 1) {
            i7 = R$drawable.fingerprint_dialog_fp_icon;
        } else if (i5 == 1 && i6 == 2) {
            i7 = R$drawable.fingerprint_dialog_error;
        } else if (i5 == 2 && i6 == 1) {
            i7 = R$drawable.fingerprint_dialog_fp_icon;
        } else {
            if (i5 != 1 || i6 != 3) {
                return null;
            }
            i7 = R$drawable.fingerprint_dialog_fp_icon;
        }
        return androidx.core.content.a.e(context, i7);
    }

    private int Q(int i5) {
        Context context = getContext();
        ActivityC0848u activity = getActivity();
        if (context == null || activity == null) {
            Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i5, typedValue, true);
        TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(typedValue.data, new int[]{i5});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    static k R() {
        return new k();
    }

    private boolean V(int i5, int i6) {
        if (i5 == 0 && i6 == 1) {
            return false;
        }
        if (i5 == 1 && i6 == 2) {
            return true;
        }
        return i5 == 2 && i6 == 1;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0843o
    public Dialog C(Bundle bundle) {
        androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(requireContext());
        aVar.setTitle(this.f7260s.O());
        View viewInflate = LayoutInflater.from(aVar.getContext()).inflate(R$layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R$id.fingerprint_subtitle);
        if (textView != null) {
            CharSequence charSequenceN = this.f7260s.N();
            if (TextUtils.isEmpty(charSequenceN)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(charSequenceN);
            }
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.fingerprint_description);
        if (textView2 != null) {
            CharSequence charSequenceG = this.f7260s.G();
            if (TextUtils.isEmpty(charSequenceG)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(charSequenceG);
            }
        }
        this.f7263v = (ImageView) viewInflate.findViewById(R$id.fingerprint_icon);
        this.f7264w = (TextView) viewInflate.findViewById(R$id.fingerprint_error);
        aVar.e(androidx.biometric.b.c(this.f7260s.w()) ? getString(R$string.confirm_device_credential_password) : this.f7260s.M(), new b());
        aVar.setView(viewInflate);
        androidx.appcompat.app.b bVarCreate = aVar.create();
        bVarCreate.setCanceledOnTouchOutside(false);
        return bVarCreate;
    }

    void S() {
        Context context = getContext();
        if (context == null) {
            Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
        } else {
            this.f7260s.p0(1);
            this.f7260s.n0(context.getString(R$string.fingerprint_dialog_touch_sensor));
        }
    }

    void X(int i5) {
        int I4;
        Drawable drawableP;
        if (this.f7263v == null || (drawableP = P((I4 = this.f7260s.I()), i5)) == null) {
            return;
        }
        this.f7263v.setImageDrawable(drawableP);
        if (V(I4, i5)) {
            e.a(drawableP);
        }
        this.f7260s.o0(i5);
    }

    void Y(int i5) {
        TextView textView = this.f7264w;
        if (textView != null) {
            textView.setTextColor(i5 == 2 ? this.f7261t : this.f7262u);
        }
    }

    void Z(CharSequence charSequence) {
        TextView textView = this.f7264w;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0843o, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        this.f7260s.l0(true);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0843o, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        O();
        this.f7261t = Q(f.a());
        this.f7262u = Q(R.attr.textColorSecondary);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f7258q.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f7260s.o0(0);
        this.f7260s.p0(1);
        this.f7260s.n0(getString(R$string.fingerprint_dialog_touch_sensor));
    }
}
