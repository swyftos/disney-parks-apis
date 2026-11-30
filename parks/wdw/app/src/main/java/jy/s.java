package jy;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements jm0.e<com.disney.wdpro.hawkeye.ui.common.e> {
    private final k module;

    private s(k kVar) {
        this.module = kVar;
    }

    public static s a(k kVar) {
        return new s(kVar);
    }

    public static com.disney.wdpro.hawkeye.ui.common.e c(k kVar) {
        return (com.disney.wdpro.hawkeye.ui.common.e) jm0.i.e(kVar.h());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.common.e get() {
        return c(this.module);
    }
}
