package w70;

import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class e implements jm0.e<a> {
    private final j<com.disney.wdpro.self_encode_core.encode.e> encoderProvider;

    private e(j<com.disney.wdpro.self_encode_core.encode.e> jVar) {
        this.encoderProvider = jVar;
    }

    public static e a(j<com.disney.wdpro.self_encode_core.encode.e> jVar) {
        return new e(jVar);
    }

    public static a c(com.disney.wdpro.self_encode_core.encode.e eVar) {
        return new a(eVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((com.disney.wdpro.self_encode_core.encode.e) this.encoderProvider.get());
    }
}
