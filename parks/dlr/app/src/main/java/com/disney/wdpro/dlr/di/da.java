package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.component.ResortConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class da implements tk0.e<ResortConfiguration> {
    private final tk0.j<Context> contextProvider;
    private final t9 module;

    private da(t9 t9Var, tk0.j<Context> jVar) {
        this.module = t9Var;
        this.contextProvider = jVar;
    }

    public static da a(t9 t9Var, tk0.j<Context> jVar) {
        return new da(t9Var, jVar);
    }

    public static ResortConfiguration c(t9 t9Var, Context context) {
        return (ResortConfiguration) tk0.i.e(t9Var.j(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ResortConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
