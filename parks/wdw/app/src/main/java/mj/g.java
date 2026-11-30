package mj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\u0013B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u0012*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t2\u001a\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0015¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lmj/g;", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/Function0;", ResidentOffersDataFactory.EMPTY_STRING, "msTimer", "Lmj/d;", "telemetrySender", "<init>", "(Lkotlin/jvm/functions/Function0;Lmj/d;)V", "Lwi/b;", "event", "processedEvent", "processingTime", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Lwi/b;Lwi/b;J)V", ResidentOffersDataFactory.EMPTY_STRING, "threshold", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ljava/lang/Number;J)I", "Lkotlin/Function2;", ResidentOffersDataFactory.EMPTY_STRING, "process", "c", "(Lwi/b;Lkotlin/jvm/functions/Function2;)Lwi/b;", "Lkotlin/jvm/functions/Function0;", "Lmj/d;", "Z", "isBodyAttributeCollectionEnabled", "Lcj/c;", "d", "Lcj/c;", "logger", "e", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class g {

    @NotNull
    private static final ClosedFloatingPointRange<Double> f = RangesKt.rangeTo(Double.NEGATIVE_INFINITY, 1.0d);

    @NotNull
    private static final ClosedFloatingPointRange<Double> g = RangesKt.rangeTo(1.0d, 2.0d);

    @NotNull
    private static final ClosedFloatingPointRange<Double> h = RangesKt.rangeTo(2.0d, 4.0d);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Function0<Long> msTimer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final d telemetrySender;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean isBodyAttributeCollectionEnabled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger;

    public g(Function0<Long> function0, d dVar) {
        Intrinsics.checkNotNullParameter(function0, "msTimer");
        Intrinsics.checkNotNullParameter(dVar, "telemetrySender");
        this.msTimer = function0;
        this.telemetrySender = dVar;
        this.isBodyAttributeCollectionEnabled = true;
        this.logger = new cj.c("EventProcessorPerformanceManager");
    }

    private final int a(Number number, long j) {
        double dDoubleValue = j == 0 ? 0.0d : number.doubleValue() / j;
        if (f.contains(Double.valueOf(dDoubleValue))) {
            return 0;
        }
        if (g.contains(Double.valueOf(dDoubleValue))) {
            return 1;
        }
        return h.contains(Double.valueOf(dDoubleValue)) ? 2 : 3;
    }

    private final void b(wi.b event, wi.b processedEvent, long processingTime) {
        Integer responseBodySize;
        Integer requestBodySize;
        if (this.isBodyAttributeCollectionEnabled) {
            this.isBodyAttributeCollectionEnabled = false;
            this.logger.j("API Processing disabling body attribute collection");
            this.telemetrySender.b(event, processingTime);
        }
        int iA = a(Long.valueOf(processingTime), 50L);
        Integer numValueOf = null;
        Integer numValueOf2 = (processedEvent == null || (requestBodySize = processedEvent.getRequestBodySize()) == null) ? null : Integer.valueOf(a(requestBodySize, 20000L));
        if (processedEvent != null && (responseBodySize = processedEvent.getResponseBodySize()) != null) {
            numValueOf = Integer.valueOf(a(responseBodySize, 20000L));
        }
        this.telemetrySender.a(new b(processingTime, iA, numValueOf2, numValueOf));
    }

    @Nullable
    public final wi.b c(wi.b event, Function2<? super wi.b, ? super Boolean, wi.b> process) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(process, "process");
        long jLongValue = ((Number) this.msTimer.invoke()).longValue();
        wi.b bVar = (wi.b) process.invoke(event, Boolean.valueOf(this.isBodyAttributeCollectionEnabled));
        long jLongValue2 = ((Number) this.msTimer.invoke()).longValue() - jLongValue;
        this.logger.j("API Processing took " + jLongValue2 + "ms");
        if (jLongValue2 > 50) {
            b(event, bVar, jLongValue2);
        }
        return bVar;
    }
}
