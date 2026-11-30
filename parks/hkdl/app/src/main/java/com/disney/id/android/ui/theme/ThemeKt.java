package com.disney.id.android.ui.theme;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import androidx.compose.foundation.k0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.e1;
import com.disney.id.android.ui.theme.ThemeKt;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.android.gms.vision.barcode.Barcode;
import g1.a2;
import g1.c6;
import g1.d2;
import g1.z7;
import g1.zb;
import k1.d3;
import k1.k2;
import k1.q0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n\"\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"", "darkTheme", "dynamicColor", "Lkotlin/Function0;", "", UXProxyConstants.FlowControl.CONTENT_KEY, "IdentityTheme", "(ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Lg1/a2;", "DarkColorScheme", "Lg1/a2;", "LightColorScheme", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Theme.kt\ncom/disney/id/android/ui/theme/ThemeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,89:1\n75#2:90\n75#2:91\n1247#3,6:92\n*S KotlinDebug\n*F\n+ 1 Theme.kt\ncom/disney/id/android/ui/theme/ThemeKt\n*L\n57#1:90\n65#1:91\n67#1:92,6\n*E\n"})
public final class ThemeKt {
    private static final a2 DarkColorScheme;
    private static final a2 LightColorScheme;

    static {
        long purple80 = ColorKt.getPurple80();
        long purpleGrey80 = ColorKt.getPurpleGrey80();
        long pink80 = ColorKt.getPink80();
        i0.a aVar = i0.b;
        DarkColorScheme = d2.i(purple80, 0L, 0L, 0L, 0L, purpleGrey80, 0L, 0L, 0L, pink80, 0L, 0L, 0L, aVar.h(), aVar.f(), aVar.h(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -57890, 15, (Object) null);
        LightColorScheme = d2.p(ColorKt.getPurple40(), 0L, 0L, 0L, 0L, ColorKt.getPurpleGrey40(), 0L, 0L, 0L, ColorKt.getPink40(), 0L, 0L, 0L, aVar.h(), aVar.e(), aVar.h(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -57890, 15, (Object) null);
    }

    public static final void IdentityTheme(final boolean z, boolean z2, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        a2 a2VarA;
        Intrinsics.checkNotNullParameter(function2, UXProxyConstants.FlowControl.CONTENT_KEY);
        Composer composerD = composer.D(-1114780289);
        if ((i & 6) == 0) {
            i3 = (((i2 & 1) == 0 && composerD.w(z)) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerD.w(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function2) ? 256 : Barcode.ITF;
        }
        boolean z3 = true;
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                if ((i2 & 1) != 0) {
                    z = k0.a(composerD, 0);
                    i3 &= -15;
                }
                if (i4 != 0) {
                    z2 = false;
                }
            } else {
                composerD.r();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            }
            composerD.J();
            if (d.P()) {
                d.Y(-1114780289, i3, -1, "com.disney.id.android.ui.theme.IdentityTheme (Theme.kt:53)");
            }
            if (z2 && Build.VERSION.SDK_INT >= 31) {
                composerD.v(-1732139640);
                Context context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                a2VarA = z ? c6.a(context) : c6.d(context);
                composerD.t();
            } else if (z) {
                composerD.v(-1856985234);
                composerD.t();
                a2VarA = DarkColorScheme;
            } else {
                composerD.v(-1856984177);
                composerD.t();
                a2VarA = LightColorScheme;
            }
            a2 a2Var = a2VarA;
            final View view = (View) composerD.p(AndroidCompositionLocals_androidKt.k());
            if (view.isInEditMode()) {
                composerD.v(-1733966749);
            } else {
                composerD.v(-1731829206);
                boolean zR = composerD.R(view);
                if ((((i3 & 14) ^ 6) <= 4 || !composerD.w(z)) && (i3 & 6) != 4) {
                    z3 = false;
                }
                boolean z4 = zR | z3;
                Object objO = composerD.O();
                if (z4 || objO == Composer.a.a()) {
                    objO = new Function0() { // from class: im.a
                        public final Object invoke() {
                            return ThemeKt.IdentityTheme$lambda$1$lambda$0(view, z);
                        }
                    };
                    composerD.I(objO);
                }
                q0.i((Function0) objO, composerD, 0);
            }
            composerD.t();
            z7.g(a2Var, (zb) null, TypeKt.getTypography(), function2, composerD, ((i3 << 3) & 7168) | 384, 2);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        final boolean z5 = z;
        final boolean z6 = z2;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: im.b
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.IdentityTheme$lambda$2(z5, z6, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdentityTheme$lambda$1$lambda$0(View view, boolean z) {
        Context context = view.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Window window = ((Activity) context).getWindow();
        e1.c(window, false);
        if (Build.VERSION.SDK_INT >= 30) {
            WindowInsetsController insetsController = window.getInsetsController();
            if (insetsController != null) {
                insetsController.setSystemBarsAppearance(z ? 0 : 8, 8);
            }
        } else {
            window.setStatusBarColor(androidx.compose.ui.graphics.k0.k(i0.b.h()));
            e1.b(window, view).d(!z);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdentityTheme$lambda$2(boolean z, boolean z2, Function2 function2, int i, int i2, Composer composer, int i3) {
        IdentityTheme(z, z2, function2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
