package tw;

import com.disney.wdpro.hawkeye.ui.hub.manage.media.HawkeyePageTransformerConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class j implements tk0.e<HawkeyePageTransformerConfiguration> {
    private final h module;

    private j(h hVar) {
        this.module = hVar;
    }

    public static j a(h hVar) {
        return new j(hVar);
    }

    public static HawkeyePageTransformerConfiguration c(h hVar) {
        return (HawkeyePageTransformerConfiguration) tk0.i.e(hVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyePageTransformerConfiguration get() {
        return c(this.module);
    }
}
