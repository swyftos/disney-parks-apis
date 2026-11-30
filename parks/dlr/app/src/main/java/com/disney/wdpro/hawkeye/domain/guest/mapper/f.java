package com.disney.wdpro.hawkeye.domain.guest.mapper;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class f implements tk0.e<e> {
    private final tk0.j<c> simpleGuestMapperProvider;

    private f(tk0.j<c> jVar) {
        this.simpleGuestMapperProvider = jVar;
    }

    public static f a(tk0.j<c> jVar) {
        return new f(jVar);
    }

    public static e c(c cVar) {
        return new e(cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((c) this.simpleGuestMapperProvider.get());
    }
}
