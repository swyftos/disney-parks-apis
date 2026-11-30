package ym;

import com.disney.wdpro.commons.deeplink.DeepLinkConfig;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class c implements e<b> {
    private final j<DeepLinkConfig> deepLinkConfigProvider;

    private c(j<DeepLinkConfig> jVar) {
        this.deepLinkConfigProvider = jVar;
    }

    public static c a(j<DeepLinkConfig> jVar) {
        return new c(jVar);
    }

    public static b c(DeepLinkConfig deepLinkConfig) {
        return new b(deepLinkConfig);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((DeepLinkConfig) this.deepLinkConfigProvider.get());
    }
}
