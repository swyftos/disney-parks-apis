package p201p4;

import p123j4.b;
import p123j4.d;

/* JADX INFO: renamed from: p4.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventStoreModule_StoreConfigFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C4793j implements b<AbstractC4788e> {

    /* JADX INFO: renamed from: p4.j$a */
    /* JADX INFO: compiled from: EventStoreModule_StoreConfigFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C4793j f50041a = new C4793j();
    }

    public static C4793j a() {
        return a.f50041a;
    }

    public static AbstractC4788e c() {
        return (AbstractC4788e) d.c(AbstractC4789f.d(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC4788e get() {
        return c();
    }
}
