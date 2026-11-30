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
import androidx.core.view.r0;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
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
            k.this.t();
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

    class g extends r implements u, n5.e.r {
        private boolean d;
        private boolean e;
        private n5.i f;
        private Runnable i;
        private long a = -1;
        private ArrayList<x4.b<u>> b = null;
        private ArrayList<x4.b<u>> c = null;
        private x4.b<u>[] g = null;
        private final z h = new z();

        g() {
        }

        public static /* synthetic */ void l(g gVar, n5.e eVar, boolean z, float f, float f2) {
            if (z) {
                gVar.getClass();
                return;
            }
            if (f >= 1.0f) {
                k.this.Y(i.b, false);
                return;
            }
            long durationMillis = gVar.getDurationMillis();
            k kVarU0 = ((v) k.this).u0(0);
            k kVar = kVarU0.C;
            kVarU0.C = null;
            k.this.h0(-1L, gVar.a);
            k.this.h0(durationMillis, -1L);
            gVar.a = durationMillis;
            Runnable runnable = gVar.i;
            if (runnable != null) {
                runnable.run();
            }
            k.this.E.clear();
            if (kVar != null) {
                kVar.Y(i.b, true);
            }
        }

        private void m() {
            ArrayList<x4.b<u>> arrayList = this.c;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            int size = this.c.size();
            if (this.g == null) {
                this.g = new x4.b[size];
            }
            x4.b<u>[] bVarArr = (x4.b[]) this.c.toArray(this.g);
            this.g = null;
            for (int i = 0; i < size; i++) {
                bVarArr[i].accept(this);
                bVarArr[i] = null;
            }
            this.g = bVarArr;
        }

        private void n() {
            if (this.f != null) {
                return;
            }
            this.h.a(AnimationUtils.currentAnimationTimeMillis(), this.a);
            this.f = new n5.i(new n5.g());
            n5.j jVar = new n5.j();
            jVar.f(1.0f);
            jVar.h(200.0f);
            this.f.y(jVar);
            this.f.n(this.a);
            this.f.c(this);
            this.f.o(this.h.b());
            this.f.j(getDurationMillis() + 1);
            this.f.k(-1.0f);
            this.f.l(4.0f);
            this.f.b(new n5.e.q() { // from class: androidx.transition.l
                public final void a(n5.e eVar, boolean z, float f, float f2) {
                    k.g.l(this.a, eVar, z, f, f2);
                }
            });
        }

        public void b(n5.e eVar, float f, float f2) {
            long jMax = Math.max(-1L, Math.min(getDurationMillis() + 1, Math.round(f)));
            k.this.h0(jMax, this.a);
            this.a = jMax;
            m();
        }

        @Override // androidx.transition.u
        public void c() {
            n();
            this.f.t(getDurationMillis() + 1);
        }

        @Override // androidx.transition.u
        public void f(long j) {
            if (this.f != null) {
                throw new IllegalStateException("setCurrentPlayTimeMillis() called after animation has been started");
            }
            if (j == this.a || !isReady()) {
                return;
            }
            if (!this.e) {
                if (j != 0 || this.a <= 0) {
                    long durationMillis = getDurationMillis();
                    if (j == durationMillis && this.a < durationMillis) {
                        j = 1 + durationMillis;
                    }
                } else {
                    j = -1;
                }
                long j2 = this.a;
                if (j != j2) {
                    k.this.h0(j, j2);
                    this.a = j;
                }
            }
            m();
            this.h.a(AnimationUtils.currentAnimationTimeMillis(), j);
        }

        @Override // androidx.transition.u
        public long getDurationMillis() {
            return k.this.J();
        }

        @Override // androidx.transition.u
        public void i(Runnable runnable) {
            this.i = runnable;
            n();
            this.f.t(0.0f);
        }

        @Override // androidx.transition.u
        public boolean isReady() {
            return this.d;
        }

        @Override // androidx.transition.r, androidx.transition.k.h
        public void j(k kVar) {
            this.e = true;
        }

        void o() {
            long j = getDurationMillis() == 0 ? 1L : 0L;
            k.this.h0(j, this.a);
            this.a = j;
        }

        public void p() {
            this.d = true;
            ArrayList<x4.b<u>> arrayList = this.b;
            if (arrayList != null) {
                this.b = null;
                for (int i = 0; i < arrayList.size(); i++) {
                    arrayList.get(i).accept(this);
                }
            }
            m();
        }
    }

    public interface h {
        void a(k kVar);

        void d(k kVar);

        void e(k kVar);

        default void g(k kVar, boolean z) {
            h(kVar);
        }

        void h(k kVar);

        void j(k kVar);

        default void k(k kVar, boolean z) {
            d(kVar);
        }
    }

    interface i {
        public static final i a = new i() { // from class: androidx.transition.m
            @Override // androidx.transition.k.i
            public final void d(k.h hVar, k kVar, boolean z) {
                hVar.k(kVar, z);
            }
        };
        public static final i b = new i() { // from class: androidx.transition.n
            @Override // androidx.transition.k.i
            public final void d(k.h hVar, k kVar, boolean z) {
                hVar.g(kVar, z);
            }
        };
        public static final i c = new i() { // from class: androidx.transition.o
            @Override // androidx.transition.k.i
            public final void d(k.h hVar, k kVar, boolean z) {
                hVar.j(kVar);
            }
        };
        public static final i d = new i() { // from class: androidx.transition.p
            @Override // androidx.transition.k.i
            public final void d(k.h hVar, k kVar, boolean z) {
                hVar.e(kVar);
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

    private static androidx.collection.a<Animator, d> C() {
        androidx.collection.a<Animator, d> aVar = O.get();
        if (aVar != null) {
            return aVar;
        }
        androidx.collection.a<Animator, d> aVar2 = new androidx.collection.a<>();
        O.set(aVar2);
        return aVar2;
    }

    private static boolean R(x xVar, x xVar2, String str) {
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

    private void S(androidx.collection.a<View, x> aVar, androidx.collection.a<View, x> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            View viewValueAt = sparseArray.valueAt(i2);
            if (viewValueAt != null && Q(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i2))) != null && Q(view)) {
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

    private void T(androidx.collection.a<View, x> aVar, androidx.collection.a<View, x> aVar2) {
        x xVar;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View view = (View) aVar.i(size);
            if (view != null && Q(view) && (xVar = (x) aVar2.remove(view)) != null && Q(xVar.b)) {
                this.t.add((x) aVar.k(size));
                this.u.add(xVar);
            }
        }
    }

    private void U(androidx.collection.a<View, x> aVar, androidx.collection.a<View, x> aVar2, androidx.collection.b0<View> b0Var, androidx.collection.b0<View> b0Var2) {
        View view;
        int iM = b0Var.m();
        for (int i2 = 0; i2 < iM; i2++) {
            View view2 = (View) b0Var.n(i2);
            if (view2 != null && Q(view2) && (view = (View) b0Var2.d(b0Var.g(i2))) != null && Q(view)) {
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

    private void V(androidx.collection.a<View, x> aVar, androidx.collection.a<View, x> aVar2, androidx.collection.a<String, View> aVar3, androidx.collection.a<String, View> aVar4) {
        View view;
        int size = aVar3.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view2 = (View) aVar3.m(i2);
            if (view2 != null && Q(view2) && (view = (View) aVar4.get(aVar3.i(i2))) != null && Q(view)) {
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

    private void W(y yVar, y yVar2) {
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
                T(aVar, aVar2);
            } else if (i3 == 2) {
                V(aVar, aVar2, yVar.d, yVar2.d);
            } else if (i3 == 3) {
                S(aVar, aVar2, yVar.b, yVar2.b);
            } else if (i3 == 4) {
                U(aVar, aVar2, yVar.c, yVar2.c);
            }
            i2++;
        }
    }

    private void X(k kVar, i iVar, boolean z) {
        k kVar2 = this.C;
        if (kVar2 != null) {
            kVar2.X(kVar, iVar, z);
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
            if (Q(xVar.b)) {
                this.t.add(xVar);
                this.u.add(null);
            }
        }
        for (int i3 = 0; i3 < aVar2.size(); i3++) {
            x xVar2 = (x) aVar2.m(i3);
            if (Q(xVar2.b)) {
                this.u.add(xVar2);
                this.t.add(null);
            }
        }
    }

    private static void f(y yVar, View view, x xVar) {
        yVar.a.put(view, xVar);
        int id = view.getId();
        if (id >= 0) {
            if (yVar.b.indexOfKey(id) >= 0) {
                yVar.b.put(id, null);
            } else {
                yVar.b.put(id, view);
            }
        }
        String strI = r0.I(view);
        if (strI != null) {
            if (yVar.d.containsKey(strI)) {
                yVar.d.put(strI, (Object) null);
            } else {
                yVar.d.put(strI, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (yVar.c.e(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    yVar.c.h(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) yVar.c.d(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    yVar.c.h(itemIdAtPosition, (Object) null);
                }
            }
        }
    }

    private void f0(Animator animator, androidx.collection.a<Animator, d> aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            g(animator);
        }
    }

    private void i(View view, boolean z) {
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
                        k(xVar);
                    } else {
                        h(xVar);
                    }
                    xVar.c.add(this);
                    j(xVar);
                    if (z) {
                        f(this.p, view, xVar);
                    } else {
                        f(this.q, view, xVar);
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
                                i(viewGroup.getChildAt(i4), z);
                            }
                        }
                    }
                }
            }
        }
    }

    public t A() {
        return null;
    }

    public final k B() {
        v vVar = this.r;
        return vVar != null ? vVar.B() : this;
    }

    public long D() {
        return this.b;
    }

    public List<Integer> E() {
        return this.e;
    }

    public List<String> F() {
        return this.g;
    }

    public List<Class<?>> G() {
        return this.h;
    }

    public List<View> I() {
        return this.f;
    }

    final long J() {
        return this.I;
    }

    public String[] L() {
        return null;
    }

    public x M(View view, boolean z) {
        v vVar = this.r;
        if (vVar != null) {
            return vVar.M(view, z);
        }
        return (x) (z ? this.p : this.q).a.get(view);
    }

    boolean N() {
        return !this.x.isEmpty();
    }

    public boolean O() {
        return false;
    }

    public boolean P(x xVar, x xVar2) {
        if (xVar != null && xVar2 != null) {
            String[] strArrL = L();
            if (strArrL != null) {
                for (String str : strArrL) {
                    if (R(xVar, xVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator<String> it = xVar.a.keySet().iterator();
                while (it.hasNext()) {
                    if (R(xVar, xVar2, it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    boolean Q(View view) {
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
        if (this.l != null && r0.I(view) != null && this.l.contains(r0.I(view))) {
            return false;
        }
        if ((this.e.size() == 0 && this.f.size() == 0 && (((arrayList = this.h) == null || arrayList.isEmpty()) && ((arrayList2 = this.g) == null || arrayList2.isEmpty()))) || this.e.contains(Integer.valueOf(id)) || this.f.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.g;
        if (arrayList6 != null && arrayList6.contains(r0.I(view))) {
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

    void Y(i iVar, boolean z) {
        X(this, iVar, z);
    }

    public void Z(View view) {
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
        Y(i.d, false);
        this.A = true;
    }

    void a0(ViewGroup viewGroup) {
        d dVar;
        this.t = new ArrayList<>();
        this.u = new ArrayList<>();
        W(this.p, this.q);
        androidx.collection.a<Animator, d> aVarC = C();
        int size = aVarC.size();
        WindowId windowId = viewGroup.getWindowId();
        for (int i2 = size - 1; i2 >= 0; i2--) {
            Animator animator = (Animator) aVarC.i(i2);
            if (animator != null && (dVar = (d) aVarC.get(animator)) != null && dVar.a != null && windowId.equals(dVar.d)) {
                x xVar = dVar.c;
                View view = dVar.a;
                x xVarM = M(view, true);
                x xVarX = x(view, true);
                if (xVarM == null && xVarX == null) {
                    xVarX = (x) this.q.a.get(view);
                }
                if ((xVarM != null || xVarX != null) && dVar.e.P(xVar, xVarX)) {
                    k kVar = dVar.e;
                    if (kVar.B().J != null) {
                        animator.cancel();
                        kVar.x.remove(animator);
                        aVarC.remove(animator);
                        if (kVar.x.size() == 0) {
                            kVar.Y(i.c, false);
                            if (!kVar.B) {
                                kVar.B = true;
                                kVar.Y(i.b, false);
                            }
                        }
                    } else if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        aVarC.remove(animator);
                    }
                }
            }
        }
        r(viewGroup, this.p, this.q, this.t, this.u);
        if (this.J == null) {
            g0();
        } else if (Build.VERSION.SDK_INT >= 34) {
            b0();
            this.J.o();
            this.J.p();
        }
    }

    void b0() {
        androidx.collection.a<Animator, d> aVarC = C();
        this.I = 0L;
        for (int i2 = 0; i2 < this.E.size(); i2++) {
            Animator animator = this.E.get(i2);
            d dVar = (d) aVarC.get(animator);
            if (animator != null && dVar != null) {
                if (u() >= 0) {
                    dVar.f.setDuration(u());
                }
                if (D() >= 0) {
                    dVar.f.setStartDelay(D() + dVar.f.getStartDelay());
                }
                if (w() != null) {
                    dVar.f.setInterpolator(w());
                }
                this.x.add(animator);
                this.I = Math.max(this.I, f.a(animator));
            }
        }
        this.E.clear();
    }

    public k c(h hVar) {
        if (this.D == null) {
            this.D = new ArrayList<>();
        }
        this.D.add(hVar);
        return this;
    }

    public k c0(h hVar) {
        k kVar;
        ArrayList<h> arrayList = this.D;
        if (arrayList != null) {
            if (!arrayList.remove(hVar) && (kVar = this.C) != null) {
                kVar.c0(hVar);
            }
            if (this.D.size() == 0) {
                this.D = null;
            }
        }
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
        Y(i.c, false);
    }

    public k d(View view) {
        this.f.add(view);
        return this;
    }

    public k d0(View view) {
        this.f.remove(view);
        return this;
    }

    public void e0(View view) {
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
                Y(i.e, false);
            }
            this.A = false;
        }
    }

    protected void g(Animator animator) {
        if (animator == null) {
            t();
            return;
        }
        if (u() >= 0) {
            animator.setDuration(u());
        }
        if (D() >= 0) {
            animator.setStartDelay(D() + animator.getStartDelay());
        }
        if (w() != null) {
            animator.setInterpolator(w());
        }
        animator.addListener(new c());
        animator.start();
    }

    protected void g0() {
        o0();
        androidx.collection.a<Animator, d> aVarC = C();
        for (Animator animator : this.E) {
            if (aVarC.containsKey(animator)) {
                o0();
                f0(animator, aVarC);
            }
        }
        this.E.clear();
        t();
    }

    public abstract void h(x xVar);

    void h0(long j, long j2) {
        long J = J();
        int i2 = 0;
        boolean z = j < j2;
        if ((j2 < 0 && j >= 0) || (j2 > J && j <= J)) {
            this.B = false;
            Y(i.a, z);
        }
        int size = this.x.size();
        Animator[] animatorArr = (Animator[]) this.x.toArray(this.y);
        this.y = L;
        while (i2 < size) {
            Animator animator = animatorArr[i2];
            animatorArr[i2] = null;
            f.b(animator, Math.min(Math.max(0L, j), f.a(animator)));
            i2++;
            J = J;
        }
        long j3 = J;
        this.y = animatorArr;
        if ((j <= j3 || j2 > j3) && (j >= 0 || j2 < 0)) {
            return;
        }
        if (j > j3) {
            this.B = true;
        }
        Y(i.b, z);
    }

    public k i0(long j) {
        this.c = j;
        return this;
    }

    void j(x xVar) {
    }

    public void j0(e eVar) {
        this.F = eVar;
    }

    public abstract void k(x xVar);

    public k k0(TimeInterpolator timeInterpolator) {
        this.d = timeInterpolator;
        return this;
    }

    public void l0(androidx.transition.g gVar) {
        if (gVar == null) {
            this.H = N;
        } else {
            this.H = gVar;
        }
    }

    void m(ViewGroup viewGroup, boolean z) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        androidx.collection.a<String, String> aVar;
        n(z);
        if ((this.e.size() > 0 || this.f.size() > 0) && (((arrayList = this.g) == null || arrayList.isEmpty()) && ((arrayList2 = this.h) == null || arrayList2.isEmpty()))) {
            for (int i2 = 0; i2 < this.e.size(); i2++) {
                View viewFindViewById = viewGroup.findViewById(this.e.get(i2).intValue());
                if (viewFindViewById != null) {
                    x xVar = new x(viewFindViewById);
                    if (z) {
                        k(xVar);
                    } else {
                        h(xVar);
                    }
                    xVar.c.add(this);
                    j(xVar);
                    if (z) {
                        f(this.p, viewFindViewById, xVar);
                    } else {
                        f(this.q, viewFindViewById, xVar);
                    }
                }
            }
            for (int i3 = 0; i3 < this.f.size(); i3++) {
                View view = this.f.get(i3);
                x xVar2 = new x(view);
                if (z) {
                    k(xVar2);
                } else {
                    h(xVar2);
                }
                xVar2.c.add(this);
                j(xVar2);
                if (z) {
                    f(this.p, view, xVar2);
                } else {
                    f(this.q, view, xVar2);
                }
            }
        } else {
            i(viewGroup, z);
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

    public void m0(t tVar) {
    }

    void n(boolean z) {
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

    public k n0(long j) {
        this.b = j;
        return this;
    }

    @Override // 
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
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

    protected void o0() {
        if (this.z == 0) {
            Y(i.a, false);
            this.B = false;
        }
        this.z++;
    }

    public Animator p(ViewGroup viewGroup, x xVar, x xVar2) {
        return null;
    }

    String p0(String str) {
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

    void r(ViewGroup viewGroup, y yVar, y yVar2, ArrayList<x> arrayList, ArrayList<x> arrayList2) {
        View view;
        x xVar;
        Object obj;
        Animator animator;
        k kVar = this;
        androidx.collection.a<Animator, d> aVarC = C();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z = kVar.B().J != null;
        for (int i2 = 0; i2 < size; i2++) {
            x xVar2 = arrayList.get(i2);
            x xVar3 = arrayList2.get(i2);
            if (xVar2 != null && !xVar2.c.contains(kVar)) {
                xVar2 = null;
            }
            if (xVar3 != null && !xVar3.c.contains(kVar)) {
                xVar3 = null;
            }
            if ((xVar2 != null || xVar3 != null) && (xVar2 == null || xVar3 == null || kVar.P(xVar2, xVar3))) {
                Animator animatorP = kVar.p(viewGroup, xVar2, xVar3);
                if (animatorP != null) {
                    if (xVar3 != null) {
                        view = xVar3.b;
                        String[] strArrL = kVar.L();
                        if (strArrL != null && strArrL.length > 0) {
                            xVar = new x(view);
                            x xVar4 = (x) yVar2.a.get(view);
                            if (xVar4 != null) {
                                int i3 = 0;
                                while (i3 < strArrL.length) {
                                    Map<String, Object> map = xVar.a;
                                    String[] strArr = strArrL;
                                    String str = strArr[i3];
                                    map.put(str, xVar4.a.get(str));
                                    i3++;
                                    strArrL = strArr;
                                    animatorP = animatorP;
                                }
                            }
                            Animator animator2 = animatorP;
                            int size2 = aVarC.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size2) {
                                    animator = animator2;
                                    break;
                                }
                                d dVar = (d) aVarC.get((Animator) aVarC.i(i4));
                                if (dVar.c != null && dVar.a == view && dVar.b.equals(y()) && dVar.c.equals(xVar)) {
                                    animator = null;
                                    break;
                                }
                                i4++;
                            }
                        } else {
                            animator = animatorP;
                            xVar = null;
                        }
                        animatorP = animator;
                    } else {
                        view = xVar2.b;
                        xVar = null;
                    }
                    View view2 = view;
                    if (animatorP != null) {
                        Animator animator3 = animatorP;
                        kVar = this;
                        d dVar2 = new d(view2, y(), kVar, viewGroup.getWindowId(), xVar, animator3);
                        if (z) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.play(animator3);
                            obj = animatorSet;
                        } else {
                            obj = animator3;
                        }
                        aVarC.put(obj, dVar2);
                        kVar.E.add((Animator) obj);
                    } else {
                        kVar = this;
                    }
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i5 = 0; i5 < sparseIntArray.size(); i5++) {
                d dVar3 = (d) aVarC.get(kVar.E.get(sparseIntArray.keyAt(i5)));
                dVar3.f.setStartDelay((((long) sparseIntArray.valueAt(i5)) - Long.MAX_VALUE) + dVar3.f.getStartDelay());
            }
        }
    }

    u s() {
        g gVar = new g();
        this.J = gVar;
        c(gVar);
        return this.J;
    }

    protected void t() {
        int i2 = this.z - 1;
        this.z = i2;
        if (i2 == 0) {
            Y(i.b, false);
            for (int i3 = 0; i3 < this.p.c.m(); i3++) {
                View view = (View) this.p.c.n(i3);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i4 = 0; i4 < this.q.c.m(); i4++) {
                View view2 = (View) this.q.c.n(i4);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.B = true;
        }
    }

    public String toString() {
        return p0(ResidentOffersDataFactory.EMPTY_STRING);
    }

    public long u() {
        return this.c;
    }

    public e v() {
        return this.F;
    }

    public TimeInterpolator w() {
        return this.d;
    }

    x x(View view, boolean z) {
        v vVar = this.r;
        if (vVar != null) {
            return vVar.x(view, z);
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

    public String y() {
        return this.a;
    }

    public androidx.transition.g z() {
        return this.H;
    }
}
