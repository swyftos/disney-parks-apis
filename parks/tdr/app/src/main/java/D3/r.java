package D3;

import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MultiModelLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class r<Model, Data> implements o<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<o<Model, Data>> f739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p062m0.e<List<Throwable>> f740b;

    /* JADX INFO: compiled from: MultiModelLoader.java */
    static class a<Data> implements com.bumptech.glide.load.data.d<Data>, com.bumptech.glide.load.data.d.a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<com.bumptech.glide.load.data.d<Data>> f741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p062m0.e<List<Throwable>> f742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f743c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.bumptech.glide.h f744d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private com.bumptech.glide.load.data.d.a<? super Data> f745e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<Throwable> f746f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f747g;

        a(List<com.bumptech.glide.load.data.d<Data>> list, p062m0.e<List<Throwable>> eVar) {
            this.f742b = eVar;
            R3.k.c(list);
            this.f741a = list;
            this.f743c = 0;
        }

        private void g() {
            if (this.f747g) {
                return;
            }
            if (this.f743c < this.f741a.size() - 1) {
                this.f743c++;
                e(this.f744d, this.f745e);
            } else {
                R3.k.d(this.f746f);
                this.f745e.c(new GlideException("Fetch failed", new ArrayList(this.f746f)));
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<Data> a() {
            return this.f741a.get(0).a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            List<Throwable> list = this.f746f;
            if (list != null) {
                this.f742b.a(list);
            }
            this.f746f = null;
            Iterator<com.bumptech.glide.load.data.d<Data>> it = this.f741a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(Exception exc) {
            ((List) R3.k.d(this.f746f)).add(exc);
            g();
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f747g = true;
            Iterator<com.bumptech.glide.load.data.d<Data>> it = this.f741a.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public p116x3.a d() {
            return this.f741a.get(0).d();
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            this.f744d = hVar;
            this.f745e = aVar;
            this.f746f = this.f742b.b();
            this.f741a.get(this.f743c).e(hVar, this);
            if (this.f747g) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void f(Data data) {
            if (data != null) {
                this.f745e.f(data);
            } else {
                g();
            }
        }
    }

    r(List<o<Model, Data>> list, p062m0.e<List<Throwable>> eVar) {
        this.f739a = list;
        this.f740b = eVar;
    }

    @Override // D3.o
    public o.a<Data> a(Model model, int i5, int i6, p116x3.h hVar) {
        o.a<Data> aVarA;
        int size = this.f739a.size();
        ArrayList arrayList = new ArrayList(size);
        p116x3.e eVar = null;
        for (int i7 = 0; i7 < size; i7++) {
            o<Model, Data> oVar = this.f739a.get(i7);
            if (oVar.b(model) && (aVarA = oVar.a(model, i5, i6, hVar)) != null) {
                eVar = aVarA.f732a;
                arrayList.add(aVarA.f734c);
            }
        }
        if (arrayList.isEmpty() || eVar == null) {
            return null;
        }
        return new o.a<>(eVar, new a(arrayList, this.f740b));
    }

    @Override // D3.o
    public boolean b(Model model) {
        Iterator<o<Model, Data>> it = this.f739a.iterator();
        while (it.hasNext()) {
            if (it.next().b(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f739a.toArray()) + '}';
    }
}
