package ln;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.park.j6;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\nB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0014"}, d2 = {"Lln/a;", "Lcom/disney/wdpro/park/j6;", "Lln/c;", "dlrParkReservationEnvironment", "Lcom/disney/wdpro/httpclient/y;", "httpApiClient", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lln/c;Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/httpclient/authentication/f;)V", "a", "()Lcom/disney/wdpro/park/j6;", "b", "", "clearCache", "()V", "Lln/c;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Companion", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements j6 {

    @NotNull
    private static final String GUEST_PATH = "/v2/guests/";

    @NotNull
    private static final String RESERVATIONS_PATH = "reservations";

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final c dlrParkReservationEnvironment;

    @NotNull
    private final y httpApiClient;

    @Inject
    public a(@NotNull c cVar, @NotNull y yVar, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(cVar, "dlrParkReservationEnvironment");
        Intrinsics.checkNotNullParameter(yVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.dlrParkReservationEnvironment = cVar;
        this.httpApiClient = yVar;
        this.authenticationManager = fVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public j6 noCache() {
        throw new UnsupportedOperationException("Should be handled by proxy");
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j6 preload() {
        throw new UnsupportedOperationException("Should be handled by proxy");
    }

    public void clearCache() {
    }
}
