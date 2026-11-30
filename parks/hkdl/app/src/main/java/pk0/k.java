package pk0;

import androidx.compose.foundation.k0;
import androidx.compose.runtime.Composer;
import com.twobigears.audio360.AudioEngine;
import g1.u7;
import g1.z7;
import g1.zb;
import k1.b0;
import k1.d3;
import k1.g2;
import k1.h2;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qk0.SMIBrandingTokens;
import qk0.SMIColorSchemes;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a?\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\"\u0018\u0010\u000f\u001a\u00020\f*\u00020\u000b8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u0018\u0010\u0012\u001a\u00020\u0002*\u00020\u000b8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lqk0/e;", "colorsOverride", "Lpk0/b;", "iconsOverride", "", "darkTheme", "Lkotlin/Function0;", "", "content", "e", "(Lqk0/e;Lpk0/b;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Lg1/u7;", "Lqk0/c;", "j", "(Lg1/u7;Landroidx/compose/runtime/Composer;I)Lqk0/c;", "branding", "k", "(Lg1/u7;Landroidx/compose/runtime/Composer;I)Lpk0/b;", "icons", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSMITheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SMITheme.kt\ncom/salesforce/android/smi/ui/internal/theme/SMIThemeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,36:1\n75#2:37\n75#2:38\n75#2:39\n*S KotlinDebug\n*F\n+ 1 SMITheme.kt\ncom/salesforce/android/smi/ui/internal/theme/SMIThemeKt\n*L\n32#1:37\n35#1:38\n21#1:39\n*E\n"})
public final class k {
    public static final void e(SMIColorSchemes sMIColorSchemes, final b bVar, final boolean z, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        final SMIColorSchemes sMIColorSchemesA;
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer composerD = composer.D(-1855576082);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(sMIColorSchemes) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerD.changed(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) == 0 && composerD.w(z)) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(function2) ? 2048 : 1024;
        }
        if (composerD.g((i3 & 1171) != 1170, i3 & 1)) {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                if (i4 != 0) {
                    sMIColorSchemes = null;
                }
                if (i5 != 0) {
                    bVar = null;
                }
                if ((i2 & 4) != 0) {
                    z = k0.a(composerD, 0);
                    i3 &= -897;
                }
            } else {
                composerD.r();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1855576082, i3, -1, "com.salesforce.android.smi.ui.internal.theme.SMITheme (SMITheme.kt:16)");
            }
            if (sMIColorSchemes == null) {
                composerD.v(-797178461);
                sMIColorSchemesA = SMIColorSchemes.INSTANCE.a(composerD, 6);
                composerD.t();
            } else {
                composerD.v(-797179515);
                composerD.t();
                sMIColorSchemesA = sMIColorSchemes;
            }
            b0.c(SMIColorSchemes.INSTANCE.b().d(sMIColorSchemesA.d(z)), v.e(-1558897874, true, new Function2() { // from class: pk0.g
                public final Object invoke(Object obj, Object obj2) {
                    return k.f(bVar, sMIColorSchemesA, z, function2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, h2.i | 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        final SMIColorSchemes sMIColorSchemes2 = sMIColorSchemes;
        final b bVar2 = bVar;
        final boolean z2 = z;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pk0.h
                public final Object invoke(Object obj, Object obj2) {
                    return k.i(sMIColorSchemes2, bVar2, z2, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(b bVar, final SMIColorSchemes sMIColorSchemes, final boolean z, final Function2 function2, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1558897874, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMITheme.<anonymous> (SMITheme.kt:20)");
            }
            g2<b> g2VarD = d.d();
            if (bVar == null) {
                composer.v(842732085);
                bVar = (b) composer.p(d.d());
            } else {
                composer.v(842731217);
            }
            composer.t();
            b0.c(g2VarD.d(bVar), v.e(1578204782, true, new Function2() { // from class: pk0.i
                public final Object invoke(Object obj, Object obj2) {
                    return k.g(sMIColorSchemes, z, function2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, h2.i | 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(SMIColorSchemes sMIColorSchemes, boolean z, final Function2 function2, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1578204782, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMITheme.<anonymous>.<anonymous> (SMITheme.kt:21)");
            }
            z7.g(sMIColorSchemes.e(z).s(), (zb) null, l.a.a(), v.e(872909082, true, new Function2() { // from class: pk0.j
                public final Object invoke(Object obj, Object obj2) {
                    return k.h(function2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 3456, 2);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function2 function2, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(872909082, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMITheme.<anonymous>.<anonymous>.<anonymous> (SMITheme.kt:24)");
            }
            f.b(function2, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(SMIColorSchemes sMIColorSchemes, b bVar, boolean z, Function2 function2, int i, int i2, Composer composer, int i3) {
        e(sMIColorSchemes, bVar, z, function2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    @JvmName(name = "getBranding")
    public static final SMIBrandingTokens j(u7 u7Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(u7Var, "<this>");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-595033779, i, -1, "com.salesforce.android.smi.ui.internal.theme.<get-branding> (SMITheme.kt:31)");
        }
        SMIBrandingTokens cVar = (SMIBrandingTokens) composer.p(SMIColorSchemes.INSTANCE.b());
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return cVar;
    }

    @JvmName(name = "getIcons")
    public static final b k(u7 u7Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(u7Var, "<this>");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1706184042, i, -1, "com.salesforce.android.smi.ui.internal.theme.<get-icons> (SMITheme.kt:34)");
        }
        b bVar = (b) composer.p(d.d());
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return bVar;
    }
}
