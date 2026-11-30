package j70;

import android.content.Context;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.support.badging.BadgeCounterDatabase;
import hp.q0;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class q {
    @Singleton
    q70.b a(BadgeCounterDatabase badgeCounterDatabase) {
        return badgeCounterDatabase.e();
    }

    @Singleton
    BadgeCounterDatabase b(Context context) {
        return (BadgeCounterDatabase) androidx.room.x.a(context, BadgeCounterDatabase.class, "NEW_MESSAGES").b(new b9.b[]{BadgeCounterDatabase.MIGRATION_1_2}).d();
    }

    q70.h c(ProxyFactory proxyFactory, q70.i iVar) {
        return (q70.h) proxyFactory.createProxy(iVar);
    }

    @Singleton
    public wo.b d(Context context, wo.a0 a0Var, qm.j jVar) {
        return new wo.b(context, a0Var, jVar);
    }

    @Named("locationSettingsDefault")
    public wo.m e(wo.a0 a0Var, qm.j jVar) {
        return new wo.m(a0Var, false, jVar);
    }

    com.disney.wdpro.commons.deeplink.x f(Context context) {
        return new g80.j(context).c();
    }

    @Singleton
    public wo.n g(Context context, wo.a0 a0Var, qm.j jVar) {
        return new wo.n(context, a0Var, jVar);
    }

    @Named("locationSettingsOnboarding")
    public wo.m h(wo.a0 a0Var, qm.j jVar) {
        return new wo.m(a0Var, true, jVar);
    }

    @Singleton
    public wo.o i(qm.j jVar) {
        return new wo.o(jVar);
    }

    @Singleton
    public PermissionsRepository j(@Named("finderDB") ep.w wVar) {
        return new q0(wVar, wVar.F(ep.i.a.PERMISSIONS));
    }
}
