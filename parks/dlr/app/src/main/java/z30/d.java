package z30;

import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.w;
import com.disney.wdpro.park.monitor.j;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\t\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018¨\u0006\u0019"}, d2 = {"Lz30/d;", "Lcom/disney/wdpro/httpclient/w;", "Lcom/disney/wdpro/park/monitor/j;", "speedTracker", "<init>", "(Lcom/disney/wdpro/park/monitor/j;)V", "Lcom/disney/wdpro/httpclient/d0;", "request", "", "intercept", "(Lcom/disney/wdpro/httpclient/d0;)V", "Lcom/disney/wdpro/httpclient/f0;", "response", "(Lcom/disney/wdpro/httpclient/f0;)V", "", "statusCode", "", "interceptResponse", "(I)Z", "shouldRetryRequest", "()Z", "responseBodyStart", "()V", "responseBodyEnd", "Lcom/disney/wdpro/park/monitor/j;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements w {
    public static final int $stable = 8;

    @NotNull
    private final j speedTracker;

    @Inject
    public d(@NotNull j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "speedTracker");
        this.speedTracker = jVar;
    }

    public void intercept(@Nullable d0<?> request) {
    }

    public boolean interceptResponse(int statusCode) {
        return false;
    }

    public void responseBodyEnd() {
        this.speedTracker.j();
    }

    public void responseBodyStart() {
        this.speedTracker.i(com.disney.wdpro.park.monitor.d.SERVICE);
    }

    public boolean shouldRetryRequest() {
        return false;
    }

    public void intercept(@Nullable f0<?> response) {
    }
}
