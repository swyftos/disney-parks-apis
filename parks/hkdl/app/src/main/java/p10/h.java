package p10;

import dl0.j;
import q80.n;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class h implements dl0.e<g> {
    private final j<n> notificationsSettingsHelperProvider;

    private h(j<n> jVar) {
        this.notificationsSettingsHelperProvider = jVar;
    }

    public static h a(j<n> jVar) {
        return new h(jVar);
    }

    public static g c(n nVar) {
        return new g(nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((n) this.notificationsSettingsHelperProvider.get());
    }
}
