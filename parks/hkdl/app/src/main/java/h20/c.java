package h20;

import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.v;
import com.disney.wdpro.httpclient.w;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class c implements w {
    private final String value;

    public c(String str) {
        this.value = str;
    }

    public void intercept(d0<?> d0Var) {
        d0Var.k("X-Disney-Internal-PoolOverride-WDPROAPI", this.value);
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
