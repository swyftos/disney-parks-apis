package w00;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lw00/n0;", "Landroidx/work/i;", "", "Landroidx/work/w0;", "workers", "<init>", "(Ljava/util/Set;)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkDelegatingWorkerFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkDelegatingWorkerFactory.kt\ncom/disney/wdpro/park/ParkDelegatingWorkerFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,28:1\n1869#2,2:29\n*S KotlinDebug\n*F\n+ 1 ParkDelegatingWorkerFactory.kt\ncom/disney/wdpro/park/ParkDelegatingWorkerFactory\n*L\n16#1:29,2\n*E\n"})
public final class n0 extends androidx.work.i {
    public n0(Set<? extends androidx.work.w0> set) {
        Intrinsics.checkNotNullParameter(set, "workers");
        for (androidx.work.w0 w0Var : CollectionsKt.filterNotNull(set)) {
            e(w0Var);
            w0Var.getClass();
        }
    }
}
