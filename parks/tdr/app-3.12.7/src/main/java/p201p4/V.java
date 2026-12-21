package p201p4;

import android.content.Context;
import p123j4.b;

/* JADX INFO: compiled from: SchemaManager_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class V implements b<U> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Context> f50021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<String> f50022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<Integer> f50023c;

    public V(p139k7.b<Context> bVar, p139k7.b<String> bVar2, p139k7.b<Integer> bVar3) {
        this.f50021a = bVar;
        this.f50022b = bVar2;
        this.f50023c = bVar3;
    }

    public static V a(p139k7.b<Context> bVar, p139k7.b<String> bVar2, p139k7.b<Integer> bVar3) {
        return new V(bVar, bVar2, bVar3);
    }

    public static U c(Context context, String str, int i10) {
        return new U(context, str, i10);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public U get() {
        return c(this.f50021a.get(), this.f50022b.get(), this.f50023c.get().intValue());
    }
}
