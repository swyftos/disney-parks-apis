package com.disney.wdpro.support.badging;

import androidx.lifecycle.m0;
import com.disney.wdpro.midichlorian.annotations.Async;
import java.util.concurrent.Future;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/badging/i;", "", "", "subscriberId", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/support/badging/h;", "a", "(Ljava/lang/String;)Landroidx/lifecycle/m0;", "Ljava/util/concurrent/Future;", "", "c", "(Ljava/lang/String;)Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/support/badging/a;", "badgeCounter", "", "d", "(Lcom/disney/wdpro/support/badging/a;)V", "", "subscriberIds", "b", "([Ljava/lang/String;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface i {
    @NotNull
    m0<h> a(@NotNull String subscriberId);

    @Async
    void b(@NotNull String[] subscriberIds);

    @Async
    @NotNull
    Future<Integer> c(@NotNull String subscriberId);

    @Async
    void d(@NotNull BadgeCounter badgeCounter);
}
