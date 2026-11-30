package u60;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.reservations_linking_ui.activity.LinkResortReservationActivity;
import javax.inject.Singleton;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes26.dex */
public class r {
    @Singleton
    protected y80.d b(com.disney.wdpro.reservations_linking_ui.util.d dVar) {
        return dVar;
    }

    @Singleton
    com.disney.wdpro.reservations_linking_ui.manager.a c(ProxyFactory proxyFactory, com.disney.wdpro.reservations_linking_ui.manager.b bVar) {
        return (com.disney.wdpro.reservations_linking_ui.manager.a) proxyFactory.createProxy(bVar);
    }

    @Singleton
    y60.a d(ProxyFactory proxyFactory, y60.b bVar) {
        return (y60.a) proxyFactory.createProxy(bVar);
    }

    @Singleton
    public c0 e(final Context context) {
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register(com.disney.wdpro.commons.deeplink.o.LINK_HOTEL.getLink(), new Function1() { // from class: u60.q
            public final Object invoke(Object obj) {
                Context context2 = context;
                return new IntentNavigationEntry.b(Boolean.parseBoolean(((Uri) obj).getQueryParameter("avoidNavigation")) ? LinkResortReservationActivity.k1(context2, null) : LinkResortReservationActivity.j1(context2)).withLoginCheck().m();
            }
        });
        return bVar;
    }

    @Singleton
    com.disney.wdpro.reservations_linking_ui.manager.d f(ProxyFactory proxyFactory, com.disney.wdpro.reservations_linking_ui.manager.e eVar) {
        return (com.disney.wdpro.reservations_linking_ui.manager.d) proxyFactory.createProxy(eVar);
    }

    @Singleton
    y60.d g(ProxyFactory proxyFactory, y60.e eVar) {
        return (y60.d) proxyFactory.createProxy(eVar);
    }

    @Singleton
    protected y80.d h(com.disney.wdpro.reservations_linking_ui.util.i iVar) {
        return iVar;
    }
}
