package jy;

import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b implements tk0.e<com.disney.wdpro.hawkeye.headless.nfc.b> {
    private final a module;

    private b(a aVar) {
        this.module = aVar;
    }

    public static b a(a aVar) {
        return new b(aVar);
    }

    public static com.disney.wdpro.hawkeye.headless.nfc.b c(a aVar) {
        return (com.disney.wdpro.hawkeye.headless.nfc.b) i.e(aVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.headless.nfc.b get() {
        return c(this.module);
    }
}
