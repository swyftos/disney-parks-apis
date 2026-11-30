package pl;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.couchbase.lite.Defaults;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import g1.af;
import g3.z2;
import java.util.Map;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a7\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\u000e²\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\n8\nX\u008a\u0084\u0002²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "animatedImageRes", "content", C4Constants.LogDomain.DEFAULT, "f", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "Lud/j;", "composition", C4Constants.LogDomain.DEFAULT, "progress", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nPickUpStatusSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickUpStatusSection.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/PickUpStatusSectionKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,114:1\n87#2,6:115\n94#2:178\n80#3,6:121\n87#3,3:136\n90#3,2:145\n94#3:177\n391#4,9:127\n400#4:147\n401#4,2:175\n4360#5,6:139\n1282#6,6:148\n1282#6,6:156\n1282#6,6:162\n1282#6,6:169\n113#7:154\n113#7:155\n113#7:168\n85#8:179\n85#8:180\n*S KotlinDebug\n*F\n+ 1 PickUpStatusSection.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/PickUpStatusSectionKt\n*L\n43#1:115,6\n43#1:178\n43#1:121,6\n43#1:136,3\n43#1:145,2\n43#1:177\n43#1:127,9\n43#1:147\n43#1:175,2\n43#1:139,6\n50#1:148,6\n77#1:156,6\n81#1:162,6\n88#1:169,6\n62#1:154\n75#1:155\n85#1:168\n63#1:179\n68#1:180\n*E\n"})
public final class o1 {
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x007b  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0086  */
    /* JADX WARN: Code duplicated, block: B:47:0x0089  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0090  */
    /* JADX WARN: Code duplicated, block: B:51:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:64:0x0103  */
    /* JADX WARN: Code duplicated, block: B:66:0x0111  */
    /* JADX WARN: Code duplicated, block: B:69:0x0136  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:75:0x0247  */
    /* JADX WARN: Code duplicated, block: B:78:0x0263  */
    /* JADX WARN: Code duplicated, block: B:80:0x0269  */
    /* JADX WARN: Code duplicated, block: B:83:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:84:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:86:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:90:0x0347  */
    /* JADX WARN: Code duplicated, block: B:92:0x034d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0359  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    public static final void f(final Modifier modifier, final String str, Integer num, String str2, Composer composer, final int i, final int i2) {
        int i3;
        Integer num2;
        int i4;
        String str3;
        int i5;
        boolean z;
        Composer composer2;
        final Integer num3;
        final String str4;
        d3 d3VarF;
        Integer num4;
        String str5;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Modifier.a aVar;
        Object objO;
        Composer.a aVar2;
        r3.j.a aVar3;
        k3.d0.a aVar4;
        int i6;
        final yd.h hVarC;
        Object objO2;
        boolean zChanged;
        Object objO3;
        int i7;
        Object objO4;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(str, "title");
        Composer composerD = composer.D(798520092);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & 384) == 0) {
                num2 = num;
                i3 |= composerD.changed(num2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    str3 = str2;
                    if (composerD.changed(str3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    if (i8 != 0) {
                        num4 = null;
                    } else {
                        num4 = num2;
                    }
                    if (i4 != 0) {
                        str5 = null;
                    } else {
                        str5 = str3;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(798520092, i3, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.PickUpStatusSection (PickUpStatusSection.kt:41)");
                    }
                    Modifier modifierH = g3.h(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                    u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.e(), y1.e.a.g(), composerD, 54);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI = composerD.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierH);
                    w2.g.a aVar5 = w2.g.y0;
                    function0A = aVar5.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarA, aVar5.e());
                    q3.b(composerA, c0VarI, aVar5.g());
                    function2B = aVar5.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, aVar5.f());
                    androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                    aVar = Modifier.a;
                    objO = composerD.O();
                    aVar2 = Composer.a;
                    if (objO == aVar2.a()) {
                        objO = new Function1() { // from class: pl.j1
                            public final Object invoke(Object obj) {
                                return o1.g((d3.f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    Modifier modifierF = d3.u.f(aVar, false, (Function1) objO, 1, (Object) null);
                    aVar3 = r3.j.b;
                    int iA = aVar3.a();
                    long jA = b3.a.a(j70.c.hyperion_slate_900, composerD, 0);
                    k3.l lVarB = k3.m.b(new k3.k[]{k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)});
                    long jF = u3.w.f(24);
                    long jF2 = u3.w.f(32);
                    aVar4 = k3.d0.b;
                    i6 = i3;
                    af.g(str, modifierF, jA, (i3) null, jF, (k3.y) null, aVar4.c(), lVarB, 0L, (r3.k) null, r3.j.h(iA), jF2, 0, false, 0, 0, (Function1) null, (z2) null, composerD, ((i3 >> 3) & 14) | 1597440, 48, 258856);
                    composer2 = composerD;
                    if (num4 == null) {
                        composer2.v(-2142331103);
                        composer2.t();
                        i7 = 1;
                    } else {
                        composer2.v(-2142331102);
                        j3.a(g3.i(aVar, u3.h.h(16)), composer2, 6);
                        yd.k kVarR = yd.q.r(yd.m.e.a(yd.m.e.b(num4.intValue())), (String) null, (String) null, (String) null, (String) null, (Function3) null, composer2, 0, 62);
                        hVarC = yd.a.c(h(kVarR), false, false, false, (yd.j) null, BitmapDescriptorFactory.HUE_RED, Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (yd.i) null, false, false, composer2, 1572864, 958);
                        Modifier modifierB = androidx.compose.foundation.layout.j.b(g3.r(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(6)), 1.0f, false, 2, (Object) null);
                        objO2 = composer2.O();
                        if (objO2 == aVar2.a()) {
                            objO2 = new Function1() { // from class: pl.k1
                                public final Object invoke(Object obj) {
                                    return o1.j((d3.f0) obj);
                                }
                            };
                            composer2.I(objO2);
                        }
                        Modifier modifierF2 = d3.u.f(modifierB, false, (Function1) objO2, 1, (Object) null);
                        ud.j jVarH = h(kVarR);
                        zChanged = composer2.changed(hVarC);
                        objO3 = composer2.O();
                        if (zChanged || objO3 == aVar2.a()) {
                            objO3 = new Function0() { // from class: pl.l1
                                public final Object invoke() {
                                    return Float.valueOf(o1.k(hVarC));
                                }
                            };
                            composer2.I(objO3);
                        }
                        i7 = 1;
                        yd.e.a(jVarH, (Function0) objO3, modifierF2, false, false, false, false, (ud.m0) null, false, (yd.n) null, (y1.e) null, (u2.h) null, false, false, (Map) null, (ud.a) null, false, composer2, 0, 0, 131064);
                        composer2 = composer2;
                        Unit unit = Unit.INSTANCE;
                        composer2.t();
                    }
                    if (str5 == null) {
                        composer2.v(-2141498195);
                        composer2.t();
                        str4 = str5;
                    } else {
                        composer2.v(-2141498194);
                        j3.a(g3.i(aVar, u3.h.h(16)), composer2, 6);
                        objO4 = composer2.O();
                        if (objO4 == aVar2.a()) {
                            objO4 = new Function1() { // from class: pl.m1
                                public final Object invoke(Object obj) {
                                    return o1.l((d3.f0) obj);
                                }
                            };
                            composer2.I(objO4);
                        }
                        Modifier modifierF3 = d3.u.f(aVar, false, (Function1) objO4, i7, (Object) null);
                        int iA2 = aVar3.a();
                        long jA2 = b3.a.a(j70.c.hyperion_slate_900, composer2, 0);
                        k3.k[] kVarArr = new k3.k[i7];
                        kVarArr[0] = k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null);
                        str4 = str5;
                        Composer composer3 = composer2;
                        af.g(str4, modifierF3, jA2, (i3) null, u3.w.f(14), (k3.y) null, aVar4.f(), k3.m.b(kVarArr), 0L, (r3.k) null, r3.j.h(iA2), u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer3, ((i6 >> 9) & 14) | 1597440, 48, 258856);
                        composer2 = composer3;
                        Unit unit2 = Unit.INSTANCE;
                        composer2.t();
                    }
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    num3 = num4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    num3 = num2;
                    str4 = str3;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: pl.n1
                        public final Object invoke(Object obj, Object obj2) {
                            return o1.m(modifier, str, num3, str4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            str3 = str2;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i8 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                if (i4 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(798520092, i3, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.PickUpStatusSection (PickUpStatusSection.kt:41)");
                }
                Modifier modifierH2 = g3.h(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.e(), y1.e.a.g(), composerD, 54);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierH2);
                w2.g.a aVar6 = w2.g.y0;
                function0A = aVar6.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA2, aVar6.e());
                q3.b(composerA, c0VarI2, aVar6.g());
                function2B = aVar6.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE2, aVar6.f());
                androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
                aVar = Modifier.a;
                objO = composerD.O();
                aVar2 = Composer.a;
                if (objO == aVar2.a()) {
                    objO = new Function1() { // from class: pl.j1
                        public final Object invoke(Object obj) {
                            return o1.g((d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF4 = d3.u.f(aVar, false, (Function1) objO, 1, (Object) null);
                aVar3 = r3.j.b;
                int iA3 = aVar3.a();
                long jA3 = b3.a.a(j70.c.hyperion_slate_900, composerD, 0);
                k3.l lVarB2 = k3.m.b(new k3.k[]{k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)});
                long jF3 = u3.w.f(24);
                long jF4 = u3.w.f(32);
                aVar4 = k3.d0.b;
                i6 = i3;
                af.g(str, modifierF4, jA3, (i3) null, jF3, (k3.y) null, aVar4.c(), lVarB2, 0L, (r3.k) null, r3.j.h(iA3), jF4, 0, false, 0, 0, (Function1) null, (z2) null, composerD, ((i3 >> 3) & 14) | 1597440, 48, 258856);
                composer2 = composerD;
                if (num4 == null) {
                    composer2.v(-2142331103);
                    composer2.t();
                    i7 = 1;
                } else {
                    composer2.v(-2142331102);
                    j3.a(g3.i(aVar, u3.h.h(16)), composer2, 6);
                    yd.k kVarR2 = yd.q.r(yd.m.e.a(yd.m.e.b(num4.intValue())), (String) null, (String) null, (String) null, (String) null, (Function3) null, composer2, 0, 62);
                    hVarC = yd.a.c(h(kVarR2), false, false, false, (yd.j) null, BitmapDescriptorFactory.HUE_RED, Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (yd.i) null, false, false, composer2, 1572864, 958);
                    Modifier modifierB2 = androidx.compose.foundation.layout.j.b(g3.r(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(6)), 1.0f, false, 2, (Object) null);
                    objO2 = composer2.O();
                    if (objO2 == aVar2.a()) {
                        objO2 = new Function1() { // from class: pl.k1
                            public final Object invoke(Object obj) {
                                return o1.j((d3.f0) obj);
                            }
                        };
                        composer2.I(objO2);
                    }
                    Modifier modifierF5 = d3.u.f(modifierB2, false, (Function1) objO2, 1, (Object) null);
                    ud.j jVarH2 = h(kVarR2);
                    zChanged = composer2.changed(hVarC);
                    objO3 = composer2.O();
                    if (zChanged) {
                        objO3 = new Function0() { // from class: pl.l1
                            public final Object invoke() {
                                return Float.valueOf(o1.k(hVarC));
                            }
                        };
                        composer2.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: pl.l1
                            public final Object invoke() {
                                return Float.valueOf(o1.k(hVarC));
                            }
                        };
                        composer2.I(objO3);
                    }
                    i7 = 1;
                    yd.e.a(jVarH2, (Function0) objO3, modifierF5, false, false, false, false, (ud.m0) null, false, (yd.n) null, (y1.e) null, (u2.h) null, false, false, (Map) null, (ud.a) null, false, composer2, 0, 0, 131064);
                    composer2 = composer2;
                    Unit unit3 = Unit.INSTANCE;
                    composer2.t();
                }
                if (str5 == null) {
                    composer2.v(-2141498195);
                    composer2.t();
                    str4 = str5;
                } else {
                    composer2.v(-2141498194);
                    j3.a(g3.i(aVar, u3.h.h(16)), composer2, 6);
                    objO4 = composer2.O();
                    if (objO4 == aVar2.a()) {
                        objO4 = new Function1() { // from class: pl.m1
                            public final Object invoke(Object obj) {
                                return o1.l((d3.f0) obj);
                            }
                        };
                        composer2.I(objO4);
                    }
                    Modifier modifierF6 = d3.u.f(aVar, false, (Function1) objO4, i7, (Object) null);
                    int iA4 = aVar3.a();
                    long jA4 = b3.a.a(j70.c.hyperion_slate_900, composer2, 0);
                    k3.k[] kVarArr2 = new k3.k[i7];
                    kVarArr2[0] = k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null);
                    str4 = str5;
                    Composer composer4 = composer2;
                    af.g(str4, modifierF6, jA4, (i3) null, u3.w.f(14), (k3.y) null, aVar4.f(), k3.m.b(kVarArr2), 0L, (r3.k) null, r3.j.h(iA4), u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer4, ((i6 >> 9) & 14) | 1597440, 48, 258856);
                    composer2 = composer4;
                    Unit unit4 = Unit.INSTANCE;
                    composer2.t();
                }
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                num3 = num4;
            } else {
                composer2 = composerD;
                composer2.r();
                num3 = num2;
                str4 = str3;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: pl.n1
                    public final Object invoke(Object obj, Object obj2) {
                        return o1.m(modifier, str, num3, str4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        num2 = num;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                str3 = str2;
                if (composerD.changed(str3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i8 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                if (i4 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(798520092, i3, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.PickUpStatusSection (PickUpStatusSection.kt:41)");
                }
                Modifier modifierH3 = g3.h(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                u2.d0 d0VarA3 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.e(), y1.e.a.g(), composerD, 54);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierH3);
                w2.g.a aVar7 = w2.g.y0;
                function0A = aVar7.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA3, aVar7.e());
                q3.b(composerA, c0VarI3, aVar7.g());
                function2B = aVar7.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE3, aVar7.f());
                androidx.compose.foundation.layout.f0 f0Var3 = androidx.compose.foundation.layout.f0.a;
                aVar = Modifier.a;
                objO = composerD.O();
                aVar2 = Composer.a;
                if (objO == aVar2.a()) {
                    objO = new Function1() { // from class: pl.j1
                        public final Object invoke(Object obj) {
                            return o1.g((d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF7 = d3.u.f(aVar, false, (Function1) objO, 1, (Object) null);
                aVar3 = r3.j.b;
                int iA5 = aVar3.a();
                long jA5 = b3.a.a(j70.c.hyperion_slate_900, composerD, 0);
                k3.l lVarB3 = k3.m.b(new k3.k[]{k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)});
                long jF5 = u3.w.f(24);
                long jF6 = u3.w.f(32);
                aVar4 = k3.d0.b;
                i6 = i3;
                af.g(str, modifierF7, jA5, (i3) null, jF5, (k3.y) null, aVar4.c(), lVarB3, 0L, (r3.k) null, r3.j.h(iA5), jF6, 0, false, 0, 0, (Function1) null, (z2) null, composerD, ((i3 >> 3) & 14) | 1597440, 48, 258856);
                composer2 = composerD;
                if (num4 == null) {
                    composer2.v(-2142331103);
                    composer2.t();
                    i7 = 1;
                } else {
                    composer2.v(-2142331102);
                    j3.a(g3.i(aVar, u3.h.h(16)), composer2, 6);
                    yd.k kVarR3 = yd.q.r(yd.m.e.a(yd.m.e.b(num4.intValue())), (String) null, (String) null, (String) null, (String) null, (Function3) null, composer2, 0, 62);
                    hVarC = yd.a.c(h(kVarR3), false, false, false, (yd.j) null, BitmapDescriptorFactory.HUE_RED, Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (yd.i) null, false, false, composer2, 1572864, 958);
                    Modifier modifierB3 = androidx.compose.foundation.layout.j.b(g3.r(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(6)), 1.0f, false, 2, (Object) null);
                    objO2 = composer2.O();
                    if (objO2 == aVar2.a()) {
                        objO2 = new Function1() { // from class: pl.k1
                            public final Object invoke(Object obj) {
                                return o1.j((d3.f0) obj);
                            }
                        };
                        composer2.I(objO2);
                    }
                    Modifier modifierF8 = d3.u.f(modifierB3, false, (Function1) objO2, 1, (Object) null);
                    ud.j jVarH3 = h(kVarR3);
                    zChanged = composer2.changed(hVarC);
                    objO3 = composer2.O();
                    if (zChanged) {
                        objO3 = new Function0() { // from class: pl.l1
                            public final Object invoke() {
                                return Float.valueOf(o1.k(hVarC));
                            }
                        };
                        composer2.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: pl.l1
                            public final Object invoke() {
                                return Float.valueOf(o1.k(hVarC));
                            }
                        };
                        composer2.I(objO3);
                    }
                    i7 = 1;
                    yd.e.a(jVarH3, (Function0) objO3, modifierF8, false, false, false, false, (ud.m0) null, false, (yd.n) null, (y1.e) null, (u2.h) null, false, false, (Map) null, (ud.a) null, false, composer2, 0, 0, 131064);
                    composer2 = composer2;
                    Unit unit5 = Unit.INSTANCE;
                    composer2.t();
                }
                if (str5 == null) {
                    composer2.v(-2141498195);
                    composer2.t();
                    str4 = str5;
                } else {
                    composer2.v(-2141498194);
                    j3.a(g3.i(aVar, u3.h.h(16)), composer2, 6);
                    objO4 = composer2.O();
                    if (objO4 == aVar2.a()) {
                        objO4 = new Function1() { // from class: pl.m1
                            public final Object invoke(Object obj) {
                                return o1.l((d3.f0) obj);
                            }
                        };
                        composer2.I(objO4);
                    }
                    Modifier modifierF9 = d3.u.f(aVar, false, (Function1) objO4, i7, (Object) null);
                    int iA6 = aVar3.a();
                    long jA6 = b3.a.a(j70.c.hyperion_slate_900, composer2, 0);
                    k3.k[] kVarArr3 = new k3.k[i7];
                    kVarArr3[0] = k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null);
                    str4 = str5;
                    Composer composer5 = composer2;
                    af.g(str4, modifierF9, jA6, (i3) null, u3.w.f(14), (k3.y) null, aVar4.f(), k3.m.b(kVarArr3), 0L, (r3.k) null, r3.j.h(iA6), u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer5, ((i6 >> 9) & 14) | 1597440, 48, 258856);
                    composer2 = composer5;
                    Unit unit6 = Unit.INSTANCE;
                    composer2.t();
                }
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                num3 = num4;
            } else {
                composer2 = composerD;
                composer2.r();
                num3 = num2;
                str4 = str3;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: pl.n1
                    public final Object invoke(Object obj, Object obj2) {
                        return o1.m(modifier, str, num3, str4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        str3 = str2;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i8 != 0) {
                num4 = null;
            } else {
                num4 = num2;
            }
            if (i4 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(798520092, i3, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.PickUpStatusSection (PickUpStatusSection.kt:41)");
            }
            Modifier modifierH4 = g3.h(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            u2.d0 d0VarA4 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.e(), y1.e.a.g(), composerD, 54);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierH4);
            w2.g.a aVar8 = w2.g.y0;
            function0A = aVar8.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarA4, aVar8.e());
            q3.b(composerA, c0VarI4, aVar8.g());
            function2B = aVar8.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE4, aVar8.f());
            androidx.compose.foundation.layout.f0 f0Var4 = androidx.compose.foundation.layout.f0.a;
            aVar = Modifier.a;
            objO = composerD.O();
            aVar2 = Composer.a;
            if (objO == aVar2.a()) {
                objO = new Function1() { // from class: pl.j1
                    public final Object invoke(Object obj) {
                        return o1.g((d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF10 = d3.u.f(aVar, false, (Function1) objO, 1, (Object) null);
            aVar3 = r3.j.b;
            int iA7 = aVar3.a();
            long jA7 = b3.a.a(j70.c.hyperion_slate_900, composerD, 0);
            k3.l lVarB4 = k3.m.b(new k3.k[]{k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)});
            long jF7 = u3.w.f(24);
            long jF8 = u3.w.f(32);
            aVar4 = k3.d0.b;
            i6 = i3;
            af.g(str, modifierF10, jA7, (i3) null, jF7, (k3.y) null, aVar4.c(), lVarB4, 0L, (r3.k) null, r3.j.h(iA7), jF8, 0, false, 0, 0, (Function1) null, (z2) null, composerD, ((i3 >> 3) & 14) | 1597440, 48, 258856);
            composer2 = composerD;
            if (num4 == null) {
                composer2.v(-2142331103);
                composer2.t();
                i7 = 1;
            } else {
                composer2.v(-2142331102);
                j3.a(g3.i(aVar, u3.h.h(16)), composer2, 6);
                yd.k kVarR4 = yd.q.r(yd.m.e.a(yd.m.e.b(num4.intValue())), (String) null, (String) null, (String) null, (String) null, (Function3) null, composer2, 0, 62);
                hVarC = yd.a.c(h(kVarR4), false, false, false, (yd.j) null, BitmapDescriptorFactory.HUE_RED, Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (yd.i) null, false, false, composer2, 1572864, 958);
                Modifier modifierB4 = androidx.compose.foundation.layout.j.b(g3.r(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(6)), 1.0f, false, 2, (Object) null);
                objO2 = composer2.O();
                if (objO2 == aVar2.a()) {
                    objO2 = new Function1() { // from class: pl.k1
                        public final Object invoke(Object obj) {
                            return o1.j((d3.f0) obj);
                        }
                    };
                    composer2.I(objO2);
                }
                Modifier modifierF11 = d3.u.f(modifierB4, false, (Function1) objO2, 1, (Object) null);
                ud.j jVarH4 = h(kVarR4);
                zChanged = composer2.changed(hVarC);
                objO3 = composer2.O();
                if (zChanged) {
                    objO3 = new Function0() { // from class: pl.l1
                        public final Object invoke() {
                            return Float.valueOf(o1.k(hVarC));
                        }
                    };
                    composer2.I(objO3);
                } else {
                    objO3 = new Function0() { // from class: pl.l1
                        public final Object invoke() {
                            return Float.valueOf(o1.k(hVarC));
                        }
                    };
                    composer2.I(objO3);
                }
                i7 = 1;
                yd.e.a(jVarH4, (Function0) objO3, modifierF11, false, false, false, false, (ud.m0) null, false, (yd.n) null, (y1.e) null, (u2.h) null, false, false, (Map) null, (ud.a) null, false, composer2, 0, 0, 131064);
                composer2 = composer2;
                Unit unit7 = Unit.INSTANCE;
                composer2.t();
            }
            if (str5 == null) {
                composer2.v(-2141498195);
                composer2.t();
                str4 = str5;
            } else {
                composer2.v(-2141498194);
                j3.a(g3.i(aVar, u3.h.h(16)), composer2, 6);
                objO4 = composer2.O();
                if (objO4 == aVar2.a()) {
                    objO4 = new Function1() { // from class: pl.m1
                        public final Object invoke(Object obj) {
                            return o1.l((d3.f0) obj);
                        }
                    };
                    composer2.I(objO4);
                }
                Modifier modifierF12 = d3.u.f(aVar, false, (Function1) objO4, i7, (Object) null);
                int iA8 = aVar3.a();
                long jA8 = b3.a.a(j70.c.hyperion_slate_900, composer2, 0);
                k3.k[] kVarArr4 = new k3.k[i7];
                kVarArr4[0] = k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null);
                str4 = str5;
                Composer composer6 = composer2;
                af.g(str4, modifierF12, jA8, (i3) null, u3.w.f(14), (k3.y) null, aVar4.f(), k3.m.b(kVarArr4), 0L, (r3.k) null, r3.j.h(iA8), u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer6, ((i6 >> 9) & 14) | 1597440, 48, 258856);
                composer2 = composer6;
                Unit unit8 = Unit.INSTANCE;
                composer2.t();
            }
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            num3 = num4;
        } else {
            composer2 = composerD;
            composer2.r();
            num3 = num2;
            str4 = str3;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pl.n1
                public final Object invoke(Object obj, Object obj2) {
                    return o1.m(modifier, str, num3, str4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, bl.a.MY_EXP_TEXT_ORDER_STATUS.getValue());
        return Unit.INSTANCE;
    }

    private static final ud.j h(yd.k kVar) {
        return (ud.j) kVar.getValue();
    }

    private static final float i(yd.h hVar) {
        return ((Number) hVar.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, bl.a.MY_EXP_BAR_ORDER_STATUS_PROGRESS.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float k(yd.h hVar) {
        return i(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, bl.a.MY_EXP_TEXT_ORDER_STATUS_DESCRIPTION.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Modifier modifier, String str, Integer num, String str2, int i, int i2, Composer composer, int i3) {
        f(modifier, str, num, str2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
