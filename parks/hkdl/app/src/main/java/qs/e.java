package qs;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e implements dl0.e<d> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;

    private e(dl0.j<Context> jVar, dl0.j<LiveConfigurations> jVar2, dl0.j<bp.l> jVar3) {
        this.contextProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static e a(dl0.j<Context> jVar, dl0.j<LiveConfigurations> jVar2, dl0.j<bp.l> jVar3) {
        return new e(jVar, jVar2, jVar3);
    }

    public static d c(Context context, LiveConfigurations liveConfigurations) {
        return new d(context, liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        d dVarC = c((Context) this.contextProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get());
        f.a(dVarC, (bp.l) this.glueTextUtilProvider.get());
        return dVarC;
    }
}
