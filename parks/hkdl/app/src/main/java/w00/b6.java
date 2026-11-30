package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b6 implements dl0.e<a6> {
    private final dl0.j<j20.a> adapterProvider;
    private final dl0.j<ep.h> fileUtilsProvider;
    private final dl0.j<o20.f> locationDelegateProvider;

    private b6(dl0.j<o20.f> jVar, dl0.j<j20.a> jVar2, dl0.j<ep.h> jVar3) {
        this.locationDelegateProvider = jVar;
        this.adapterProvider = jVar2;
        this.fileUtilsProvider = jVar3;
    }

    public static b6 a(dl0.j<o20.f> jVar, dl0.j<j20.a> jVar2, dl0.j<ep.h> jVar3) {
        return new b6(jVar, jVar2, jVar3);
    }

    public static a6 c(o20.f fVar, j20.a aVar, ep.h hVar) {
        return new a6(fVar, aVar, hVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a6 get() {
        return c((o20.f) this.locationDelegateProvider.get(), (j20.a) this.adapterProvider.get(), (ep.h) this.fileUtilsProvider.get());
    }
}
