package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p261u.O;

/* JADX INFO: compiled from: UseCaseAttachState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, b> f16728b = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: UseCaseAttachState.java */
    interface a {
        boolean a(b bVar);
    }

    /* JADX INFO: compiled from: UseCaseAttachState.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w f16729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final D<?> f16730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final x f16731c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<E.b> f16732d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f16733e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f16734f = false;

        b(w wVar, D<?> d10, x xVar, List<E.b> list) {
            this.f16729a = wVar;
            this.f16730b = d10;
            this.f16731c = xVar;
            this.f16732d = list;
        }

        boolean a() {
            return this.f16734f;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean b() {
            return this.f16733e;
        }

        public List<E.b> c() {
            return this.f16732d;
        }

        public w d() {
            return this.f16729a;
        }

        public x e() {
            return this.f16731c;
        }

        public D<?> f() {
            return this.f16730b;
        }

        void g(boolean z10) {
            this.f16734f = z10;
        }

        void h(boolean z10) {
            this.f16733e = z10;
        }

        public String toString() {
            return "UseCaseAttachInfo{mSessionConfig=" + this.f16729a + ", mUseCaseConfig=" + this.f16730b + ", mStreamSpec=" + this.f16731c + ", mCaptureTypes=" + this.f16732d + ", mAttached=" + this.f16733e + ", mActive=" + this.f16734f + '}';
        }
    }

    public C(String str) {
        this.f16727a = str;
    }

    public static /* synthetic */ boolean a(b bVar) {
        return bVar.a() && bVar.b();
    }

    private b k(String str, w wVar, D<?> d10, x xVar, List<E.b> list) {
        b bVar = this.f16728b.get(str);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(wVar, d10, xVar, list);
        this.f16728b.put(str, bVar2);
        return bVar2;
    }

    private Collection<w> l(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f16728b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue().d());
            }
        }
        return arrayList;
    }

    private Collection<D<?>> m(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f16728b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue().f());
            }
        }
        return arrayList;
    }

    private Collection<b> n(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f16728b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue());
            }
        }
        return arrayList;
    }

    public w.h e() {
        w.h hVar = new w.h();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f16728b.entrySet()) {
            b value = entry.getValue();
            if (value.a() && value.b()) {
                String key = entry.getKey();
                hVar.b(value.d());
                arrayList.add(key);
            }
        }
        O.a("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + this.f16727a);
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
        for (Map.Entry<String, b> entry : this.f16728b.entrySet()) {
            b value = entry.getValue();
            if (value.b()) {
                hVar.b(value.d());
                arrayList.add(entry.getKey());
            }
        }
        O.a("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + this.f16727a);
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
        if (this.f16728b.containsKey(str)) {
            return this.f16728b.get(str).b();
        }
        return false;
    }

    public void p(String str) {
        this.f16728b.remove(str);
    }

    public void q(String str, w wVar, D<?> d10, x xVar, List<E.b> list) {
        k(str, wVar, d10, xVar, list).g(true);
    }

    public void r(String str, w wVar, D<?> d10, x xVar, List<E.b> list) {
        k(str, wVar, d10, xVar, list).h(true);
        u(str, wVar, d10, xVar, list);
    }

    public void s(String str) {
        if (this.f16728b.containsKey(str)) {
            b bVar = this.f16728b.get(str);
            bVar.h(false);
            if (bVar.a()) {
                return;
            }
            this.f16728b.remove(str);
        }
    }

    public void t(String str) {
        if (this.f16728b.containsKey(str)) {
            b bVar = this.f16728b.get(str);
            bVar.g(false);
            if (bVar.b()) {
                return;
            }
            this.f16728b.remove(str);
        }
    }

    public void u(String str, w wVar, D<?> d10, x xVar, List<E.b> list) {
        if (this.f16728b.containsKey(str)) {
            b bVar = new b(wVar, d10, xVar, list);
            b bVar2 = this.f16728b.get(str);
            bVar.h(bVar2.b());
            bVar.g(bVar2.a());
            this.f16728b.put(str, bVar);
        }
    }
}
