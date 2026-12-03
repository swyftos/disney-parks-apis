package p112x;

import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import p098u.O;

/* JADX INFO: compiled from: ConvergenceUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<EnumC1453n> f21136a = Collections.unmodifiableSet(EnumSet.of(EnumC1453n.PASSIVE_FOCUSED, EnumC1453n.PASSIVE_NOT_FOCUSED, EnumC1453n.LOCKED_FOCUSED, EnumC1453n.LOCKED_NOT_FOCUSED));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<EnumC1455p> f21137b = Collections.unmodifiableSet(EnumSet.of(EnumC1455p.CONVERGED, EnumC1455p.UNKNOWN));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<EnumC1451l> f21138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<EnumC1451l> f21139d;

    static {
        EnumC1451l enumC1451l = EnumC1451l.CONVERGED;
        EnumC1451l enumC1451l2 = EnumC1451l.FLASH_REQUIRED;
        EnumC1451l enumC1451l3 = EnumC1451l.UNKNOWN;
        Set<EnumC1451l> setUnmodifiableSet = Collections.unmodifiableSet(EnumSet.of(enumC1451l, enumC1451l2, enumC1451l3));
        f21138c = setUnmodifiableSet;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) setUnmodifiableSet);
        enumSetCopyOf.remove(enumC1451l2);
        enumSetCopyOf.remove(enumC1451l3);
        f21139d = Collections.unmodifiableSet(enumSetCopyOf);
    }

    public static boolean a(r rVar, boolean z4) {
        boolean z5 = rVar.j() == EnumC1452m.OFF || rVar.j() == EnumC1452m.UNKNOWN || f21136a.contains(rVar.h());
        boolean z6 = rVar.g() == EnumC1450k.OFF;
        boolean z7 = !z4 ? !(z6 || f21138c.contains(rVar.k())) : !(z6 || f21139d.contains(rVar.k()));
        boolean z8 = rVar.e() == EnumC1454o.OFF || f21137b.contains(rVar.i());
        O.a("ConvergenceUtils", "checkCaptureResult, AE=" + rVar.k() + " AF =" + rVar.h() + " AWB=" + rVar.i());
        return z5 && z7 && z8;
    }
}
