package sx;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class o implements tk0.e<cs.a<HawkeyeAssignableGuestsInfo>> {
    private final j module;

    private o(j jVar) {
        this.module = jVar;
    }

    public static o a(j jVar) {
        return new o(jVar);
    }

    public static cs.a<HawkeyeAssignableGuestsInfo> c(j jVar) {
        return (cs.a) tk0.i.e(jVar.e());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public cs.a<HawkeyeAssignableGuestsInfo> get() {
        return c(this.module);
    }
}
