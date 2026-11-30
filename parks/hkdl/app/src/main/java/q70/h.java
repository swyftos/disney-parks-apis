package q70;

import androidx.lifecycle.m0;
import com.disney.wdpro.midichlorian.annotations.Async;
import java.util.concurrent.Future;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lq70/h;", "", "", "subscriberId", "Landroidx/lifecycle/m0;", "Lq70/g;", "a", "(Ljava/lang/String;)Landroidx/lifecycle/m0;", "Ljava/util/concurrent/Future;", "", "d", "(Ljava/lang/String;)Ljava/util/concurrent/Future;", "Lq70/a;", "badgeCounter", "", "c", "(Lq70/a;)V", "", "subscriberIds", "b", "([Ljava/lang/String;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface h {
    m0<g> a(String subscriberId);

    @Async
    void b(String[] subscriberIds);

    @Async
    void c(BadgeCounter badgeCounter);

    @Async
    Future<Integer> d(String subscriberId);
}
