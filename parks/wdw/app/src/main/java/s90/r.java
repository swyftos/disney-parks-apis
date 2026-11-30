package s90;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.facilityui.fragments.u3;
import com.disney.wdpro.midichlorian.ProxyFactory;
import javax.inject.Singleton;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes30.dex */
public class r {
    private static final String FACILITY_ID_KEY = "facilityId";

    public static /* synthetic */ IntentNavigationEntry a(u3.b bVar, Context context, Uri uri) {
        String queryParameter = uri.getQueryParameter(FACILITY_ID_KEY);
        if (queryParameter != null) {
            return bVar.a(queryParameter, context, new gp.q.a().h(), false);
        }
        return null;
    }

    @Singleton
    public c0 b(final Context context, final u3.b bVar) {
        com.disney.wdpro.commons.deeplink.b bVar2 = new com.disney.wdpro.commons.deeplink.b();
        bVar2.register(com.disney.wdpro.commons.deeplink.r.DIRECTIONS.getLink(), new Function1() { // from class: s90.q
            public final Object invoke(Object obj) {
                return r.a(bVar, context, (Uri) obj);
            }
        });
        return bVar2;
    }

    @Singleton
    protected com.disney.wdpro.facilityui.maps.provider.m c(ProxyFactory proxyFactory, t90.a aVar) {
        return (com.disney.wdpro.facilityui.maps.provider.m) proxyFactory.createProxy(aVar);
    }

    @Singleton
    u3.b d() {
        return new com.disney.wdpro.wayfindingui.ui.ctas.b();
    }

    @Singleton
    com.disney.wdpro.wayfindingui.manager.c e(ProxyFactory proxyFactory, com.disney.wdpro.wayfindingui.manager.f fVar) {
        return (com.disney.wdpro.wayfindingui.manager.c) proxyFactory.createProxy(fVar);
    }

    @Singleton
    protected o90.a f(ProxyFactory proxyFactory, o90.b bVar) {
        return (o90.a) proxyFactory.createProxy(bVar);
    }

    @Singleton
    protected u90.a g(u90.b bVar) {
        return bVar;
    }
}
