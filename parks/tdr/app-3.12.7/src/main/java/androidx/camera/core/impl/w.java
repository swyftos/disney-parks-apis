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
import p261u.C5151x;
import p261u.O;
import p300x.AbstractC5660h;

/* JADX INFO: compiled from: SessionConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class w {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final List<Integer> f16890j = Arrays.asList(1, 5, 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<f> f16891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f16892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<CameraDevice.StateCallback> f16893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<CameraCaptureSession.StateCallback> f16894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<AbstractC5660h> f16895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f16896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i f16897g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f16898h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private InputConfiguration f16899i;

    /* JADX INFO: compiled from: SessionConfig.java */
    static class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        d f16905f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        InputConfiguration f16906g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        f f16908i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set<f> f16900a = new LinkedHashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i.a f16901b = new i.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final List<CameraDevice.StateCallback> f16902c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final List<CameraCaptureSession.StateCallback> f16903d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final List<AbstractC5660h> f16904e = new ArrayList();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f16907h = 0;

        a() {
        }
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public static class b extends a {
        public static b p(D<?> d10, Size size) {
            e eVarW = d10.W(null);
            if (eVarW != null) {
                b bVar = new b();
                eVarW.a(size, d10, bVar);
                return bVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + d10.u(d10.toString()));
        }

        public b a(Collection<AbstractC5660h> collection) {
            for (AbstractC5660h abstractC5660h : collection) {
                this.f16901b.c(abstractC5660h);
                if (!this.f16904e.contains(abstractC5660h)) {
                    this.f16904e.add(abstractC5660h);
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

        public b c(Collection<AbstractC5660h> collection) {
            this.f16901b.a(collection);
            return this;
        }

        public b d(List<CameraCaptureSession.StateCallback> list) {
            Iterator<CameraCaptureSession.StateCallback> it = list.iterator();
            while (it.hasNext()) {
                k(it.next());
            }
            return this;
        }

        public b e(AbstractC5660h abstractC5660h) {
            this.f16901b.c(abstractC5660h);
            if (!this.f16904e.contains(abstractC5660h)) {
                this.f16904e.add(abstractC5660h);
            }
            return this;
        }

        public b f(CameraDevice.StateCallback stateCallback) {
            if (this.f16902c.contains(stateCallback)) {
                return this;
            }
            this.f16902c.add(stateCallback);
            return this;
        }

        public b g(k kVar) {
            this.f16901b.e(kVar);
            return this;
        }

        public b h(DeferrableSurface deferrableSurface) {
            return i(deferrableSurface, C5151x.f54835d);
        }

        public b i(DeferrableSurface deferrableSurface, C5151x c5151x) {
            this.f16900a.add(f.a(deferrableSurface).b(c5151x).a());
            return this;
        }

        public b j(AbstractC5660h abstractC5660h) {
            this.f16901b.c(abstractC5660h);
            return this;
        }

        public b k(CameraCaptureSession.StateCallback stateCallback) {
            if (this.f16903d.contains(stateCallback)) {
                return this;
            }
            this.f16903d.add(stateCallback);
            return this;
        }

        public b l(DeferrableSurface deferrableSurface) {
            return m(deferrableSurface, C5151x.f54835d, null, -1);
        }

        public b m(DeferrableSurface deferrableSurface, C5151x c5151x, String str, int i10) {
            this.f16900a.add(f.a(deferrableSurface).d(str).b(c5151x).c(i10).a());
            this.f16901b.f(deferrableSurface);
            return this;
        }

        public b n(String str, Object obj) {
            this.f16901b.g(str, obj);
            return this;
        }

        public w o() {
            return new w(new ArrayList(this.f16900a), new ArrayList(this.f16902c), new ArrayList(this.f16903d), new ArrayList(this.f16904e), this.f16901b.h(), this.f16905f, this.f16906g, this.f16907h, this.f16908i);
        }

        public b q(d dVar) {
            this.f16905f = dVar;
            return this;
        }

        public b r(Range<Integer> range) {
            this.f16901b.p(range);
            return this;
        }

        public b s(k kVar) {
            this.f16901b.r(kVar);
            return this;
        }

        public b t(InputConfiguration inputConfiguration) {
            this.f16906g = inputConfiguration;
            return this;
        }

        public b u(DeferrableSurface deferrableSurface) {
            this.f16908i = f.a(deferrableSurface).a();
            return this;
        }

        public b v(int i10) {
            if (i10 != 0) {
                this.f16901b.t(i10);
            }
            return this;
        }

        public b w(int i10) {
            this.f16901b.u(i10);
            return this;
        }

        public b x(int i10) {
            if (i10 != 0) {
                this.f16901b.w(i10);
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public static final class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicBoolean f16909a = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f16910b;

        public c(d dVar) {
            this.f16910b = dVar;
        }

        @Override // androidx.camera.core.impl.w.d
        public void a(w wVar, g gVar) {
            if (this.f16909a.get()) {
                return;
            }
            this.f16910b.a(wVar, gVar);
        }

        public void b() {
            this.f16909a.set(true);
        }
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public interface d {
        void a(w wVar, g gVar);
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public interface e {
        void a(Size size, D<?> d10, b bVar);
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public static abstract class f {

        /* JADX INFO: compiled from: SessionConfig.java */
        public static abstract class a {
            public abstract f a();

            public abstract a b(C5151x c5151x);

            public abstract a c(int i10);

            public abstract a d(String str);

            public abstract a e(List<DeferrableSurface> list);

            public abstract a f(int i10);
        }

        public static a a(DeferrableSurface deferrableSurface) {
            return new C2275d.b().g(deferrableSurface).e(Collections.EMPTY_LIST).d(null).c(-1).f(-1).b(C5151x.f54835d);
        }

        public abstract C5151x b();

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
        private final E.f f16914j = new E.f();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f16915k = true;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f16916l = false;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private List<d> f16917m = new ArrayList();

        public static /* synthetic */ void a(h hVar, w wVar, g gVar) {
            Iterator<d> it = hVar.f16917m.iterator();
            while (it.hasNext()) {
                it.next().a(wVar, gVar);
            }
        }

        private List<DeferrableSurface> e() {
            ArrayList arrayList = new ArrayList();
            for (f fVar : this.f16900a) {
                arrayList.add(fVar.f());
                Iterator<DeferrableSurface> it = fVar.e().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
            return arrayList;
        }

        private void g(Range<Integer> range) {
            Range<Integer> range2 = x.f16918a;
            if (range.equals(range2)) {
                return;
            }
            if (this.f16901b.l().equals(range2)) {
                this.f16901b.p(range);
            } else {
                if (this.f16901b.l().equals(range)) {
                    return;
                }
                this.f16915k = false;
                O.a("ValidatingBuilder", "Different ExpectedFrameRateRange values");
            }
        }

        private void h(int i10) {
            if (i10 != 0) {
                this.f16901b.t(i10);
            }
        }

        private void i(int i10) {
            if (i10 != 0) {
                this.f16901b.w(i10);
            }
        }

        public void b(w wVar) {
            i iVarK = wVar.k();
            if (iVarK.k() != -1) {
                this.f16916l = true;
                this.f16901b.u(w.e(iVarK.k(), this.f16901b.n()));
            }
            g(iVarK.e());
            h(iVarK.h());
            i(iVarK.l());
            this.f16901b.b(wVar.k().j());
            this.f16902c.addAll(wVar.c());
            this.f16903d.addAll(wVar.l());
            this.f16901b.a(wVar.j());
            this.f16904e.addAll(wVar.n());
            if (wVar.d() != null) {
                this.f16917m.add(wVar.d());
            }
            if (wVar.g() != null) {
                this.f16906g = wVar.g();
            }
            this.f16900a.addAll(wVar.h());
            this.f16901b.m().addAll(iVarK.i());
            if (!e().containsAll(this.f16901b.m())) {
                O.a("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
                this.f16915k = false;
            }
            if (wVar.m() != this.f16907h && wVar.m() != 0 && this.f16907h != 0) {
                O.a("ValidatingBuilder", "Invalid configuration due to that two non-default session types are set");
                this.f16915k = false;
            } else if (wVar.m() != 0) {
                this.f16907h = wVar.m();
            }
            if (wVar.f16892b != null) {
                if (this.f16908i == wVar.f16892b || this.f16908i == null) {
                    this.f16908i = wVar.f16892b;
                } else {
                    O.a("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                    this.f16915k = false;
                }
            }
            this.f16901b.e(iVarK.g());
        }

        public w c() {
            if (!this.f16915k) {
                throw new IllegalArgumentException("Unsupported session configuration combination");
            }
            ArrayList arrayList = new ArrayList(this.f16900a);
            this.f16914j.c(arrayList);
            return new w(arrayList, new ArrayList(this.f16902c), new ArrayList(this.f16903d), new ArrayList(this.f16904e), this.f16901b.h(), !this.f16917m.isEmpty() ? new d() { // from class: x.p0
                @Override // androidx.camera.core.impl.w.d
                public final void a(w wVar, w.g gVar) {
                    w.h.a(this.f60052a, wVar, gVar);
                }
            } : null, this.f16906g, this.f16907h, this.f16908i);
        }

        public void d() {
            this.f16900a.clear();
            this.f16901b.i();
        }

        public boolean f() {
            return this.f16916l && this.f16915k;
        }
    }

    w(List<f> list, List<CameraDevice.StateCallback> list2, List<CameraCaptureSession.StateCallback> list3, List<AbstractC5660h> list4, i iVar, d dVar, InputConfiguration inputConfiguration, int i10, f fVar) {
        this.f16891a = list;
        this.f16893c = Collections.unmodifiableList(list2);
        this.f16894d = Collections.unmodifiableList(list3);
        this.f16895e = Collections.unmodifiableList(list4);
        this.f16896f = dVar;
        this.f16897g = iVar;
        this.f16899i = inputConfiguration;
        this.f16898h = i10;
        this.f16892b = fVar;
    }

    public static w b() {
        return new w(new ArrayList(), new ArrayList(0), new ArrayList(0), new ArrayList(0), new i.a().h(), null, null, 0, null);
    }

    public static int e(int i10, int i11) {
        List<Integer> list = f16890j;
        return list.indexOf(Integer.valueOf(i10)) >= list.indexOf(Integer.valueOf(i11)) ? i10 : i11;
    }

    public List<CameraDevice.StateCallback> c() {
        return this.f16893c;
    }

    public d d() {
        return this.f16896f;
    }

    public k f() {
        return this.f16897g.g();
    }

    public InputConfiguration g() {
        return this.f16899i;
    }

    public List<f> h() {
        return this.f16891a;
    }

    public f i() {
        return this.f16892b;
    }

    public List<AbstractC5660h> j() {
        return this.f16897g.c();
    }

    public i k() {
        return this.f16897g;
    }

    public List<CameraCaptureSession.StateCallback> l() {
        return this.f16894d;
    }

    public int m() {
        return this.f16898h;
    }

    public List<AbstractC5660h> n() {
        return this.f16895e;
    }

    public List<DeferrableSurface> o() {
        ArrayList arrayList = new ArrayList();
        for (f fVar : this.f16891a) {
            arrayList.add(fVar.f());
            Iterator<DeferrableSurface> it = fVar.e().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public int p() {
        return this.f16897g.k();
    }
}
