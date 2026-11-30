package com.disney.wdpro.reservations_linking_ui.util;

/* JADX INFO: loaded from: classes26.dex */
public final class j implements jm0.e<i> {
    private final jm0.j<g> resortAccountLinkingValidatorProvider;

    private j(jm0.j<g> jVar) {
        this.resortAccountLinkingValidatorProvider = jVar;
    }

    public static j a(jm0.j<g> jVar) {
        return new j(jVar);
    }

    public static i c(g gVar) {
        return new i(gVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((g) this.resortAccountLinkingValidatorProvider.get());
    }
}
