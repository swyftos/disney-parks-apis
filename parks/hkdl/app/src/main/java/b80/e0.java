package b80;

import android.content.Context;
import androidx.lifecycle.r1;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class e0 implements dl0.e<r1> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<g80.e> ftueActionHelperProvider;
    private final z module;
    private final dl0.j<PermissionsRepository> repositoryProvider;

    private e0(z zVar, dl0.j<Context> jVar, dl0.j<PermissionsRepository> jVar2, dl0.j<g80.e> jVar3, dl0.j<qm.j> jVar4) {
        this.module = zVar;
        this.contextProvider = jVar;
        this.repositoryProvider = jVar2;
        this.ftueActionHelperProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
    }

    public static e0 a(z zVar, dl0.j<Context> jVar, dl0.j<PermissionsRepository> jVar2, dl0.j<g80.e> jVar3, dl0.j<qm.j> jVar4) {
        return new e0(zVar, jVar, jVar2, jVar3, jVar4);
    }

    public static r1 c(z zVar, Context context, PermissionsRepository permissionsRepository, g80.e eVar, qm.j jVar) {
        return (r1) dl0.i.e(zVar.e(context, permissionsRepository, eVar, jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1 get() {
        return c(this.module, (Context) this.contextProvider.get(), (PermissionsRepository) this.repositoryProvider.get(), (g80.e) this.ftueActionHelperProvider.get(), (qm.j) this.analyticsHelperProvider.get());
    }
}
