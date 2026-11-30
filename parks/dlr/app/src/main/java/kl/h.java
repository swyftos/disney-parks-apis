package kl;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.async_messaging.salesforce.repository.n;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lkl/h;", "Lnl/a;", "Lcom/disney/wdpro/async_messaging/salesforce/repository/n;", "salesForceRepository", "<init>", "(Lcom/disney/wdpro/async_messaging/salesforce/repository/n;)V", "", "initialize", "()V", "b", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/async_messaging/salesforce/repository/n;", "c", "()Lnl/a;", "activeRepository", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class h implements nl.a {
    public static final int $stable = 8;

    @NotNull
    private final n salesForceRepository;

    @Inject
    public h(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "salesForceRepository");
        this.salesForceRepository = nVar;
    }

    private final nl.a c() {
        return this.salesForceRepository;
    }

    @Override // nl.c
    @Nullable
    public Object a(@NotNull Continuation<? super Integer> continuation) {
        return c().a(continuation);
    }

    @Override // nl.b
    public void b() {
        c().b();
    }

    @Override // nl.b
    public void initialize() {
        c().initialize();
    }
}
