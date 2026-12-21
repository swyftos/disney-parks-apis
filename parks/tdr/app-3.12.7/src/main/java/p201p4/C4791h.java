package p201p4;

import android.content.Context;
import p123j4.b;
import p123j4.d;

/* JADX INFO: renamed from: p4.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventStoreModule_PackageNameFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C4791h implements b<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Context> f50039a;

    public C4791h(p139k7.b<Context> bVar) {
        this.f50039a = bVar;
    }

    public static C4791h a(p139k7.b<Context> bVar) {
        return new C4791h(bVar);
    }

    public static String c(Context context) {
        return (String) d.c(AbstractC4789f.b(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.f50039a.get());
    }
}
