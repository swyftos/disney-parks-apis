package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.photopass_plus.host_app.PhotoPassPlusHostContext;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class s9 implements tk0.e<PhotoPassPlusHostContext> {
    private final tk0.j<Context> contextProvider;
    private final q9 module;

    private s9(q9 q9Var, tk0.j<Context> jVar) {
        this.module = q9Var;
        this.contextProvider = jVar;
    }

    public static s9 a(q9 q9Var, tk0.j<Context> jVar) {
        return new s9(q9Var, jVar);
    }

    public static PhotoPassPlusHostContext c(q9 q9Var, Context context) {
        return (PhotoPassPlusHostContext) tk0.i.e(q9Var.c(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PhotoPassPlusHostContext get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
