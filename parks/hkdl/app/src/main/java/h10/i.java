package h10;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lh10/i;", "Lh10/k;", "<init>", "()V", "", "key", "a", "(Ljava/lang/String;)Ljava/lang/String;", "", "mappingsOfKeyToScreenName", "Ljava/util/Map;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class i implements k {
    private final Map<String, String> mappingsOfKeyToScreenName = MapsKt.mapOf(new Pair[]{TuplesKt.to("homeKey", "home"), TuplesKt.to("finderKey", "finder"), TuplesKt.to("searchKey", "search"), TuplesKt.to("moreKey", "more"), TuplesKt.to("dynamicHubKey", "dynamicHub-{{id}}")});

    @Inject
    public i() {
    }

    @Override // h10.k
    public String a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mappingsOfKeyToScreenName.get(key);
    }
}
