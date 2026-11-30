package jl;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class v implements tk0.e<ll.d> {
    private final tk0.j<Context> contextProvider;
    private final l module;

    private v(l lVar, tk0.j<Context> jVar) {
        this.module = lVar;
        this.contextProvider = jVar;
    }

    public static v a(l lVar, tk0.j<Context> jVar) {
        return new v(lVar, jVar);
    }

    public static ll.d c(l lVar, Context context) {
        return (ll.d) tk0.i.e(lVar.j(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ll.d get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
