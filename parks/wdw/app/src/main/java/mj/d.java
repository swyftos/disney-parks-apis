package mj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lmj/d;", ResidentOffersDataFactory.EMPTY_STRING, "Lvi/b;", "errorAnalysisLibraryInterface", "<init>", "(Lvi/b;)V", ResidentOffersDataFactory.EMPTY_STRING, "name", ResidentOffersDataFactory.EMPTY_STRING, "size", "maxSize", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Ljava/lang/String;JJ)V", "Lwi/b;", "event", "processingTime", "b", "(Lwi/b;J)V", "Lmj/b;", "data", "a", "(Lmj/b;)V", "Lvi/b;", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d {

    @NotNull
    private static final ClosedFloatingPointRange<Double> c = RangesKt.rangeTo(Double.NEGATIVE_INFINITY, 0.4d);

    @NotNull
    private static final ClosedFloatingPointRange<Double> d = RangesKt.rangeTo(0.4d, 1.0d);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final vi.b errorAnalysisLibraryInterface;

    public d(vi.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "errorAnalysisLibraryInterface");
        this.errorAnalysisLibraryInterface = bVar;
    }

    public final void a(b data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.errorAnalysisLibraryInterface.g("api_error_collection_duration", data);
    }

    public final void b(wi.b event, long processingTime) {
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        if (processingTime < 70) {
            i = 1;
        } else {
            i = processingTime < 100 ? 2 : 3;
        }
        vi.b bVar = this.errorAnalysisLibraryInterface;
        vi.b.c cVar = vi.b.c.WARN;
        Pair pair = TuplesKt.to("endpoint", event.getUrl());
        Pair pair2 = TuplesKt.to("processDuration", Long.valueOf(processingTime));
        byte[] requestBody = event.getRequestBody();
        Pair pair3 = TuplesKt.to("requestBodySize", Integer.valueOf(requestBody != null ? requestBody.length : 0));
        byte[] responseBody = event.getResponseBody();
        vi.b.C0326b.a(bVar, cVar, "Disabling body attributes collection due to high impact", null, null, null, MapsKt.mapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to("responseBodySize", Integer.valueOf(responseBody != null ? responseBody.length : 0)), TuplesKt.to("durationLevel", Integer.valueOf(i))}), 28, null);
    }

    public final void c(String name, long size, long maxSize) {
        int i;
        Intrinsics.checkNotNullParameter(name, "name");
        float f = maxSize == 0 ? 0.0f : (size - maxSize) / maxSize;
        if (RangesKt.doubleRangeContains(c, f)) {
            i = 1;
        } else {
            i = RangesKt.doubleRangeContains(d, f) ? 2 : 3;
        }
        this.errorAnalysisLibraryInterface.g(name, Integer.valueOf(i));
    }
}
