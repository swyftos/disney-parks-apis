package p201p4;

import p123j4.b;
import p123j4.d;

/* JADX INFO: renamed from: p4.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventStoreModule_DbNameFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C4790g implements b<String> {

    /* JADX INFO: renamed from: p4.g$a */
    /* JADX INFO: compiled from: EventStoreModule_DbNameFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C4790g f50038a = new C4790g();
    }

    public static C4790g a() {
        return a.f50038a;
    }

    public static String b() {
        return (String) d.c(AbstractC4789f.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get() {
        return b();
    }
}
