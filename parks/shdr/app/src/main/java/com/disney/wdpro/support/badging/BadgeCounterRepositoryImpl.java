package com.disney.wdpro.support.badging;

import androidx.lifecycle.LiveData;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Future;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/support/badging/BadgeCounterRepositoryImpl;", "Lcom/disney/wdpro/support/badging/BadgeCounterRepository;", "database", "Lcom/disney/wdpro/support/badging/BadgeCounterDatabase;", "badgeCounterDao", "Lcom/disney/wdpro/support/badging/BadgeCounterDao;", "<init>", "(Lcom/disney/wdpro/support/badging/BadgeCounterDatabase;Lcom/disney/wdpro/support/badging/BadgeCounterDao;)V", "getBadgeCounterById", "Landroidx/lifecycle/LiveData;", "Lcom/disney/wdpro/support/badging/BadgeCounterEntity;", "subscriberId", "", "getBadgeCounterMessages", "Ljava/util/concurrent/Future;", "", "updateBadgeCounter", "", "badgeCounter", "Lcom/disney/wdpro/support/badging/BadgeCounter;", "resetBadgeCounter", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BadgeCounterRepositoryImpl implements BadgeCounterRepository {
    public static final String BADGE_IN_ASYNC_MESSAGES = "BADGE_IN_ASYNC_MESSAGES";
    public static final String BADGE_IN_BOTTOM_BAR = "BADGE_IN_BOTTOM_BAR";
    private final BadgeCounterDao badgeCounterDao;
    private final BadgeCounterDatabase database;

    @Inject
    public BadgeCounterRepositoryImpl(BadgeCounterDatabase database, BadgeCounterDao badgeCounterDao) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(badgeCounterDao, "badgeCounterDao");
        this.database = database;
        this.badgeCounterDao = badgeCounterDao;
    }

    @Override // com.disney.wdpro.support.badging.BadgeCounterRepository
    public LiveData getBadgeCounterById(String subscriberId) {
        Intrinsics.checkNotNullParameter(subscriberId, "subscriberId");
        return this.badgeCounterDao.getBadgeCounterById(subscriberId);
    }

    @Override // com.disney.wdpro.support.badging.BadgeCounterRepository
    public Future<Integer> getBadgeCounterMessages(String subscriberId) {
        Intrinsics.checkNotNullParameter(subscriberId, "subscriberId");
        BadgeCounterEntity badgeCounter = this.badgeCounterDao.getBadgeCounter(subscriberId);
        ListenableFuture listenableFutureImmediateFuture = Futures.immediateFuture(Integer.valueOf(badgeCounter != null ? badgeCounter.getMessages() : 0));
        Intrinsics.checkNotNullExpressionValue(listenableFutureImmediateFuture, "immediateFuture(...)");
        return listenableFutureImmediateFuture;
    }

    @Override // com.disney.wdpro.support.badging.BadgeCounterRepository
    public void resetBadgeCounter(String subscriberId) {
        Intrinsics.checkNotNullParameter(subscriberId, "subscriberId");
        try {
            this.database.beginTransaction();
            this.badgeCounterDao.insertBadgeCounter(new BadgeCounterEntity(subscriberId, 0));
            this.database.setTransactionSuccessful();
        } finally {
            this.database.endTransaction();
        }
    }

    @Override // com.disney.wdpro.support.badging.BadgeCounterRepository
    public void updateBadgeCounter(BadgeCounter badgeCounter) {
        Intrinsics.checkNotNullParameter(badgeCounter, "badgeCounter");
        try {
            this.database.beginTransaction();
            this.badgeCounterDao.insertBadgeCounter(new BadgeCounterEntity(badgeCounter.getSubscriber(), badgeCounter.getMessages()));
            BadgeCounterEntity badgeCounter2 = this.badgeCounterDao.getBadgeCounter(BADGE_IN_BOTTOM_BAR);
            if (badgeCounter2 != null) {
                badgeCounter2.setMessages(badgeCounter2.getMessages() + badgeCounter.getMessages());
            } else {
                badgeCounter2 = new BadgeCounterEntity(BADGE_IN_BOTTOM_BAR, badgeCounter.getMessages());
            }
            this.badgeCounterDao.insertBadgeCounter(badgeCounter2);
            this.database.setTransactionSuccessful();
        } finally {
            this.database.endTransaction();
        }
    }
}
