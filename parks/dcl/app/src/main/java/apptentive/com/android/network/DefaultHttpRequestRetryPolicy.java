package apptentive.com.android.network;

import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.random.Random;

/* JADX INFO: compiled from: DefaultHttpRequestRetryPolicy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0002\u0010\u0007J\u0014\u0010\b\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\t\u001a\u00020\u0003H\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lapptentive/com/android/network/DefaultHttpRequestRetryPolicy;", "Lapptentive/com/android/network/HttpRequestRetryPolicy;", "maxNumRetries", "", "retryDelay", "", "Lapptentive/com/android/core/TimeInterval;", "(ID)V", "getRetryDelay", "numRetries", "shouldRetry", "", AnalyticsAttribute.STATUS_CODE_ATTRIBUTE, "Companion", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultHttpRequestRetryPolicy implements HttpRequestRetryPolicy {
    private final int maxNumRetries;
    private final double retryDelay;

    public DefaultHttpRequestRetryPolicy() {
        this(0, FolioConstants.AMOUNT_ZERO, 3, null);
    }

    public DefaultHttpRequestRetryPolicy(int i, double d) {
        this.maxNumRetries = i;
        this.retryDelay = d;
    }

    public /* synthetic */ DefaultHttpRequestRetryPolicy(int i, double d, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 5 : i, (i2 & 2) != 0 ? 10.0d : d);
    }

    @Override // apptentive.com.android.network.HttpRequestRetryPolicy
    public boolean shouldRetry(int statusCode, int numRetries) {
        if (400 <= statusCode && statusCode < 500) {
            return false;
        }
        int i = this.maxNumRetries;
        return i == -1 || numRetries < i;
    }

    @Override // apptentive.com.android.network.HttpRequestRetryPolicy
    public double getRetryDelay(int numRetries) {
        return (Math.min(600.0d, this.retryDelay * Math.pow(2.0d, numRetries)) / ((double) 2)) * (Random.INSTANCE.nextDouble() + 1.0d);
    }
}
