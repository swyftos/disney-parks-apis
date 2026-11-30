package com.disney.wdpro.commons.repository;

import java.util.Optional;
import tk0.e;
import tk0.j;
import yn.v;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements e<b> {
    private final j<Optional<v>> repositoryProvider;

    private c(j<Optional<v>> jVar) {
        this.repositoryProvider = jVar;
    }

    public static c a(j<Optional<v>> jVar) {
        return new c(jVar);
    }

    public static b c(Optional<v> optional) {
        return new b(optional);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((Optional) this.repositoryProvider.get());
    }
}
