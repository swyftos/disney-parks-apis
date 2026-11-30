package tv;

import com.disney.id.android.network.interceptors.AuthorizationInterceptor;
import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.v;
import com.disney.wdpro.httpclient.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\t\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u001c\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0019"}, d2 = {"Ltv/b;", "Lcom/disney/wdpro/httpclient/w;", "Lnx/b;", "authProvider", "<init>", "(Lnx/b;)V", "Lcom/disney/wdpro/httpclient/d0;", "request", "", "intercept", "(Lcom/disney/wdpro/httpclient/d0;)V", "Lcom/disney/wdpro/httpclient/f0;", "response", "(Lcom/disney/wdpro/httpclient/f0;)V", "", "statusCode", "", "interceptResponse", "(I)Z", "shouldRetryRequest", "()Z", "Lnx/b;", "Lcom/disney/wdpro/httpclient/d0;", "Companion", "a", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements w {
    private static final a Companion = new a(null);
    private final nx.b authProvider;
    private d0<?> request;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ltv/b$a;", "", "<init>", "()V", "", AuthorizationInterceptor.BEARER_PREFIX, "Ljava/lang/String;", "", "MAX_RETRIES", "I", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(nx.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "authProvider");
        this.authProvider = bVar;
    }

    @Override // com.disney.wdpro.httpclient.e0
    public void intercept(d0<?> request) throws v {
        this.request = request;
        String accessToken = this.authProvider.getAccessToken();
        if (accessToken == null) {
            throw new v("No a2s access token available.");
        }
        if (request != null) {
            request.k("Authorization", "BEARER " + accessToken);
        }
    }

    @Override // com.disney.wdpro.httpclient.g0
    public boolean interceptResponse(int statusCode) {
        return statusCode == 401 || statusCode == 403;
    }

    @Override // com.disney.wdpro.httpclient.g0
    public boolean shouldRetryRequest() {
        d0<?> d0Var = this.request;
        return (d0Var != null ? d0Var.h() : 0) < 3;
    }

    @Override // com.disney.wdpro.httpclient.g0
    public void intercept(f0<?> response) {
    }
}
