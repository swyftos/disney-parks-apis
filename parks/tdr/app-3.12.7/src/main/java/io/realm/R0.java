package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.PhotoCareerCharSet;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoProduct;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface R0 {
    /* JADX INFO: renamed from: P8 */
    W<PhotoPaymentConvenienceStore> getPaymentConvenienceStores();

    void c6(W<PhotoProduct> w10);

    void d8(W<PhotoCareerCharSet> w10);

    /* JADX INFO: renamed from: ne */
    W<PhotoCareerCharSet> getPhotoCareerCharSets();

    void t7(W<PhotoPaymentConvenienceStore> w10);

    /* JADX INFO: renamed from: u6 */
    W<PhotoProduct> getProducts();

    /* JADX INFO: renamed from: wk */
    W<PhotoDeliveryTimeBand> getDeliveryTimeBands();

    void zf(W<PhotoDeliveryTimeBand> w10);
}
