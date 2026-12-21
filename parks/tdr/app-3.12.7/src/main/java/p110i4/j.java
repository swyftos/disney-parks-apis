package p110i4;

import android.content.Context;
import p123j4.b;
import p227r4.a;

/* JADX INFO: compiled from: CreationContextFactory_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class j implements b<i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Context> f34421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<a> f34422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<a> f34423c;

    public j(p139k7.b<Context> bVar, p139k7.b<a> bVar2, p139k7.b<a> bVar3) {
        this.f34421a = bVar;
        this.f34422b = bVar2;
        this.f34423c = bVar3;
    }

    public static j a(p139k7.b<Context> bVar, p139k7.b<a> bVar2, p139k7.b<a> bVar3) {
        return new j(bVar, bVar2, bVar3);
    }

    public static i c(Context context, a aVar, a aVar2) {
        return new i(context, aVar, aVar2);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c(this.f34421a.get(), this.f34422b.get(), this.f34423c.get());
    }
}
