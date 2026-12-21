package p110i4;

import android.content.Context;
import p123j4.b;

/* JADX INFO: compiled from: MetadataBackendRegistry_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class l implements b<k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Context> f34429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<i> f34430b;

    public l(p139k7.b<Context> bVar, p139k7.b<i> bVar2) {
        this.f34429a = bVar;
        this.f34430b = bVar2;
    }

    public static l a(p139k7.b<Context> bVar, p139k7.b<i> bVar2) {
        return new l(bVar, bVar2);
    }

    public static k c(Context context, Object obj) {
        return new k(context, (i) obj);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c(this.f34429a.get(), this.f34430b.get());
    }
}
