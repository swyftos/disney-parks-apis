package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetPhotosResponseV2RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface Q0 {
    void F4(W<PhotoFacility> w);

    /* JADX INFO: renamed from: hh */
    W<PhotoImageV2> getPhotos();

    void ie(W<PhotoImageV2> w);

    /* JADX INFO: renamed from: s5 */
    W<PhotoFacility> getFacilities();
}
