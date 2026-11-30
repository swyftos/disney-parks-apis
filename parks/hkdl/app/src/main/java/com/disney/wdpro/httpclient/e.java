package com.disney.wdpro.httpclient;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\t\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0011\u0010\u0017\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/httpclient/e;", "Lcom/disney/wdpro/httpclient/w;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "<init>", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/httpclient/d0;", "request", "", "intercept", "(Lcom/disney/wdpro/httpclient/d0;)V", "Lcom/disney/wdpro/httpclient/f0;", "response", "(Lcom/disney/wdpro/httpclient/f0;)V", "", "statusCode", "", "interceptResponse", "(I)Z", "shouldRetryRequest", "()Z", "Landroid/content/Context;", "a", "isOnline", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e implements w {
    private final Context context;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/httpclient/e$a;", "Lcom/disney/wdpro/httpclient/v;", "<init>", "()V", "", "serialVersionUID", "J", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends v {
        private final long serialVersionUID = 1;
    }

    @Inject
    public e(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        this.context = context;
    }

    public final boolean a() {
        Object systemService = this.context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // com.disney.wdpro.httpclient.g0
    public void intercept(f0<?> response) throws v {
    }

    @Override // com.disney.wdpro.httpclient.g0
    public boolean interceptResponse(int statusCode) {
        return false;
    }

    @Override // com.disney.wdpro.httpclient.g0
    public boolean shouldRetryRequest() {
        return false;
    }

    @Override // com.disney.wdpro.httpclient.e0
    public void intercept(d0<?> request) throws v {
        if (!a()) {
            throw new a();
        }
    }
}
