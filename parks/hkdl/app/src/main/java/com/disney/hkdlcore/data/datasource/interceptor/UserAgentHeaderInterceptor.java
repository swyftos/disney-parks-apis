package com.disney.hkdlcore.data.datasource.interceptor;

import android.os.Build;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.datasource.LocalPackageDataSource;
import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.w;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/hkdlcore/data/datasource/interceptor/UserAgentHeaderInterceptor;", "Lcom/disney/wdpro/httpclient/w;", "Lcom/disney/hkdlcore/data/datasource/LocalPackageDataSource;", "localPackageDataSource", "<init>", "(Lcom/disney/hkdlcore/data/datasource/LocalPackageDataSource;)V", C4Constants.LogDomain.DEFAULT, "userAgentHeader", "()Ljava/lang/String;", "Lcom/disney/wdpro/httpclient/d0;", "request", C4Constants.LogDomain.DEFAULT, "intercept", "(Lcom/disney/wdpro/httpclient/d0;)V", "Lcom/disney/wdpro/httpclient/f0;", "response", "(Lcom/disney/wdpro/httpclient/f0;)V", C4Constants.LogDomain.DEFAULT, "statusCode", C4Constants.LogDomain.DEFAULT, "interceptResponse", "(I)Z", "shouldRetryRequest", "()Z", "Lcom/disney/hkdlcore/data/datasource/LocalPackageDataSource;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class UserAgentHeaderInterceptor implements w {
    public static final int $stable = 8;
    private final LocalPackageDataSource localPackageDataSource;

    @Inject
    public UserAgentHeaderInterceptor(LocalPackageDataSource localPackageDataSource) {
        Intrinsics.checkNotNullParameter(localPackageDataSource, "localPackageDataSource");
        this.localPackageDataSource = localPackageDataSource;
    }

    private final String userAgentHeader() {
        StringBuilder sb = new StringBuilder();
        sb.append(Build.MANUFACTURER + " " + Build.MODEL);
        sb.append("/");
        sb.append(Build.VERSION.RELEASE);
        String str = this.localPackageDataSource.packageName() + "/Android/" + this.localPackageDataSource.versionName() + "/" + sb.toString();
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    public void intercept(f0<?> response) {
    }

    public /* bridge */ /* synthetic */ void interceptException(IOException iOException) {
        super/*com.disney.wdpro.httpclient.g0*/.interceptException(iOException);
    }

    public boolean interceptResponse(int statusCode) {
        return false;
    }

    public /* bridge */ /* synthetic */ void responseBodyEnd() {
        super/*com.disney.wdpro.httpclient.g0*/.responseBodyEnd();
    }

    public /* bridge */ /* synthetic */ void responseBodyStart() {
        super/*com.disney.wdpro.httpclient.g0*/.responseBodyStart();
    }

    public boolean shouldRetryRequest() {
        return false;
    }

    public void intercept(d0<?> request) {
        if (request != null) {
            request.k("User-Agent", userAgentHeader());
        }
    }
}
