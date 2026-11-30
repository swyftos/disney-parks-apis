package com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.microblink.blinkcard.fragment.overlay.reticle.PageIndicatorView;
import com.microblink.blinkcard.fragment.overlay.reticle.TouchInterceptRelativeLayout;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class j implements xf0.d {
    public xf0.c a;
    private FrameLayout b;
    private ViewPager c;
    private AlertDialog d;
    private k e;
    private View f;
    private androidx.appcompat.app.d g;
    private PageIndicatorView h;
    private final boolean i;
    private final boolean j;
    protected BlinkCardReticleOverlayStrings k;
    private sf0.i l;

    public j(boolean z, boolean z2) {
        this.i = z;
        this.j = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(View view) {
        ViewPager viewPager = this.c;
        viewPager.N(Math.max(0, viewPager.getCurrentItem() - 1), true);
    }

    private void m(View view, androidx.appcompat.app.d dVar) {
        TextView textView = (TextView) view.findViewById(ig0.g.A);
        textView.setText(this.k.k);
        textView.setTextAppearance(dVar, this.e.o);
        Drawable drawableMutate = j4.a.r(androidx.core.content.a.getDrawable(dVar, ig0.f.o)).mutate();
        j4.a.n(drawableMutate, this.e.p);
        textView.setBackground(drawableMutate);
        this.l = new sf0.i(textView, 3000L);
        ((TouchInterceptRelativeLayout) view.findViewById(ig0.g.K)).setTouchListener(new TouchInterceptRelativeLayout.a() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.h
            @Override // com.microblink.blinkcard.fragment.overlay.reticle.TouchInterceptRelativeLayout.a
            public final void a() {
                this.a.p();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(View view) {
        this.b.setVisibility(8);
        this.a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        this.l.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q(int i, View view, float f) {
        view.setRotationY(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(DialogInterface dialogInterface, int i) {
        xf0.c cVar = this.a;
        if (cVar != null) {
            cVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(View view) {
        this.b.setVisibility(8);
        this.a.b();
    }

    private void t(View view, androidx.appcompat.app.d dVar) {
        LayoutInflater layoutInflater = (LayoutInflater) dVar.getSystemService("layout_inflater");
        FrameLayout frameLayout = (FrameLayout) view.findViewById(ig0.g.z);
        this.b = frameLayout;
        frameLayout.addView(layoutInflater.inflate(ug0.a.k, (ViewGroup) view, false), 0);
        ViewPager viewPagerFindViewById = view.findViewById(ig0.g.O);
        this.c = viewPagerFindViewById;
        final int i = viewPagerFindViewById.getResources().getConfiguration().getLayoutDirection() == 1 ? 180 : 0;
        this.c.setRotationY(i);
        this.c.Q(false, new ViewPager.k() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.b
            public final void transformPage(View view2, float f) {
                j.q(i, view2, f);
            }
        });
        PageIndicatorView pageIndicatorView = (PageIndicatorView) view.findViewById(ig0.g.C);
        this.h = pageIndicatorView;
        pageIndicatorView.a(this.e.r, this.k.p.length);
        Button button = (Button) view.findViewById(ig0.g.e);
        button.setText(this.k.l);
        button.setTextAppearance(dVar, this.e.u);
        Button button2 = (Button) view.findViewById(ig0.g.b);
        button2.setText(this.k.m);
        button2.setTextAppearance(dVar, this.e.u);
        Button button3 = (Button) view.findViewById(ig0.g.d);
        button3.setText(this.k.n);
        button3.setTextAppearance(dVar, this.e.u);
        Button button4 = (Button) view.findViewById(ig0.g.c);
        button4.setText(this.k.o);
        button4.setTextAppearance(dVar, this.e.u);
        FragmentManager supportFragmentManager = dVar.getSupportFragmentManager();
        BlinkCardReticleOverlayStrings blinkCardReticleOverlayStrings = this.k;
        String[] strArr = blinkCardReticleOverlayStrings.p;
        String[] strArr2 = blinkCardReticleOverlayStrings.q;
        int[][] iArr = {new int[]{ig0.f.d}, new int[]{ig0.f.a}, new int[]{ig0.f.c}, new int[]{ig0.f.b}};
        k kVar = this.e;
        final xf0.b bVar = new xf0.b(supportFragmentManager, strArr, strArr2, iArr, kVar.s, kVar.t, kVar.x);
        this.c.setAdapter(bVar);
        this.c.c(new i(this, button, button3, button2, button4, bVar));
        button.setOnClickListener(new View.OnClickListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.s(view2);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.l(view2);
            }
        });
        button3.setOnClickListener(new View.OnClickListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.u(bVar, view2);
            }
        });
        button4.setOnClickListener(new View.OnClickListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.n(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(androidx.viewpager.widget.a aVar, View view) {
        ViewPager viewPager = this.c;
        viewPager.N((viewPager.getCurrentItem() + 1) % aVar.c(), true);
    }

    @Override // xf0.d
    public void a() {
        if (this.j) {
            this.l.e();
            this.l.d();
        }
    }

    @Override // xf0.d
    public void b(Context context) {
        if (!this.i) {
            xf0.c cVar = this.a;
            if (cVar != null) {
                cVar.d();
                return;
            }
            return;
        }
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(ug0.a.j, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(ig0.g.v);
        textView.setText(this.k.r);
        textView.setTextAppearance(context, this.e.v);
        TextView textView2 = (TextView) viewInflate.findViewById(ig0.g.u);
        textView2.setText(this.k.s);
        textView2.setTextAppearance(context, this.e.w);
        ImageView imageView = (ImageView) viewInflate.findViewById(ig0.g.t);
        imageView.setImageDrawable(this.e.A);
        imageView.setVisibility(0);
        this.d = new AlertDialog.Builder(context, ig0.j.a).setView(viewInflate).setPositiveButton(this.k.t, new DialogInterface.OnClickListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.a.r(dialogInterface, i);
            }
        }).setCancelable(false).create();
        xf0.c cVar2 = this.a;
        if (cVar2 != null) {
            cVar2.c();
        }
        this.d.show();
        Button button = this.d.getButton(-1);
        if (button != null) {
            button.setTextAppearance(context, this.e.u);
        }
        this.d.getWindow().getDecorView().getBackground().setColorFilter(this.e.y, PorterDuff.Mode.SRC);
    }

    @Override // xf0.d
    public void c(xf0.c cVar) {
        this.a = (a) cVar;
    }

    @Override // xf0.d
    public void d(long j, boolean z) {
        if (this.j) {
            this.l.k(j, z);
        }
    }

    public void v() {
        if (this.i && this.d.isShowing()) {
            this.d.hide();
            this.a.b();
            b(this.d.getContext());
        }
        if (this.j) {
            int visibility = this.b.getVisibility();
            int currentItem = this.c.getCurrentItem();
            this.b.removeView(this.f.findViewById(ig0.g.y));
            if (visibility == 0) {
                this.a.b();
            }
            t(this.f, this.g);
            if (visibility == 0) {
                x();
                this.c.setCurrentItem(currentItem);
            }
        }
    }

    public void w(View view, androidx.appcompat.app.d dVar, k kVar, BlinkCardReticleOverlayStrings blinkCardReticleOverlayStrings) {
        this.k = blinkCardReticleOverlayStrings;
        this.e = kVar;
        this.f = view;
        this.g = dVar;
        if (this.j) {
            m(view, dVar);
            t(view, dVar);
        }
    }

    public void x() {
        if (this.j) {
            this.b.setVisibility(0);
            this.c.N(0, false);
            xf0.c cVar = this.a;
            if (cVar != null) {
                cVar.c();
            }
        }
    }
}
