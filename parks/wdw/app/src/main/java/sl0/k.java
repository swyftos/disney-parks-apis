package sl0;

import androidx.compose.foundation.k0;
import i1.e8;
import i1.tc;
import i1.z7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.h0;
import n1.m;
import n1.w;
import n1.w2;
import n1.w3;
import n1.x2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tl0.SMIBrandingTokens;
import tl0.SMIColorSchemes;
import v1.v;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a?\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\"\u0018\u0010\u000f\u001a\u00020\f*\u00020\u000b8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u0018\u0010\u0012\u001a\u00020\u0002*\u00020\u000b8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Ltl0/e;", "colorsOverride", "Lsl0/b;", "iconsOverride", "", "darkTheme", "Lkotlin/Function0;", "", "content", "e", "(Ltl0/e;Lsl0/b;ZLkotlin/jvm/functions/Function2;Ln1/m;II)V", "Li1/z7;", "Ltl0/c;", "j", "(Li1/z7;Ln1/m;I)Ltl0/c;", "branding", "k", "(Li1/z7;Ln1/m;I)Lsl0/b;", "icons", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSMITheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SMITheme.kt\ncom/salesforce/android/smi/ui/internal/theme/SMIThemeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,36:1\n75#2:37\n75#2:38\n75#2:39\n*S KotlinDebug\n*F\n+ 1 SMITheme.kt\ncom/salesforce/android/smi/ui/internal/theme/SMIThemeKt\n*L\n32#1:37\n35#1:38\n21#1:39\n*E\n"})
public final class k {
    public static final void e(@Nullable SMIColorSchemes sMIColorSchemes, @Nullable final b bVar, final boolean z, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i, final int i2) {
        int i3;
        final SMIColorSchemes sMIColorSchemesA;
        Intrinsics.checkNotNullParameter(function2, "content");
        m mVarA = mVar.A(-1855576082);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(sMIColorSchemes) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.changed(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) == 0 && mVarA.t(z)) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function2) ? 2048 : 1024;
        }
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                if (i4 != 0) {
                    sMIColorSchemes = null;
                }
                if (i5 != 0) {
                    bVar = null;
                }
                if ((i2 & 4) != 0) {
                    z = k0.a(mVarA, 0);
                    i3 &= -897;
                }
            } else {
                mVarA.n();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-1855576082, i3, -1, "com.salesforce.android.smi.ui.internal.theme.SMITheme (SMITheme.kt:16)");
            }
            if (sMIColorSchemes == null) {
                mVarA.s(-797178461);
                sMIColorSchemesA = SMIColorSchemes.INSTANCE.a(mVarA, 6);
                mVarA.q();
            } else {
                mVarA.s(-797179515);
                mVarA.q();
                sMIColorSchemesA = sMIColorSchemes;
            }
            h0.c(SMIColorSchemes.INSTANCE.b().d(sMIColorSchemesA.d(z)), v.e(-1558897874, true, new Function2() { // from class: sl0.g
                public final Object invoke(Object obj, Object obj2) {
                    return k.f(bVar, sMIColorSchemesA, z, function2, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, x2.i | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        final SMIColorSchemes sMIColorSchemes2 = sMIColorSchemes;
        final b bVar2 = bVar;
        final boolean z2 = z;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: sl0.h
                public final Object invoke(Object obj, Object obj2) {
                    return k.i(sMIColorSchemes2, bVar2, z2, function2, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(b bVar, final SMIColorSchemes sMIColorSchemes, final boolean z, final Function2 function2, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1558897874, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMITheme.<anonymous> (SMITheme.kt:20)");
            }
            w2<b> w2VarD = d.d();
            if (bVar == null) {
                mVar.s(842732085);
                bVar = (b) mVar.l(d.d());
            } else {
                mVar.s(842731217);
            }
            mVar.q();
            h0.c(w2VarD.d(bVar), v.e(1578204782, true, new Function2() { // from class: sl0.i
                public final Object invoke(Object obj, Object obj2) {
                    return k.g(sMIColorSchemes, z, function2, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, x2.i | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(SMIColorSchemes sMIColorSchemes, boolean z, final Function2 function2, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1578204782, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMITheme.<anonymous>.<anonymous> (SMITheme.kt:21)");
            }
            e8.g(sMIColorSchemes.e(z).s(), (tc) null, l.a.a(), v.e(872909082, true, new Function2() { // from class: sl0.j
                public final Object invoke(Object obj, Object obj2) {
                    return k.h(function2, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 3456, 2);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function2 function2, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(872909082, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMITheme.<anonymous>.<anonymous>.<anonymous> (SMITheme.kt:24)");
            }
            f.b(function2, mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(SMIColorSchemes sMIColorSchemes, b bVar, boolean z, Function2 function2, int i, int i2, m mVar, int i3) {
        e(sMIColorSchemes, bVar, z, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    @JvmName(name = "getBranding")
    @NotNull
    public static final SMIBrandingTokens j(@NotNull z7 z7Var, @Nullable m mVar, int i) {
        Intrinsics.checkNotNullParameter(z7Var, "<this>");
        if (w.P()) {
            w.Y(-595033779, i, -1, "com.salesforce.android.smi.ui.internal.theme.<get-branding> (SMITheme.kt:31)");
        }
        SMIBrandingTokens cVar = (SMIBrandingTokens) mVar.l(SMIColorSchemes.INSTANCE.b());
        if (w.P()) {
            w.X();
        }
        return cVar;
    }

    @JvmName(name = "getIcons")
    @NotNull
    public static final b k(@NotNull z7 z7Var, @Nullable m mVar, int i) {
        Intrinsics.checkNotNullParameter(z7Var, "<this>");
        if (w.P()) {
            w.Y(-1706184042, i, -1, "com.salesforce.android.smi.ui.internal.theme.<get-icons> (SMITheme.kt:34)");
        }
        b bVar = (b) mVar.l(d.d());
        if (w.P()) {
            w.X();
        }
        return bVar;
    }
}
