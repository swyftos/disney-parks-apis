package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface Q0 {
    /* JADX INFO: renamed from: Ch */
    W<PhotoImageV2> getPhotos();

    void F4(W<PhotoFacility> w10);

    /* JADX INFO: renamed from: s5 */
    W<PhotoFacility> getFacilities();

    void we(W<PhotoImageV2> w10);
}
