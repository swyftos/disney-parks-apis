package bj;

import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lbj/g;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "endpoint", ResidentOffersDataFactory.EMPTY_STRING, "headers", ResidentOffersDataFactory.EMPTY_STRING, "timeoutConnect", "timeoutRead", "<init>", "(Ljava/lang/String;Ljava/util/Map;II)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "Ljava/util/Map;", "()Ljava/util/Map;", "c", "I", "()I", "d", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String endpoint;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Map<String, String> headers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int timeoutConnect;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int timeoutRead;

    public g(String str, Map<String, String> map, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "endpoint");
        Intrinsics.checkNotNullParameter(map, "headers");
        this.endpoint = str;
        this.headers = map;
        this.timeoutConnect = i;
        this.timeoutRead = i2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEndpoint() {
        return this.endpoint;
    }

    @NotNull
    public final Map<String, String> b() {
        return this.headers;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getTimeoutConnect() {
        return this.timeoutConnect;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getTimeoutRead() {
        return this.timeoutRead;
    }

    public /* synthetic */ g(String str, Map map, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? MapsKt.emptyMap() : map, (i3 & 4) != 0 ? ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT : i, (i3 & 8) != 0 ? 10000 : i2);
    }
}
