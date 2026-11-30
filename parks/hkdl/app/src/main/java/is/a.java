package is;

import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.v;
import com.disney.wdpro.httpclient.w;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class a implements w {
    private final so.a locale;

    public a(so.a aVar) {
        this.locale = aVar;
    }

    @Override // com.disney.wdpro.httpclient.e0
    public void intercept(d0<?> d0Var) throws v {
        d0Var.k("Accept-Language", this.locale.d());
    }

    @Override // com.disney.wdpro.httpclient.g0
    public boolean interceptResponse(int i) {
        return false;
    }

    @Override // com.disney.wdpro.httpclient.g0
    public boolean shouldRetryRequest() {
        return false;
    }

    @Override // com.disney.wdpro.httpclient.g0
    public void intercept(f0<?> f0Var) throws v {
    }
}
