package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.os.Build;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.core.view.q0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class k implements Cloneable {
    private static final Animator[] L = new Animator[0];
    private static final int[] M = {2, 1, 3, 4};
    private static final androidx.transition.g N = new a();
    private static ThreadLocal<androidx.collection.a<Animator, d>> O = new ThreadLocal<>();
    private e F;
    private androidx.collection.a<String, String> G;
    long I;
    g J;
    long K;
    private ArrayList<x> t;
    private ArrayList<x> u;
    private h[] v;
    private String a = getClass().getName();
    private long b = -1;
    long c = -1;
    private TimeInterpolator d = null;
    ArrayList<Integer> e = new ArrayList<>();
    ArrayList<View> f = new ArrayList<>();
    private ArrayList<String> g = null;
    private ArrayList<Class<?>> h = null;
    private ArrayList<Integer> i = null;
    private ArrayList<View> j = null;
    private ArrayList<Class<?>> k = null;
    private ArrayList<String> l = null;
    private ArrayList<Integer> m = null;
    private ArrayList<View> n = null;
    private ArrayList<Class<?>> o = null;
    private y p = new y();
    private y q = new y();
    v r = null;
    private int[] s = M;
    boolean w = false;
    ArrayList<Animator> x = new ArrayList<>();
    private Animator[] y = L;
    int z = 0;
    private boolean A = false;
    boolean B = false;
    private k C = null;
    private ArrayList<h> D = null;
    ArrayList<Animator> E = new ArrayList<>();
    private androidx.transition.g H = N;

    class a extends androidx.transition.g {
        a() {
        }

        @Override // androidx.transition.g
        public Path a(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    }

    class b extends AnimatorListenerAdapter {
        final /* synthetic */ androidx.collection.a a;

        b(androidx.collection.a aVar) {
            this.a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.remove(animator);
            k.this.x.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            k.this.x.add(animator);
        }
    }

    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            k.this.u();
            animator.removeListener(this);
        }
    }

    private static class d {
        View a;
        String b;
        x c;
        WindowId d;
        k e;
        Animator f;

        d(View view, String str, k kVar, WindowId windowId, x xVar, Animator animator) {
            this.a = view;
            this.b = str;
            this.c = xVar;
            this.d = windowId;
            this.e = kVar;
            this.f = animator;
        }
    }

    public static abstract class e {
    }

    private static class f {
        static long a(Animator animator) {
            return animator.getTotalDuration();
        }

        static void b(Animator animator, long j) {
            ((AnimatorSet) animator).setCurrentPlayTime(j);
        }
    }

    class g extends r implements u, h5.e.r {
        private boolean d;
        private boolean e;
        private h5.i f;
        private Runnable i;
        private long a = -1;
        private ArrayList<t4.b<u>> b = null;
        private ArrayList<t4.b<u>> c = null;
        private t4.b<u>[] g = null;
        private final z h = new z();

        g() {
        }

        public static /* synthetic */ void m(g gVar, h5.e eVar, boolean z, float f, float f2) {
            if (z) {
                gVar.getClass();
                return;
            }
            if (f >= 1.0f) {
                k.this.d0(i.b, false);
                return;
            }
            long jC = gVar.c();
            k kVarB0 = ((v) k.this).B0(0);
            k kVar = kVarB0.C;
            kVarB0.C = null;
            k.this.o0(-1L, gVar.a);
            k.this.o0(jC, -1L);
            gVar.a = jC;
            Runnable runnable = gVar.i;
            if (runnable != null) {
                runnable.run();
            }
            k.this.E.clear();
            if (kVar != null) {
                kVar.d0(i.b, true);
            }
        }

        private void n() {
            ArrayList<t4.b<u>> arrayList = this.c;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            int size = this.c.size();
            if (this.g == null) {
                this.g = new t4.b[size];
            }
            t4.b<u>[] bVarArr = (t4.b[]) this.c.toArray(this.g);
            this.g = null;
            for (int i = 0; i < size; i++) {
                bVarArr[i].accept(this);
                bVarArr[i] = null;
            }
            this.g = bVarArr;
        }

        private void o() {
            if (this.f != null) {
                return;
            }
            this.h.a(AnimationUtils.currentAnimationTimeMillis(), this.a);
            this.f = new h5.i(new h5.g());
            h5.j jVar = new h5.j();
            jVar.f(1.0f);
            jVar.h(200.0f);
            this.f.y(jVar);
            this.f.n(this.a);
            this.f.c(this);
            this.f.o(this.h.b());
            this.f.j(c() + 1);
            this.f.k(-1.0f);
            this.f.l(4.0f);
            this.f.b(new h5.e.q() { // from class: androidx.transition.l
                public final void a(h5.e eVar, boolean z, float f, float f2) {
                    k.g.m(this.a, eVar, z, f, f2);
                }
            });
        }

        public void b(h5.e eVar, float f, float f2) {
            long jMax = Math.max(-1L, Math.min(c() + 1, Math.round(f)));
            k.this.o0(jMax, this.a);
            this.a = jMax;
            n();
        }

        @Override // androidx.transition.u
        public long c() {
            return k.this.M();
        }

        @Override // androidx.transition.u
        public void d() {
            o();
            this.f.t(c() + 1);
        }

        @Override // androidx.transition.u
        public void g(long j) {
            if (this.f != null) {
                throw new IllegalStateException("setCurrentPlayTimeMillis() called after animation has been started");
            }
            if (j == this.a || !isReady()) {
                return;
            }
            if (!this.e) {
                if (j != 0 || this.a <= 0) {
                    long jC = c();
                    if (j == jC && this.a < jC) {
                        j = 1 + jC;
                    }
                } else {
                    j = -1;
                }
                long j2 = this.a;
                if (j != j2) {
                    k.this.o0(j, j2);
                    this.a = j;
                }
            }
            n();
            this.h.a(AnimationUtils.currentAnimationTimeMillis(), j);
        }

        @Override // androidx.transition.u
        public boolean isReady() {
            return this.d;
        }

        @Override // androidx.transition.u
        public void j(Runnable runnable) {
            this.i = runnable;
            o();
            this.f.t(0.0f);
        }

        @Override // androidx.transition.r, androidx.transition.k.h
        public void k(k kVar) {
            this.e = true;
        }

        void p() {
            long j = c() == 0 ? 1L : 0L;
            k.this.o0(j, this.a);
            this.a = j;
        }

        public void q() {
            this.d = true;
            ArrayList<t4.b<u>> arrayList = this.b;
            if (arrayList != null) {
                this.b = null;
                for (int i = 0; i < arrayList.size(); i++) {
                    arrayList.get(i).accept(this);
                }
            }
            n();
        }
    }

    public interface h {
        void a(k kVar);

        void e(k kVar);

        void f(k kVar);

        default void h(k kVar, boolean z) {
            i(kVar);
        }

        void i(k kVar);

        void k(k kVar);

        default void l(k kVar, boolean z) {
            e(kVar);
        }
    }

    interface i {
        public static final i a = new i() { // from class: androidx.transition.m
            @Override // androidx.transition.k.i
            public final void d(k.h hVar, k kVar, boolean z) {
                hVar.l(kVar, z);
            }
        };
        public static final i b = new i() { // from class: androidx.transition.n
            @Override // androidx.transition.k.i
            public final void d(k.h hVar, k kVar, boolean z) {
                hVar.h(kVar, z);
            }
        };
        public static final i c = new i() { // from class: androidx.transition.o
            @Override // androidx.transition.k.i
            public final void d(k.h hVar, k kVar, boolean z) {
                hVar.k(kVar);
            }
        };
        public static final i d = new i() { // from class: androidx.transition.p
            @Override // androidx.transition.k.i
            public final void d(k.h hVar, k kVar, boolean z) {
                hVar.f(kVar);
            }
        };
        public static final i e = new i() { // from class: androidx.transition.q
            @Override // androidx.transition.k.i
            public final void d(k.h hVar, k kVar, boolean z) {
                hVar.a(kVar);
            }
        };

        void d(h hVar, k kVar, boolean z);
    }

    private static androidx.collection.a<Animator, d> G() {
        androidx.collection.a<Animator, d> aVar = O.get();
        if (aVar != null) {
            return aVar;
        }
        androidx.collection.a<Animator, d> aVar2 = new androidx.collection.a<>();
        O.set(aVar2);
        return aVar2;
    }

    private static boolean T(x xVar, x xVar2, String str) {
        Object obj = xVar.a.get(str);
        Object obj2 = xVar2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    private void U(androidx.collection.a<View, x> aVar, androidx.collection.a<View, x> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            View viewValueAt = sparseArray.valueAt(i2);
            if (viewValueAt != null && S(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i2))) != null && S(view)) {
                x xVar = (x) aVar.get(viewValueAt);
                x xVar2 = (x) aVar2.get(view);
                if (xVar != null && xVar2 != null) {
                    this.t.add(xVar);
                    this.u.add(xVar2);
                    aVar.remove(viewValueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void V(androidx.collection.a<View, x> aVar, androidx.collection.a<View, x> aVar2) {
        x xVar;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View view = (View) aVar.i(size);
            if (view != null && S(view) && (xVar = (x) aVar2.remove(view)) != null && S(xVar.b)) {
                this.t.add((x) aVar.k(size));
                this.u.add(xVar);
            }
        }
    }

    private void Y(androidx.collection.a<View, x> aVar, androidx.collection.a<View, x> aVar2, androidx.collection.b0<View> b0Var, androidx.collection.b0<View> b0Var2) {
        View view;
        int iN = b0Var.n();
        for (int i2 = 0; i2 < iN; i2++) {
            View view2 = (View) b0Var.o(i2);
            if (view2 != null && S(view2) && (view = (View) b0Var2.d(b0Var.h(i2))) != null && S(view)) {
                x xVar = (x) aVar.get(view2);
                x xVar2 = (x) aVar2.get(view);
                if (xVar != null && xVar2 != null) {
                    this.t.add(xVar);
                    this.u.add(xVar2);
                    aVar.remove(view2);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void Z(androidx.collection.a<View, x> aVar, androidx.collection.a<View, x> aVar2, androidx.collection.a<String, View> aVar3, androidx.collection.a<String, View> aVar4) {
        View view;
        int size = aVar3.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view2 = (View) aVar3.m(i2);
            if (view2 != null && S(view2) && (view = (View) aVar4.get(aVar3.i(i2))) != null && S(view)) {
                x xVar = (x) aVar.get(view2);
                x xVar2 = (x) aVar2.get(view);
                if (xVar != null && xVar2 != null) {
                    this.t.add(xVar);
                    this.u.add(xVar2);
                    aVar.remove(view2);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void b0(y yVar, y yVar2) {
        androidx.collection.a<View, x> aVar = new androidx.collection.a<>(yVar.a);
        androidx.collection.a<View, x> aVar2 = new androidx.collection.a<>(yVar2.a);
        int i2 = 0;
        while (true) {
            int[] iArr = this.s;
            if (i2 >= iArr.length) {
                e(aVar, aVar2);
                return;
            }
            int i3 = iArr[i2];
            if (i3 == 1) {
                V(aVar, aVar2);
            } else if (i3 == 2) {
                Z(aVar, aVar2, yVar.d, yVar2.d);
            } else if (i3 == 3) {
                U(aVar, aVar2, yVar.b, yVar2.b);
            } else if (i3 == 4) {
                Y(aVar, aVar2, yVar.c, yVar2.c);
            }
            i2++;
        }
    }

    private void c0(k kVar, i iVar, boolean z) {
        k kVar2 = this.C;
        if (kVar2 != null) {
            kVar2.c0(kVar, iVar, z);
        }
        ArrayList<h> arrayList = this.D;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.D.size();
        h[] hVarArr = this.v;
        if (hVarArr == null) {
            hVarArr = new h[size];
        }
        this.v = null;
        h[] hVarArr2 = (h[]) this.D.toArray(hVarArr);
        for (int i2 = 0; i2 < size; i2++) {
            iVar.d(hVarArr2[i2], kVar, z);
            hVarArr2[i2] = null;
        }
        this.v = hVarArr2;
    }

    private void e(androidx.collection.a<View, x> aVar, androidx.collection.a<View, x> aVar2) {
        for (int i2 = 0; i2 < aVar.size(); i2++) {
            x xVar = (x) aVar.m(i2);
            if (S(xVar.b)) {
                this.t.add(xVar);
                this.u.add(null);
            }
        }
        for (int i3 = 0; i3 < aVar2.size(); i3++) {
            x xVar2 = (x) aVar2.m(i3);
            if (S(xVar2.b)) {
                this.u.add(xVar2);
                this.t.add(null);
            }
        }
    }

    private static void g(y yVar, View view, x xVar) {
        yVar.a.put(view, xVar);
        int id = view.getId();
        if (id >= 0) {
            if (yVar.b.indexOfKey(id) >= 0) {
                yVar.b.put(id, null);
            } else {
                yVar.b.put(id, view);
            }
        }
        String strG = q0.G(view);
        if (strG != null) {
            if (yVar.d.containsKey(strG)) {
                yVar.d.put(strG, (Object) null);
            } else {
                yVar.d.put(strG, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (yVar.c.e(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    yVar.c.j(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) yVar.c.d(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    yVar.c.j(itemIdAtPosition, (Object) null);
                }
            }
        }
    }

    private void k(View view, boolean z) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.i;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList2 = this.j;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.k;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        if (this.k.get(i2).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    x xVar = new x(view);
                    if (z) {
                        m(xVar);
                    } else {
                        j(xVar);
                    }
                    xVar.c.add(this);
                    l(xVar);
                    if (z) {
                        g(this.p, view, xVar);
                    } else {
                        g(this.q, view, xVar);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.m;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList<View> arrayList5 = this.n;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.o;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i3 = 0; i3 < size2; i3++) {
                                    if (this.o.get(i3).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                                k(viewGroup.getChildAt(i4), z);
                            }
                        }
                    }
                }
            }
        }
    }

    private void m0(Animator animator, androidx.collection.a<Animator, d> aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            h(animator);
        }
    }

    public androidx.transition.g C() {
        return this.H;
    }

    public t D() {
        return null;
    }

    public final k E() {
        v vVar = this.r;
        return vVar != null ? vVar.E() : this;
    }

    public long H() {
        return this.b;
    }

    public List<Integer> I() {
        return this.e;
    }

    public List<String> J() {
        return this.g;
    }

    public List<Class<?>> K() {
        return this.h;
    }

    public List<View> L() {
        return this.f;
    }

    final long M() {
        return this.I;
    }

    public String[] N() {
        return null;
    }

    public x O(View view, boolean z) {
        v vVar = this.r;
        if (vVar != null) {
            return vVar.O(view, z);
        }
        return (x) (z ? this.p : this.q).a.get(view);
    }

    boolean P() {
        return !this.x.isEmpty();
    }

    public boolean Q() {
        return false;
    }

    public boolean R(x xVar, x xVar2) {
        if (xVar != null && xVar2 != null) {
            String[] strArrN = N();
            if (strArrN != null) {
                for (String str : strArrN) {
                    if (T(xVar, xVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator<String> it = xVar.a.keySet().iterator();
                while (it.hasNext()) {
                    if (T(xVar, xVar2, it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    boolean S(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.i;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.j;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.k;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (this.k.get(i2).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.l != null && q0.G(view) != null && this.l.contains(q0.G(view))) {
            return false;
        }
        if ((this.e.size() == 0 && this.f.size() == 0 && (((arrayList = this.h) == null || arrayList.isEmpty()) && ((arrayList2 = this.g) == null || arrayList2.isEmpty()))) || this.e.contains(Integer.valueOf(id)) || this.f.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.g;
        if (arrayList6 != null && arrayList6.contains(q0.G(view))) {
            return true;
        }
        if (this.h != null) {
            for (int i3 = 0; i3 < this.h.size(); i3++) {
                if (this.h.get(i3).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public k c(h hVar) {
        if (this.D == null) {
            this.D = new ArrayList<>();
        }
        this.D.add(hVar);
        return this;
    }

    protected void cancel() {
        int size = this.x.size();
        Animator[] animatorArr = (Animator[]) this.x.toArray(this.y);
        this.y = L;
        for (int i2 = size - 1; i2 >= 0; i2--) {
            Animator animator = animatorArr[i2];
            animatorArr[i2] = null;
            animator.cancel();
        }
        this.y = animatorArr;
        d0(i.c, false);
    }

    public k d(View view) {
        this.f.add(view);
        return this;
    }

    void d0(i iVar, boolean z) {
        c0(this, iVar, z);
    }

    public void e0(View view) {
        if (this.B) {
            return;
        }
        int size = this.x.size();
        Animator[] animatorArr = (Animator[]) this.x.toArray(this.y);
        this.y = L;
        for (int i2 = size - 1; i2 >= 0; i2--) {
            Animator animator = animatorArr[i2];
            animatorArr[i2] = null;
            animator.pause();
        }
        this.y = animatorArr;
        d0(i.d, false);
        this.A = true;
    }

    void f0(ViewGroup viewGroup) {
        d dVar;
        this.t = new ArrayList<>();
        this.u = new ArrayList<>();
        b0(this.p, this.q);
        androidx.collection.a<Animator, d> aVarG = G();
        int size = aVarG.size();
        WindowId windowId = viewGroup.getWindowId();
        for (int i2 = size - 1; i2 >= 0; i2--) {
            Animator animator = (Animator) aVarG.i(i2);
            if (animator != null && (dVar = (d) aVarG.get(animator)) != null && dVar.a != null && windowId.equals(dVar.d)) {
                x xVar = dVar.c;
                View view = dVar.a;
                x xVarO = O(view, true);
                x xVarY = y(view, true);
                if (xVarO == null && xVarY == null) {
                    xVarY = (x) this.q.a.get(view);
                }
                if ((xVarO != null || xVarY != null) && dVar.e.R(xVar, xVarY)) {
                    k kVar = dVar.e;
                    if (kVar.E().J != null) {
                        animator.cancel();
                        kVar.x.remove(animator);
                        aVarG.remove(animator);
                        if (kVar.x.size() == 0) {
                            kVar.d0(i.c, false);
                            if (!kVar.B) {
                                kVar.B = true;
                                kVar.d0(i.b, false);
                            }
                        }
                    } else if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        aVarG.remove(animator);
                    }
                }
            }
        }
        s(viewGroup, this.p, this.q, this.t, this.u);
        if (this.J == null) {
            n0();
        } else if (Build.VERSION.SDK_INT >= 34) {
            g0();
            this.J.p();
            this.J.q();
        }
    }

    void g0() {
        androidx.collection.a<Animator, d> aVarG = G();
        this.I = 0L;
        for (int i2 = 0; i2 < this.E.size(); i2++) {
            Animator animator = this.E.get(i2);
            d dVar = (d) aVarG.get(animator);
            if (animator != null && dVar != null) {
                if (v() >= 0) {
                    dVar.f.setDuration(v());
                }
                if (H() >= 0) {
                    dVar.f.setStartDelay(H() + dVar.f.getStartDelay());
                }
                if (x() != null) {
                    dVar.f.setInterpolator(x());
                }
                this.x.add(animator);
                this.I = Math.max(this.I, f.a(animator));
            }
        }
        this.E.clear();
    }

    protected void h(Animator animator) {
        if (animator == null) {
            u();
            return;
        }
        if (v() >= 0) {
            animator.setDuration(v());
        }
        if (H() >= 0) {
            animator.setStartDelay(H() + animator.getStartDelay());
        }
        if (x() != null) {
            animator.setInterpolator(x());
        }
        animator.addListener(new c());
        animator.start();
    }

    public k h0(h hVar) {
        k kVar;
        ArrayList<h> arrayList = this.D;
        if (arrayList != null) {
            if (!arrayList.remove(hVar) && (kVar = this.C) != null) {
                kVar.h0(hVar);
            }
            if (this.D.size() == 0) {
                this.D = null;
            }
        }
        return this;
    }

    public k i0(View view) {
        this.f.remove(view);
        return this;
    }

    public abstract void j(x xVar);

    public void k0(View view) {
        if (this.A) {
            if (!this.B) {
                int size = this.x.size();
                Animator[] animatorArr = (Animator[]) this.x.toArray(this.y);
                this.y = L;
                for (int i2 = size - 1; i2 >= 0; i2--) {
                    Animator animator = animatorArr[i2];
                    animatorArr[i2] = null;
                    animator.resume();
                }
                this.y = animatorArr;
                d0(i.e, false);
            }
            this.A = false;
        }
    }

    void l(x xVar) {
    }

    public abstract void m(x xVar);

    void n(ViewGroup viewGroup, boolean z) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        androidx.collection.a<String, String> aVar;
        o(z);
        if ((this.e.size() > 0 || this.f.size() > 0) && (((arrayList = this.g) == null || arrayList.isEmpty()) && ((arrayList2 = this.h) == null || arrayList2.isEmpty()))) {
            for (int i2 = 0; i2 < this.e.size(); i2++) {
                View viewFindViewById = viewGroup.findViewById(this.e.get(i2).intValue());
                if (viewFindViewById != null) {
                    x xVar = new x(viewFindViewById);
                    if (z) {
                        m(xVar);
                    } else {
                        j(xVar);
                    }
                    xVar.c.add(this);
                    l(xVar);
                    if (z) {
                        g(this.p, viewFindViewById, xVar);
                    } else {
                        g(this.q, viewFindViewById, xVar);
                    }
                }
            }
            for (int i3 = 0; i3 < this.f.size(); i3++) {
                View view = this.f.get(i3);
                x xVar2 = new x(view);
                if (z) {
                    m(xVar2);
                } else {
                    j(xVar2);
                }
                xVar2.c.add(this);
                l(xVar2);
                if (z) {
                    g(this.p, view, xVar2);
                } else {
                    g(this.q, view, xVar2);
                }
            }
        } else {
            k(viewGroup, z);
        }
        if (z || (aVar = this.G) == null) {
            return;
        }
        int size = aVar.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i4 = 0; i4 < size; i4++) {
            arrayList3.add((View) this.p.d.remove((String) this.G.i(i4)));
        }
        for (int i5 = 0; i5 < size; i5++) {
            View view2 = (View) arrayList3.get(i5);
            if (view2 != null) {
                this.p.d.put((String) this.G.m(i5), view2);
            }
        }
    }

    protected void n0() {
        v0();
        androidx.collection.a<Animator, d> aVarG = G();
        for (Animator animator : this.E) {
            if (aVarG.containsKey(animator)) {
                v0();
                m0(animator, aVarG);
            }
        }
        this.E.clear();
        u();
    }

    void o(boolean z) {
        if (z) {
            this.p.a.clear();
            this.p.b.clear();
            this.p.c.a();
        } else {
            this.q.a.clear();
            this.q.b.clear();
            this.q.c.a();
        }
    }

    void o0(long j, long j2) {
        long jM = M();
        int i2 = 0;
        boolean z = j < j2;
        if ((j2 < 0 && j >= 0) || (j2 > jM && j <= jM)) {
            this.B = false;
            d0(i.a, z);
        }
        int size = this.x.size();
        Animator[] animatorArr = (Animator[]) this.x.toArray(this.y);
        this.y = L;
        while (i2 < size) {
            Animator animator = animatorArr[i2];
            animatorArr[i2] = null;
            f.b(animator, Math.min(Math.max(0L, j), f.a(animator)));
            i2++;
            jM = jM;
        }
        long j3 = jM;
        this.y = animatorArr;
        if ((j <= j3 || j2 > j3) && (j >= 0 || j2 < 0)) {
            return;
        }
        if (j > j3) {
            this.B = true;
        }
        d0(i.b, z);
    }

    @Override // 
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public k clone() {
        try {
            k kVar = (k) super.clone();
            kVar.E = new ArrayList<>();
            kVar.p = new y();
            kVar.q = new y();
            kVar.t = null;
            kVar.u = null;
            kVar.J = null;
            kVar.C = this;
            kVar.D = null;
            return kVar;
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    public k p0(long j) {
        this.c = j;
        return this;
    }

    public void q0(e eVar) {
        this.F = eVar;
    }

    public Animator r(ViewGroup viewGroup, x xVar, x xVar2) {
        return null;
    }

    public k r0(TimeInterpolator timeInterpolator) {
        this.d = timeInterpolator;
        return this;
    }

    void s(ViewGroup viewGroup, y yVar, y yVar2, ArrayList<x> arrayList, ArrayList<x> arrayList2) {
        View view;
        x xVar;
        Object obj;
        Animator animator;
        k kVar = this;
        androidx.collection.a<Animator, d> aVarG = G();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z = kVar.E().J != null;
        for (int i2 = 0; i2 < size; i2++) {
            x xVar2 = arrayList.get(i2);
            x xVar3 = arrayList2.get(i2);
            if (xVar2 != null && !xVar2.c.contains(kVar)) {
                xVar2 = null;
            }
            if (xVar3 != null && !xVar3.c.contains(kVar)) {
                xVar3 = null;
            }
            if ((xVar2 != null || xVar3 != null) && (xVar2 == null || xVar3 == null || kVar.R(xVar2, xVar3))) {
                Animator animatorR = kVar.r(viewGroup, xVar2, xVar3);
                if (animatorR != null) {
                    if (xVar3 != null) {
                        view = xVar3.b;
                        String[] strArrN = kVar.N();
                        if (strArrN != null && strArrN.length > 0) {
                            xVar = new x(view);
                            x xVar4 = (x) yVar2.a.get(view);
                            if (xVar4 != null) {
                                int i3 = 0;
                                while (i3 < strArrN.length) {
                                    Map<String, Object> map = xVar.a;
                                    String[] strArr = strArrN;
                                    String str = strArr[i3];
                                    map.put(str, xVar4.a.get(str));
                                    i3++;
                                    strArrN = strArr;
                                    animatorR = animatorR;
                                }
                            }
                            Animator animator2 = animatorR;
                            int size2 = aVarG.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size2) {
                                    animator = animator2;
                                    break;
                                }
                                d dVar = (d) aVarG.get((Animator) aVarG.i(i4));
                                if (dVar.c != null && dVar.a == view && dVar.b.equals(z()) && dVar.c.equals(xVar)) {
                                    animator = null;
                                    break;
                                }
                                i4++;
                            }
                        } else {
                            animator = animatorR;
                            xVar = null;
                        }
                        animatorR = animator;
                    } else {
                        view = xVar2.b;
                        xVar = null;
                    }
                    View view2 = view;
                    if (animatorR != null) {
                        Animator animator3 = animatorR;
                        kVar = this;
                        d dVar2 = new d(view2, z(), kVar, viewGroup.getWindowId(), xVar, animator3);
                        if (z) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.play(animator3);
                            obj = animatorSet;
                        } else {
                            obj = animator3;
                        }
                        aVarG.put(obj, dVar2);
                        kVar.E.add((Animator) obj);
                    } else {
                        kVar = this;
                    }
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i5 = 0; i5 < sparseIntArray.size(); i5++) {
                d dVar3 = (d) aVarG.get(kVar.E.get(sparseIntArray.keyAt(i5)));
                dVar3.f.setStartDelay((((long) sparseIntArray.valueAt(i5)) - Long.MAX_VALUE) + dVar3.f.getStartDelay());
            }
        }
    }

    public void s0(androidx.transition.g gVar) {
        if (gVar == null) {
            this.H = N;
        } else {
            this.H = gVar;
        }
    }

    u t() {
        g gVar = new g();
        this.J = gVar;
        c(gVar);
        return this.J;
    }

    public void t0(t tVar) {
    }

    public String toString() {
        return w0("");
    }

    protected void u() {
        int i2 = this.z - 1;
        this.z = i2;
        if (i2 == 0) {
            d0(i.b, false);
            for (int i3 = 0; i3 < this.p.c.n(); i3++) {
                View view = (View) this.p.c.o(i3);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i4 = 0; i4 < this.q.c.n(); i4++) {
                View view2 = (View) this.q.c.o(i4);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.B = true;
        }
    }

    public k u0(long j) {
        this.b = j;
        return this;
    }

    public long v() {
        return this.c;
    }

    protected void v0() {
        if (this.z == 0) {
            d0(i.a, false);
            this.B = false;
        }
        this.z++;
    }

    public e w() {
        return this.F;
    }

    String w0(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.c != -1) {
            sb.append("dur(");
            sb.append(this.c);
            sb.append(") ");
        }
        if (this.b != -1) {
            sb.append("dly(");
            sb.append(this.b);
            sb.append(") ");
        }
        if (this.d != null) {
            sb.append("interp(");
            sb.append(this.d);
            sb.append(") ");
        }
        if (this.e.size() > 0 || this.f.size() > 0) {
            sb.append("tgts(");
            if (this.e.size() > 0) {
                for (int i2 = 0; i2 < this.e.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.e.get(i2));
                }
            }
            if (this.f.size() > 0) {
                for (int i3 = 0; i3 < this.f.size(); i3++) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.f.get(i3));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public TimeInterpolator x() {
        return this.d;
    }

    x y(View view, boolean z) {
        v vVar = this.r;
        if (vVar != null) {
            return vVar.y(view, z);
        }
        ArrayList<x> arrayList = z ? this.t : this.u;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            }
            x xVar = arrayList.get(i2);
            if (xVar == null) {
                return null;
            }
            if (xVar.b == view) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            return (z ? this.u : this.t).get(i2);
        }
        return null;
    }

    public String z() {
        return this.a;
    }
}
