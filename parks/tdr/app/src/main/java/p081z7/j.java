package p081z7;

import androidx.lifecycle.I;
import p015f7.d;
import p015f7.g;
import p042o7.b;

/* JADX INFO: compiled from: MainScreenModule_ProvideMainScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class j implements d<I> {
    private final e a;
    private final b<w8.d> b;

    public j(e eVar, b<w8.d> bVar) {
        this.a = eVar;
        this.b = bVar;
    }

    public static j a(e eVar, b<w8.d> bVar) {
        return new j(eVar, bVar);
    }

    public static I c(e eVar, w8.d dVar) {
        return (I) g.e(eVar.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public I get() {
        return c(this.a, this.b.get());
    }
}
