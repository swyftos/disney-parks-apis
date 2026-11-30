package dh;

/* JADX INFO: loaded from: classes13.dex */
public class v<Model> implements n<Model, Model> {
    private static final v<?> a = new v<>();

    public static class a<Model> implements o<Model, Model> {
        private static final a<?> a = new a<>();

        @Deprecated
        public a() {
        }

        public static <T> a<T> a() {
            return (a<T>) a;
        }

        @Override // dh.o
        public void b() {
        }

        @Override // dh.o
        public n<Model, Model> c(r rVar) {
            return v.c();
        }
    }

    private static class b<Model> implements com.bumptech.glide.load.data.d<Model> {
        private final Model a;

        b(Model model) {
            this.a = model;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<Model> a() {
            return (Class<Model>) this.a.getClass();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public xg.a c() {
            return xg.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void d(com.bumptech.glide.g gVar, com.bumptech.glide.load.data.d.a<? super Model> aVar) {
            aVar.e(this.a);
        }
    }

    @Deprecated
    public v() {
    }

    public static <T> v<T> c() {
        return (v<T>) a;
    }

    @Override // dh.n
    public n.a<Model> a(Model model, int i, int i2, xg.h hVar) {
        return new n.a<>(new rh.d(model), new b(model));
    }

    @Override // dh.n
    public boolean b(Model model) {
        return true;
    }
}
