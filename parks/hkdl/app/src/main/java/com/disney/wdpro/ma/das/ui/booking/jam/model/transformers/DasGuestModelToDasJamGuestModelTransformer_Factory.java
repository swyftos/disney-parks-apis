package com.disney.wdpro.ma.das.ui.booking.jam.model.transformers;

import com.disney.wdpro.ma.das.domain.repositories.party.DasGuestImageAssetHelper;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasGuestModelToDasJamGuestModelTransformer_Factory implements e<DasGuestModelToDasJamGuestModelTransformer> {
    private final j<DasConflictTypeToDasJamConflictTypeTransformer> dasConflictTransformerProvider;
    private final j<DasDestination> dasDestinationProvider;
    private final j<DasGuestImageAssetHelper> imageAssetHelperProvider;

    private DasGuestModelToDasJamGuestModelTransformer_Factory(j<DasConflictTypeToDasJamConflictTypeTransformer> jVar, j<DasGuestImageAssetHelper> jVar2, j<DasDestination> jVar3) {
        this.dasConflictTransformerProvider = jVar;
        this.imageAssetHelperProvider = jVar2;
        this.dasDestinationProvider = jVar3;
    }

    public static DasGuestModelToDasJamGuestModelTransformer_Factory create(j<DasConflictTypeToDasJamConflictTypeTransformer> jVar, j<DasGuestImageAssetHelper> jVar2, j<DasDestination> jVar3) {
        return new DasGuestModelToDasJamGuestModelTransformer_Factory(jVar, jVar2, jVar3);
    }

    public static DasGuestModelToDasJamGuestModelTransformer newInstance(DasConflictTypeToDasJamConflictTypeTransformer dasConflictTypeToDasJamConflictTypeTransformer, DasGuestImageAssetHelper dasGuestImageAssetHelper, DasDestination dasDestination) {
        return new DasGuestModelToDasJamGuestModelTransformer(dasConflictTypeToDasJamConflictTypeTransformer, dasGuestImageAssetHelper, dasDestination);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasGuestModelToDasJamGuestModelTransformer m75get() {
        return newInstance((DasConflictTypeToDasJamConflictTypeTransformer) this.dasConflictTransformerProvider.get(), (DasGuestImageAssetHelper) this.imageAssetHelperProvider.get(), (DasDestination) this.dasDestinationProvider.get());
    }
}
