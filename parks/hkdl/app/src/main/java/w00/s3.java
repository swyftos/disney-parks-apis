package w00;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class s3 implements dl0.e<z20.d> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<ep.h> ddAnimationUtilsProvider;
    private final dl0.j<LiveConfigurations> liveConfigsProvider;
    private final k1 module;

    private s3(k1 k1Var, dl0.j<Context> jVar, dl0.j<ep.h> jVar2, dl0.j<LiveConfigurations> jVar3) {
        this.module = k1Var;
        this.contextProvider = jVar;
        this.ddAnimationUtilsProvider = jVar2;
        this.liveConfigsProvider = jVar3;
    }

    public static s3 a(k1 k1Var, dl0.j<Context> jVar, dl0.j<ep.h> jVar2, dl0.j<LiveConfigurations> jVar3) {
        return new s3(k1Var, jVar, jVar2, jVar3);
    }

    public static z20.d c(k1 k1Var, Context context, ep.h hVar, LiveConfigurations liveConfigurations) {
        return k1Var.G0(context, hVar, liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z20.d get() {
        return c(this.module, (Context) this.contextProvider.get(), (ep.h) this.ddAnimationUtilsProvider.get(), (LiveConfigurations) this.liveConfigsProvider.get());
    }
}
