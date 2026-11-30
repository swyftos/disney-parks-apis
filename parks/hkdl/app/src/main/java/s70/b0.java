package s70;

import androidx.lifecycle.r1;
import com.disney.wdpro.commons.config.LiveConfigurations;
import dl0.e;
import dl0.i;
import dl0.j;
import o80.b;
import y10.a;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b0 implements e<r1> {
    private final j<a> enableMapPrivacyPermissionInteractorProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<b> mapFeatureToggleProvider;
    private final a0 module;

    private b0(a0 a0Var, j<b> jVar, j<LiveConfigurations> jVar2, j<a> jVar3) {
        this.module = a0Var;
        this.mapFeatureToggleProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
        this.enableMapPrivacyPermissionInteractorProvider = jVar3;
    }

    public static b0 a(a0 a0Var, j<b> jVar, j<LiveConfigurations> jVar2, j<a> jVar3) {
        return new b0(a0Var, jVar, jVar2, jVar3);
    }

    public static r1 c(a0 a0Var, b bVar, LiveConfigurations liveConfigurations, a aVar) {
        return (r1) i.e(a0Var.a(bVar, liveConfigurations, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1 get() {
        return c(this.module, (b) this.mapFeatureToggleProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (a) this.enableMapPrivacyPermissionInteractorProvider.get());
    }
}
