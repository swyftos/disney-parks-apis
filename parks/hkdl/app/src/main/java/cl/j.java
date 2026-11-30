package cl;

import com.disney.hkdlcore.di.managers.NetworkManager;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class j implements dl0.e<i> {
    private final dl0.j<NetworkManager> a;

    private j(dl0.j<NetworkManager> jVar) {
        this.a = jVar;
    }

    public static j a(dl0.j<NetworkManager> jVar) {
        return new j(jVar);
    }

    public static i c(NetworkManager networkManager) {
        return new i(networkManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((NetworkManager) this.a.get());
    }
}
