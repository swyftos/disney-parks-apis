package com.disney.wdpro.eservices_ui.olci.viewmodels;

import com.disney.wdpro.eservices_ui.olci.domain.repository.RoomRequestRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class RoomRequestViewModel_Factory implements e<RoomRequestViewModel> {
    private final j<RoomRequestRepository> roomRequestRepositoryProvider;

    private RoomRequestViewModel_Factory(j<RoomRequestRepository> jVar) {
        this.roomRequestRepositoryProvider = jVar;
    }

    public static RoomRequestViewModel_Factory create(j<RoomRequestRepository> jVar) {
        return new RoomRequestViewModel_Factory(jVar);
    }

    public static RoomRequestViewModel newInstance(RoomRequestRepository roomRequestRepository) {
        return new RoomRequestViewModel(roomRequestRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RoomRequestViewModel m375get() {
        return newInstance((RoomRequestRepository) this.roomRequestRepositoryProvider.get());
    }
}
