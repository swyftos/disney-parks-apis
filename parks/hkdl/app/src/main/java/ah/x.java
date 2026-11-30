package ah;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class x<Model> implements o<Model, Model> {
    private static final x<?> a = new x<>();

    public static class a<Model> implements p<Model, Model> {
        private static final a<?> a = new a<>();

        @Deprecated
        public a() {
        }

        public static <T> a<T> a() {
            return (a<T>) a;
        }

        @Override // ah.p
        public void d() {
        }

        @Override // ah.p
        public o<Model, Model> e(s sVar) {
            return x.c();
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
        public ug.a c() {
            return ug.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void d(com.bumptech.glide.j jVar, com.bumptech.glide.load.data.d.a<? super Model> aVar) {
            aVar.e(this.a);
        }
    }

    @Deprecated
    public x() {
    }

    public static <T> x<T> c() {
        return (x<T>) a;
    }

    @Override // ah.o
    public o.a<Model> a(Model model, int i, int i2, ug.i iVar) {
        return new o.a<>(new oh.d(model), new b(model));
    }

    @Override // ah.o
    public boolean b(Model model) {
        return true;
    }
}
