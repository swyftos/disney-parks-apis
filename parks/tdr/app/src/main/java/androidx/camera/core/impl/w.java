package androidx.camera.core.impl;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p098u.C1402x;
import p098u.O;
import p112x.AbstractC1447h;

/* JADX INFO: compiled from: SessionConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class w {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final List<Integer> f7538j = Arrays.asList(1, 5, 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<f> f7539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f7540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<CameraDevice.StateCallback> f7541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<CameraCaptureSession.StateCallback> f7542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<AbstractC1447h> f7543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f7544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i f7545g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f7546h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private InputConfiguration f7547i;

    /* JADX INFO: compiled from: SessionConfig.java */
    static class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        d f7553f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        InputConfiguration f7554g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        f f7556i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set<f> f7548a = new LinkedHashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i.a f7549b = new i.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final List<CameraDevice.StateCallback> f7550c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final List<CameraCaptureSession.StateCallback> f7551d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final List<AbstractC1447h> f7552e = new ArrayList();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f7555h = 0;

        a() {
        }
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public static class b extends a {
        public static b p(D<?> d5, Size size) {
            e eVarW = d5.W(null);
            if (eVarW != null) {
                b bVar = new b();
                eVarW.a(size, d5, bVar);
                return bVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + d5.u(d5.toString()));
        }

        public b a(Collection<AbstractC1447h> collection) {
            for (AbstractC1447h abstractC1447h : collection) {
                this.f7549b.c(abstractC1447h);
                if (!this.f7552e.contains(abstractC1447h)) {
                    this.f7552e.add(abstractC1447h);
                }
            }
            return this;
        }

        public b b(Collection<CameraDevice.StateCallback> collection) {
            Iterator<CameraDevice.StateCallback> it = collection.iterator();
            while (it.hasNext()) {
                f(it.next());
            }
            return this;
        }

        public b c(Collection<AbstractC1447h> collection) {
            this.f7549b.a(collection);
            return this;
        }

        public b d(List<CameraCaptureSession.StateCallback> list) {
            Iterator<CameraCaptureSession.StateCallback> it = list.iterator();
            while (it.hasNext()) {
                k(it.next());
            }
            return this;
        }

        public b e(AbstractC1447h abstractC1447h) {
            this.f7549b.c(abstractC1447h);
            if (!this.f7552e.contains(abstractC1447h)) {
                this.f7552e.add(abstractC1447h);
            }
            return this;
        }

        public b f(CameraDevice.StateCallback stateCallback) {
            if (this.f7550c.contains(stateCallback)) {
                return this;
            }
            this.f7550c.add(stateCallback);
            return this;
        }

        public b g(k kVar) {
            this.f7549b.e(kVar);
            return this;
        }

        public b h(DeferrableSurface deferrableSurface) {
            return i(deferrableSurface, C1402x.f20154d);
        }

        public b i(DeferrableSurface deferrableSurface, C1402x c1402x) {
            this.f7548a.add(f.a(deferrableSurface).b(c1402x).a());
            return this;
        }

        public b j(AbstractC1447h abstractC1447h) {
            this.f7549b.c(abstractC1447h);
            return this;
        }

        public b k(CameraCaptureSession.StateCallback stateCallback) {
            if (this.f7551d.contains(stateCallback)) {
                return this;
            }
            this.f7551d.add(stateCallback);
            return this;
        }

        public b l(DeferrableSurface deferrableSurface) {
            return m(deferrableSurface, C1402x.f20154d, null, -1);
        }

        public b m(DeferrableSurface deferrableSurface, C1402x c1402x, String str, int i5) {
            this.f7548a.add(f.a(deferrableSurface).d(str).b(c1402x).c(i5).a());
            this.f7549b.f(deferrableSurface);
            return this;
        }

        public b n(String str, Object obj) {
            this.f7549b.g(str, obj);
            return this;
        }

        public w o() {
            return new w(new ArrayList(this.f7548a), new ArrayList(this.f7550c), new ArrayList(this.f7551d), new ArrayList(this.f7552e), this.f7549b.h(), this.f7553f, this.f7554g, this.f7555h, this.f7556i);
        }

        public b q(d dVar) {
            this.f7553f = dVar;
            return this;
        }

        public b r(Range<Integer> range) {
            this.f7549b.p(range);
            return this;
        }

        public b s(k kVar) {
            this.f7549b.r(kVar);
            return this;
        }

        public b t(InputConfiguration inputConfiguration) {
            this.f7554g = inputConfiguration;
            return this;
        }

        public b u(DeferrableSurface deferrableSurface) {
            this.f7556i = f.a(deferrableSurface).a();
            return this;
        }

        public b v(int i5) {
            if (i5 != 0) {
                this.f7549b.t(i5);
            }
            return this;
        }

        public b w(int i5) {
            this.f7549b.u(i5);
            return this;
        }

        public b x(int i5) {
            if (i5 != 0) {
                this.f7549b.w(i5);
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public static final class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicBoolean f7557a = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f7558b;

        public c(d dVar) {
            this.f7558b = dVar;
        }

        @Override // androidx.camera.core.impl.w.d
        public void a(w wVar, g gVar) {
            if (this.f7557a.get()) {
                return;
            }
            this.f7558b.a(wVar, gVar);
        }

        public void b() {
            this.f7557a.set(true);
        }
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public interface d {
        void a(w wVar, g gVar);
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public interface e {
        void a(Size size, D<?> d5, b bVar);
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public static abstract class f {

        /* JADX INFO: compiled from: SessionConfig.java */
        public static abstract class a {
            public abstract f a();

            public abstract a b(C1402x c1402x);

            public abstract a c(int i5);

            public abstract a d(String str);

            public abstract a e(List<DeferrableSurface> list);

            public abstract a f(int i5);
        }

        public static a a(DeferrableSurface deferrableSurface) {
            return new C0802d.b().g(deferrableSurface).e(Collections.EMPTY_LIST).d(null).c(-1).f(-1).b(C1402x.f20154d);
        }

        public abstract C1402x b();

        public abstract int c();

        public abstract String d();

        public abstract List<DeferrableSurface> e();

        public abstract DeferrableSurface f();

        public abstract int g();
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public enum g {
        SESSION_ERROR_SURFACE_NEEDS_RESET,
        SESSION_ERROR_UNKNOWN
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public static final class h extends a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final E.f f7562j = new E.f();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f7563k = true;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f7564l = false;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private List<d> f7565m = new ArrayList();

        public static /* synthetic */ void a(h hVar, w wVar, g gVar) {
            Iterator<d> it = hVar.f7565m.iterator();
            while (it.hasNext()) {
                it.next().a(wVar, gVar);
            }
        }

        private List<DeferrableSurface> e() {
            ArrayList arrayList = new ArrayList();
            for (f fVar : this.f7548a) {
                arrayList.add(fVar.f());
                Iterator<DeferrableSurface> it = fVar.e().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
            return arrayList;
        }

        private void g(Range<Integer> range) {
            Range<Integer> range2 = x.f7566a;
            if (range.equals(range2)) {
                return;
            }
            if (this.f7549b.l().equals(range2)) {
                this.f7549b.p(range);
            } else {
                if (this.f7549b.l().equals(range)) {
                    return;
                }
                this.f7563k = false;
                O.a("ValidatingBuilder", "Different ExpectedFrameRateRange values");
            }
        }

        private void h(int i5) {
            if (i5 != 0) {
                this.f7549b.t(i5);
            }
        }

        private void i(int i5) {
            if (i5 != 0) {
                this.f7549b.w(i5);
            }
        }

        public void b(w wVar) {
            i iVarK = wVar.k();
            if (iVarK.k() != -1) {
                this.f7564l = true;
                this.f7549b.u(w.e(iVarK.k(), this.f7549b.n()));
            }
            g(iVarK.e());
            h(iVarK.h());
            i(iVarK.l());
            this.f7549b.b(wVar.k().j());
            this.f7550c.addAll(wVar.c());
            this.f7551d.addAll(wVar.l());
            this.f7549b.a(wVar.j());
            this.f7552e.addAll(wVar.n());
            if (wVar.d() != null) {
                this.f7565m.add(wVar.d());
            }
            if (wVar.g() != null) {
                this.f7554g = wVar.g();
            }
            this.f7548a.addAll(wVar.h());
            this.f7549b.m().addAll(iVarK.i());
            if (!e().containsAll(this.f7549b.m())) {
                O.a("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
                this.f7563k = false;
            }
            if (wVar.m() != this.f7555h && wVar.m() != 0 && this.f7555h != 0) {
                O.a("ValidatingBuilder", "Invalid configuration due to that two non-default session types are set");
                this.f7563k = false;
            } else if (wVar.m() != 0) {
                this.f7555h = wVar.m();
            }
            if (wVar.f7540b != null) {
                if (this.f7556i == wVar.f7540b || this.f7556i == null) {
                    this.f7556i = wVar.f7540b;
                } else {
                    O.a("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                    this.f7563k = false;
                }
            }
            this.f7549b.e(iVarK.g());
        }

        public w c() {
            if (!this.f7563k) {
                throw new IllegalArgumentException("Unsupported session configuration combination");
            }
            ArrayList arrayList = new ArrayList(this.f7548a);
            this.f7562j.c(arrayList);
            return new w(arrayList, new ArrayList(this.f7550c), new ArrayList(this.f7551d), new ArrayList(this.f7552e), this.f7549b.h(), !this.f7565m.isEmpty() ? new d() { // from class: x.p0
                @Override // androidx.camera.core.impl.w.d
                public final void a(w wVar, w.g gVar) {
                    w.h.a(this.f21257a, wVar, gVar);
                }
            } : null, this.f7554g, this.f7555h, this.f7556i);
        }

        public void d() {
            this.f7548a.clear();
            this.f7549b.i();
        }

        public boolean f() {
            return this.f7564l && this.f7563k;
        }
    }

    w(List<f> list, List<CameraDevice.StateCallback> list2, List<CameraCaptureSession.StateCallback> list3, List<AbstractC1447h> list4, i iVar, d dVar, InputConfiguration inputConfiguration, int i5, f fVar) {
        this.f7539a = list;
        this.f7541c = Collections.unmodifiableList(list2);
        this.f7542d = Collections.unmodifiableList(list3);
        this.f7543e = Collections.unmodifiableList(list4);
        this.f7544f = dVar;
        this.f7545g = iVar;
        this.f7547i = inputConfiguration;
        this.f7546h = i5;
        this.f7540b = fVar;
    }

    public static w b() {
        return new w(new ArrayList(), new ArrayList(0), new ArrayList(0), new ArrayList(0), new i.a().h(), null, null, 0, null);
    }

    public static int e(int i5, int i6) {
        List<Integer> list = f7538j;
        return list.indexOf(Integer.valueOf(i5)) >= list.indexOf(Integer.valueOf(i6)) ? i5 : i6;
    }

    public List<CameraDevice.StateCallback> c() {
        return this.f7541c;
    }

    public d d() {
        return this.f7544f;
    }

    public k f() {
        return this.f7545g.g();
    }

    public InputConfiguration g() {
        return this.f7547i;
    }

    public List<f> h() {
        return this.f7539a;
    }

    public f i() {
        return this.f7540b;
    }

    public List<AbstractC1447h> j() {
        return this.f7545g.c();
    }

    public i k() {
        return this.f7545g;
    }

    public List<CameraCaptureSession.StateCallback> l() {
        return this.f7542d;
    }

    public int m() {
        return this.f7546h;
    }

    public List<AbstractC1447h> n() {
        return this.f7543e;
    }

    public List<DeferrableSurface> o() {
        ArrayList arrayList = new ArrayList();
        for (f fVar : this.f7539a) {
            arrayList.add(fVar.f());
            Iterator<DeferrableSurface> it = fVar.e().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public int p() {
        return this.f7545g.k();
    }
}
