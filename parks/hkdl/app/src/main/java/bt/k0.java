package bt;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class k0 implements dl0.e<qs.u> {
    private final m module;
    private final dl0.j<List<au.a0>> propertiesProvider;

    private k0(m mVar, dl0.j<List<au.a0>> jVar) {
        this.module = mVar;
        this.propertiesProvider = jVar;
    }

    public static k0 a(m mVar, dl0.j<List<au.a0>> jVar) {
        return new k0(mVar, jVar);
    }

    public static qs.u c(m mVar, List<au.a0> list) {
        return (qs.u) dl0.i.e(mVar.x(list));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qs.u get() {
        return c(this.module, (List) this.propertiesProvider.get());
    }
}
