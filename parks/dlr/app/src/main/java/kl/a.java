package kl;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.async_messaging.salesforce.SalesForceActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkl/a;", "", "<init>", "()V", "Ljava/lang/Class;", "a", "()Ljava/lang/Class;", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a {
    public static final int $stable = 0;

    @Inject
    public a() {
    }

    @NotNull
    public final Class<?> a() {
        return SalesForceActivity.class;
    }
}
