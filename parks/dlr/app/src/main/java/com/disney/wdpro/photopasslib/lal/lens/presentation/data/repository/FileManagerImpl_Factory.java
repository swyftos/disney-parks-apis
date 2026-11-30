package com.disney.wdpro.photopasslib.lal.lens.presentation.data.repository;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class FileManagerImpl_Factory implements e<FileManagerImpl> {
    private final j<Context> contextProvider;

    private FileManagerImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static FileManagerImpl_Factory create(j<Context> jVar) {
        return new FileManagerImpl_Factory(jVar);
    }

    public static FileManagerImpl newInstance(Context context) {
        return new FileManagerImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FileManagerImpl m401get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
