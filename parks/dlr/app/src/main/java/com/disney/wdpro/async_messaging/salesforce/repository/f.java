package com.disney.wdpro.async_messaging.salesforce.repository;

import com.disney.wdpro.support.badging.u;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class f implements tk0.e<e> {
    private final tk0.j<u> badgeCounterViewModelProvider;

    private f(tk0.j<u> jVar) {
        this.badgeCounterViewModelProvider = jVar;
    }

    public static f a(tk0.j<u> jVar) {
        return new f(jVar);
    }

    public static e c(u uVar) {
        return new e(uVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((u) this.badgeCounterViewModelProvider.get());
    }
}
