package androidx.camera.view.internal.compat.quirk;

import p098u.O;
import p112x.g0;
import p112x.h0;
import p112x.i0;
import p112x.k0;

/* JADX INFO: compiled from: DeviceQuirks.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile k0 f7770a;

    static {
        i0.b().c(p122z.a.a(), new p062m0.a() { // from class: Q.a
            @Override // p062m0.a
            public final void accept(Object obj) {
                androidx.camera.view.internal.compat.quirk.a.a((h0) obj);
            }
        });
    }

    public static /* synthetic */ void a(h0 h0Var) {
        f7770a = new k0(b.a(h0Var));
        O.a("DeviceQuirks", "view DeviceQuirks = " + k0.d(f7770a));
    }

    public static <T extends g0> T b(Class<T> cls) {
        return (T) f7770a.b(cls);
    }
}
