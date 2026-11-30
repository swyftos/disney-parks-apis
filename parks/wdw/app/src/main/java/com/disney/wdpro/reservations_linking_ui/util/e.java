package com.disney.wdpro.reservations_linking_ui.util;

/* JADX INFO: loaded from: classes26.dex */
public final class e implements jm0.e<d> {
    private final jm0.j<b> linkingAccountValidatorProvider;

    private e(jm0.j<b> jVar) {
        this.linkingAccountValidatorProvider = jVar;
    }

    public static e a(jm0.j<b> jVar) {
        return new e(jVar);
    }

    public static d c(b bVar) {
        return new d(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((b) this.linkingAccountValidatorProvider.get());
    }
}
