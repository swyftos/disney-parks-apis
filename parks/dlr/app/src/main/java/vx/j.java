package vx;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class j implements tk0.e<cs.a<HawkeyeAssignableGuestsInfo>> {
    private final g module;

    private j(g gVar) {
        this.module = gVar;
    }

    public static j a(g gVar) {
        return new j(gVar);
    }

    public static cs.a<HawkeyeAssignableGuestsInfo> c(g gVar) {
        return (cs.a) tk0.i.e(gVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public cs.a<HawkeyeAssignableGuestsInfo> get() {
        return c(this.module);
    }
}
