package p227r4;

import p123j4.b;
import p123j4.d;

/* JADX INFO: compiled from: TimeModule_EventClockFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c implements b<p227r4.a> {

    /* JADX INFO: compiled from: TimeModule_EventClockFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f51005a = new c();
    }

    public static c a() {
        return a.f51005a;
    }

    public static p227r4.a b() {
        return (p227r4.a) d.c(b.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public p227r4.a get() {
        return b();
    }
}
