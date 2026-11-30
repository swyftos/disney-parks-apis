package com.disney.wdpro.park.deeplink;

/* JADX INFO: loaded from: classes22.dex */
public final class k implements jm0.e<j> {
    private final jm0.j<com.disney.wdpro.park.settings.u> parkLibSecretConfigProvider;

    private k(jm0.j<com.disney.wdpro.park.settings.u> jVar) {
        this.parkLibSecretConfigProvider = jVar;
    }

    public static k a(jm0.j<com.disney.wdpro.park.settings.u> jVar) {
        return new k(jVar);
    }

    public static j c(com.disney.wdpro.park.settings.u uVar) {
        return new j(uVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((com.disney.wdpro.park.settings.u) this.parkLibSecretConfigProvider.get());
    }
}
