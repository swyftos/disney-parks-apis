package kl;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.async_messaging.salesforce.n;
import com.disney.wdpro.support.badging.x;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lkl/i;", "Lcom/disney/wdpro/support/badging/x;", "Lcom/disney/wdpro/async_messaging/salesforce/n;", "salesForcePushRegistration", "<init>", "(Lcom/disney/wdpro/async_messaging/salesforce/n;)V", "", "a", "()V", "unregister", "", "isAuthenticated", "b", "(Z)V", "Lcom/disney/wdpro/async_messaging/salesforce/n;", "c", "()Lcom/disney/wdpro/support/badging/x;", "activePushHandler", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class i implements x {
    public static final int $stable = 8;

    @NotNull
    private final n salesForcePushRegistration;

    @Inject
    public i(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "salesForcePushRegistration");
        this.salesForcePushRegistration = nVar;
    }

    private final x c() {
        return this.salesForcePushRegistration;
    }

    public void a() {
        c().a();
    }

    public void b(boolean isAuthenticated) {
        c().b(isAuthenticated);
    }

    public void unregister() {
        c().unregister();
    }
}
