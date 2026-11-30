package com.disney.wdpro.eservices_ui.olci.data.datasource.local.content;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class CheckInStaticCopiesLocalDataSourceImpl_Factory implements e<CheckInStaticCopiesLocalDataSourceImpl> {
    private final j<Context> contextProvider;

    private CheckInStaticCopiesLocalDataSourceImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static CheckInStaticCopiesLocalDataSourceImpl_Factory create(j<Context> jVar) {
        return new CheckInStaticCopiesLocalDataSourceImpl_Factory(jVar);
    }

    public static CheckInStaticCopiesLocalDataSourceImpl newInstance(Context context) {
        return new CheckInStaticCopiesLocalDataSourceImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInStaticCopiesLocalDataSourceImpl m49get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
