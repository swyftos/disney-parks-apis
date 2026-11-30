package com.disney.wdpro.sag.data.copy;

import android.content.Context;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoCopyProviderImpl_Factory implements e<ScanAndGoCopyProviderImpl> {
    private final j<Context> contextProvider;
    private final j<ScanAndGoRepository> repositoryProvider;

    private ScanAndGoCopyProviderImpl_Factory(j<Context> jVar, j<ScanAndGoRepository> jVar2) {
        this.contextProvider = jVar;
        this.repositoryProvider = jVar2;
    }

    public static ScanAndGoCopyProviderImpl_Factory create(j<Context> jVar, j<ScanAndGoRepository> jVar2) {
        return new ScanAndGoCopyProviderImpl_Factory(jVar, jVar2);
    }

    public static ScanAndGoCopyProviderImpl newInstance(Context context, ScanAndGoRepository scanAndGoRepository) {
        return new ScanAndGoCopyProviderImpl(context, scanAndGoRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoCopyProviderImpl m163get() {
        return newInstance((Context) this.contextProvider.get(), (ScanAndGoRepository) this.repositoryProvider.get());
    }
}
