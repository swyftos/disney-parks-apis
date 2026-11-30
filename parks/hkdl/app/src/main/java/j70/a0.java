package j70;

import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class a0 implements dl0.e<PermissionsRepository> {
    private final dl0.j<ep.w> finderDBProvider;
    private final q module;

    private a0(q qVar, dl0.j<ep.w> jVar) {
        this.module = qVar;
        this.finderDBProvider = jVar;
    }

    public static a0 a(q qVar, dl0.j<ep.w> jVar) {
        return new a0(qVar, jVar);
    }

    public static PermissionsRepository c(q qVar, ep.w wVar) {
        return (PermissionsRepository) dl0.i.e(qVar.j(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PermissionsRepository get() {
        return c(this.module, (ep.w) this.finderDBProvider.get());
    }
}
