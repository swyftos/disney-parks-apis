package com.disney.id.android.core.logging;

import kotlinx.coroutines.p0;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class Stumper_MembersInjector implements b<Stumper> {
    private final j<p0> defaultScopeProvider;

    private Stumper_MembersInjector(j<p0> jVar) {
        this.defaultScopeProvider = jVar;
    }

    public static b<Stumper> create(j<p0> jVar) {
        return new Stumper_MembersInjector(jVar);
    }

    public static void injectDefaultScope(Stumper stumper, p0 p0Var) {
        stumper.defaultScope = p0Var;
    }

    public void injectMembers(Stumper stumper) {
        injectDefaultScope(stumper, (p0) this.defaultScopeProvider.get());
    }
}
