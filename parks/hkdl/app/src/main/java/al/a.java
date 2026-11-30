package al;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lal/a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "analyticsTracker", C4Constants.LogDomain.DEFAULT, "statusCode", C4Constants.LogDomain.DEFAULT, "a", "(Lcom/disney/hkdlcore/analytics/AnalyticsTracker;Ljava/lang/Integer;)V", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nAnalyticsActionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsActionHelper.kt\ncom/disney/hkdlfulfillment/analytices/AnalyticsActionHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n295#2,2:62\n1#3:64\n*S KotlinDebug\n*F\n+ 1 AnalyticsActionHelper.kt\ncom/disney/hkdlfulfillment/analytices/AnalyticsActionHelper\n*L\n18#1:62,2\n*E\n"})
public final class a {
    public static final a a = new a();

    private a() {
    }

    public final void a(AnalyticsTracker analyticsTracker, Integer statusCode) {
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Pair pair = TuplesKt.to(b.f.c.getValue(), String.valueOf(statusCode));
        if (statusCode == null) {
            pair = null;
        }
        analyticsTracker.trackAction(null, "N/A", MapsKt.toMap(CollectionsKt.listOfNotNull(pair)));
    }
}
