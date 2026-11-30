package s;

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
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;

/* JADX INFO: loaded from: classes.dex */
public class l extends androidx.fragment.app.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Handler f20922a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Runnable f20923b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    g f20924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f20926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f20927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    TextView f20928g;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.m0();
        }
    }

    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            l.this.f20924c.l0(true);
        }
    }

    class c implements s0<Integer> {
        c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            l lVar = l.this;
            lVar.f20922a.removeCallbacks(lVar.f20923b);
            l.this.p0(num.intValue());
            l.this.q0(num.intValue());
            l lVar2 = l.this;
            lVar2.f20922a.postDelayed(lVar2.f20923b, 2000L);
        }
    }

    class d implements s0<CharSequence> {
        d() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CharSequence charSequence) {
            l lVar = l.this;
            lVar.f20922a.removeCallbacks(lVar.f20923b);
            l.this.r0(charSequence);
            l lVar2 = l.this;
            lVar2.f20922a.postDelayed(lVar2.f20923b, 2000L);
        }
    }

    private static class e {
        static void a(Drawable drawable) {
            if (drawable instanceof AnimatedVectorDrawable) {
                ((AnimatedVectorDrawable) drawable).start();
            }
        }
    }

    private static class f {
        static int a() {
            return o.colorError;
        }
    }

    private void h0() {
        androidx.fragment.app.r activity = getActivity();
        if (activity == null) {
            return;
        }
        g gVar = (g) new u1(activity).a(g.class);
        this.f20924c = gVar;
        gVar.E().observe(this, new c());
        this.f20924c.C().observe(this, new d());
    }

    private Drawable j0(int i6, int i7) {
        int i8;
        Context context = getContext();
        if (context == null) {
            return null;
        }
        if (i6 == 0 && i7 == 1) {
            i8 = p.fingerprint_dialog_fp_icon;
        } else if (i6 == 1 && i7 == 2) {
            i8 = p.fingerprint_dialog_error;
        } else if (i6 == 2 && i7 == 1) {
            i8 = p.fingerprint_dialog_fp_icon;
        } else {
            if (i6 != 1 || i7 != 3) {
                return null;
            }
            i8 = p.fingerprint_dialog_fp_icon;
        }
        return androidx.core.content.a.getDrawable(context, i8);
    }

    private int k0(int i6) {
        Context context = getContext();
        androidx.fragment.app.r activity = getActivity();
        if (context == null || activity == null) {
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i6, typedValue, true);
        TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(typedValue.data, new int[]{i6});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    static l l0() {
        return new l();
    }

    private boolean o0(int i6, int i7) {
        if (i6 == 0 && i7 == 1) {
            return false;
        }
        if (i6 == 1 && i7 == 2) {
            return true;
        }
        return i6 == 2 && i7 == 1;
    }

    void m0() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.f20924c.j0(1);
        this.f20924c.h0(context.getString(s.fingerprint_dialog_touch_sensor));
    }

    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        this.f20924c.f0(true);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        h0();
        this.f20925d = k0(f.a());
        this.f20926e = k0(R.attr.textColorSecondary);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireContext());
        aVar.setTitle(this.f20924c.J());
        View viewInflate = LayoutInflater.from(aVar.getContext()).inflate(r.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(q.fingerprint_subtitle);
        if (textView != null) {
            CharSequence charSequenceI = this.f20924c.I();
            if (TextUtils.isEmpty(charSequenceI)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(charSequenceI);
            }
        }
        TextView textView2 = (TextView) viewInflate.findViewById(q.fingerprint_description);
        if (textView2 != null) {
            CharSequence charSequenceB = this.f20924c.B();
            if (TextUtils.isEmpty(charSequenceB)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(charSequenceB);
            }
        }
        this.f20927f = (ImageView) viewInflate.findViewById(q.fingerprint_icon);
        this.f20928g = (TextView) viewInflate.findViewById(q.fingerprint_error);
        aVar.j(s.b.c(this.f20924c.r()) ? getString(s.confirm_device_credential_password) : this.f20924c.H(), new b());
        aVar.setView(viewInflate);
        androidx.appcompat.app.c cVarCreate = aVar.create();
        cVarCreate.setCanceledOnTouchOutside(false);
        return cVarCreate;
    }

    public void onPause() {
        super/*androidx.fragment.app.Fragment*/.onPause();
        this.f20922a.removeCallbacksAndMessages(null);
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        this.f20924c.i0(0);
        this.f20924c.j0(1);
        this.f20924c.h0(getString(s.fingerprint_dialog_touch_sensor));
    }

    void p0(int i6) {
        int iD;
        Drawable drawableJ0;
        if (this.f20927f == null || (drawableJ0 = j0((iD = this.f20924c.D()), i6)) == null) {
            return;
        }
        this.f20927f.setImageDrawable(drawableJ0);
        if (o0(iD, i6)) {
            e.a(drawableJ0);
        }
        this.f20924c.i0(i6);
    }

    void q0(int i6) {
        TextView textView = this.f20928g;
        if (textView != null) {
            textView.setTextColor(i6 == 2 ? this.f20925d : this.f20926e);
        }
    }

    void r0(CharSequence charSequence) {
        TextView textView = this.f20928g;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
