package cl;

import com.disney.hkdlcore.di.managers.NetworkManager;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class m implements dl0.e<l> {
    private final dl0.j<NetworkManager> a;

    private m(dl0.j<NetworkManager> jVar) {
        this.a = jVar;
    }

    public static m a(dl0.j<NetworkManager> jVar) {
        return new m(jVar);
    }

    public static l c(NetworkManager networkManager) {
        return new l(networkManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((NetworkManager) this.a.get());
    }
}
