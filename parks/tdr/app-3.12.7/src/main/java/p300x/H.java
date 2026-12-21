package p300x;

import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import p261u.O;

/* JADX INFO: compiled from: ConvergenceUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<EnumC5666n> f59931a = Collections.unmodifiableSet(EnumSet.of(EnumC5666n.PASSIVE_FOCUSED, EnumC5666n.PASSIVE_NOT_FOCUSED, EnumC5666n.LOCKED_FOCUSED, EnumC5666n.LOCKED_NOT_FOCUSED));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<EnumC5668p> f59932b = Collections.unmodifiableSet(EnumSet.of(EnumC5668p.CONVERGED, EnumC5668p.UNKNOWN));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<EnumC5664l> f59933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<EnumC5664l> f59934d;

    static {
        EnumC5664l enumC5664l = EnumC5664l.CONVERGED;
        EnumC5664l enumC5664l2 = EnumC5664l.FLASH_REQUIRED;
        EnumC5664l enumC5664l3 = EnumC5664l.UNKNOWN;
        Set<EnumC5664l> setUnmodifiableSet = Collections.unmodifiableSet(EnumSet.of(enumC5664l, enumC5664l2, enumC5664l3));
        f59933c = setUnmodifiableSet;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) setUnmodifiableSet);
        enumSetCopyOf.remove(enumC5664l2);
        enumSetCopyOf.remove(enumC5664l3);
        f59934d = Collections.unmodifiableSet(enumSetCopyOf);
    }

    public static boolean a(r rVar, boolean z10) {
        boolean z11 = rVar.j() == EnumC5665m.OFF || rVar.j() == EnumC5665m.UNKNOWN || f59931a.contains(rVar.h());
        boolean z12 = rVar.g() == EnumC5663k.OFF;
        boolean z13 = !z10 ? !(z12 || f59933c.contains(rVar.k())) : !(z12 || f59934d.contains(rVar.k()));
        boolean z14 = rVar.e() == EnumC5667o.OFF || f59932b.contains(rVar.i());
        O.a("ConvergenceUtils", "checkCaptureResult, AE=" + rVar.k() + " AF =" + rVar.h() + " AWB=" + rVar.i());
        return z11 && z13 && z14;
    }
}
