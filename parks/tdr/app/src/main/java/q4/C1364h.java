package q4;

import android.content.Context;

/* JADX INFO: renamed from: q4.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventStoreModule_PackageNameFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1364h implements k4.b<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o7.b<Context> f19602a;

    public C1364h(o7.b<Context> bVar) {
        this.f19602a = bVar;
    }

    public static C1364h a(o7.b<Context> bVar) {
        return new C1364h(bVar);
    }

    public static String c(Context context) {
        return (String) k4.d.c(AbstractC1362f.b(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c((Context) this.f19602a.get());
    }
}
