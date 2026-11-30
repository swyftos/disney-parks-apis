package xv;

import com.google.gson.Gson;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class n3 implements dl0.e<com.disney.wdpro.commons.n> {
    private final dl0.j<ap.f> decryptionHandlerProvider;
    private final dl0.j<Gson> gsonProvider;
    private final c2 module;

    private n3(c2 c2Var, dl0.j<Gson> jVar, dl0.j<ap.f> jVar2) {
        this.module = c2Var;
        this.gsonProvider = jVar;
        this.decryptionHandlerProvider = jVar2;
    }

    public static n3 a(c2 c2Var, dl0.j<Gson> jVar, dl0.j<ap.f> jVar2) {
        return new n3(c2Var, jVar, jVar2);
    }

    public static com.disney.wdpro.commons.n c(c2 c2Var, Gson gson, ap.f fVar) {
        return (com.disney.wdpro.commons.n) dl0.i.e(c2Var.K(gson, fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.n get() {
        return c(this.module, (Gson) this.gsonProvider.get(), (ap.f) this.decryptionHandlerProvider.get());
    }
}
