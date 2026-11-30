package ul;

import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class e implements jm0.e<com.disney.wdpro.park.morescreen.e> {
    private final a module;
    private final j<com.disney.wdpro.park.morescreen.f> photoPassManagerImplProvider;

    private e(a aVar, j<com.disney.wdpro.park.morescreen.f> jVar) {
        this.module = aVar;
        this.photoPassManagerImplProvider = jVar;
    }

    public static e a(a aVar, j<com.disney.wdpro.park.morescreen.f> jVar) {
        return new e(aVar, jVar);
    }

    public static com.disney.wdpro.park.morescreen.e c(a aVar, com.disney.wdpro.park.morescreen.f fVar) {
        return (com.disney.wdpro.park.morescreen.e) i.e(aVar.d(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.morescreen.e get() {
        return c(this.module, (com.disney.wdpro.park.morescreen.f) this.photoPassManagerImplProvider.get());
    }
}
