package h70;

import com.disney.wdpro.support.badging.BadgeCounterDatabase;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class r implements tk0.e<com.disney.wdpro.support.badging.b> {
    private final tk0.j<BadgeCounterDatabase> badgeCounterDatabaseProvider;
    private final q module;

    private r(q qVar, tk0.j<BadgeCounterDatabase> jVar) {
        this.module = qVar;
        this.badgeCounterDatabaseProvider = jVar;
    }

    public static r a(q qVar, tk0.j<BadgeCounterDatabase> jVar) {
        return new r(qVar, jVar);
    }

    public static com.disney.wdpro.support.badging.b c(q qVar, BadgeCounterDatabase badgeCounterDatabase) {
        return (com.disney.wdpro.support.badging.b) tk0.i.e(qVar.a(badgeCounterDatabase));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.support.badging.b get() {
        return c(this.module, (BadgeCounterDatabase) this.badgeCounterDatabaseProvider.get());
    }
}
