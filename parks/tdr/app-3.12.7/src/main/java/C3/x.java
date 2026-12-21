package C3;

/* JADX INFO: compiled from: UnitModelLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class x<Model> implements o<Model, Model> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x<?> f987a = new x<>();

    /* JADX INFO: compiled from: UnitModelLoader.java */
    public static class a<Model> implements p<Model, Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a<?> f988a = new a<>();

        @Deprecated
        public a() {
        }

        public static <T> a<T> a() {
            return (a<T>) f988a;
        }

        @Override // C3.p
        public o<Model, Model> d(s sVar) {
            return x.c();
        }
    }

    @Deprecated
    public x() {
    }

    public static <T> x<T> c() {
        return (x<T>) f987a;
    }

    @Override // C3.o
    public boolean a(Model model) {
        return true;
    }

    @Override // C3.o
    public o.a<Model> b(Model model, int i10, int i11, p291w3.h hVar) {
        return new o.a<>(new P3.d(model), new b(model));
    }

    /* JADX INFO: compiled from: UnitModelLoader.java */
    private static class b<Model> implements com.bumptech.glide.load.data.d<Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Model f989a;

        b(Model model) {
            this.f989a = model;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<Model> a() {
            return (Class<Model>) this.f989a.getClass();
        }

        @Override // com.bumptech.glide.load.data.d
        public p291w3.a d() {
            return p291w3.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a<? super Model> aVar) {
            aVar.f(this.f989a);
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}
