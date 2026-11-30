package com.disney.wdpro.support.badging;

import androidx.lifecycle.LiveData;
import com.disney.wdpro.midichlorian.annotations.Async;
import java.util.concurrent.Future;
import kotlin.Metadata;

/* JADX INFO: compiled from: BadgeCounterRepository.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0005\u001a\u00020\u0006H'J\u001b\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH'¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H'¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/support/badging/BadgeCounterRepository;", "", "getBadgeCounterById", "Landroidx/lifecycle/LiveData;", "Lcom/disney/wdpro/support/badging/BadgeCounterEntity;", "subscriberId", "", "getBadgeCounterDetailedMessage", "Ljava/util/concurrent/Future;", "getBadgeCounterMessages", "", "resetBadgeCounter", "", "subscriberIds", "", "([Ljava/lang/String;)V", "updateBadgeCounter", "badgeCounter", "Lcom/disney/wdpro/support/badging/BadgeCounter;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface BadgeCounterRepository {
    LiveData<BadgeCounterEntity> getBadgeCounterById(String subscriberId);

    @Async
    Future<String> getBadgeCounterDetailedMessage(String subscriberId);

    @Async
    Future<Integer> getBadgeCounterMessages(String subscriberId);

    @Async
    void resetBadgeCounter(String[] subscriberIds);

    @Async
    void updateBadgeCounter(BadgeCounter badgeCounter);
}
