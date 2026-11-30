package z30;

import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.v;
import com.disney.wdpro.httpclient.w;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class c implements w {
    public static final String PRODC_HEADER_VALUE = "CCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCC";
    private static final String SOFT_LAUNCH_HEADER_KEY = "X-Disney-Internal-PoolOverride-WDPROAPI";
    public static final String SOFT_LAUNCH_HEADER_VALUE = "YYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYY";
    private final String value;

    public c(String str) {
        this.value = str;
    }

    public void intercept(d0<?> d0Var) {
        d0Var.k(SOFT_LAUNCH_HEADER_KEY, this.value);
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
