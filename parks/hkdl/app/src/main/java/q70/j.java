package q70;

import com.disney.wdpro.support.badging.BadgeCounterDatabase;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class j implements dl0.e<i> {
    private final dl0.j<b> badgeCounterDaoProvider;
    private final dl0.j<BadgeCounterDatabase> databaseProvider;

    private j(dl0.j<BadgeCounterDatabase> jVar, dl0.j<b> jVar2) {
        this.databaseProvider = jVar;
        this.badgeCounterDaoProvider = jVar2;
    }

    public static j a(dl0.j<BadgeCounterDatabase> jVar, dl0.j<b> jVar2) {
        return new j(jVar, jVar2);
    }

    public static i c(BadgeCounterDatabase badgeCounterDatabase, b bVar) {
        return new i(badgeCounterDatabase, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((BadgeCounterDatabase) this.databaseProvider.get(), (b) this.badgeCounterDaoProvider.get());
    }
}
