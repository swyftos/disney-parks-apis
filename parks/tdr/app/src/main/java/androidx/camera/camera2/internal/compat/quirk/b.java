package androidx.camera.camera2.internal.compat.quirk;

import androidx.camera.camera2.internal.compat.quirk.b;
import p098u.O;
import p112x.g0;
import p112x.h0;
import p112x.i0;
import p112x.k0;

/* JADX INFO: compiled from: DeviceQuirks.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile k0 f7306a;

    static {
        i0.b().c(p122z.a.a(), new p062m0.a() { // from class: q.a
            @Override // p062m0.a
            public final void accept(Object obj) {
                b.a((h0) obj);
            }
        });
    }

    public static /* synthetic */ void a(h0 h0Var) {
        f7306a = new k0(c.a(h0Var));
        O.a("DeviceQuirks", "camera2 DeviceQuirks = " + k0.d(f7306a));
    }

    public static <T extends g0> T b(Class<T> cls) {
        return (T) f7306a.b(cls);
    }

    public static k0 c() {
        return f7306a;
    }
}
