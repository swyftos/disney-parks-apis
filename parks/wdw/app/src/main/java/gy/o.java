package gy;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements jm0.e<qs.a<HawkeyeAssignableGuestsInfo>> {
    private final j module;

    private o(j jVar) {
        this.module = jVar;
    }

    public static o a(j jVar) {
        return new o(jVar);
    }

    public static qs.a<HawkeyeAssignableGuestsInfo> c(j jVar) {
        return (qs.a) jm0.i.e(jVar.e());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qs.a<HawkeyeAssignableGuestsInfo> get() {
        return c(this.module);
    }
}
