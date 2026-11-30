package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import com.disney.wdpro.eservices_ui.resort.mvp.presenter.DirectToRoomAdapterPresenter;

/* JADX INFO: loaded from: classes3.dex */
public final class DirectToRoomAdapter_Factory implements jm0.e<DirectToRoomAdapter> {
    private final jm0.j<DirectToRoomAdapterPresenter> presenterProvider;

    private DirectToRoomAdapter_Factory(jm0.j<DirectToRoomAdapterPresenter> jVar) {
        this.presenterProvider = jVar;
    }

    public static DirectToRoomAdapter_Factory create(jm0.j<DirectToRoomAdapterPresenter> jVar) {
        return new DirectToRoomAdapter_Factory(jVar);
    }

    public static DirectToRoomAdapter newInstance(DirectToRoomAdapterPresenter directToRoomAdapterPresenter) {
        return new DirectToRoomAdapter(directToRoomAdapterPresenter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DirectToRoomAdapter m369get() {
        return newInstance((DirectToRoomAdapterPresenter) this.presenterProvider.get());
    }
}
