package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoCvsResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoYamatoResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentResult;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderCheckoutResponseRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface V0 {
    String A3();

    void D3(Date date);

    Date F3();

    void Mm(PhotoAtmResponse photoAtmResponse);

    PhotoYamatoResponse Qa();

    void b3(String str);

    void db(PhotoYamatoResponse photoYamatoResponse);

    PhotoPaymentResult ia();

    PhotoCvsResponse ib();

    void mg(PhotoPaymentResult photoPaymentResult);

    void nd(PhotoCvsResponse photoCvsResponse);

    PhotoAtmResponse nj();
}
