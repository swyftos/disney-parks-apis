package com.disney.wdpro.park.deeplink;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class k implements tk0.e<j> {
    private final tk0.j<com.disney.wdpro.park.settings.u> parkLibSecretConfigProvider;

    private k(tk0.j<com.disney.wdpro.park.settings.u> jVar) {
        this.parkLibSecretConfigProvider = jVar;
    }

    public static k a(tk0.j<com.disney.wdpro.park.settings.u> jVar) {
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
