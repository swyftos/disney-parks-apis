package jl;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class g implements tk0.e<com.disney.wdpro.async_messaging.salesforce.m> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<il.b> environmentProvider;
    private final tk0.j<com.disney.wdpro.async_messaging.auth.d> jwtProvider;
    private final a module;

    private g(a aVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.async_messaging.auth.d> jVar2, tk0.j<il.b> jVar3) {
        this.module = aVar;
        this.contextProvider = jVar;
        this.jwtProvider = jVar2;
        this.environmentProvider = jVar3;
    }

    public static g a(a aVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.async_messaging.auth.d> jVar2, tk0.j<il.b> jVar3) {
        return new g(aVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.async_messaging.salesforce.m c(a aVar, Context context, com.disney.wdpro.async_messaging.auth.d dVar, il.b bVar) {
        return (com.disney.wdpro.async_messaging.salesforce.m) tk0.i.e(aVar.f(context, dVar, bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.async_messaging.salesforce.m get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.async_messaging.auth.d) this.jwtProvider.get(), (il.b) this.environmentProvider.get());
    }
}
