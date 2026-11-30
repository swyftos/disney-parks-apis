package com.disney.wdpro.eservices_ui.olci.viewmodels;

import com.disney.wdpro.eservices_ui.olci.domain.repository.RoomRequestRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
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
    public RoomRequestViewModel m277get() {
        return newInstance((RoomRequestRepository) this.roomRequestRepositoryProvider.get());
    }
}
