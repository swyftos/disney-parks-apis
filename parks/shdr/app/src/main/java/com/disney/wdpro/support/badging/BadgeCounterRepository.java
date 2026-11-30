package com.disney.wdpro.support.badging;

import androidx.lifecycle.LiveData;
import com.disney.wdpro.midichlorian.annotations.Async;
import java.util.concurrent.Future;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH'J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H'¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/badging/BadgeCounterRepository;", "", "getBadgeCounterById", "Landroidx/lifecycle/LiveData;", "Lcom/disney/wdpro/support/badging/BadgeCounterEntity;", "subscriberId", "", "getBadgeCounterMessages", "Ljava/util/concurrent/Future;", "", "updateBadgeCounter", "", "badgeCounter", "Lcom/disney/wdpro/support/badging/BadgeCounter;", "resetBadgeCounter", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface BadgeCounterRepository {
    LiveData getBadgeCounterById(String subscriberId);

    @Async
    Future<Integer> getBadgeCounterMessages(String subscriberId);

    @Async
    void resetBadgeCounter(String subscriberId);

    @Async
    void updateBadgeCounter(BadgeCounter badgeCounter);
}
