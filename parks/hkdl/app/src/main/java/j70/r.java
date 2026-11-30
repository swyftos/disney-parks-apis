package j70;

import com.disney.wdpro.support.badging.BadgeCounterDatabase;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class r implements dl0.e<q70.b> {
    private final dl0.j<BadgeCounterDatabase> badgeCounterDatabaseProvider;
    private final q module;

    private r(q qVar, dl0.j<BadgeCounterDatabase> jVar) {
        this.module = qVar;
        this.badgeCounterDatabaseProvider = jVar;
    }

    public static r a(q qVar, dl0.j<BadgeCounterDatabase> jVar) {
        return new r(qVar, jVar);
    }

    public static q70.b c(q qVar, BadgeCounterDatabase badgeCounterDatabase) {
        return (q70.b) dl0.i.e(qVar.a(badgeCounterDatabase));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q70.b get() {
        return c(this.module, (BadgeCounterDatabase) this.badgeCounterDatabaseProvider.get());
    }
}
