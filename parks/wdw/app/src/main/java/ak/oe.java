package ak;

import com.contentsquare.android.core.features.config.model.JsonConfig;

/* JADX INFO: loaded from: classes13.dex */
public final class oe implements u4, dj.d.b {
    public final zi.b b;
    public final l5 c;
    public final dj.d d;
    public wa e;
    public boolean f;
    public final cj.c a = new cj.c("SdkManager");
    public boolean g = false;

    public oe(zi.b bVar, l5 l5Var, dj.d dVar) {
        this.b = bVar;
        this.c = l5Var;
        this.d = dVar;
        dVar.n(this);
        a();
    }

    public final void a() {
        JsonConfig.ProjectConfiguration projectConfigurationB = this.b.b();
        if (projectConfigurationB != null) {
            boolean zB = false;
            if (!projectConfigurationB.getOptOutByDefault() || this.d.a(dj.c.IS_OPT_OUT)) {
                dj.d dVar = this.d;
                dj.c cVar = dj.c.IS_OPT_OUT;
                if (dVar.b(cVar, false)) {
                    this.a.j("User consent status: Opted-out");
                } else if (projectConfigurationB.getTrackingEnabled()) {
                    if (this.d.a(cVar)) {
                        this.a.j("User consent status: Opted-in");
                    } else {
                        this.a.j("User consent status: Opted-in by default");
                    }
                    if (this.d.b(dj.c.CLIENT_MODE_ACTIVATION_STATE, false)) {
                        this.a.j("User is drawn for tracking: true (forced because CS InApp enabled)");
                        zB = true;
                    } else {
                        double sample = projectConfigurationB.getSample();
                        l5 l5Var = this.c;
                        int i = (int) (sample * ((double) 100));
                        dj.d dVar2 = l5Var.a;
                        dj.c cVar2 = dj.c.LAST_SEGMENT;
                        if (dVar2.d(cVar2, -1) != i) {
                            l5Var.c.getClass();
                            int iNextInt = j6.a.nextInt(100);
                            l5Var.a.j(cVar2, i);
                            l5Var.a.h(dj.c.IS_TRACKABLE, iNextInt < i);
                        }
                        zB = l5Var.a.b(dj.c.IS_TRACKABLE, true);
                        l5Var.b.f("segmentSize = " + i + ", isInAudience = " + zB);
                        if (zB != this.f) {
                            this.a.k("User is drawn for tracking: " + zB);
                        }
                    }
                }
            } else {
                this.a.j("User consent status: Waiting for opt-in");
            }
            this.f = zB;
            if (this.g) {
                this.a.j("Data collection has been paused with Contentsquare.stopTracking(). You can resume data collection by calling Contentsquare.resumeTracking()");
            }
            b(this.f);
            this.d.h(dj.c.TRACKING_ENABLE, this.f);
        }
    }

    public final void b(boolean z) {
        wa waVar = this.e;
        if (waVar == null) {
            return;
        }
        if (z) {
            waVar.a();
        } else {
            waVar.b();
        }
    }

    @Override // dj.d.b
    public final void l(dj.c cVar) {
        if (cVar == dj.c.RAW_CONFIGURATION_AS_JSON) {
            a();
        }
    }
}
