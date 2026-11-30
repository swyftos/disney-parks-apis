package com.disney.wdpro.support.badging;

/* JADX INFO: loaded from: classes12.dex */
public final class k implements jm0.e<j> {
    private final jm0.j<b> badgeCounterDaoProvider;
    private final jm0.j<BadgeCounterDatabase> databaseProvider;

    private k(jm0.j<BadgeCounterDatabase> jVar, jm0.j<b> jVar2) {
        this.databaseProvider = jVar;
        this.badgeCounterDaoProvider = jVar2;
    }

    public static k a(jm0.j<BadgeCounterDatabase> jVar, jm0.j<b> jVar2) {
        return new k(jVar, jVar2);
    }

    public static j c(BadgeCounterDatabase badgeCounterDatabase, b bVar) {
        return new j(badgeCounterDatabase, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((BadgeCounterDatabase) this.databaseProvider.get(), (b) this.badgeCounterDaoProvider.get());
    }
}
