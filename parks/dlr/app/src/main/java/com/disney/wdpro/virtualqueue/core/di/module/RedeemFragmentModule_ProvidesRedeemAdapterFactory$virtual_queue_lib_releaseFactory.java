package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.ui.redeem.BarcodeAdapter;
import com.disney.wdpro.virtualqueue.ui.redeem.RedeemAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class RedeemFragmentModule_ProvidesRedeemAdapterFactory$virtual_queue_lib_releaseFactory implements e<RedeemAdapter.Factory> {
    private final j<BarcodeAdapter.Factory> barcodeAdapterFactoryProvider;
    private final RedeemFragmentModule module;

    private RedeemFragmentModule_ProvidesRedeemAdapterFactory$virtual_queue_lib_releaseFactory(RedeemFragmentModule redeemFragmentModule, j<BarcodeAdapter.Factory> jVar) {
        this.module = redeemFragmentModule;
        this.barcodeAdapterFactoryProvider = jVar;
    }

    public static RedeemFragmentModule_ProvidesRedeemAdapterFactory$virtual_queue_lib_releaseFactory create(RedeemFragmentModule redeemFragmentModule, j<BarcodeAdapter.Factory> jVar) {
        return new RedeemFragmentModule_ProvidesRedeemAdapterFactory$virtual_queue_lib_releaseFactory(redeemFragmentModule, jVar);
    }

    public static RedeemAdapter.Factory providesRedeemAdapterFactory$virtual_queue_lib_release(RedeemFragmentModule redeemFragmentModule, BarcodeAdapter.Factory factory) {
        return (RedeemAdapter.Factory) i.e(redeemFragmentModule.providesRedeemAdapterFactory$virtual_queue_lib_release(factory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RedeemAdapter.Factory m143get() {
        return providesRedeemAdapterFactory$virtual_queue_lib_release(this.module, (BarcodeAdapter.Factory) this.barcodeAdapterFactoryProvider.get());
    }
}
