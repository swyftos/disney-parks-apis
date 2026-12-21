package Ub;

import O.d;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: RxAndroidPlugins.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f11883b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<b> f11884a = new AtomicReference<>();

    a() {
    }

    public static a a() {
        return f11883b;
    }

    public b b() {
        if (this.f11884a.get() == null) {
            d.a(this.f11884a, null, b.a());
        }
        return this.f11884a.get();
    }
}
