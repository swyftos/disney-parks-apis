package no;

import com.disney.wdpro.httpclient.c0;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.u;
import com.disney.wdpro.httpclient.v;

/* JADX INFO: loaded from: classes3.dex */
public class a implements v {
    private final com.disney.wdpro.commons.i18n.a locale;

    public a(com.disney.wdpro.commons.i18n.a aVar) {
        this.locale = aVar;
    }

    @Override // com.disney.wdpro.httpclient.d0
    public void intercept(c0<?> c0Var) throws u {
        c0Var.k("Accept-Language", this.locale.d());
    }

    @Override // com.disney.wdpro.httpclient.f0
    public boolean interceptResponse(int i) {
        return false;
    }

    @Override // com.disney.wdpro.httpclient.f0
    public boolean shouldRetryRequest() {
        return false;
    }

    @Override // com.disney.wdpro.httpclient.f0
    public void intercept(e0<?> e0Var) throws u {
    }
}
