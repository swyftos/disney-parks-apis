package com.disney.wdpro.eservices_ui.olci.component;

import androidx.lifecycle.r1;
import com.disney.wdpro.eservices_ui.olci.domain.repository.RoomRequestRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideRoomRequestViewModelFactory implements e<r1> {
    private final ResortCheckInModule module;
    private final j<RoomRequestRepository> roomRequestRepositoryProvider;

    private ResortCheckInModule_ProvideRoomRequestViewModelFactory(ResortCheckInModule resortCheckInModule, j<RoomRequestRepository> jVar) {
        this.module = resortCheckInModule;
        this.roomRequestRepositoryProvider = jVar;
    }

    public static ResortCheckInModule_ProvideRoomRequestViewModelFactory create(ResortCheckInModule resortCheckInModule, j<RoomRequestRepository> jVar) {
        return new ResortCheckInModule_ProvideRoomRequestViewModelFactory(resortCheckInModule, jVar);
    }

    public static r1 provideRoomRequestViewModel(ResortCheckInModule resortCheckInModule, RoomRequestRepository roomRequestRepository) {
        return (r1) i.e(resortCheckInModule.provideRoomRequestViewModel(roomRequestRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m130get() {
        return provideRoomRequestViewModel(this.module, (RoomRequestRepository) this.roomRequestRepositoryProvider.get());
    }
}
