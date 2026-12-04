package Ub;

import O.d;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: RxAndroidPlugins.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class a {
    private static final a b = new a();
    private final AtomicReference<b> a = new AtomicReference<>();

    a() {
    }

    public static a a() {
        return b;
    }

    public b b() {
        if (this.a.get() == null) {
            d.a(this.a, (Object) null, b.a());
        }
        return this.a.get();
    }
}
