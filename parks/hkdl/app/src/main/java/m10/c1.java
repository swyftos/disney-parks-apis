package m10;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class c1 implements dl0.e<z0> {
    private final dl0.j<Map<Long, q0>> sequencesProvider;
    private final dl0.j<a1> startupMessagesUtilProvider;

    private c1(dl0.j<Map<Long, q0>> jVar, dl0.j<a1> jVar2) {
        this.sequencesProvider = jVar;
        this.startupMessagesUtilProvider = jVar2;
    }

    public static c1 a(dl0.j<Map<Long, q0>> jVar, dl0.j<a1> jVar2) {
        return new c1(jVar, jVar2);
    }

    public static z0 c(Map<Long, q0> map, a1 a1Var) {
        return new z0(map, a1Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z0 get() {
        return c((Map) this.sequencesProvider.get(), (a1) this.startupMessagesUtilProvider.get());
    }
}
