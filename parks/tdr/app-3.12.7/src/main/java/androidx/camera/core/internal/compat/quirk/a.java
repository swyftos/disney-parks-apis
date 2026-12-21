package androidx.camera.core.internal.compat.quirk;

import p261u.O;
import p300x.g0;
import p300x.h0;
import p300x.i0;
import p300x.k0;

/* JADX INFO: compiled from: DeviceQuirks.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile k0 f16949a;

    static {
        i0.b().c(p326z.a.a(), new p146l0.a() { // from class: D.a
            @Override // p146l0.a
            public final void accept(Object obj) {
                androidx.camera.core.internal.compat.quirk.a.a((h0) obj);
            }
        });
    }

    public static /* synthetic */ void a(h0 h0Var) {
        f16949a = new k0(b.a(h0Var));
        O.a("DeviceQuirks", "core DeviceQuirks = " + k0.d(f16949a));
    }

    public static <T extends g0> T b(Class<T> cls) {
        return (T) f16949a.b(cls);
    }

    public static k0 c() {
        return f16949a;
    }
}
