package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;
import com.disney.wdpro.virtualqueue.ui.redeem.BarcodeAdapter;
import com.disney.wdpro.virtualqueue.ui.redeem.QRCodeHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class RedeemFragmentModule_ProvidesBarcodeAdapterFactory$virtual_queue_lib_releaseFactory implements e<BarcodeAdapter.Factory> {
    private final j<FacilityUtils> facilityUtilsProvider;
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final RedeemFragmentModule module;
    private final j<PicassoUtils> picassoUtilsProvider;
    private final j<QRCodeHelper> qrCodeHelperProvider;

    private RedeemFragmentModule_ProvidesBarcodeAdapterFactory$virtual_queue_lib_releaseFactory(RedeemFragmentModule redeemFragmentModule, j<PicassoUtils> jVar, j<LinkedGuestUtils> jVar2, j<FacilityUtils> jVar3, j<QRCodeHelper> jVar4) {
        this.module = redeemFragmentModule;
        this.picassoUtilsProvider = jVar;
        this.linkedGuestUtilsProvider = jVar2;
        this.facilityUtilsProvider = jVar3;
        this.qrCodeHelperProvider = jVar4;
    }

    public static RedeemFragmentModule_ProvidesBarcodeAdapterFactory$virtual_queue_lib_releaseFactory create(RedeemFragmentModule redeemFragmentModule, j<PicassoUtils> jVar, j<LinkedGuestUtils> jVar2, j<FacilityUtils> jVar3, j<QRCodeHelper> jVar4) {
        return new RedeemFragmentModule_ProvidesBarcodeAdapterFactory$virtual_queue_lib_releaseFactory(redeemFragmentModule, jVar, jVar2, jVar3, jVar4);
    }

    public static BarcodeAdapter.Factory providesBarcodeAdapterFactory$virtual_queue_lib_release(RedeemFragmentModule redeemFragmentModule, PicassoUtils picassoUtils, LinkedGuestUtils linkedGuestUtils, FacilityUtils facilityUtils, QRCodeHelper qRCodeHelper) {
        return (BarcodeAdapter.Factory) i.e(redeemFragmentModule.providesBarcodeAdapterFactory$virtual_queue_lib_release(picassoUtils, linkedGuestUtils, facilityUtils, qRCodeHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BarcodeAdapter.Factory m142get() {
        return providesBarcodeAdapterFactory$virtual_queue_lib_release(this.module, (PicassoUtils) this.picassoUtilsProvider.get(), (LinkedGuestUtils) this.linkedGuestUtilsProvider.get(), (FacilityUtils) this.facilityUtilsProvider.get(), (QRCodeHelper) this.qrCodeHelperProvider.get());
    }
}
