package p076y6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import com.google.android.gms.maps.model.C1307a;
import com.google.android.gms.maps.model.C1308b;
import com.google.android.gms.maps.model.C1312f;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.maps.android.R$id;
import com.google.maps.android.R$style;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p068w6.b;

/* JADX INFO: compiled from: DefaultClusterRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class f<T extends p068w6.b> implements p076y6.a<T> {
    private static final int[] s = {10, 20, 50, 100, 200, 500, 1000};
    private static final TimeInterpolator t = new DecelerateInterpolator();
    private final com.google.android.gms.maps.c a;
    private final D6.b b;
    private final p068w6.c<T> c;
    private final float d;
    private ShapeDrawable h;
    private e<T> k;
    private Set<? extends p068w6.a<T>> m;
    private e<p068w6.a<T>> n;
    private float o;
    private final f<T>.i p;
    private p068w6.c.InterfaceC0122c<T> q;
    private w6.c.f<T> r;
    private final Executor g = Executors.newSingleThreadExecutor();
    private Set<g> i = Collections.newSetFromMap(new ConcurrentHashMap());
    private SparseArray<C1307a> j = new SparseArray<>();
    private int l = 4;
    private boolean e = true;
    private long f = 300;

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    class a implements com.google.android.gms.maps.c.g {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.maps.c.g
        public boolean f(C1312f c1312f) {
            return f.this.r != null && f.this.r.c((p068w6.b) f.this.k.b(c1312f));
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    class b implements com.google.android.gms.maps.c.d {
        b() {
        }

        @Override // com.google.android.gms.maps.c.d
        public void a(C1312f c1312f) {
            f.z(f.this);
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    private class c extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        private final g a;
        private final C1312f b;
        private final LatLng c;
        private final LatLng d;
        private boolean e;
        private p080z6.b f;

        /* synthetic */ c(f fVar, g gVar, LatLng latLng, LatLng latLng2, a aVar) {
            this(gVar, latLng, latLng2);
        }

        public void a() {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setInterpolator(f.t);
            valueAnimatorOfFloat.setDuration(f.this.f);
            valueAnimatorOfFloat.addUpdateListener(this);
            valueAnimatorOfFloat.addListener(this);
            valueAnimatorOfFloat.start();
        }

        public void b(p080z6.b bVar) {
            this.f = bVar;
            this.e = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.e) {
                f.this.k.d(this.b);
                f.this.n.d(this.b);
                this.f.i(this.b);
            }
            this.a.b = this.d;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            LatLng latLng = this.d;
            double d = latLng.a;
            LatLng latLng2 = this.c;
            double d2 = latLng2.a;
            double d3 = animatedFraction;
            double d4 = ((d - d2) * d3) + d2;
            double dSignum = latLng.b - latLng2.b;
            if (Math.abs(dSignum) > 180.0d) {
                dSignum -= Math.signum(dSignum) * 360.0d;
            }
            this.b.g(new LatLng(d4, (dSignum * d3) + this.c.b));
        }

        private c(g gVar, LatLng latLng, LatLng latLng2) {
            this.a = gVar;
            this.b = gVar.a;
            this.c = latLng;
            this.d = latLng2;
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    private class d {
        private final p068w6.a<T> a;
        private final Set<g> b;
        private final LatLng c;

        public d(p068w6.a<T> aVar, Set<g> set, LatLng latLng) {
            this.a = aVar;
            this.b = set;
            this.c = latLng;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(f<T>.HandlerC0124f handlerC0124f) {
            g gVar;
            g gVar2;
            a aVar = null;
            if (f.this.Y(this.a)) {
                C1312f c1312fA = f.this.n.a(this.a);
                if (c1312fA == null) {
                    com.google.android.gms.maps.model.g gVar3 = new com.google.android.gms.maps.model.g();
                    LatLng position = this.c;
                    if (position == null) {
                        position = this.a.getPosition();
                    }
                    com.google.android.gms.maps.model.g gVarK0 = gVar3.k0(position);
                    f.this.S(this.a, gVarK0);
                    c1312fA = f.this.c.i().i(gVarK0);
                    f.this.n.c(this.a, c1312fA);
                    gVar = new g(c1312fA, aVar);
                    LatLng latLng = this.c;
                    if (latLng != null) {
                        handlerC0124f.b(gVar, latLng, this.a.getPosition());
                    }
                } else {
                    gVar = new g(c1312fA, aVar);
                    f.this.W(this.a, c1312fA);
                }
                f.this.V(this.a, c1312fA);
                this.b.add(gVar);
                return;
            }
            for (T t : this.a.a()) {
                C1312f c1312fA2 = f.this.k.a(t);
                if (c1312fA2 == null) {
                    com.google.android.gms.maps.model.g gVar4 = new com.google.android.gms.maps.model.g();
                    LatLng latLng2 = this.c;
                    if (latLng2 != null) {
                        gVar4.k0(latLng2);
                    } else {
                        gVar4.k0(t.getPosition());
                        if (t.a() != null) {
                            gVar4.n0(t.a().floatValue());
                        }
                    }
                    f.this.R(t, gVar4);
                    c1312fA2 = f.this.c.j().i(gVar4);
                    gVar2 = new g(c1312fA2, aVar);
                    f.this.k.c(t, c1312fA2);
                    LatLng latLng3 = this.c;
                    if (latLng3 != null) {
                        handlerC0124f.b(gVar2, latLng3, t.getPosition());
                    }
                } else {
                    gVar2 = new g(c1312fA2, aVar);
                    f.this.U(t, c1312fA2);
                }
                f.this.T(t, c1312fA2);
                this.b.add(gVar2);
            }
        }
    }

    /* JADX INFO: renamed from: y6.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    @SuppressLint({"HandlerLeak"})
    private class HandlerC0124f extends Handler implements MessageQueue.IdleHandler {
        private final Lock a;
        private final Condition b;
        private Queue<f<T>.d> c;
        private Queue<f<T>.d> d;
        private Queue<C1312f> e;
        private Queue<C1312f> f;
        private Queue<f<T>.c> g;
        private boolean h;

        /* synthetic */ HandlerC0124f(f fVar, a aVar) {
            this();
        }

        private void e() {
            if (!this.f.isEmpty()) {
                g(this.f.poll());
                return;
            }
            if (!this.g.isEmpty()) {
                this.g.poll().a();
                return;
            }
            if (!this.d.isEmpty()) {
                this.d.poll().b(this);
            } else if (!this.c.isEmpty()) {
                this.c.poll().b(this);
            } else {
                if (this.e.isEmpty()) {
                    return;
                }
                g(this.e.poll());
            }
        }

        private void g(C1312f c1312f) {
            f.this.k.d(c1312f);
            f.this.n.d(c1312f);
            f.this.c.k().i(c1312f);
        }

        public void a(boolean z, f<T>.d dVar) {
            this.a.lock();
            sendEmptyMessage(0);
            if (z) {
                this.d.add(dVar);
            } else {
                this.c.add(dVar);
            }
            this.a.unlock();
        }

        public void b(g gVar, LatLng latLng, LatLng latLng2) {
            this.a.lock();
            this.g.add(new c(f.this, gVar, latLng, latLng2, null));
            this.a.unlock();
        }

        public void c(g gVar, LatLng latLng, LatLng latLng2) {
            this.a.lock();
            f<T>.c cVar = new c(f.this, gVar, latLng, latLng2, null);
            cVar.b(f.this.c.k());
            this.g.add(cVar);
            this.a.unlock();
        }

        public boolean d() {
            try {
                this.a.lock();
                return (this.c.isEmpty() && this.d.isEmpty() && this.f.isEmpty() && this.e.isEmpty() && this.g.isEmpty()) ? false : true;
            } finally {
                this.a.unlock();
            }
        }

        public void f(boolean z, C1312f c1312f) {
            this.a.lock();
            sendEmptyMessage(0);
            if (z) {
                this.f.add(c1312f);
            } else {
                this.e.add(c1312f);
            }
            this.a.unlock();
        }

        public void h() {
            while (d()) {
                sendEmptyMessage(0);
                this.a.lock();
                try {
                    try {
                        if (d()) {
                            this.b.await();
                        }
                        this.a.unlock();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                } catch (Throwable th) {
                    this.a.unlock();
                    throw th;
                }
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (!this.h) {
                Looper.myQueue().addIdleHandler(this);
                this.h = true;
            }
            removeMessages(0);
            this.a.lock();
            for (int i = 0; i < 10; i++) {
                try {
                    e();
                } catch (Throwable th) {
                    this.a.unlock();
                    throw th;
                }
            }
            if (d()) {
                sendEmptyMessageDelayed(0, 10L);
            } else {
                this.h = false;
                Looper.myQueue().removeIdleHandler(this);
                this.b.signalAll();
            }
            this.a.unlock();
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            sendEmptyMessage(0);
            return true;
        }

        private HandlerC0124f() {
            super(Looper.getMainLooper());
            ReentrantLock reentrantLock = new ReentrantLock();
            this.a = reentrantLock;
            this.b = reentrantLock.newCondition();
            this.c = new LinkedList();
            this.d = new LinkedList();
            this.e = new LinkedList();
            this.f = new LinkedList();
            this.g = new LinkedList();
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    private static class g {
        private final C1312f a;
        private LatLng b;

        /* synthetic */ g(C1312f c1312f, a aVar) {
            this(c1312f);
        }

        public boolean equals(Object obj) {
            if (obj instanceof g) {
                return this.a.equals(((g) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        private g(C1312f c1312f) {
            this.a = c1312f;
            this.b = c1312f.a();
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    private class h implements Runnable {
        final Set<? extends p068w6.a<T>> a;
        private Runnable b;
        private com.google.android.gms.maps.h c;
        private B6.b d;
        private float e;

        /* synthetic */ h(f fVar, Set set, a aVar) {
            this(set);
        }

        public void a(Runnable runnable) {
            this.b = runnable;
        }

        public void b(float f) {
            this.e = f;
            this.d = new B6.b(Math.pow(2.0d, Math.min(f, f.this.o)) * 256.0d);
        }

        public void c(com.google.android.gms.maps.h hVar) {
            this.c = hVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        @SuppressLint({"NewApi"})
        public void run() {
            LatLngBounds latLngBoundsA;
            ArrayList arrayList;
            f fVar = f.this;
            if (!fVar.X(fVar.O(fVar.m), f.this.O(this.a))) {
                this.b.run();
                return;
            }
            ArrayList arrayList2 = null;
            HandlerC0124f handlerC0124f = new HandlerC0124f(f.this, 0 == true ? 1 : 0);
            float f = this.e;
            boolean z = f > f.this.o;
            float f2 = f - f.this.o;
            Set<g> set = f.this.i;
            try {
                latLngBoundsA = this.c.b().e;
            } catch (Exception e) {
                e.printStackTrace();
                latLngBoundsA = LatLngBounds.h().b(new LatLng(0.0d, 0.0d)).a();
            }
            if (f.this.m == null || !f.this.e) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (p068w6.a<T> aVar : f.this.m) {
                    if (f.this.Y(aVar) && latLngBoundsA.X(aVar.getPosition())) {
                        arrayList.add(this.d.b(aVar.getPosition()));
                    }
                }
            }
            Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
            for (p068w6.a<T> aVar2 : this.a) {
                boolean zX = latLngBoundsA.X(aVar2.getPosition());
                if (z && zX && f.this.e) {
                    A6.b bVarH = f.this.H(arrayList, this.d.b(aVar2.getPosition()));
                    if (bVarH != null) {
                        handlerC0124f.a(true, new d(aVar2, setNewSetFromMap, this.d.a(bVarH)));
                    } else {
                        handlerC0124f.a(true, new d(aVar2, setNewSetFromMap, null));
                    }
                } else {
                    handlerC0124f.a(zX, new d(aVar2, setNewSetFromMap, null));
                }
            }
            handlerC0124f.h();
            set.removeAll(setNewSetFromMap);
            if (f.this.e) {
                arrayList2 = new ArrayList();
                for (p068w6.a<T> aVar3 : this.a) {
                    if (f.this.Y(aVar3) && latLngBoundsA.X(aVar3.getPosition())) {
                        arrayList2.add(this.d.b(aVar3.getPosition()));
                    }
                }
            }
            for (g gVar : set) {
                boolean zX2 = latLngBoundsA.X(gVar.b);
                if (z || f2 <= -3.0f || !zX2 || !f.this.e) {
                    handlerC0124f.f(zX2, gVar.a);
                } else {
                    A6.b bVarH2 = f.this.H(arrayList2, this.d.b(gVar.b));
                    if (bVarH2 != null) {
                        handlerC0124f.c(gVar, gVar.b, this.d.a(bVarH2));
                    } else {
                        handlerC0124f.f(true, gVar.a);
                    }
                }
            }
            handlerC0124f.h();
            f.this.i = setNewSetFromMap;
            f.this.m = this.a;
            f.this.o = f;
            this.b.run();
        }

        private h(Set<? extends p068w6.a<T>> set) {
            this.a = set;
        }
    }

    public f(Context context, com.google.android.gms.maps.c cVar, p068w6.c<T> cVar2) {
        a aVar = null;
        this.k = new e<>(aVar);
        this.n = new e<>(aVar);
        this.p = new i(this, aVar);
        this.a = cVar;
        this.d = context.getResources().getDisplayMetrics().density;
        D6.b bVar = new D6.b(context);
        this.b = bVar;
        bVar.g(Q(context));
        bVar.i(R$style.amu_ClusterIcon_TextAppearance);
        bVar.e(P());
        this.c = cVar2;
    }

    private static double G(A6.b bVar, A6.b bVar2) {
        double d2 = bVar.a;
        double d3 = bVar2.a;
        double d4 = (d2 - d3) * (d2 - d3);
        double d9 = bVar.b;
        double d10 = bVar2.b;
        return d4 + ((d9 - d10) * (d9 - d10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public A6.b H(List<A6.b> list, A6.b bVar) {
        A6.b bVar2 = null;
        if (list != null && !list.isEmpty()) {
            int iG = this.c.h().g();
            double d2 = iG * iG;
            for (A6.b bVar3 : list) {
                double dG = G(bVar3, bVar);
                if (dG < d2) {
                    bVar2 = bVar3;
                    d2 = dG;
                }
            }
        }
        return bVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Set<? extends p068w6.a<T>> O(Set<? extends p068w6.a<T>> set) {
        return set != null ? Collections.unmodifiableSet(set) : Collections.EMPTY_SET;
    }

    private LayerDrawable P() {
        this.h = new ShapeDrawable(new OvalShape());
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(-2130706433);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, this.h});
        int i2 = (int) (this.d * 3.0f);
        layerDrawable.setLayerInset(1, i2, i2, i2, i2);
        return layerDrawable;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [D6.c, android.view.View] */
    private D6.c Q(Context context) {
        ?? cVar = new D6.c(context);
        cVar.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        cVar.setId(R$id.amu_text);
        int i2 = (int) (this.d * 12.0f);
        cVar.setPadding(i2, i2, i2, i2);
        return cVar;
    }

    public static /* synthetic */ boolean l(f fVar, C1312f c1312f) {
        p068w6.c.InterfaceC0122c<T> interfaceC0122c = fVar.q;
        return interfaceC0122c != null && interfaceC0122c.a(fVar.n.b(c1312f));
    }

    static /* synthetic */ w6.c.g z(f fVar) {
        fVar.getClass();
        return null;
    }

    protected int I(p068w6.a<T> aVar) {
        int iD = aVar.d();
        int i2 = 0;
        if (iD <= s[0]) {
            return iD;
        }
        while (true) {
            int[] iArr = s;
            if (i2 >= iArr.length - 1) {
                return iArr[iArr.length - 1];
            }
            int i3 = i2 + 1;
            if (iD < iArr[i3]) {
                return iArr[i2];
            }
            i2 = i3;
        }
    }

    protected String J(int i2) {
        if (i2 < s[0]) {
            return String.valueOf(i2);
        }
        return i2 + "+";
    }

    public int K(int i2) {
        float fMin = 300.0f - Math.min(i2, 300.0f);
        return Color.HSVToColor(new float[]{((fMin * fMin) / 90000.0f) * 220.0f, 1.0f, 0.6f});
    }

    protected C1307a L(p068w6.a<T> aVar) {
        int I = I(aVar);
        C1307a c1307a = this.j.get(I);
        if (c1307a != null) {
            return c1307a;
        }
        this.h.getPaint().setColor(K(I));
        C1307a c1307aA = C1308b.a(this.b.d(J(I)));
        this.j.put(I, c1307aA);
        return c1307aA;
    }

    public C1312f M(p068w6.a<T> aVar) {
        return this.n.a(aVar);
    }

    public C1312f N(T t2) {
        return this.k.a(t2);
    }

    protected void R(T t2, com.google.android.gms.maps.model.g gVar) {
        if (t2.getTitle() != null && t2.b() != null) {
            gVar.m0(t2.getTitle());
            gVar.l0(t2.b());
        } else if (t2.getTitle() != null) {
            gVar.m0(t2.getTitle());
        } else if (t2.b() != null) {
            gVar.m0(t2.b());
        }
    }

    protected void S(p068w6.a<T> aVar, com.google.android.gms.maps.model.g gVar) {
        gVar.g0(L(aVar));
    }

    protected void U(T t2, C1312f c1312f) {
        boolean z = true;
        boolean z2 = false;
        if (t2.getTitle() == null || t2.b() == null) {
            if (t2.b() != null && !t2.b().equals(c1312f.c())) {
                c1312f.i(t2.b());
            } else if (t2.getTitle() != null && !t2.getTitle().equals(c1312f.c())) {
                c1312f.i(t2.getTitle());
            }
            z2 = true;
        } else {
            if (!t2.getTitle().equals(c1312f.c())) {
                c1312f.i(t2.getTitle());
                z2 = true;
            }
            if (!t2.b().equals(c1312f.b())) {
                c1312f.h(t2.b());
                z2 = true;
            }
        }
        if (c1312f.a().equals(t2.getPosition())) {
            z = z2;
        } else {
            c1312f.g(t2.getPosition());
            if (t2.a() != null) {
                c1312f.j(t2.a().floatValue());
            }
        }
        if (z && c1312f.d()) {
            c1312f.k();
        }
    }

    protected void W(p068w6.a<T> aVar, C1312f c1312f) {
        c1312f.f(L(aVar));
    }

    protected boolean X(Set<? extends p068w6.a<T>> set, Set<? extends p068w6.a<T>> set2) {
        return !set2.equals(set);
    }

    protected boolean Y(p068w6.a<T> aVar) {
        return aVar.d() >= this.l;
    }

    @Override // p076y6.a
    public void a(w6.c.f<T> fVar) {
        this.r = fVar;
    }

    @Override // p076y6.a
    public void b(boolean z) {
        this.e = z;
    }

    @Override // p076y6.a
    public void d() {
        this.c.j().l(new a());
        this.c.j().j(new b());
        this.c.j().k(new com.google.android.gms.maps.c.e() { // from class: y6.b
            @Override // com.google.android.gms.maps.c.e
            public final void h(C1312f c1312f) {
                this.a.getClass();
            }
        });
        this.c.i().l(new com.google.android.gms.maps.c.g() { // from class: y6.c
            @Override // com.google.android.gms.maps.c.g
            public final boolean f(C1312f c1312f) {
                return f.l(this.a, c1312f);
            }
        });
        this.c.i().j(new com.google.android.gms.maps.c.d() { // from class: y6.d
            @Override // com.google.android.gms.maps.c.d
            public final void a(C1312f c1312f) {
                this.a.getClass();
            }
        });
        this.c.i().k(new com.google.android.gms.maps.c.e() { // from class: y6.e
            @Override // com.google.android.gms.maps.c.e
            public final void h(C1312f c1312f) {
                this.a.getClass();
            }
        });
    }

    @Override // p076y6.a
    public void g() {
        this.c.j().l(null);
        this.c.j().j(null);
        this.c.j().k(null);
        this.c.i().l(null);
        this.c.i().j(null);
        this.c.i().k(null);
    }

    @Override // p076y6.a
    public void h(p068w6.c.InterfaceC0122c<T> interfaceC0122c) {
        this.q = interfaceC0122c;
    }

    @Override // p076y6.a
    public void i(Set<? extends p068w6.a<T>> set) {
        this.p.b(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    static class e<T> {
        private Map<T, C1312f> a;
        private Map<C1312f, T> b;

        private e() {
            this.a = new HashMap();
            this.b = new HashMap();
        }

        public C1312f a(T t) {
            return this.a.get(t);
        }

        public T b(C1312f c1312f) {
            return this.b.get(c1312f);
        }

        public void c(T t, C1312f c1312f) {
            this.a.put(t, c1312f);
            this.b.put(c1312f, t);
        }

        public void d(C1312f c1312f) {
            T t = this.b.get(c1312f);
            this.b.remove(c1312f);
            this.a.remove(t);
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    @SuppressLint({"HandlerLeak"})
    class i extends Handler {
        private boolean a;
        private f<T>.h b;

        private i() {
            this.a = false;
            this.b = null;
        }

        public void b(Set<? extends p068w6.a<T>> set) {
            synchronized (this) {
                this.b = new h(f.this, set, null);
            }
            sendEmptyMessage(0);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            f<T>.h hVar;
            if (message.what == 1) {
                this.a = false;
                if (this.b != null) {
                    sendEmptyMessage(0);
                    return;
                }
                return;
            }
            removeMessages(0);
            if (this.a || this.b == null) {
                return;
            }
            com.google.android.gms.maps.h hVarF = f.this.a.f();
            synchronized (this) {
                hVar = this.b;
                this.b = null;
                this.a = true;
            }
            hVar.a(new Runnable() { // from class: y6.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.sendEmptyMessage(1);
                }
            });
            hVar.c(hVarF);
            hVar.b(f.this.a.e().b);
            f.this.g.execute(hVar);
        }

        /* synthetic */ i(f fVar, a aVar) {
            this();
        }
    }

    @Override // p076y6.a
    public void c(w6.c.e<T> eVar) {
    }

    @Override // p076y6.a
    public void e(w6.c.g<T> gVar) {
    }

    @Override // p076y6.a
    public void f(w6.c.d<T> dVar) {
    }

    @Override // p076y6.a
    public void j(w6.c.h<T> hVar) {
    }

    protected void T(T t2, C1312f c1312f) {
    }

    protected void V(p068w6.a<T> aVar, C1312f c1312f) {
    }
}
