package p10;

import com.disney.wdpro.mmdp.api.DigitalPass;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class d implements dl0.e<c> {
    private final j<DigitalPass> digitalPassApiProvider;

    private d(j<DigitalPass> jVar) {
        this.digitalPassApiProvider = jVar;
    }

    public static d a(j<DigitalPass> jVar) {
        return new d(jVar);
    }

    public static c c(DigitalPass digitalPass) {
        return new c(digitalPass);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((DigitalPass) this.digitalPassApiProvider.get());
    }
}
