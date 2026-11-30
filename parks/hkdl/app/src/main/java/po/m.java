package po;

import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class m implements dl0.e<u1.c> {
    private final dl0.j<Map<Class<? extends r1>, Provider<r1>>> providersProvider;

    private m(dl0.j<Map<Class<? extends r1>, Provider<r1>>> jVar) {
        this.providersProvider = jVar;
    }

    public static m a(dl0.j<Map<Class<? extends r1>, Provider<r1>>> jVar) {
        return new m(jVar);
    }

    public static u1.c c(Map<Class<? extends r1>, Provider<r1>> map) {
        return (u1.c) dl0.i.e(c.j(map));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u1.c get() {
        return c((Map) this.providersProvider.get());
    }
}
