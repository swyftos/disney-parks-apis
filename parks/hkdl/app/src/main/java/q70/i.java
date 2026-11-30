package q70;

import androidx.lifecycle.m0;
import com.disney.wdpro.support.badging.BadgeCounterDatabase;
import java.util.concurrent.Future;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00102\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\n2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!¨\u0006#"}, d2 = {"Lq70/i;", "Lq70/h;", "Lcom/disney/wdpro/support/badging/BadgeCounterDatabase;", "database", "Lq70/b;", "badgeCounterDao", "<init>", "(Lcom/disney/wdpro/support/badging/BadgeCounterDatabase;Lq70/b;)V", "", "subscriberId", "", "e", "(Ljava/lang/String;)V", "", "f", "()Z", "Landroidx/lifecycle/m0;", "Lq70/g;", "a", "(Ljava/lang/String;)Landroidx/lifecycle/m0;", "Ljava/util/concurrent/Future;", "", "d", "(Ljava/lang/String;)Ljava/util/concurrent/Future;", "Lq70/a;", "badgeCounter", "c", "(Lq70/a;)V", "", "subscriberIds", "b", "([Ljava/lang/String;)V", "Lcom/disney/wdpro/support/badging/BadgeCounterDatabase;", "Lq70/b;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBadgeCounterRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BadgeCounterRepositoryImpl.kt\ncom/disney/wdpro/support/badging/BadgeCounterRepositoryImpl\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,90:1\n13805#2,2:91\n*S KotlinDebug\n*F\n+ 1 BadgeCounterRepositoryImpl.kt\ncom/disney/wdpro/support/badging/BadgeCounterRepositoryImpl\n*L\n62#1:91,2\n*E\n"})
public final class i implements h {
    private final b badgeCounterDao;
    private final BadgeCounterDatabase database;
    public static final int $stable = 8;

    @Inject
    public i(BadgeCounterDatabase badgeCounterDatabase, b bVar) {
        Intrinsics.checkNotNullParameter(badgeCounterDatabase, "database");
        Intrinsics.checkNotNullParameter(bVar, "badgeCounterDao");
        this.database = badgeCounterDatabase;
        this.badgeCounterDao = bVar;
    }

    private final void e(String subscriberId) {
        this.badgeCounterDao.b(new g(subscriberId, 0, ""));
    }

    private final boolean f() {
        g gVarC = this.badgeCounterDao.c("BADGE_IN_ASYNC_MESSAGES");
        int messages = gVarC != null ? gVarC.getMessages() : 0;
        g gVarC2 = this.badgeCounterDao.c("BADGE_IN_LIVE_CHAT");
        int messages2 = gVarC2 != null ? gVarC2.getMessages() : 0;
        g gVarC3 = this.badgeCounterDao.c("BADGE_IN_VPW");
        int messages3 = gVarC3 != null ? gVarC3.getMessages() : 0;
        g gVarC4 = this.badgeCounterDao.c("BADGE_IN_NOTIFICATION_CENTER");
        return messages3 == 0 && messages == 0 && (gVarC4 != null ? gVarC4.getMessages() : 0) == 0 && messages2 == 0;
    }

    @Override // q70.h
    public m0<g> a(String subscriberId) {
        Intrinsics.checkNotNullParameter(subscriberId, "subscriberId");
        return this.badgeCounterDao.a(subscriberId);
    }

    @Override // q70.h
    public void b(String[] subscriberIds) {
        Intrinsics.checkNotNullParameter(subscriberIds, "subscriberIds");
        try {
            this.database.beginTransaction();
            for (String str : subscriberIds) {
                if (!Intrinsics.areEqual(str, "BADGE_IN_BOTTOM_BAR")) {
                    e(str);
                } else if (f()) {
                    e(str);
                }
            }
            this.database.setTransactionSuccessful();
        } finally {
            this.database.endTransaction();
        }
    }

    @Override // q70.h
    public synchronized void c(BadgeCounter badgeCounter) {
        Intrinsics.checkNotNullParameter(badgeCounter, "badgeCounter");
        try {
            this.database.beginTransaction();
            this.badgeCounterDao.b(new g(badgeCounter.getSubscriber(), badgeCounter.getMessages(), badgeCounter.getBadgeMessaging()));
            if (badgeCounter.getMessages() == 0) {
                b(new String[]{"BADGE_IN_BOTTOM_BAR"});
            }
            g gVarC = this.badgeCounterDao.c("BADGE_IN_BOTTOM_BAR");
            if (gVarC != null) {
                gVarC.d(gVarC.getMessages() + badgeCounter.getMessages());
            } else {
                gVarC = new g("BADGE_IN_BOTTOM_BAR", badgeCounter.getMessages(), badgeCounter.getBadgeMessaging());
            }
            this.badgeCounterDao.b(gVarC);
            this.database.setTransactionSuccessful();
            this.database.endTransaction();
        } catch (Throwable th) {
            this.database.endTransaction();
            throw th;
        }
    }

    @Override // q70.h
    public Future<Integer> d(String subscriberId) {
        Intrinsics.checkNotNullParameter(subscriberId, "subscriberId");
        g gVarC = this.badgeCounterDao.c(subscriberId);
        com.google.common.util.concurrent.p pVarD = com.google.common.util.concurrent.i.d(Integer.valueOf(gVarC != null ? gVarC.getMessages() : 0));
        Intrinsics.checkNotNullExpressionValue(pVarD, "immediateFuture(...)");
        return pVarD;
    }
}
