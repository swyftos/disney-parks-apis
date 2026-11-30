package com.disney.wdpro.ma.support.list_ui.adapter.factory;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
public final class MADisplayMessageViewTypeFactory_Factory implements e<MADisplayMessageViewTypeFactory> {
    private final j<Context> contextProvider;

    private MADisplayMessageViewTypeFactory_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static MADisplayMessageViewTypeFactory_Factory create(j<Context> jVar) {
        return new MADisplayMessageViewTypeFactory_Factory(jVar);
    }

    public static MADisplayMessageViewTypeFactory newInstance(Context context) {
        return new MADisplayMessageViewTypeFactory(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADisplayMessageViewTypeFactory m26get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
