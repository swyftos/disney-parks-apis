package com.disney.wdpro.eservices_ui.key.mvp.presenter;

import com.disney.wdpro.eservices_ui.key.mvp.model.MultiRoomModel;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class MultiRoomPresenter_Factory implements jm0.e<MultiRoomPresenter> {
    private final j<MultiRoomModel> modelProvider;

    private MultiRoomPresenter_Factory(j<MultiRoomModel> jVar) {
        this.modelProvider = jVar;
    }

    public static MultiRoomPresenter_Factory create(j<MultiRoomModel> jVar) {
        return new MultiRoomPresenter_Factory(jVar);
    }

    public static MultiRoomPresenter newInstance(MultiRoomModel multiRoomModel) {
        return new MultiRoomPresenter(multiRoomModel);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MultiRoomPresenter m86get() {
        return newInstance((MultiRoomModel) this.modelProvider.get());
    }
}
