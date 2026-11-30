package com.disney.wdpro.virtualqueue.ui.redeem;

import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class BarcodeAdapter_Factory_Factory implements e<BarcodeAdapter.Factory> {
    private final j<FacilityUtils> facilityUtilsProvider;
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final j<PicassoUtils> picassoUtilsProvider;
    private final j<QRCodeHelper> qrCodeHelperProvider;

    private BarcodeAdapter_Factory_Factory(j<PicassoUtils> jVar, j<LinkedGuestUtils> jVar2, j<FacilityUtils> jVar3, j<QRCodeHelper> jVar4) {
        this.picassoUtilsProvider = jVar;
        this.linkedGuestUtilsProvider = jVar2;
        this.facilityUtilsProvider = jVar3;
        this.qrCodeHelperProvider = jVar4;
    }

    public static BarcodeAdapter_Factory_Factory create(j<PicassoUtils> jVar, j<LinkedGuestUtils> jVar2, j<FacilityUtils> jVar3, j<QRCodeHelper> jVar4) {
        return new BarcodeAdapter_Factory_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static BarcodeAdapter.Factory newInstance(PicassoUtils picassoUtils, LinkedGuestUtils linkedGuestUtils, FacilityUtils facilityUtils, QRCodeHelper qRCodeHelper) {
        return new BarcodeAdapter.Factory(picassoUtils, linkedGuestUtils, facilityUtils, qRCodeHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BarcodeAdapter.Factory m280get() {
        return newInstance((PicassoUtils) this.picassoUtilsProvider.get(), (LinkedGuestUtils) this.linkedGuestUtilsProvider.get(), (FacilityUtils) this.facilityUtilsProvider.get(), (QRCodeHelper) this.qrCodeHelperProvider.get());
    }
}
