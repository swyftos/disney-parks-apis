package oj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\fB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Loj/c;", ResidentOffersDataFactory.EMPTY_STRING, "Lbj/a;", "httpConnection", "<init>", "(Lbj/a;)V", ResidentOffersDataFactory.EMPTY_STRING, "endpoint", ResidentOffersDataFactory.EMPTY_STRING, "data", ResidentOffersDataFactory.EMPTY_STRING, "isLogVisualizerEnabled", "a", "(Ljava/lang/String;[BZ)Z", "Lbj/a;", "Lcj/c;", "b", "Lcj/c;", "logger", "c", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final bj.a httpConnection;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger;

    public c(bj.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "httpConnection");
        this.httpConnection = aVar;
        this.logger = new cj.c("CrashDataUploader");
    }

    public final boolean a(String endpoint, byte[] data, boolean isLogVisualizerEnabled) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(data, "data");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (isLogVisualizerEnabled) {
            linkedHashMap.put("cs-log-request", "true");
        }
        Throwable exception = this.httpConnection.h(endpoint, data, "1", linkedHashMap).getException();
        if (exception == null) {
            return true;
        }
        this.logger.i(exception, "Failed to send the crash event data to: " + endpoint);
        return false;
    }

    public /* synthetic */ c(bj.a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new bj.a() : aVar);
    }
}
