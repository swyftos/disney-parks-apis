package com.disney.wdpro.dine.mvvm.common.binder;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class EmptyViewBinder_Factory implements e<EmptyViewBinder> {
    private final j<Context> contextProvider;

    private EmptyViewBinder_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static EmptyViewBinder_Factory create(j<Context> jVar) {
        return new EmptyViewBinder_Factory(jVar);
    }

    public static EmptyViewBinder newInstance(Context context) {
        return new EmptyViewBinder(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EmptyViewBinder m244get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
