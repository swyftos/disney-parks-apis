package h80;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.dash.dao.r0;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.support.badging.BadgeCounterDatabase;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes12.dex */
public class q {
    @Singleton
    com.disney.wdpro.support.badging.b a(BadgeCounterDatabase badgeCounterDatabase) {
        return badgeCounterDatabase.e();
    }

    @Singleton
    BadgeCounterDatabase b(Context context) {
        return (BadgeCounterDatabase) androidx.room.x.a(context, BadgeCounterDatabase.class, BadgeCounterDatabase.NEW_MESSAGES).b(new i9.b[]{BadgeCounterDatabase.MIGRATION_1_2}).e();
    }

    com.disney.wdpro.support.badging.i c(ProxyFactory proxyFactory, com.disney.wdpro.support.badging.j jVar) {
        return (com.disney.wdpro.support.badging.i) proxyFactory.createProxy(jVar);
    }

    @Singleton
    public com.disney.wdpro.support.permissions.b d(Context context, com.disney.wdpro.support.permissions.a0 a0Var, com.disney.wdpro.analytics.k kVar) {
        return new com.disney.wdpro.support.permissions.b(context, a0Var, kVar);
    }

    @Named("locationSettingsDefault")
    public com.disney.wdpro.support.permissions.m e(com.disney.wdpro.support.permissions.a0 a0Var, com.disney.wdpro.analytics.k kVar) {
        return new com.disney.wdpro.support.permissions.m(a0Var, false, kVar);
    }

    c0 f(Context context) {
        return new com.disney.wdpro.support.ftue.j(context).c();
    }

    @Singleton
    public com.disney.wdpro.support.permissions.n g(Context context, com.disney.wdpro.support.permissions.a0 a0Var, com.disney.wdpro.analytics.k kVar) {
        return new com.disney.wdpro.support.permissions.n(context, a0Var, kVar);
    }

    @Named("locationSettingsOnboarding")
    public com.disney.wdpro.support.permissions.m h(com.disney.wdpro.support.permissions.a0 a0Var, com.disney.wdpro.analytics.k kVar) {
        return new com.disney.wdpro.support.permissions.m(a0Var, true, kVar);
    }

    @Singleton
    public com.disney.wdpro.support.permissions.o i(com.disney.wdpro.analytics.k kVar) {
        return new com.disney.wdpro.support.permissions.o(kVar);
    }

    @Singleton
    public PermissionsRepository j(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new r0(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.PERMISSIONS));
    }
}
