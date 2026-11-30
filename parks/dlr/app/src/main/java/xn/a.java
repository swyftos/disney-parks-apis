package xn;

import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.v;
import com.disney.wdpro.httpclient.w;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class a implements w {
    private final com.disney.wdpro.commons.i18n.a locale;

    public a(com.disney.wdpro.commons.i18n.a aVar) {
        this.locale = aVar;
    }

    public void intercept(d0<?> d0Var) throws v {
        d0Var.k("Accept-Language", this.locale.d());
    }

    public boolean interceptResponse(int i) {
        return false;
    }

    public boolean shouldRetryRequest() {
        return false;
    }

    public void intercept(f0<?> f0Var) throws v {
    }
}
