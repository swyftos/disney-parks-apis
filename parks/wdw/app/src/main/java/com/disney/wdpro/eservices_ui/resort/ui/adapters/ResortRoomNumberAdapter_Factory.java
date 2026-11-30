package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import android.content.Context;
import com.disney.wdpro.eservices_ui.resort.mvp.presenter.RoomNumberAdapterPresenter;
import com.disney.wdpro.eservices_ui.resort.utils.DelayedCommand;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortRoomNumberAdapter_Factory implements jm0.e<ResortRoomNumberAdapter> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<DelayedCommand.Factory> delayedCommandFactoryProvider;
    private final jm0.j<RoomNumberAdapterPresenter> presenterProvider;

    private ResortRoomNumberAdapter_Factory(jm0.j<Context> jVar, jm0.j<RoomNumberAdapterPresenter> jVar2, jm0.j<DelayedCommand.Factory> jVar3) {
        this.contextProvider = jVar;
        this.presenterProvider = jVar2;
        this.delayedCommandFactoryProvider = jVar3;
    }

    public static ResortRoomNumberAdapter_Factory create(jm0.j<Context> jVar, jm0.j<RoomNumberAdapterPresenter> jVar2, jm0.j<DelayedCommand.Factory> jVar3) {
        return new ResortRoomNumberAdapter_Factory(jVar, jVar2, jVar3);
    }

    public static ResortRoomNumberAdapter newInstance(Context context, RoomNumberAdapterPresenter roomNumberAdapterPresenter, DelayedCommand.Factory factory) {
        return new ResortRoomNumberAdapter(context, roomNumberAdapterPresenter, factory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortRoomNumberAdapter m381get() {
        return newInstance((Context) this.contextProvider.get(), (RoomNumberAdapterPresenter) this.presenterProvider.get(), (DelayedCommand.Factory) this.delayedCommandFactoryProvider.get());
    }
}
