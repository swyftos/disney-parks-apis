package ah;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class r<Model, Data> implements o<Model, Data> {
    private final List<o<Model, Data>> a;
    private final t4.g<List<Throwable>> b;

    static class a<Data> implements com.bumptech.glide.load.data.d<Data>, com.bumptech.glide.load.data.d.a<Data> {
        private final List<com.bumptech.glide.load.data.d<Data>> a;
        private final t4.g<List<Throwable>> b;
        private int c;
        private com.bumptech.glide.j d;
        private com.bumptech.glide.load.data.d.a<? super Data> e;
        private List<Throwable> f;
        private boolean g;

        a(List<com.bumptech.glide.load.data.d<Data>> list, t4.g<List<Throwable>> gVar) {
            this.b = gVar;
            ph.k.d(list);
            this.a = list;
            this.c = 0;
        }

        private void g() {
            if (this.g) {
                return;
            }
            if (this.c < this.a.size() - 1) {
                this.c++;
                d(this.d, this.e);
            } else {
                ph.k.e(this.f);
                this.e.f(new wg.q("Fetch failed", new ArrayList(this.f)));
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<Data> a() {
            return this.a.get(0).a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            List<Throwable> list = this.f;
            if (list != null) {
                this.b.b(list);
            }
            this.f = null;
            Iterator<com.bumptech.glide.load.data.d<Data>> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public ug.a c() {
            return this.a.get(0).c();
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.g = true;
            Iterator<com.bumptech.glide.load.data.d<Data>> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void d(com.bumptech.glide.j jVar, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            this.d = jVar;
            this.e = aVar;
            this.f = (List) this.b.a();
            this.a.get(this.c).d(jVar, this);
            if (this.g) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void e(Data data) {
            if (data != null) {
                this.e.e(data);
            } else {
                g();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void f(Exception exc) {
            ((List) ph.k.e(this.f)).add(exc);
            g();
        }
    }

    r(List<o<Model, Data>> list, t4.g<List<Throwable>> gVar) {
        this.a = list;
        this.b = gVar;
    }

    @Override // ah.o
    public o.a<Data> a(Model model, int i, int i2, ug.i iVar) {
        o.a<Data> aVarA;
        int size = this.a.size();
        ArrayList arrayList = new ArrayList(size);
        ug.f fVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            o<Model, Data> oVar = this.a.get(i3);
            if (oVar.b(model) && (aVarA = oVar.a(model, i, i2, iVar)) != null) {
                fVar = aVarA.a;
                arrayList.add(aVarA.c);
            }
        }
        if (arrayList.isEmpty() || fVar == null) {
            return null;
        }
        return new o.a<>(fVar, new a(arrayList, this.b));
    }

    @Override // ah.o
    public boolean b(Model model) {
        Iterator<o<Model, Data>> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().b(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.a.toArray()) + '}';
    }
}
