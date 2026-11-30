package w00;

import com.disney.wdpro.ma.das.api.DasApi;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class q implements dl0.e<p> {
    private final dl0.j<DasApi> dasApiProvider;

    private q(dl0.j<DasApi> jVar) {
        this.dasApiProvider = jVar;
    }

    public static q a(dl0.j<DasApi> jVar) {
        return new q(jVar);
    }

    public static p c(DasApi dasApi) {
        return new p(dasApi);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((DasApi) this.dasApiProvider.get());
    }
}
