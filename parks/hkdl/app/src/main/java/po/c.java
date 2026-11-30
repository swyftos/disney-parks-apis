package po;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import bp.x;
import com.disney.wdpro.commons.monitor.v;
import com.squareup.otto.Bus;
import com.squareup.otto.StickyEventBus;
import java.util.Map;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class c {
    @Singleton
    @Named("MainThreadHandler")
    static Handler a() {
        return new Handler(Looper.getMainLooper());
    }

    @Singleton
    static ta0.b b(Context context) {
        try {
            if (x.c(context, "age_gating_fake_enabled", false)) {
                va0.a aVar = new va0.a();
                xo.b.h(aVar, context);
                return aVar;
            }
        } catch (Exception unused) {
        }
        return ta0.c.a(context);
    }

    @Singleton
    static Bus c() {
        return new StickyEventBus();
    }

    @Singleton
    static l0 d() {
        return g1.a();
    }

    @Singleton
    @Named("ioDispatcher")
    static l0 e() {
        return g1.b();
    }

    static uo.a f() {
        return new uo.b();
    }

    @Singleton
    @Named("mainDispatcher")
    static l0 g() {
        return g1.c();
    }

    @Singleton
    static v h(Context context, Bus bus, com.disney.wdpro.commons.j jVar, com.disney.wdpro.commons.monitor.x xVar) {
        return new v(context, bus, xVar);
    }

    @Singleton
    static StickyEventBus i(Bus bus) {
        return (StickyEventBus) bus;
    }

    @Singleton
    static u1.c j(@Named("view_models") Map<Class<? extends r1>, Provider<r1>> map) {
        return new cp.a(map);
    }

    @Singleton
    static org.chromium.net.e k(Context context) {
        org.chromium.net.e.a aVar = new org.chromium.net.e.a(context);
        aVar.h(true).f(true).e(true).g(1, 10485760L);
        return aVar.a();
    }
}
