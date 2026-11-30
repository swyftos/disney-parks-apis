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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class l extends androidx.fragment.app.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Handler f21593a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Runnable f21594b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    g f21595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f21597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f21598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    TextView f21599g;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.V();
        }
    }

    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            l.this.f21595c.l0(true);
        }
    }

    class c implements s0<Integer> {
        c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            l lVar = l.this;
            lVar.f21593a.removeCallbacks(lVar.f21594b);
            l.this.Z(num.intValue());
            l.this.a0(num.intValue());
            l lVar2 = l.this;
            lVar2.f21593a.postDelayed(lVar2.f21594b, 2000L);
        }
    }

    class d implements s0<CharSequence> {
        d() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CharSequence charSequence) {
            l lVar = l.this;
            lVar.f21593a.removeCallbacks(lVar.f21594b);
            l.this.b0(charSequence);
            l lVar2 = l.this;
            lVar2.f21593a.postDelayed(lVar2.f21594b, 2000L);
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
            return o.f21606a;
        }
    }

    private void R() {
        androidx.fragment.app.r activity = getActivity();
        if (activity == null) {
            return;
        }
        g gVar = (g) new u1(activity).a(g.class);
        this.f21595c = gVar;
        gVar.E().observe(this, new c());
        this.f21595c.C().observe(this, new d());
    }

    private Drawable S(int i6, int i7) {
        int i8;
        Context context = getContext();
        if (context == null) {
            return null;
        }
        if (i6 == 0 && i7 == 1) {
            i8 = p.f21608b;
        } else if (i6 == 1 && i7 == 2) {
            i8 = p.f21607a;
        } else if (i6 == 2 && i7 == 1) {
            i8 = p.f21608b;
        } else {
            if (i6 != 1 || i7 != 3) {
                return null;
            }
            i8 = p.f21608b;
        }
        return androidx.core.content.a.getDrawable(context, i8);
    }

    private int T(int i6) {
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

    static l U() {
        return new l();
    }

    private boolean X(int i6, int i7) {
        if (i6 == 0 && i7 == 1) {
            return false;
        }
        if (i6 == 1 && i7 == 2) {
            return true;
        }
        return i6 == 2 && i7 == 1;
    }

    void V() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.f21595c.j0(1);
        this.f21595c.h0(context.getString(s.f21616c));
    }

    void Z(int i6) {
        int iD;
        Drawable drawableS;
        if (this.f21598f == null || (drawableS = S((iD = this.f21595c.D()), i6)) == null) {
            return;
        }
        this.f21598f.setImageDrawable(drawableS);
        if (X(iD, i6)) {
            e.a(drawableS);
        }
        this.f21595c.i0(i6);
    }

    void a0(int i6) {
        TextView textView = this.f21599g;
        if (textView != null) {
            textView.setTextColor(i6 == 2 ? this.f21596d : this.f21597e);
        }
    }

    void b0(CharSequence charSequence) {
        TextView textView = this.f21599g;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        this.f21595c.f0(true);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        R();
        this.f21596d = T(f.a());
        this.f21597e = T(R.attr.textColorSecondary);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireContext());
        aVar.setTitle(this.f21595c.J());
        View viewInflate = LayoutInflater.from(aVar.getContext()).inflate(r.f21613a, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(q.f21612d);
        if (textView != null) {
            CharSequence charSequenceI = this.f21595c.I();
            if (TextUtils.isEmpty(charSequenceI)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(charSequenceI);
            }
        }
        TextView textView2 = (TextView) viewInflate.findViewById(q.f21609a);
        if (textView2 != null) {
            CharSequence charSequenceB = this.f21595c.B();
            if (TextUtils.isEmpty(charSequenceB)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(charSequenceB);
            }
        }
        this.f21598f = (ImageView) viewInflate.findViewById(q.f21611c);
        this.f21599g = (TextView) viewInflate.findViewById(q.f21610b);
        aVar.j(s.b.c(this.f21595c.r()) ? getString(s.f21614a) : this.f21595c.H(), new b());
        aVar.setView(viewInflate);
        androidx.appcompat.app.c cVarCreate = aVar.create();
        cVarCreate.setCanceledOnTouchOutside(false);
        return cVarCreate;
    }

    public void onPause() {
        super/*androidx.fragment.app.Fragment*/.onPause();
        this.f21593a.removeCallbacksAndMessages(null);
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        this.f21595c.i0(0);
        this.f21595c.j0(1);
        this.f21595c.h0(getString(s.f21616c));
    }
}
