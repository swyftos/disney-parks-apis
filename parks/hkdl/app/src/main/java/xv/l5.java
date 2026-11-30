package xv;

import android.content.Context;
import com.disney.hkdlprofile.hkdlauthentication.HKDLOAuthNotifier;
import com.disney.hkdlprofile.lightbox.LightBoxSession;
import com.disney.hkdlprofile.lightbox.LightBoxSessionManager;
import com.squareup.otto.StickyEventBus;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class l5 implements dl0.e<LightBoxSessionManager> {
    private final dl0.j<StickyEventBus> busProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<HKDLOAuthNotifier> hkdlOAuthNotifierProvider;
    private final dl0.j<LightBoxSession> lightBoxSessionProvider;
    private final e5 module;

    private l5(e5 e5Var, dl0.j<LightBoxSession> jVar, dl0.j<StickyEventBus> jVar2, dl0.j<Context> jVar3, dl0.j<HKDLOAuthNotifier> jVar4) {
        this.module = e5Var;
        this.lightBoxSessionProvider = jVar;
        this.busProvider = jVar2;
        this.contextProvider = jVar3;
        this.hkdlOAuthNotifierProvider = jVar4;
    }

    public static l5 a(e5 e5Var, dl0.j<LightBoxSession> jVar, dl0.j<StickyEventBus> jVar2, dl0.j<Context> jVar3, dl0.j<HKDLOAuthNotifier> jVar4) {
        return new l5(e5Var, jVar, jVar2, jVar3, jVar4);
    }

    public static LightBoxSessionManager c(e5 e5Var, LightBoxSession lightBoxSession, StickyEventBus stickyEventBus, Context context, Provider<HKDLOAuthNotifier> provider) {
        return (LightBoxSessionManager) dl0.i.e(e5Var.g(lightBoxSession, stickyEventBus, context, provider));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LightBoxSessionManager get() {
        return c(this.module, (LightBoxSession) this.lightBoxSessionProvider.get(), (StickyEventBus) this.busProvider.get(), (Context) this.contextProvider.get(), this.hkdlOAuthNotifierProvider);
    }
}
