package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.PhotoCareerCharSet;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoProduct;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoMasterResponseRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface R0 {
    /* JADX INFO: renamed from: L8 */
    W<PhotoPaymentConvenienceStore> getPaymentConvenienceStores();

    /* JADX INFO: renamed from: Wj */
    W<PhotoDeliveryTimeBand> getDeliveryTimeBands();

    void Z7(W<PhotoCareerCharSet> w);

    /* JADX INFO: renamed from: Zd */
    W<PhotoCareerCharSet> getPhotoCareerCharSets();

    void c6(W<PhotoProduct> w);

    void jf(W<PhotoDeliveryTimeBand> w);

    void s7(W<PhotoPaymentConvenienceStore> w);

    /* JADX INFO: renamed from: u6 */
    W<PhotoProduct> getProducts();
}
