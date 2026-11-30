package il;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlprofile.model.HKDLProfileEnvironment;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0010"}, d2 = {"Lil/w;", C4Constants.LogDomain.DEFAULT, "Lfl/g;", "profileSessionRepository", "Lcom/disney/hkdlprofile/model/HKDLProfileEnvironment;", "profileEnv", "<init>", "(Lfl/g;Lcom/disney/hkdlprofile/model/HKDLProfileEnvironment;)V", C4Constants.LogDomain.DEFAULT, "a", "()Ljava/lang/String;", "Lcl/c$a;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lfl/g;", "Lcom/disney/hkdlprofile/model/HKDLProfileEnvironment;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class w {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final fl.g profileSessionRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HKDLProfileEnvironment profileEnv;

    @Inject
    public w(fl.g gVar, HKDLProfileEnvironment hKDLProfileEnvironment) {
        Intrinsics.checkNotNullParameter(gVar, "profileSessionRepository");
        Intrinsics.checkNotNullParameter(hKDLProfileEnvironment, "profileEnv");
        this.profileSessionRepository = gVar;
        this.profileEnv = hKDLProfileEnvironment;
    }

    public final String a() {
        return this.profileSessionRepository.a();
    }

    public final Object b(Continuation<? super cl.c.a> continuation) {
        return this.profileSessionRepository.b(continuation);
    }
}
