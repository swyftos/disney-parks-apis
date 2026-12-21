package p268u6;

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
import com.google.android.gms.maps.model.C3096a;
import com.google.android.gms.maps.model.C3097b;
import com.google.android.gms.maps.model.C3101f;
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
import p242s6.b;

/* JADX INFO: compiled from: DefaultClusterRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class f<T extends p242s6.b> implements p268u6.a<T> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int[] f55261s = {10, 20, 50, 100, 200, 500, 1000};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final TimeInterpolator f55262t = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.maps.c f55263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p333z6.b f55264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p242s6.c<T> f55265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f55266d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ShapeDrawable f55270h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e<T> f55273k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Set<? extends p242s6.a<T>> f55275m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private e<p242s6.a<T>> f55276n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f55277o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final f<T>.i f55278p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private p242s6.c.InterfaceC0489c<T> f55279q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private s6.c.f<T> f55280r;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f55269g = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Set<g> f55271i = Collections.newSetFromMap(new ConcurrentHashMap());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SparseArray<C3096a> f55272j = new SparseArray<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f55274l = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f55267e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f55268f = 300;

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    class a implements com.google.android.gms.maps.c.g {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.maps.c.g
        public boolean f(C3101f c3101f) {
            return f.this.f55280r != null && f.this.f55280r.d((p242s6.b) f.this.f55273k.b(c3101f));
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    class b implements com.google.android.gms.maps.c.d {
        b() {
        }

        @Override // com.google.android.gms.maps.c.d
        public void a(C3101f c3101f) {
            f.z(f.this);
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    private class c extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f55283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C3101f f55284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final LatLng f55285c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final LatLng f55286d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f55287e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private p281v6.b f55288f;

        /* synthetic */ c(f fVar, g gVar, LatLng latLng, LatLng latLng2, a aVar) {
            this(gVar, latLng, latLng2);
        }

        public void a() {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setInterpolator(f.f55262t);
            valueAnimatorOfFloat.setDuration(f.this.f55268f);
            valueAnimatorOfFloat.addUpdateListener(this);
            valueAnimatorOfFloat.addListener(this);
            valueAnimatorOfFloat.start();
        }

        public void b(p281v6.b bVar) {
            this.f55288f = bVar;
            this.f55287e = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f55287e) {
                f.this.f55273k.d(this.f55284b);
                f.this.f55276n.d(this.f55284b);
                this.f55288f.i(this.f55284b);
            }
            this.f55283a.f55306b = this.f55286d;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            LatLng latLng = this.f55286d;
            double d10 = latLng.f29389a;
            LatLng latLng2 = this.f55285c;
            double d11 = latLng2.f29389a;
            double d12 = animatedFraction;
            double d13 = ((d10 - d11) * d12) + d11;
            double dSignum = latLng.f29390b - latLng2.f29390b;
            if (Math.abs(dSignum) > 180.0d) {
                dSignum -= Math.signum(dSignum) * 360.0d;
            }
            this.f55284b.g(new LatLng(d13, (dSignum * d12) + this.f55285c.f29390b));
        }

        private c(g gVar, LatLng latLng, LatLng latLng2) {
            this.f55283a = gVar;
            this.f55284b = gVar.f55305a;
            this.f55285c = latLng;
            this.f55286d = latLng2;
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    private class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p242s6.a<T> f55290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<g> f55291b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final LatLng f55292c;

        public d(p242s6.a<T> aVar, Set<g> set, LatLng latLng) {
            this.f55290a = aVar;
            this.f55291b = set;
            this.f55292c = latLng;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(f<T>.HandlerC0514f handlerC0514f) {
            g gVar;
            g gVar2;
            a aVar = null;
            if (f.this.Y(this.f55290a)) {
                C3101f c3101fA = f.this.f55276n.a(this.f55290a);
                if (c3101fA == null) {
                    com.google.android.gms.maps.model.g gVar3 = new com.google.android.gms.maps.model.g();
                    LatLng position = this.f55292c;
                    if (position == null) {
                        position = this.f55290a.getPosition();
                    }
                    com.google.android.gms.maps.model.g gVarK0 = gVar3.k0(position);
                    f.this.S(this.f55290a, gVarK0);
                    c3101fA = f.this.f55265c.i().i(gVarK0);
                    f.this.f55276n.c(this.f55290a, c3101fA);
                    gVar = new g(c3101fA, aVar);
                    LatLng latLng = this.f55292c;
                    if (latLng != null) {
                        handlerC0514f.b(gVar, latLng, this.f55290a.getPosition());
                    }
                } else {
                    gVar = new g(c3101fA, aVar);
                    f.this.W(this.f55290a, c3101fA);
                }
                f.this.V(this.f55290a, c3101fA);
                this.f55291b.add(gVar);
                return;
            }
            for (T t10 : this.f55290a.a()) {
                C3101f c3101fA2 = f.this.f55273k.a(t10);
                if (c3101fA2 == null) {
                    com.google.android.gms.maps.model.g gVar4 = new com.google.android.gms.maps.model.g();
                    LatLng latLng2 = this.f55292c;
                    if (latLng2 != null) {
                        gVar4.k0(latLng2);
                    } else {
                        gVar4.k0(t10.getLatLng());
                        if (t10.a() != null) {
                            gVar4.n0(t10.a().floatValue());
                        }
                    }
                    f.this.R(t10, gVar4);
                    c3101fA2 = f.this.f55265c.j().i(gVar4);
                    gVar2 = new g(c3101fA2, aVar);
                    f.this.f55273k.c(t10, c3101fA2);
                    LatLng latLng3 = this.f55292c;
                    if (latLng3 != null) {
                        handlerC0514f.b(gVar2, latLng3, t10.getLatLng());
                    }
                } else {
                    gVar2 = new g(c3101fA2, aVar);
                    f.this.U(t10, c3101fA2);
                }
                f.this.T(t10, c3101fA2);
                this.f55291b.add(gVar2);
            }
        }
    }

    /* JADX INFO: renamed from: u6.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    @SuppressLint({"HandlerLeak"})
    private class HandlerC0514f extends Handler implements MessageQueue.IdleHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Lock f55296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Condition f55297b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Queue<f<T>.d> f55298c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Queue<f<T>.d> f55299d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Queue<C3101f> f55300e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Queue<C3101f> f55301f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Queue<f<T>.c> f55302g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f55303h;

        /* synthetic */ HandlerC0514f(f fVar, a aVar) {
            this();
        }

        private void e() {
            if (!this.f55301f.isEmpty()) {
                g(this.f55301f.poll());
                return;
            }
            if (!this.f55302g.isEmpty()) {
                this.f55302g.poll().a();
                return;
            }
            if (!this.f55299d.isEmpty()) {
                this.f55299d.poll().b(this);
            } else if (!this.f55298c.isEmpty()) {
                this.f55298c.poll().b(this);
            } else {
                if (this.f55300e.isEmpty()) {
                    return;
                }
                g(this.f55300e.poll());
            }
        }

        private void g(C3101f c3101f) {
            f.this.f55273k.d(c3101f);
            f.this.f55276n.d(c3101f);
            f.this.f55265c.k().i(c3101f);
        }

        public void a(boolean z10, f<T>.d dVar) {
            this.f55296a.lock();
            sendEmptyMessage(0);
            if (z10) {
                this.f55299d.add(dVar);
            } else {
                this.f55298c.add(dVar);
            }
            this.f55296a.unlock();
        }

        public void b(g gVar, LatLng latLng, LatLng latLng2) {
            this.f55296a.lock();
            this.f55302g.add(new c(f.this, gVar, latLng, latLng2, null));
            this.f55296a.unlock();
        }

        public void c(g gVar, LatLng latLng, LatLng latLng2) {
            this.f55296a.lock();
            f<T>.c cVar = new c(f.this, gVar, latLng, latLng2, null);
            cVar.b(f.this.f55265c.k());
            this.f55302g.add(cVar);
            this.f55296a.unlock();
        }

        public boolean d() {
            try {
                this.f55296a.lock();
                return (this.f55298c.isEmpty() && this.f55299d.isEmpty() && this.f55301f.isEmpty() && this.f55300e.isEmpty() && this.f55302g.isEmpty()) ? false : true;
            } finally {
                this.f55296a.unlock();
            }
        }

        public void f(boolean z10, C3101f c3101f) {
            this.f55296a.lock();
            sendEmptyMessage(0);
            if (z10) {
                this.f55301f.add(c3101f);
            } else {
                this.f55300e.add(c3101f);
            }
            this.f55296a.unlock();
        }

        public void h() {
            while (d()) {
                sendEmptyMessage(0);
                this.f55296a.lock();
                try {
                    try {
                        if (d()) {
                            this.f55297b.await();
                        }
                        this.f55296a.unlock();
                    } catch (InterruptedException e10) {
                        throw new RuntimeException(e10);
                    }
                } catch (Throwable th) {
                    this.f55296a.unlock();
                    throw th;
                }
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (!this.f55303h) {
                Looper.myQueue().addIdleHandler(this);
                this.f55303h = true;
            }
            removeMessages(0);
            this.f55296a.lock();
            for (int i10 = 0; i10 < 10; i10++) {
                try {
                    e();
                } catch (Throwable th) {
                    this.f55296a.unlock();
                    throw th;
                }
            }
            if (d()) {
                sendEmptyMessageDelayed(0, 10L);
            } else {
                this.f55303h = false;
                Looper.myQueue().removeIdleHandler(this);
                this.f55297b.signalAll();
            }
            this.f55296a.unlock();
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            sendEmptyMessage(0);
            return true;
        }

        private HandlerC0514f() {
            super(Looper.getMainLooper());
            ReentrantLock reentrantLock = new ReentrantLock();
            this.f55296a = reentrantLock;
            this.f55297b = reentrantLock.newCondition();
            this.f55298c = new LinkedList();
            this.f55299d = new LinkedList();
            this.f55300e = new LinkedList();
            this.f55301f = new LinkedList();
            this.f55302g = new LinkedList();
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C3101f f55305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private LatLng f55306b;

        /* synthetic */ g(C3101f c3101f, a aVar) {
            this(c3101f);
        }

        public boolean equals(Object obj) {
            if (obj instanceof g) {
                return this.f55305a.equals(((g) obj).f55305a);
            }
            return false;
        }

        public int hashCode() {
            return this.f55305a.hashCode();
        }

        private g(C3101f c3101f) {
            this.f55305a = c3101f;
            this.f55306b = c3101f.a();
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    private class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set<? extends p242s6.a<T>> f55307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Runnable f55308b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.android.gms.maps.h f55309c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private p307x6.b f55310d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f55311e;

        /* synthetic */ h(f fVar, Set set, a aVar) {
            this(set);
        }

        public void a(Runnable runnable) {
            this.f55308b = runnable;
        }

        public void b(float f10) {
            this.f55311e = f10;
            this.f55310d = new p307x6.b(Math.pow(2.0d, Math.min(f10, f.this.f55277o)) * 256.0d);
        }

        public void c(com.google.android.gms.maps.h hVar) {
            this.f55309c = hVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        @SuppressLint({"NewApi"})
        public void run() {
            LatLngBounds latLngBoundsA;
            ArrayList arrayList;
            f fVar = f.this;
            if (!fVar.X(fVar.O(fVar.f55275m), f.this.O(this.f55307a))) {
                this.f55308b.run();
                return;
            }
            ArrayList arrayList2 = null;
            HandlerC0514f handlerC0514f = new HandlerC0514f(f.this, 0 == true ? 1 : 0);
            float f10 = this.f55311e;
            boolean z10 = f10 > f.this.f55277o;
            float f11 = f10 - f.this.f55277o;
            Set<g> set = f.this.f55271i;
            try {
                latLngBoundsA = this.f55309c.b().f29450e;
            } catch (Exception e10) {
                e10.printStackTrace();
                latLngBoundsA = LatLngBounds.h().b(new LatLng(0.0d, 0.0d)).a();
            }
            if (f.this.f55275m == null || !f.this.f55267e) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (p242s6.a<T> aVar : f.this.f55275m) {
                    if (f.this.Y(aVar) && latLngBoundsA.X(aVar.getPosition())) {
                        arrayList.add(this.f55310d.b(aVar.getPosition()));
                    }
                }
            }
            Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
            for (p242s6.a<T> aVar2 : this.f55307a) {
                boolean zX = latLngBoundsA.X(aVar2.getPosition());
                if (z10 && zX && f.this.f55267e) {
                    p294w6.b bVarH = f.this.H(arrayList, this.f55310d.b(aVar2.getPosition()));
                    if (bVarH != null) {
                        handlerC0514f.a(true, new d(aVar2, setNewSetFromMap, this.f55310d.a(bVarH)));
                    } else {
                        handlerC0514f.a(true, new d(aVar2, setNewSetFromMap, null));
                    }
                } else {
                    handlerC0514f.a(zX, new d(aVar2, setNewSetFromMap, null));
                }
            }
            handlerC0514f.h();
            set.removeAll(setNewSetFromMap);
            if (f.this.f55267e) {
                arrayList2 = new ArrayList();
                for (p242s6.a<T> aVar3 : this.f55307a) {
                    if (f.this.Y(aVar3) && latLngBoundsA.X(aVar3.getPosition())) {
                        arrayList2.add(this.f55310d.b(aVar3.getPosition()));
                    }
                }
            }
            for (g gVar : set) {
                boolean zX2 = latLngBoundsA.X(gVar.f55306b);
                if (z10 || f11 <= -3.0f || !zX2 || !f.this.f55267e) {
                    handlerC0514f.f(zX2, gVar.f55305a);
                } else {
                    p294w6.b bVarH2 = f.this.H(arrayList2, this.f55310d.b(gVar.f55306b));
                    if (bVarH2 != null) {
                        handlerC0514f.c(gVar, gVar.f55306b, this.f55310d.a(bVarH2));
                    } else {
                        handlerC0514f.f(true, gVar.f55305a);
                    }
                }
            }
            handlerC0514f.h();
            f.this.f55271i = setNewSetFromMap;
            f.this.f55275m = this.f55307a;
            f.this.f55277o = f10;
            this.f55308b.run();
        }

        private h(Set<? extends p242s6.a<T>> set) {
            this.f55307a = set;
        }
    }

    public f(Context context, com.google.android.gms.maps.c cVar, p242s6.c<T> cVar2) {
        a aVar = null;
        this.f55273k = new e<>(aVar);
        this.f55276n = new e<>(aVar);
        this.f55278p = new i(this, aVar);
        this.f55263a = cVar;
        this.f55266d = context.getResources().getDisplayMetrics().density;
        p333z6.b bVar = new p333z6.b(context);
        this.f55264b = bVar;
        bVar.g(Q(context));
        bVar.i(R$style.amu_ClusterIcon_TextAppearance);
        bVar.e(P());
        this.f55265c = cVar2;
    }

    private static double G(p294w6.b bVar, p294w6.b bVar2) {
        double d10 = bVar.f57996a;
        double d11 = bVar2.f57996a;
        double d12 = (d10 - d11) * (d10 - d11);
        double d13 = bVar.f57997b;
        double d14 = bVar2.f57997b;
        return d12 + ((d13 - d14) * (d13 - d14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public p294w6.b H(List<p294w6.b> list, p294w6.b bVar) {
        p294w6.b bVar2 = null;
        if (list != null && !list.isEmpty()) {
            int iG = this.f55265c.h().g();
            double d10 = iG * iG;
            for (p294w6.b bVar3 : list) {
                double dG = G(bVar3, bVar);
                if (dG < d10) {
                    bVar2 = bVar3;
                    d10 = dG;
                }
            }
        }
        return bVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Set<? extends p242s6.a<T>> O(Set<? extends p242s6.a<T>> set) {
        return set != null ? Collections.unmodifiableSet(set) : Collections.EMPTY_SET;
    }

    private LayerDrawable P() {
        this.f55270h = new ShapeDrawable(new OvalShape());
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(-2130706433);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, this.f55270h});
        int i10 = (int) (this.f55266d * 3.0f);
        layerDrawable.setLayerInset(1, i10, i10, i10, i10);
        return layerDrawable;
    }

    private p333z6.c Q(Context context) {
        p333z6.c cVar = new p333z6.c(context);
        cVar.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        cVar.setId(R$id.amu_text);
        int i10 = (int) (this.f55266d * 12.0f);
        cVar.setPadding(i10, i10, i10, i10);
        return cVar;
    }

    public static /* synthetic */ boolean l(f fVar, C3101f c3101f) {
        p242s6.c.InterfaceC0489c<T> interfaceC0489c = fVar.f55279q;
        return interfaceC0489c != null && interfaceC0489c.a(fVar.f55276n.b(c3101f));
    }

    static /* synthetic */ s6.c.g z(f fVar) {
        fVar.getClass();
        return null;
    }

    protected int I(p242s6.a<T> aVar) {
        int iD = aVar.d();
        int i10 = 0;
        if (iD <= f55261s[0]) {
            return iD;
        }
        while (true) {
            int[] iArr = f55261s;
            if (i10 >= iArr.length - 1) {
                return iArr[iArr.length - 1];
            }
            int i11 = i10 + 1;
            if (iD < iArr[i11]) {
                return iArr[i10];
            }
            i10 = i11;
        }
    }

    protected String J(int i10) {
        if (i10 < f55261s[0]) {
            return String.valueOf(i10);
        }
        return i10 + "+";
    }

    public int K(int i10) {
        float fMin = 300.0f - Math.min(i10, 300.0f);
        return Color.HSVToColor(new float[]{((fMin * fMin) / 90000.0f) * 220.0f, 1.0f, 0.6f});
    }

    protected C3096a L(p242s6.a<T> aVar) {
        int I10 = I(aVar);
        C3096a c3096a = this.f55272j.get(I10);
        if (c3096a != null) {
            return c3096a;
        }
        this.f55270h.getPaint().setColor(K(I10));
        C3096a c3096aA = C3097b.a(this.f55264b.d(J(I10)));
        this.f55272j.put(I10, c3096aA);
        return c3096aA;
    }

    public C3101f M(p242s6.a<T> aVar) {
        return this.f55276n.a(aVar);
    }

    public C3101f N(T t10) {
        return this.f55273k.a(t10);
    }

    protected void R(T t10, com.google.android.gms.maps.model.g gVar) {
        if (t10.getTitle() != null && t10.b() != null) {
            gVar.m0(t10.getTitle());
            gVar.l0(t10.b());
        } else if (t10.getTitle() != null) {
            gVar.m0(t10.getTitle());
        } else if (t10.b() != null) {
            gVar.m0(t10.b());
        }
    }

    protected void S(p242s6.a<T> aVar, com.google.android.gms.maps.model.g gVar) {
        gVar.g0(L(aVar));
    }

    protected void U(T t10, C3101f c3101f) {
        boolean z10 = true;
        boolean z11 = false;
        if (t10.getTitle() == null || t10.b() == null) {
            if (t10.b() != null && !t10.b().equals(c3101f.c())) {
                c3101f.i(t10.b());
            } else if (t10.getTitle() != null && !t10.getTitle().equals(c3101f.c())) {
                c3101f.i(t10.getTitle());
            }
            z11 = true;
        } else {
            if (!t10.getTitle().equals(c3101f.c())) {
                c3101f.i(t10.getTitle());
                z11 = true;
            }
            if (!t10.b().equals(c3101f.b())) {
                c3101f.h(t10.b());
                z11 = true;
            }
        }
        if (c3101f.a().equals(t10.getLatLng())) {
            z10 = z11;
        } else {
            c3101f.g(t10.getLatLng());
            if (t10.a() != null) {
                c3101f.j(t10.a().floatValue());
            }
        }
        if (z10 && c3101f.d()) {
            c3101f.k();
        }
    }

    protected void W(p242s6.a<T> aVar, C3101f c3101f) {
        c3101f.f(L(aVar));
    }

    protected boolean X(Set<? extends p242s6.a<T>> set, Set<? extends p242s6.a<T>> set2) {
        return !set2.equals(set);
    }

    protected boolean Y(p242s6.a<T> aVar) {
        return aVar.d() >= this.f55274l;
    }

    @Override // p268u6.a
    public void c(boolean z10) {
        this.f55267e = z10;
    }

    @Override // p268u6.a
    public void d(p242s6.c.InterfaceC0489c<T> interfaceC0489c) {
        this.f55279q = interfaceC0489c;
    }

    @Override // p268u6.a
    public void e() {
        this.f55265c.j().l(new a());
        this.f55265c.j().j(new b());
        this.f55265c.j().k(new com.google.android.gms.maps.c.e() { // from class: u6.b
            @Override // com.google.android.gms.maps.c.e
            public final void h(C3101f c3101f) {
                this.f55257a.getClass();
            }
        });
        this.f55265c.i().l(new com.google.android.gms.maps.c.g() { // from class: u6.c
            @Override // com.google.android.gms.maps.c.g
            public final boolean f(C3101f c3101f) {
                return f.l(this.f55258a, c3101f);
            }
        });
        this.f55265c.i().j(new com.google.android.gms.maps.c.d() { // from class: u6.d
            @Override // com.google.android.gms.maps.c.d
            public final void a(C3101f c3101f) {
                this.f55259a.getClass();
            }
        });
        this.f55265c.i().k(new com.google.android.gms.maps.c.e() { // from class: u6.e
            @Override // com.google.android.gms.maps.c.e
            public final void h(C3101f c3101f) {
                this.f55260a.getClass();
            }
        });
    }

    @Override // p268u6.a
    public void f() {
        this.f55265c.j().l(null);
        this.f55265c.j().j(null);
        this.f55265c.j().k(null);
        this.f55265c.i().l(null);
        this.f55265c.i().j(null);
        this.f55265c.i().k(null);
    }

    @Override // p268u6.a
    public void h(s6.c.f<T> fVar) {
        this.f55280r = fVar;
    }

    @Override // p268u6.a
    public void i(Set<? extends p242s6.a<T>> set) {
        this.f55278p.b(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    static class e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map<T, C3101f> f55294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<C3101f, T> f55295b;

        private e() {
            this.f55294a = new HashMap();
            this.f55295b = new HashMap();
        }

        public C3101f a(T t10) {
            return this.f55294a.get(t10);
        }

        public T b(C3101f c3101f) {
            return this.f55295b.get(c3101f);
        }

        public void c(T t10, C3101f c3101f) {
            this.f55294a.put(t10, c3101f);
            this.f55295b.put(c3101f, t10);
        }

        public void d(C3101f c3101f) {
            T t10 = this.f55295b.get(c3101f);
            this.f55295b.remove(c3101f);
            this.f55294a.remove(t10);
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    @SuppressLint({"HandlerLeak"})
    class i extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f55313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private f<T>.h f55314b;

        private i() {
            this.f55313a = false;
            this.f55314b = null;
        }

        public void b(Set<? extends p242s6.a<T>> set) {
            synchronized (this) {
                this.f55314b = new h(f.this, set, null);
            }
            sendEmptyMessage(0);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            f<T>.h hVar;
            if (message.what == 1) {
                this.f55313a = false;
                if (this.f55314b != null) {
                    sendEmptyMessage(0);
                    return;
                }
                return;
            }
            removeMessages(0);
            if (this.f55313a || this.f55314b == null) {
                return;
            }
            com.google.android.gms.maps.h hVarF = f.this.f55263a.f();
            synchronized (this) {
                hVar = this.f55314b;
                this.f55314b = null;
                this.f55313a = true;
            }
            hVar.a(new Runnable() { // from class: u6.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f55316a.sendEmptyMessage(1);
                }
            });
            hVar.c(hVarF);
            hVar.b(f.this.f55263a.e().f29382b);
            f.this.f55269g.execute(hVar);
        }

        /* synthetic */ i(f fVar, a aVar) {
            this();
        }
    }

    @Override // p268u6.a
    public void a(s6.c.h<T> hVar) {
    }

    @Override // p268u6.a
    public void b(s6.c.g<T> gVar) {
    }

    @Override // p268u6.a
    public void g(s6.c.d<T> dVar) {
    }

    @Override // p268u6.a
    public void j(s6.c.e<T> eVar) {
    }

    protected void T(T t10, C3101f c3101f) {
    }

    protected void V(p242s6.a<T> aVar, C3101f c3101f) {
    }
}
