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
import androidx.p001lifecycle.s0;
import androidx.p001lifecycle.u1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class l extends androidx.fragment.app.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Handler f21520a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Runnable f21521b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    g f21522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f21524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f21525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    TextView f21526g;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.t2();
        }
    }

    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            l.this.f21522c.y0(true);
        }
    }

    class c implements s0<Integer> {
        c() {
        }

        @Override // androidx.p001lifecycle.s0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            l lVar = l.this;
            lVar.f21520a.removeCallbacks(lVar.f21521b);
            l.this.v2(num.intValue());
            l.this.w2(num.intValue());
            l lVar2 = l.this;
            lVar2.f21520a.postDelayed(lVar2.f21521b, 2000L);
        }
    }

    class d implements s0<CharSequence> {
        d() {
        }

        @Override // androidx.p001lifecycle.s0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CharSequence charSequence) {
            l lVar = l.this;
            lVar.f21520a.removeCallbacks(lVar.f21521b);
            l.this.x2(charSequence);
            l lVar2 = l.this;
            lVar2.f21520a.postDelayed(lVar2.f21521b, 2000L);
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
            return o.f21533a;
        }
    }

    private l() {
    }

    private void p2() {
        androidx.fragment.app.r activity = getActivity();
        if (activity == null) {
            return;
        }
        g gVar = (g) new u1(activity).a(g.class);
        this.f21522c = gVar;
        gVar.R().observe(this, new c());
        this.f21522c.P().observe(this, new d());
    }

    private Drawable q2(int i6, int i7) {
        int i8;
        Context context = getContext();
        if (context == null) {
            return null;
        }
        if (i6 == 0 && i7 == 1) {
            i8 = p.f21535b;
        } else if (i6 == 1 && i7 == 2) {
            i8 = p.f21534a;
        } else if (i6 == 2 && i7 == 1) {
            i8 = p.f21535b;
        } else {
            if (i6 != 1 || i7 != 3) {
                return null;
            }
            i8 = p.f21535b;
        }
        return androidx.core.content.a.getDrawable(context, i8);
    }

    private int r2(int i6) {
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

    static l s2() {
        return new l();
    }

    private boolean u2(int i6, int i7) {
        if (i6 == 0 && i7 == 1) {
            return false;
        }
        if (i6 == 1 && i7 == 2) {
            return true;
        }
        return i6 == 2 && i7 == 1;
    }

    @Override // androidx.fragment.app.l, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        this.f21522c.s0(true);
    }

    @Override // androidx.fragment.app.l, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        p2();
        this.f21523d = r2(f.a());
        this.f21524e = r2(R.attr.textColorSecondary);
    }

    @Override // androidx.fragment.app.l
    public Dialog onCreateDialog(Bundle bundle) {
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireContext());
        aVar.setTitle(this.f21522c.W());
        View viewInflate = LayoutInflater.from(aVar.getContext()).inflate(r.f21540a, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(q.f21539d);
        if (textView != null) {
            CharSequence charSequenceV = this.f21522c.V();
            if (TextUtils.isEmpty(charSequenceV)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(charSequenceV);
            }
        }
        TextView textView2 = (TextView) viewInflate.findViewById(q.f21536a);
        if (textView2 != null) {
            CharSequence charSequenceO = this.f21522c.O();
            if (TextUtils.isEmpty(charSequenceO)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(charSequenceO);
            }
        }
        this.f21525f = (ImageView) viewInflate.findViewById(q.f21538c);
        this.f21526g = (TextView) viewInflate.findViewById(q.f21537b);
        aVar.k(s.b.c(this.f21522c.E()) ? getString(s.f21541a) : this.f21522c.U(), new b());
        aVar.setView(viewInflate);
        androidx.appcompat.app.c cVarCreate = aVar.create();
        cVarCreate.setCanceledOnTouchOutside(false);
        return cVarCreate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f21520a.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f21522c.v0(0);
        this.f21522c.w0(1);
        this.f21522c.u0(getString(s.f21543c));
    }

    void t2() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.f21522c.w0(1);
        this.f21522c.u0(context.getString(s.f21543c));
    }

    void v2(int i6) {
        int iQ;
        Drawable drawableQ2;
        if (this.f21525f == null || (drawableQ2 = q2((iQ = this.f21522c.Q()), i6)) == null) {
            return;
        }
        this.f21525f.setImageDrawable(drawableQ2);
        if (u2(iQ, i6)) {
            e.a(drawableQ2);
        }
        this.f21522c.v0(i6);
    }

    void w2(int i6) {
        TextView textView = this.f21526g;
        if (textView != null) {
            textView.setTextColor(i6 == 2 ? this.f21523d : this.f21524e);
        }
    }

    void x2(CharSequence charSequence) {
        TextView textView = this.f21526g;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
