package w00;

import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class x2 implements dl0.e<v10.a0> {
    private final dl0.j<Set<com.disney.wdpro.commons.deeplink.t>> interceptorsProvider;

    private x2(dl0.j<Set<com.disney.wdpro.commons.deeplink.t>> jVar) {
        this.interceptorsProvider = jVar;
    }

    public static x2 a(dl0.j<Set<com.disney.wdpro.commons.deeplink.t>> jVar) {
        return new x2(jVar);
    }

    public static v10.a0 c(Set<com.disney.wdpro.commons.deeplink.t> set) {
        return (v10.a0) dl0.i.e(k1.l0(set));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v10.a0 get() {
        return c((Set) this.interceptorsProvider.get());
    }
}
