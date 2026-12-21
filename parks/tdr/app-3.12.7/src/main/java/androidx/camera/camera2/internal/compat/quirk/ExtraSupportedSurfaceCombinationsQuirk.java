package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p300x.g0;
import p300x.t0;
import p300x.u0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class ExtraSupportedSurfaceCombinationsQuirk implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t0 f16632a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final t0 f16633b = d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<String> f16634c = new HashSet(Arrays.asList("PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO"));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<String> f16635d = new HashSet(Arrays.asList("SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26"));

    private static t0 c() {
        t0 t0Var = new t0();
        u0.b bVar = u0.b.YUV;
        t0Var.a(u0.a(bVar, u0.a.VGA));
        t0Var.a(u0.a(u0.b.PRIV, u0.a.PREVIEW));
        t0Var.a(u0.a(bVar, u0.a.MAXIMUM));
        return t0Var;
    }

    private static t0 d() {
        t0 t0Var = new t0();
        u0.b bVar = u0.b.PRIV;
        t0Var.a(u0.a(bVar, u0.a.PREVIEW));
        t0Var.a(u0.a(bVar, u0.a.VGA));
        t0Var.a(u0.a(u0.b.YUV, u0.a.MAXIMUM));
        return t0Var;
    }

    private List<t0> f(String str) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("1")) {
            arrayList.add(f16632a);
        }
        return arrayList;
    }

    private static boolean g() {
        String str = Build.DEVICE;
        return "heroqltevzw".equalsIgnoreCase(str) || "heroqltetmo".equalsIgnoreCase(str);
    }

    static boolean h() {
        return g() || i() || j();
    }

    private static boolean i() {
        if (!"google".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        return f16634c.contains(Build.MODEL.toUpperCase(Locale.US));
    }

    private static boolean j() {
        if (!"samsung".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        String upperCase = Build.MODEL.toUpperCase(Locale.US);
        Iterator<String> it = f16635d.iterator();
        while (it.hasNext()) {
            if (upperCase.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    public List<t0> e(String str) {
        if (g()) {
            return f(str);
        }
        return (i() || j()) ? Collections.singletonList(f16633b) : Collections.EMPTY_LIST;
    }
}
