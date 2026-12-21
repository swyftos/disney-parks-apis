package com.disney.wdpro.support.badging;

import androidx.lifecycle.LiveData;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Future;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BadgeCounterRepositoryImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/badging/BadgeCounterRepositoryImpl;", "Lcom/disney/wdpro/support/badging/BadgeCounterRepository;", "Lcom/disney/wdpro/support/badging/BadgeCounterDatabase;", "database", "Lcom/disney/wdpro/support/badging/BadgeCounterDao;", "badgeCounterDao", "<init>", "(Lcom/disney/wdpro/support/badging/BadgeCounterDatabase;Lcom/disney/wdpro/support/badging/BadgeCounterDao;)V", "", "subscriberId", "Landroidx/lifecycle/LiveData;", "Lcom/disney/wdpro/support/badging/BadgeCounterEntity;", "getBadgeCounterById", "(Ljava/lang/String;)Landroidx/lifecycle/LiveData;", "Ljava/util/concurrent/Future;", "", "getBadgeCounterMessages", "(Ljava/lang/String;)Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/support/badging/BadgeCounterDatabase;", "Lcom/disney/wdpro/support/badging/BadgeCounterDao;", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nBadgeCounterRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BadgeCounterRepositoryImpl.kt\ncom/disney/wdpro/support/badging/BadgeCounterRepositoryImpl\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,90:1\n13309#2,2:91\n*S KotlinDebug\n*F\n+ 1 BadgeCounterRepositoryImpl.kt\ncom/disney/wdpro/support/badging/BadgeCounterRepositoryImpl\n*L\n62#1:91,2\n*E\n"})
public final class BadgeCounterRepositoryImpl implements BadgeCounterRepository {
    private final BadgeCounterDao badgeCounterDao;
    private final BadgeCounterDatabase database;

    @Inject
    public BadgeCounterRepositoryImpl(BadgeCounterDatabase badgeCounterDatabase, BadgeCounterDao badgeCounterDao) {
        Intrinsics.checkNotNullParameter(badgeCounterDatabase, "database");
        Intrinsics.checkNotNullParameter(badgeCounterDao, "badgeCounterDao");
        this.database = badgeCounterDatabase;
        this.badgeCounterDao = badgeCounterDao;
    }

    @Override // com.disney.wdpro.support.badging.BadgeCounterRepository
    public LiveData<BadgeCounterEntity> getBadgeCounterById(String subscriberId) {
        Intrinsics.checkNotNullParameter(subscriberId, "subscriberId");
        return this.badgeCounterDao.getBadgeCounterById(subscriberId);
    }

    @Override // com.disney.wdpro.support.badging.BadgeCounterRepository
    public Future<Integer> getBadgeCounterMessages(String subscriberId) {
        Intrinsics.checkNotNullParameter(subscriberId, "subscriberId");
        BadgeCounterEntity badgeCounter = this.badgeCounterDao.getBadgeCounter(subscriberId);
        ListenableFuture listenableFutureImmediateFuture = Futures.immediateFuture(Integer.valueOf(badgeCounter != null ? badgeCounter.getMessages() : 0));
        Intrinsics.checkNotNullExpressionValue(listenableFutureImmediateFuture, "immediateFuture(messages)");
        return listenableFutureImmediateFuture;
    }
}
