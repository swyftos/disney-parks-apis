package jy;

import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d implements tk0.e<js.a> {
    private final c module;
    private final j<com.disney.wdpro.hawkeye.headless.nfc.b> nfcReaderManagerProvider;

    private d(c cVar, j<com.disney.wdpro.hawkeye.headless.nfc.b> jVar) {
        this.module = cVar;
        this.nfcReaderManagerProvider = jVar;
    }

    public static d a(c cVar, j<com.disney.wdpro.hawkeye.headless.nfc.b> jVar) {
        return new d(cVar, jVar);
    }

    public static js.a c(c cVar, com.disney.wdpro.hawkeye.headless.nfc.b bVar) {
        return (js.a) i.e(cVar.a(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.headless.nfc.b) this.nfcReaderManagerProvider.get());
    }
}
