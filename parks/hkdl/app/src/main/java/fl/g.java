package fl;

import com.couchbase.lite.internal.core.C4Constants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\f¨\u0006\r"}, d2 = {"Lfl/g;", C4Constants.LogDomain.DEFAULT, "Lcl/c;", "localSessionDataSource", "<init>", "(Lcl/c;)V", C4Constants.LogDomain.DEFAULT, "a", "()Ljava/lang/String;", "Lcl/c$a;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcl/c;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final cl.c localSessionDataSource;

    @Inject
    public g(cl.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "localSessionDataSource");
        this.localSessionDataSource = cVar;
    }

    public final String a() {
        return this.localSessionDataSource.a();
    }

    public final Object b(Continuation<? super cl.c.a> continuation) {
        return this.localSessionDataSource.b(continuation);
    }
}
