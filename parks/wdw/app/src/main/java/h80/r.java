package h80;

import com.disney.wdpro.support.badging.BadgeCounterDatabase;

/* JADX INFO: loaded from: classes12.dex */
public final class r implements jm0.e<com.disney.wdpro.support.badging.b> {
    private final jm0.j<BadgeCounterDatabase> badgeCounterDatabaseProvider;
    private final q module;

    private r(q qVar, jm0.j<BadgeCounterDatabase> jVar) {
        this.module = qVar;
        this.badgeCounterDatabaseProvider = jVar;
    }

    public static r a(q qVar, jm0.j<BadgeCounterDatabase> jVar) {
        return new r(qVar, jVar);
    }

    public static com.disney.wdpro.support.badging.b c(q qVar, BadgeCounterDatabase badgeCounterDatabase) {
        return (com.disney.wdpro.support.badging.b) jm0.i.e(qVar.a(badgeCounterDatabase));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.support.badging.b get() {
        return c(this.module, (BadgeCounterDatabase) this.badgeCounterDatabaseProvider.get());
    }
}
