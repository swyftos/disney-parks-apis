package androidx.camera.extensions.internal.compat.quirk;

import p261u.O;
import p300x.g0;
import p300x.h0;
import p300x.i0;
import p300x.k0;

/* JADX INFO: compiled from: DeviceQuirks.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile k0 f16999a;

    static {
        i0.b().c(p326z.a.a(), new p146l0.a() { // from class: M.a
            @Override // p146l0.a
            public final void accept(Object obj) {
                androidx.camera.extensions.internal.compat.quirk.a.a((h0) obj);
            }
        });
    }

    public static /* synthetic */ void a(h0 h0Var) {
        f16999a = new k0(b.a(h0Var));
        O.a("DeviceQuirks", "extensions DeviceQuirks = " + k0.d(f16999a));
    }

    public static <T extends g0> T b(Class<T> cls) {
        return (T) f16999a.b(cls);
    }
}
