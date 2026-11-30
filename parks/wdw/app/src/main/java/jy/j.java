package jy;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements jm0.e<qs.a<HawkeyeAssignableGuestsInfo>> {
    private final g module;

    private j(g gVar) {
        this.module = gVar;
    }

    public static j a(g gVar) {
        return new j(gVar);
    }

    public static qs.a<HawkeyeAssignableGuestsInfo> c(g gVar) {
        return (qs.a) jm0.i.e(gVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qs.a<HawkeyeAssignableGuestsInfo> get() {
        return c(this.module);
    }
}
