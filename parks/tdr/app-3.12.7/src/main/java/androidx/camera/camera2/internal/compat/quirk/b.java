package androidx.camera.camera2.internal.compat.quirk;

import androidx.camera.camera2.internal.compat.quirk.b;
import p261u.O;
import p300x.g0;
import p300x.h0;
import p300x.i0;
import p300x.k0;

/* JADX INFO: compiled from: DeviceQuirks.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile k0 f16658a;

    static {
        i0.b().c(p326z.a.a(), new p146l0.a() { // from class: q.a
            @Override // p146l0.a
            public final void accept(Object obj) {
                b.a((h0) obj);
            }
        });
    }

    public static /* synthetic */ void a(h0 h0Var) {
        f16658a = new k0(c.a(h0Var));
        O.a("DeviceQuirks", "camera2 DeviceQuirks = " + k0.d(f16658a));
    }

    public static <T extends g0> T b(Class<T> cls) {
        return (T) f16658a.b(cls);
    }

    public static k0 c() {
        return f16658a;
    }
}
