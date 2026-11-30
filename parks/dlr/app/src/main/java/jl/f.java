package jl;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class f implements tk0.e<com.disney.wdpro.async_messaging.salesforce.k> {
    private final tk0.j<Context> contextProvider;
    private final a module;

    private f(a aVar, tk0.j<Context> jVar) {
        this.module = aVar;
        this.contextProvider = jVar;
    }

    public static f a(a aVar, tk0.j<Context> jVar) {
        return new f(aVar, jVar);
    }

    public static com.disney.wdpro.async_messaging.salesforce.k c(a aVar, Context context) {
        return (com.disney.wdpro.async_messaging.salesforce.k) tk0.i.e(aVar.e(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.async_messaging.salesforce.k get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
