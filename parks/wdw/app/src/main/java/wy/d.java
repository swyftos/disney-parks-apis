package wy;

import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements jm0.e<ws.a> {
    private final c module;
    private final j<com.disney.wdpro.hawkeye.headless.nfc.b> nfcReaderManagerProvider;

    private d(c cVar, j<com.disney.wdpro.hawkeye.headless.nfc.b> jVar) {
        this.module = cVar;
        this.nfcReaderManagerProvider = jVar;
    }

    public static d a(c cVar, j<com.disney.wdpro.hawkeye.headless.nfc.b> jVar) {
        return new d(cVar, jVar);
    }

    public static ws.a c(c cVar, com.disney.wdpro.hawkeye.headless.nfc.b bVar) {
        return (ws.a) i.e(cVar.a(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ws.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.headless.nfc.b) this.nfcReaderManagerProvider.get());
    }
}
