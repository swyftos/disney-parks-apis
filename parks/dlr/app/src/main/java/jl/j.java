package jl;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.async_messaging.salesforce.SalesForceActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Ljl/j;", "", "Lcom/disney/wdpro/async_messaging/salesforce/SalesForceActivity;", "salesForceActivity", "", "b", "(Lcom/disney/wdpro/async_messaging/salesforce/SalesForceActivity;)V", "Lcom/disney/wdpro/async_messaging/salesforce/k;", "salesForceFirebaseDelegate", "a", "(Lcom/disney/wdpro/async_messaging/salesforce/k;)V", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface j {
    void a(@NotNull com.disney.wdpro.async_messaging.salesforce.k salesForceFirebaseDelegate);

    void b(@NotNull SalesForceActivity salesForceActivity);
}
