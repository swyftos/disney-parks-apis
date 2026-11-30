package n40;

import com.disney.wdpro.httpclient.c0;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.u;
import com.disney.wdpro.httpclient.v;

/* JADX INFO: loaded from: classes22.dex */
public class c implements v {
    public static final String PRODC_HEADER_VALUE = "CCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCC";
    private static final String SOFT_LAUNCH_HEADER_KEY = "X-Disney-Internal-PoolOverride-WDPROAPI";
    public static final String SOFT_LAUNCH_HEADER_VALUE = "YYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYY";
    private final String value;

    public c(String str) {
        this.value = str;
    }

    public void intercept(c0<?> c0Var) {
        c0Var.k(SOFT_LAUNCH_HEADER_KEY, this.value);
    }

    public boolean interceptResponse(int i) {
        return false;
    }

    public boolean shouldRetryRequest() {
        return false;
    }

    public void intercept(e0<?> e0Var) throws u {
    }
}
