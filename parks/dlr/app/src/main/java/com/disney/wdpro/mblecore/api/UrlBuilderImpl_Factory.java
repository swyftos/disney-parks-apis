package com.disney.wdpro.mblecore.api;

import com.disney.wdpro.mblecore.common.MbleCoreEnvironment;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class UrlBuilderImpl_Factory implements e<UrlBuilderImpl> {
    private final j<MbleCoreEnvironment> environmentProvider;

    private UrlBuilderImpl_Factory(j<MbleCoreEnvironment> jVar) {
        this.environmentProvider = jVar;
    }

    public static UrlBuilderImpl_Factory create(j<MbleCoreEnvironment> jVar) {
        return new UrlBuilderImpl_Factory(jVar);
    }

    public static UrlBuilderImpl newInstance(MbleCoreEnvironment mbleCoreEnvironment) {
        return new UrlBuilderImpl(mbleCoreEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UrlBuilderImpl m39get() {
        return newInstance((MbleCoreEnvironment) this.environmentProvider.get());
    }
}
