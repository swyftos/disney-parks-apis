package p062e8;

import android.content.Context;
import jp.tokyodisneyresort.portalapp.domain.apis.SimpleService;
import p022b7.d;
import p139k7.b;

/* JADX INFO: compiled from: PhotoDownloadLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class m implements d<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<Context> f33096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<SimpleService> f33097b;

    public m(b<Context> bVar, b<SimpleService> bVar2) {
        this.f33096a = bVar;
        this.f33097b = bVar2;
    }

    public static m a(b<Context> bVar, b<SimpleService> bVar2) {
        return new m(bVar, bVar2);
    }

    public static l c(Context context, SimpleService simpleService) {
        return new l(context, simpleService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c(this.f33096a.get(), this.f33097b.get());
    }
}
