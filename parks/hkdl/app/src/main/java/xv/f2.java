package xv;

import com.disney.wdpro.park.model.AnalyticsConfiguration;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f2 implements dl0.e<AnalyticsConfiguration> {
    private final c2 module;
    private final dl0.j<com.disney.wdpro.commons.settings.b> settingsProvider;

    private f2(c2 c2Var, dl0.j<com.disney.wdpro.commons.settings.b> jVar) {
        this.module = c2Var;
        this.settingsProvider = jVar;
    }

    public static f2 a(c2 c2Var, dl0.j<com.disney.wdpro.commons.settings.b> jVar) {
        return new f2(c2Var, jVar);
    }

    public static AnalyticsConfiguration c(c2 c2Var, com.disney.wdpro.commons.settings.b bVar) {
        return (AnalyticsConfiguration) dl0.i.e(c2Var.c(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AnalyticsConfiguration get() {
        return c(this.module, (com.disney.wdpro.commons.settings.b) this.settingsProvider.get());
    }
}
