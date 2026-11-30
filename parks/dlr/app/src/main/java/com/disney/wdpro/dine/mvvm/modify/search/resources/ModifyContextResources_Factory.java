package com.disney.wdpro.dine.mvvm.modify.search.resources;

import android.content.Context;
import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyContextResources_Factory implements e<ModifyContextResources> {
    private final j<Context> contextProvider;
    private final j<x> timeProvider;

    private ModifyContextResources_Factory(j<Context> jVar, j<x> jVar2) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static ModifyContextResources_Factory create(j<Context> jVar, j<x> jVar2) {
        return new ModifyContextResources_Factory(jVar, jVar2);
    }

    public static ModifyContextResources newInstance(Context context, x xVar) {
        return new ModifyContextResources(context, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModifyContextResources m372get() {
        return newInstance((Context) this.contextProvider.get(), (x) this.timeProvider.get());
    }
}
