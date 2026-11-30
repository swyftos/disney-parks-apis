package h70;

import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class a0 implements tk0.e<PermissionsRepository> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final q module;

    private a0(q qVar, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = qVar;
        this.finderDBProvider = jVar;
    }

    public static a0 a(q qVar, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new a0(qVar, jVar);
    }

    public static PermissionsRepository c(q qVar, com.disney.wdpro.dash.couchbase.w wVar) {
        return (PermissionsRepository) tk0.i.e(qVar.j(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PermissionsRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
