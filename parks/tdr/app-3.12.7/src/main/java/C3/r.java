package C3;

import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MultiModelLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class r<Model, Data> implements o<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<o<Model, Data>> f958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p146l0.e<List<Throwable>> f959b;

    /* JADX INFO: compiled from: MultiModelLoader.java */
    static class a<Data> implements com.bumptech.glide.load.data.d<Data>, com.bumptech.glide.load.data.d.a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<com.bumptech.glide.load.data.d<Data>> f960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p146l0.e<List<Throwable>> f961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f962c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.bumptech.glide.h f963d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private com.bumptech.glide.load.data.d.a<? super Data> f964e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<Throwable> f965f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f966g;

        a(List<com.bumptech.glide.load.data.d<Data>> list, p146l0.e<List<Throwable>> eVar) {
            this.f961b = eVar;
            Q3.k.c(list);
            this.f960a = list;
            this.f962c = 0;
        }

        private void g() {
            if (this.f966g) {
                return;
            }
            if (this.f962c < this.f960a.size() - 1) {
                this.f962c++;
                e(this.f963d, this.f964e);
            } else {
                Q3.k.d(this.f965f);
                this.f964e.c(new GlideException("Fetch failed", new ArrayList(this.f965f)));
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<Data> a() {
            return this.f960a.get(0).a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            List<Throwable> list = this.f965f;
            if (list != null) {
                this.f961b.a(list);
            }
            this.f965f = null;
            Iterator<com.bumptech.glide.load.data.d<Data>> it = this.f960a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(Exception exc) {
            ((List) Q3.k.d(this.f965f)).add(exc);
            g();
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f966g = true;
            Iterator<com.bumptech.glide.load.data.d<Data>> it = this.f960a.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public p291w3.a d() {
            return this.f960a.get(0).d();
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            this.f963d = hVar;
            this.f964e = aVar;
            this.f965f = this.f961b.b();
            this.f960a.get(this.f962c).e(hVar, this);
            if (this.f966g) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void f(Data data) {
            if (data != null) {
                this.f964e.f(data);
            } else {
                g();
            }
        }
    }

    r(List<o<Model, Data>> list, p146l0.e<List<Throwable>> eVar) {
        this.f958a = list;
        this.f959b = eVar;
    }

    @Override // C3.o
    public boolean a(Model model) {
        Iterator<o<Model, Data>> it = this.f958a.iterator();
        while (it.hasNext()) {
            if (it.next().a(model)) {
                return true;
            }
        }
        return false;
    }

    @Override // C3.o
    public o.a<Data> b(Model model, int i10, int i11, p291w3.h hVar) {
        o.a<Data> aVarB;
        int size = this.f958a.size();
        ArrayList arrayList = new ArrayList(size);
        p291w3.e eVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            o<Model, Data> oVar = this.f958a.get(i12);
            if (oVar.a(model) && (aVarB = oVar.b(model, i10, i11, hVar)) != null) {
                eVar = aVarB.f951a;
                arrayList.add(aVarB.f953c);
            }
        }
        if (arrayList.isEmpty() || eVar == null) {
            return null;
        }
        return new o.a<>(eVar, new a(arrayList, this.f959b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f958a.toArray()) + '}';
    }
}
