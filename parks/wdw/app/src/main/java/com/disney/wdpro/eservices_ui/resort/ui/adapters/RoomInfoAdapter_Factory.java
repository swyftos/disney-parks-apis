package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import com.disney.wdpro.eservices_ui.resort.mvp.presenter.RoomInfoAdapterPresenter;

/* JADX INFO: loaded from: classes3.dex */
public final class RoomInfoAdapter_Factory implements jm0.e<RoomInfoAdapter> {
    private final jm0.j<RoomInfoAdapterPresenter> presenterProvider;

    private RoomInfoAdapter_Factory(jm0.j<RoomInfoAdapterPresenter> jVar) {
        this.presenterProvider = jVar;
    }

    public static RoomInfoAdapter_Factory create(jm0.j<RoomInfoAdapterPresenter> jVar) {
        return new RoomInfoAdapter_Factory(jVar);
    }

    public static RoomInfoAdapter newInstance(RoomInfoAdapterPresenter roomInfoAdapterPresenter) {
        return new RoomInfoAdapter(roomInfoAdapterPresenter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RoomInfoAdapter m383get() {
        return newInstance((RoomInfoAdapterPresenter) this.presenterProvider.get());
    }
}
