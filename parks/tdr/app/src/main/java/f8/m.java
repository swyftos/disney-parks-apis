package f8;

import android.content.Context;
import jp.tokyodisneyresort.portalapp.domain.apis.SimpleService;

/* JADX INFO: compiled from: PhotoDownloadLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class m implements p015f7.d<l> {
    private final p042o7.b<Context> a;
    private final p042o7.b<SimpleService> b;

    public m(p042o7.b<Context> bVar, p042o7.b<SimpleService> bVar2) {
        this.a = bVar;
        this.b = bVar2;
    }

    public static m a(p042o7.b<Context> bVar, p042o7.b<SimpleService> bVar2) {
        return new m(bVar, bVar2);
    }

    public static l c(Context context, SimpleService simpleService) {
        return new l(context, simpleService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c(this.a.get(), this.b.get());
    }
}
