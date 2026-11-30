package b80;

import androidx.lifecycle.r1;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class b0 implements dl0.e<r1> {
    private final z module;
    private final dl0.j<PermissionsRepository> repositoryProvider;

    private b0(z zVar, dl0.j<PermissionsRepository> jVar) {
        this.module = zVar;
        this.repositoryProvider = jVar;
    }

    public static b0 a(z zVar, dl0.j<PermissionsRepository> jVar) {
        return new b0(zVar, jVar);
    }

    public static r1 c(z zVar, PermissionsRepository permissionsRepository) {
        return (r1) dl0.i.e(zVar.b(permissionsRepository));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1 get() {
        return c(this.module, (PermissionsRepository) this.repositoryProvider.get());
    }
}
