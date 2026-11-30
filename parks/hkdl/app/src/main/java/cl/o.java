package cl;

import com.disney.hkdlcore.di.managers.NetworkManager;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class o implements dl0.e<n> {
    private final dl0.j<NetworkManager> a;

    private o(dl0.j<NetworkManager> jVar) {
        this.a = jVar;
    }

    public static o a(dl0.j<NetworkManager> jVar) {
        return new o(jVar);
    }

    public static n c(NetworkManager networkManager) {
        return new n(networkManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((NetworkManager) this.a.get());
    }
}
