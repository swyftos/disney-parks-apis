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
import androidx.fragment.app.ActivityC2321u;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o;
import androidx.p013lifecycle.K;
import androidx.p013lifecycle.u;

/* JADX INFO: compiled from: FingerprintDialogFragment.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class k extends DialogInterfaceOnCancelListenerC2316o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Handler f16610q = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final Runnable f16611r = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    androidx.biometric.f f16612s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f16613t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f16614u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ImageView f16615v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    TextView f16616w;

    /* JADX INFO: compiled from: FingerprintDialogFragment.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k.this.R();
        }
    }

    /* JADX INFO: compiled from: FingerprintDialogFragment.java */
    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            k.this.f16612s.q0(true);
        }
    }

    /* JADX INFO: compiled from: FingerprintDialogFragment.java */
    class c implements u<Integer> {
        c() {
        }

        @Override // androidx.p013lifecycle.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(Integer num) {
            k kVar = k.this;
            kVar.f16610q.removeCallbacks(kVar.f16611r);
            k.this.V(num.intValue());
            k.this.W(num.intValue());
            k kVar2 = k.this;
            kVar2.f16610q.postDelayed(kVar2.f16611r, 2000L);
        }
    }

    /* JADX INFO: compiled from: FingerprintDialogFragment.java */
    class d implements u<CharSequence> {
        d() {
        }

        @Override // androidx.p013lifecycle.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(CharSequence charSequence) {
            k kVar = k.this;
            kVar.f16610q.removeCallbacks(kVar.f16611r);
            k.this.Y(charSequence);
            k kVar2 = k.this;
            kVar2.f16610q.postDelayed(kVar2.f16611r, 2000L);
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

    private void M() {
        ActivityC2321u activity = getActivity();
        if (activity == null) {
            return;
        }
        androidx.biometric.f fVar = (androidx.biometric.f) new K(activity).a(androidx.biometric.f.class);
        this.f16612s = fVar;
        fVar.J().i(this, new c());
        this.f16612s.H().i(this, new d());
    }

    private Drawable N(int i10, int i11) {
        int i12;
        Context context = getContext();
        if (context == null) {
            Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            return null;
        }
        if (i10 == 0 && i11 == 1) {
            i12 = R$drawable.fingerprint_dialog_fp_icon;
        } else if (i10 == 1 && i11 == 2) {
            i12 = R$drawable.fingerprint_dialog_error;
        } else if (i10 == 2 && i11 == 1) {
            i12 = R$drawable.fingerprint_dialog_fp_icon;
        } else {
            if (i10 != 1 || i11 != 3) {
                return null;
            }
            i12 = R$drawable.fingerprint_dialog_fp_icon;
        }
        return androidx.core.content.a.e(context, i12);
    }

    private int O(int i10) {
        Context context = getContext();
        ActivityC2321u activity = getActivity();
        if (context == null || activity == null) {
            Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(typedValue.data, new int[]{i10});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    static k Q() {
        return new k();
    }

    private boolean T(int i10, int i11) {
        if (i10 == 0 && i11 == 1) {
            return false;
        }
        if (i10 == 1 && i11 == 2) {
            return true;
        }
        return i10 == 2 && i11 == 1;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o
    public Dialog C(Bundle bundle) {
        androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(requireContext());
        aVar.setTitle(this.f16612s.O());
        View viewInflate = LayoutInflater.from(aVar.getContext()).inflate(R$layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R$id.fingerprint_subtitle);
        if (textView != null) {
            CharSequence charSequenceN = this.f16612s.N();
            if (TextUtils.isEmpty(charSequenceN)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(charSequenceN);
            }
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.fingerprint_description);
        if (textView2 != null) {
            CharSequence charSequenceG = this.f16612s.G();
            if (TextUtils.isEmpty(charSequenceG)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(charSequenceG);
            }
        }
        this.f16615v = (ImageView) viewInflate.findViewById(R$id.fingerprint_icon);
        this.f16616w = (TextView) viewInflate.findViewById(R$id.fingerprint_error);
        aVar.e(androidx.biometric.b.c(this.f16612s.w()) ? getString(R$string.confirm_device_credential_password) : this.f16612s.M(), new b());
        aVar.setView(viewInflate);
        androidx.appcompat.app.b bVarCreate = aVar.create();
        bVarCreate.setCanceledOnTouchOutside(false);
        return bVarCreate;
    }

    void R() {
        Context context = getContext();
        if (context == null) {
            Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
        } else {
            this.f16612s.p0(1);
            this.f16612s.n0(context.getString(R$string.fingerprint_dialog_touch_sensor));
        }
    }

    void V(int i10) {
        int I10;
        Drawable drawableN;
        if (this.f16615v == null || (drawableN = N((I10 = this.f16612s.I()), i10)) == null) {
            return;
        }
        this.f16615v.setImageDrawable(drawableN);
        if (T(I10, i10)) {
            e.a(drawableN);
        }
        this.f16612s.o0(i10);
    }

    void W(int i10) {
        TextView textView = this.f16616w;
        if (textView != null) {
            textView.setTextColor(i10 == 2 ? this.f16613t : this.f16614u);
        }
    }

    void Y(CharSequence charSequence) {
        TextView textView = this.f16616w;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        this.f16612s.l0(true);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        M();
        this.f16613t = O(f.a());
        this.f16614u = O(R.attr.textColorSecondary);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f16610q.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f16612s.o0(0);
        this.f16612s.p0(1);
        this.f16612s.n0(getString(R$string.fingerprint_dialog_touch_sensor));
    }
}
