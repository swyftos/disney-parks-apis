package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", CallDialogFragment.MESSAGE_ARGS, "", "LottieLoader", "(Landroidx/compose/ui/e;Ljava/lang/String;Ln1/m;II)V", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInLottieLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInLottieLoader.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInLottieLoaderKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,42:1\n87#2,6:43\n94#2:80\n80#3,6:49\n87#3,3:64\n90#3,2:73\n94#3:79\n391#4,9:55\n400#4:75\n401#4,2:77\n4360#5,6:67\n113#6:76\n*S KotlinDebug\n*F\n+ 1 CheckInLottieLoader.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInLottieLoaderKt\n*L\n24#1:43,6\n24#1:80\n24#1:49,6\n24#1:64,3\n24#1:73,2\n24#1:79\n24#1:55,9\n24#1:75\n24#1:77,2\n24#1:67,6\n38#1:76\n*E\n"})
public final class CheckInLottieLoaderKt {
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:58:0x0150  */
    /* JADX WARN: Code duplicated, block: B:60:0x0155  */
    /* JADX WARN: Code duplicated, block: B:63:0x015f  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    public static final void LottieLoader(@Nullable androidx.compose.ui.e eVar, @Nullable String str, @Nullable n1.m mVar, final int i, final int i2) {
        final androidx.compose.ui.e eVar2;
        int i3;
        String str2;
        boolean z;
        final String str3;
        n1.w3 w3VarC;
        androidx.compose.ui.e eVar3;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        String str4;
        n1.m mVarA2 = mVar.A(1816840035);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA2.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                str2 = str;
                i3 |= mVarA2.changed(str2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                if (n1.w.P()) {
                    n1.w.Y(1816840035, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.LottieLoader (CheckInLottieLoader.kt:22)");
                }
                x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.e(), b2.e.a.g(), mVarA2, 54);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVar3);
                z2.g.a aVar = z2.g.k0;
                function0A = aVar.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = n1.z4.a(mVarA2);
                n1.z4.b(mVarA, d0VarA, aVar.e());
                n1.z4.b(mVarA, i0VarF, aVar.g());
                function2B = aVar.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                n1.z4.b(mVarA, eVarE, aVar.f());
                androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                if (str3 == null) {
                    str4 = "";
                } else {
                    str4 = str3;
                }
                b90.e.e(new com.disney.wdpro.support.radial_spinner.g((String) null, new com.disney.wdpro.support.radial_spinner.i(str4, (String) null, (Integer) null, 6, (DefaultConstructorMarker) null), com.disney.wdpro.support.radial_spinner.h.MEDIUM, (com.disney.wdpro.support.radial_spinner.f) null, (com.disney.wdpro.support.radial_spinner.d) null, (Function0) null, (Function0) null, 121, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("ResortOlciCardLoad", (String) null, (com.disney.wdpro.analytics.t.c) null, (com.disney.wdpro.analytics.t.b) null, (Map) null, 30, (DefaultConstructorMarker) null), true, androidx.compose.foundation.layout.i3.t(eVar3, x3.h.h(174), x3.h.h(80)), mVarA2, com.disney.wdpro.support.radial_spinner.g.$stable | 384 | (com.disney.wdpro.support.radial_spinner.a.$stable << 3), 0);
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar3;
            } else {
                mVarA2.n();
                str3 = str2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g2
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInLottieLoaderKt.LottieLoader$lambda$1(eVar2, str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        str2 = str;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                str3 = "";
            } else {
                str3 = str2;
            }
            if (n1.w.P()) {
                n1.w.Y(1816840035, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.LottieLoader (CheckInLottieLoader.kt:22)");
            }
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.e(), b2.e.a.g(), mVarA2, 54);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVar3);
            z2.g.a aVar2 = z2.g.k0;
            function0A = aVar2.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = n1.z4.a(mVarA2);
            n1.z4.b(mVarA, d0VarA2, aVar2.e());
            n1.z4.b(mVarA, i0VarF2, aVar2.g());
            function2B = aVar2.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE2, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
            if (str3 == null) {
                str4 = "";
            } else {
                str4 = str3;
            }
            b90.e.e(new com.disney.wdpro.support.radial_spinner.g((String) null, new com.disney.wdpro.support.radial_spinner.i(str4, (String) null, (Integer) null, 6, (DefaultConstructorMarker) null), com.disney.wdpro.support.radial_spinner.h.MEDIUM, (com.disney.wdpro.support.radial_spinner.f) null, (com.disney.wdpro.support.radial_spinner.d) null, (Function0) null, (Function0) null, 121, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("ResortOlciCardLoad", (String) null, (com.disney.wdpro.analytics.t.c) null, (com.disney.wdpro.analytics.t.b) null, (Map) null, 30, (DefaultConstructorMarker) null), true, androidx.compose.foundation.layout.i3.t(eVar3, x3.h.h(174), x3.h.h(80)), mVarA2, com.disney.wdpro.support.radial_spinner.g.$stable | 384 | (com.disney.wdpro.support.radial_spinner.a.$stable << 3), 0);
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar3;
        } else {
            mVarA2.n();
            str3 = str2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInLottieLoaderKt.LottieLoader$lambda$1(eVar2, str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LottieLoader$lambda$1(androidx.compose.ui.e eVar, String str, int i, int i2, n1.m mVar, int i3) {
        LottieLoader(eVar, str, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
