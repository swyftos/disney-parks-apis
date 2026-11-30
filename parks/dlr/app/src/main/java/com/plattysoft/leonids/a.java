package com.plattysoft.leonids;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class a {
    private ViewGroup a;
    private int b;
    private Random c;
    private ParticleField d;
    private ArrayList<vg0.b> e;
    private final ArrayList<vg0.b> f;
    private long g;
    private long h;
    private float i;
    private int j;
    private long k;
    private List<xg0.a> l;
    private List<wg0.a> m;
    private ValueAnimator n;
    private Timer o;
    private final c p;
    private float q;
    private int[] r;
    private int s;
    private int t;
    private int u;
    private int v;

    /* JADX INFO: renamed from: com.plattysoft.leonids.a$a, reason: collision with other inner class name */
    class C0026a implements ValueAnimator.AnimatorUpdateListener {
        C0026a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            a.this.l(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    class b implements Animator.AnimatorListener {
        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            a.this.g();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.g();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    private static class c extends TimerTask {
        private final WeakReference<a> a;

        public c(a aVar) {
            this.a = new WeakReference<>(aVar);
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (this.a.get() != null) {
                a aVar = this.a.get();
                aVar.l(aVar.h);
                a.b(aVar, 50L);
            }
        }
    }

    private a(ViewGroup viewGroup, int i, long j) {
        this.f = new ArrayList<>();
        this.h = 0L;
        this.p = new c(this);
        this.c = new Random();
        this.r = new int[2];
        m(viewGroup);
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.b = i;
        this.e = new ArrayList<>();
        this.g = j;
        this.q = viewGroup.getContext().getResources().getDisplayMetrics().xdpi / 160.0f;
    }

    static /* synthetic */ long b(a aVar, long j) {
        long j2 = aVar.h + j;
        aVar.h = j2;
        return j2;
    }

    private void e(long j) {
        vg0.b bVarRemove = this.e.remove(0);
        bVarRemove.d();
        for (int i = 0; i < this.m.size(); i++) {
            this.m.get(i).a(bVarRemove, this.c);
        }
        bVarRemove.b(this.g, k(this.s, this.t), k(this.u, this.v));
        bVarRemove.a(j, this.l);
        this.f.add(bVarRemove);
        this.j++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        this.a.removeView(this.d);
        this.d = null;
        this.a.postInvalidate();
        this.e.addAll(this.f);
    }

    private void h(int i, int i2) {
        int[] iArr = this.r;
        int i3 = i - iArr[0];
        this.s = i3;
        this.t = i3;
        int i4 = i2 - iArr[1];
        this.u = i4;
        this.v = i4;
    }

    private int k(int i, int i2) {
        if (i == i2) {
            return i;
        }
        return i < i2 ? this.c.nextInt(i2 - i) + i : this.c.nextInt(i - i2) + i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(long j) {
        while (true) {
            long j2 = this.k;
            if (((j2 <= 0 || j >= j2) && j2 != -1) || this.e.isEmpty() || this.j >= this.i * j) {
                break;
            } else {
                e(j);
            }
        }
        synchronized (this.f) {
            int i = 0;
            while (i < this.f.size()) {
                try {
                    if (!this.f.get(i).e(j)) {
                        vg0.b bVarRemove = this.f.remove(i);
                        i--;
                        this.e.add(bVarRemove);
                    }
                    i++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.d.postInvalidate();
    }

    private void p(Interpolator interpolator, long j) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, (int) j);
        this.n = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(j);
        this.n.addUpdateListener(new C0026a());
        this.n.addListener(new b());
        this.n.setInterpolator(interpolator);
        this.n.start();
    }

    private void q(int i, int i2) {
        this.j = 0;
        this.i = i / 1000.0f;
        ParticleField particleField = new ParticleField(this.a.getContext());
        this.d = particleField;
        this.a.addView(particleField);
        this.d.a(this.f);
        r(i);
        long j = i2;
        this.k = j;
        p(new LinearInterpolator(), j + this.g);
    }

    private void r(int i) {
        if (i == 0) {
            return;
        }
        long j = this.h;
        long j2 = (j / 1000) / ((long) i);
        if (j2 == 0) {
            return;
        }
        long j3 = j / j2;
        int i2 = 1;
        while (true) {
            long j4 = i2;
            if (j4 > j2) {
                return;
            }
            l((j4 * j3) + 1);
            i2++;
        }
    }

    public void f() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.n.cancel();
        }
        Timer timer = this.o;
        if (timer != null) {
            timer.cancel();
            this.o.purge();
            g();
        }
    }

    public float i(float f) {
        return f * this.q;
    }

    public void j(int i, int i2, int i3, int i4) {
        h(i, i2);
        q(i3, i4);
    }

    public a m(ViewGroup viewGroup) {
        this.a = viewGroup;
        if (viewGroup != null) {
            viewGroup.getLocationInWindow(this.r);
        }
        return this;
    }

    public a n(float f, float f2) {
        this.m.add(new wg0.b(f, f2));
        return this;
    }

    public a o(float f, float f2, int i, int i2) {
        while (i2 < i) {
            i2 += 360;
        }
        this.m.add(new wg0.c(i(f), i(f2), i, i2));
        return this;
    }

    public a(ViewGroup viewGroup, int i, Drawable drawable, long j) {
        Bitmap bitmapCreateBitmap;
        this(viewGroup, i, j);
        int i2 = 0;
        if (drawable instanceof AnimationDrawable) {
            AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
            while (i2 < this.b) {
                this.e.add(new vg0.a(animationDrawable));
                i2++;
            }
            return;
        }
        if (drawable instanceof BitmapDrawable) {
            bitmapCreateBitmap = ((BitmapDrawable) drawable).getBitmap();
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
        }
        while (i2 < this.b) {
            this.e.add(new vg0.b(bitmapCreateBitmap));
            i2++;
        }
    }

    public a(Activity activity, int i, int i2, long j) {
        this(activity, i, activity.getResources().getDrawable(i2), j, R.id.content);
    }

    public a(Activity activity, int i, Drawable drawable, long j, int i2) {
        this((ViewGroup) activity.findViewById(i2), i, drawable, j);
    }
}
