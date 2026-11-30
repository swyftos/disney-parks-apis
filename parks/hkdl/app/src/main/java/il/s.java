package il;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlfulfillment.data.model.OrderListResponse;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J<\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, d2 = {"Lil/s;", C4Constants.LogDomain.DEFAULT, "Lfl/e;", "orderListRepository", "<init>", "(Lfl/e;)V", C4Constants.LogDomain.DEFAULT, "productType", "productSubType", "salesChannel", C4Constants.LogDomain.DEFAULT, "daysSinceCreation", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/OrderListResponse;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lfl/e;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class s {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final fl.e orderListRepository;

    @Inject
    public s(fl.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "orderListRepository");
        this.orderListRepository = eVar;
    }

    public final Object a(String str, String str2, String str3, int i, Continuation<? super List<OrderListResponse>> continuation) {
        return this.orderListRepository.a(str, str2, str3, i, continuation);
    }
}
