package com.disney.wdpro.virtualqueue.ui.redeem;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class RedeemAdapter_Factory_Factory implements e<RedeemAdapter.Factory> {
    private final j<BarcodeAdapter.Factory> barcodeAdapterFactoryProvider;

    private RedeemAdapter_Factory_Factory(j<BarcodeAdapter.Factory> jVar) {
        this.barcodeAdapterFactoryProvider = jVar;
    }

    public static RedeemAdapter_Factory_Factory create(j<BarcodeAdapter.Factory> jVar) {
        return new RedeemAdapter_Factory_Factory(jVar);
    }

    public static RedeemAdapter.Factory newInstance(BarcodeAdapter.Factory factory) {
        return new RedeemAdapter.Factory(factory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RedeemAdapter.Factory m269get() {
        return newInstance((BarcodeAdapter.Factory) this.barcodeAdapterFactoryProvider.get());
    }
}
