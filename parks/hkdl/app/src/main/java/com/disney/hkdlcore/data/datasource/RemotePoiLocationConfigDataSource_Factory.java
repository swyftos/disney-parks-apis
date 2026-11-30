package com.disney.hkdlcore.data.datasource;

import android.content.Context;
import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class RemotePoiLocationConfigDataSource_Factory implements e<RemotePoiLocationConfigDataSource> {
    private final j<Context> contextProvider;
    private final j<NetworkManager> networkManagerProvider;

    private RemotePoiLocationConfigDataSource_Factory(j<Context> jVar, j<NetworkManager> jVar2) {
        this.contextProvider = jVar;
        this.networkManagerProvider = jVar2;
    }

    public static RemotePoiLocationConfigDataSource_Factory create(j<Context> jVar, j<NetworkManager> jVar2) {
        return new RemotePoiLocationConfigDataSource_Factory(jVar, jVar2);
    }

    public static RemotePoiLocationConfigDataSource newInstance(Context context, NetworkManager networkManager) {
        return new RemotePoiLocationConfigDataSource(context, networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemotePoiLocationConfigDataSource m276get() {
        return newInstance((Context) this.contextProvider.get(), (NetworkManager) this.networkManagerProvider.get());
    }
}
