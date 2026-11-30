package b80;

import androidx.lifecycle.r1;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class f0 implements dl0.e<r1> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<g80.e> ftueActionHelperProvider;
    private final z module;
    private final dl0.j<PermissionsRepository> repositoryProvider;

    private f0(z zVar, dl0.j<PermissionsRepository> jVar, dl0.j<g80.e> jVar2, dl0.j<qm.j> jVar3) {
        this.module = zVar;
        this.repositoryProvider = jVar;
        this.ftueActionHelperProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static f0 a(z zVar, dl0.j<PermissionsRepository> jVar, dl0.j<g80.e> jVar2, dl0.j<qm.j> jVar3) {
        return new f0(zVar, jVar, jVar2, jVar3);
    }

    public static r1 c(z zVar, PermissionsRepository permissionsRepository, g80.e eVar, qm.j jVar) {
        return (r1) dl0.i.e(zVar.f(permissionsRepository, eVar, jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1 get() {
        return c(this.module, (PermissionsRepository) this.repositoryProvider.get(), (g80.e) this.ftueActionHelperProvider.get(), (qm.j) this.analyticsHelperProvider.get());
    }
}
