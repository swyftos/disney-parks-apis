package com.disney.wdpro.commons.repository;

import java.util.Optional;
import jm0.e;
import jm0.j;
import oo.w;

/* JADX INFO: loaded from: classes35.dex */
public final class c implements e<b> {
    private final j<Optional<w>> repositoryProvider;

    private c(j<Optional<w>> jVar) {
        this.repositoryProvider = jVar;
    }

    public static c a(j<Optional<w>> jVar) {
        return new c(jVar);
    }

    public static b c(Optional<w> optional) {
        return new b(optional);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((Optional) this.repositoryProvider.get());
    }
}
