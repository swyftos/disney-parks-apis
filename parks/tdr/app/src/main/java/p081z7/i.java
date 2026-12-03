package p081z7;

import androidx.lifecycle.K;
import jp.tokyodisneyresort.portalapp.flux.stores.MainScreenStore;
import jp.tokyodisneyresort.portalapp.ui.main.MainActivity;
import p015f7.d;
import p015f7.g;
import p042o7.b;

/* JADX INFO: compiled from: MainScreenModule_ProvideMainScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class i implements d<MainScreenStore> {
    private final e a;
    private final b<MainActivity> b;
    private final b<K.b> c;

    public i(e eVar, b<MainActivity> bVar, b<K.b> bVar2) {
        this.a = eVar;
        this.b = bVar;
        this.c = bVar2;
    }

    public static i a(e eVar, b<MainActivity> bVar, b<K.b> bVar2) {
        return new i(eVar, bVar, bVar2);
    }

    public static MainScreenStore c(e eVar, MainActivity mainActivity, K.b bVar) {
        return (MainScreenStore) g.e(eVar.b(mainActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MainScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
