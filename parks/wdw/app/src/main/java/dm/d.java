package dm;

import com.disney.wdpro.async_messaging.salesforce.k;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Ldm/d;", "Lfm/c;", "Lcom/disney/wdpro/async_messaging/salesforce/k;", "salesForceFirebaseDelegate", "<init>", "(Lcom/disney/wdpro/async_messaging/salesforce/k;)V", "", "d", "()I", "", "a", "()V", "", "from", "", "data", "", "b", "(Ljava/lang/String;Ljava/util/Map;)Z", "token", "c", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/async_messaging/salesforce/k;", "e", "()Lfm/c;", "activeService", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements fm.c {
    public static final int $stable = 8;

    @NotNull
    private final k salesForceFirebaseDelegate;

    @Inject
    public d(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "salesForceFirebaseDelegate");
        this.salesForceFirebaseDelegate = kVar;
    }

    private final fm.c e() {
        return this.salesForceFirebaseDelegate;
    }

    @Override // fm.c
    public void a() {
        e().a();
    }

    @Override // fm.c
    public boolean b(@Nullable String from, @Nullable Map<String, String> data) {
        return e().b(from, data);
    }

    @Override // fm.c
    public void c(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        e().c(token);
    }

    @Override // fm.c
    public int d() {
        return e().d();
    }
}
