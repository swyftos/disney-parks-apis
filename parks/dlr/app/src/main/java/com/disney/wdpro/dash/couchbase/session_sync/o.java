package com.disney.wdpro.dash.couchbase.session_sync;

import android.content.Context;
import javax.inject.Provider;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class o implements tk0.e<n> {
    private final tk0.j<Context> appContextProvider;
    private final tk0.j<l0> dispatcherProvider;
    private final tk0.j<com.disney.wdpro.dash.userEvent.h> userEventManagerProvider;
    private final tk0.j<com.disney.wdpro.dash.userEvent.l> userEventTimestampFormatterProvider;

    private o(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.dash.userEvent.h> jVar2, tk0.j<com.disney.wdpro.dash.userEvent.l> jVar3, tk0.j<l0> jVar4) {
        this.appContextProvider = jVar;
        this.userEventManagerProvider = jVar2;
        this.userEventTimestampFormatterProvider = jVar3;
        this.dispatcherProvider = jVar4;
    }

    public static o a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.dash.userEvent.h> jVar2, tk0.j<com.disney.wdpro.dash.userEvent.l> jVar3, tk0.j<l0> jVar4) {
        return new o(jVar, jVar2, jVar3, jVar4);
    }

    public static n c(Context context, Provider<com.disney.wdpro.dash.userEvent.h> provider, com.disney.wdpro.dash.userEvent.l lVar, l0 l0Var) {
        return new n(context, provider, lVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((Context) this.appContextProvider.get(), this.userEventManagerProvider, (com.disney.wdpro.dash.userEvent.l) this.userEventTimestampFormatterProvider.get(), (l0) this.dispatcherProvider.get());
    }
}
