package com.squareup.picasso;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes31.dex */
public final class PicassoDownloader_Factory implements e<PicassoDownloader> {
    private final j<Context> contextProvider;
    private final j<com.disney.wdpro.park.monitor.j> speedTrackerProvider;

    private PicassoDownloader_Factory(j<Context> jVar, j<com.disney.wdpro.park.monitor.j> jVar2) {
        this.contextProvider = jVar;
        this.speedTrackerProvider = jVar2;
    }

    public static PicassoDownloader_Factory create(j<Context> jVar, j<com.disney.wdpro.park.monitor.j> jVar2) {
        return new PicassoDownloader_Factory(jVar, jVar2);
    }

    public static PicassoDownloader newInstance(Context context, com.disney.wdpro.park.monitor.j jVar) {
        return new PicassoDownloader(context, jVar);
    }

    @Override // javax.inject.Provider
    public PicassoDownloader get() {
        return newInstance(this.contextProvider.get(), this.speedTrackerProvider.get());
    }
}
