package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p098u.O;

/* JADX INFO: compiled from: UseCaseAttachState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, b> f7376b = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: UseCaseAttachState.java */
    interface a {
        boolean a(b bVar);
    }

    /* JADX INFO: compiled from: UseCaseAttachState.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w f7377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final D<?> f7378b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final x f7379c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<E.b> f7380d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f7381e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f7382f = false;

        b(w wVar, D<?> d5, x xVar, List<E.b> list) {
            this.f7377a = wVar;
            this.f7378b = d5;
            this.f7379c = xVar;
            this.f7380d = list;
        }

        boolean a() {
            return this.f7382f;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean b() {
            return this.f7381e;
        }

        public List<E.b> c() {
            return this.f7380d;
        }

        public w d() {
            return this.f7377a;
        }

        public x e() {
            return this.f7379c;
        }

        public D<?> f() {
            return this.f7378b;
        }

        void g(boolean z4) {
            this.f7382f = z4;
        }

        void h(boolean z4) {
            this.f7381e = z4;
        }

        public String toString() {
            return "UseCaseAttachInfo{mSessionConfig=" + this.f7377a + ", mUseCaseConfig=" + this.f7378b + ", mStreamSpec=" + this.f7379c + ", mCaptureTypes=" + this.f7380d + ", mAttached=" + this.f7381e + ", mActive=" + this.f7382f + '}';
        }
    }

    public C(String str) {
        this.f7375a = str;
    }

    public static /* synthetic */ boolean a(b bVar) {
        return bVar.a() && bVar.b();
    }

    private b k(String str, w wVar, D<?> d5, x xVar, List<E.b> list) {
        b bVar = this.f7376b.get(str);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(wVar, d5, xVar, list);
        this.f7376b.put(str, bVar2);
        return bVar2;
    }

    private Collection<w> l(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f7376b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue().d());
            }
        }
        return arrayList;
    }

    private Collection<D<?>> m(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f7376b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue().f());
            }
        }
        return arrayList;
    }

    private Collection<b> n(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f7376b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue());
            }
        }
        return arrayList;
    }

    public w.h e() {
        w.h hVar = new w.h();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f7376b.entrySet()) {
            b value = entry.getValue();
            if (value.a() && value.b()) {
                String key = entry.getKey();
                hVar.b(value.d());
                arrayList.add(key);
            }
        }
        O.a("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + this.f7375a);
        return hVar;
    }

    public Collection<w> f() {
        return Collections.unmodifiableCollection(l(new a() { // from class: androidx.camera.core.impl.A
            @Override // androidx.camera.core.impl.C.a
            public final boolean a(C.b bVar) {
                return C.a(bVar);
            }
        }));
    }

    public w.h g() {
        w.h hVar = new w.h();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f7376b.entrySet()) {
            b value = entry.getValue();
            if (value.b()) {
                hVar.b(value.d());
                arrayList.add(entry.getKey());
            }
        }
        O.a("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + this.f7375a);
        return hVar;
    }

    public Collection<w> h() {
        return Collections.unmodifiableCollection(l(new a() { // from class: androidx.camera.core.impl.y
            @Override // androidx.camera.core.impl.C.a
            public final boolean a(C.b bVar) {
                return bVar.b();
            }
        }));
    }

    public Collection<D<?>> i() {
        return Collections.unmodifiableCollection(m(new a() { // from class: androidx.camera.core.impl.z
            @Override // androidx.camera.core.impl.C.a
            public final boolean a(C.b bVar) {
                return bVar.b();
            }
        }));
    }

    public Collection<b> j() {
        return Collections.unmodifiableCollection(n(new a() { // from class: androidx.camera.core.impl.B
            @Override // androidx.camera.core.impl.C.a
            public final boolean a(C.b bVar) {
                return bVar.b();
            }
        }));
    }

    public boolean o(String str) {
        if (this.f7376b.containsKey(str)) {
            return this.f7376b.get(str).b();
        }
        return false;
    }

    public void p(String str) {
        this.f7376b.remove(str);
    }

    public void q(String str, w wVar, D<?> d5, x xVar, List<E.b> list) {
        k(str, wVar, d5, xVar, list).g(true);
    }

    public void r(String str, w wVar, D<?> d5, x xVar, List<E.b> list) {
        k(str, wVar, d5, xVar, list).h(true);
        u(str, wVar, d5, xVar, list);
    }

    public void s(String str) {
        if (this.f7376b.containsKey(str)) {
            b bVar = this.f7376b.get(str);
            bVar.h(false);
            if (bVar.a()) {
                return;
            }
            this.f7376b.remove(str);
        }
    }

    public void t(String str) {
        if (this.f7376b.containsKey(str)) {
            b bVar = this.f7376b.get(str);
            bVar.g(false);
            if (bVar.b()) {
                return;
            }
            this.f7376b.remove(str);
        }
    }

    public void u(String str, w wVar, D<?> d5, x xVar, List<E.b> list) {
        if (this.f7376b.containsKey(str)) {
            b bVar = new b(wVar, d5, xVar, list);
            b bVar2 = this.f7376b.get(str);
            bVar.h(bVar2.b());
            bVar.g(bVar2.a());
            this.f7376b.put(str, bVar);
        }
    }
}
