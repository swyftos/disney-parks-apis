package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoCvsResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoYamatoResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentResult;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface V0 {
    String A3();

    void D3(Date date);

    Date F3();

    PhotoYamatoResponse Ha();

    PhotoAtmResponse Oi();

    void Ta(PhotoYamatoResponse photoYamatoResponse);

    void Vf(PhotoPaymentResult photoPaymentResult);

    PhotoCvsResponse Ya();

    void ad(PhotoCvsResponse photoCvsResponse);

    void b3(String str);

    PhotoPaymentResult ba();

    void im(PhotoAtmResponse photoAtmResponse);
}
