package com.disney.id.android.ui.theme;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import androidx.compose.foundation.k0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.f1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.disney.id.android.ui.theme.ThemeKt;
import com.disney.id.android.uxproxy.UXProxyConstants;
import i1.e2;
import i1.e8;
import i1.g6;
import i1.h2;
import i1.tc;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n1.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n\"\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {C4Constants.LogDomain.DEFAULT, "darkTheme", "dynamicColor", "Lkotlin/Function0;", C4Constants.LogDomain.DEFAULT, UXProxyConstants.FlowControl.CONTENT_KEY, "IdentityTheme", "(ZZLkotlin/jvm/functions/Function2;Ln1/m;II)V", "Li1/e2;", "DarkColorScheme", "Li1/e2;", "LightColorScheme", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Theme.kt\ncom/disney/id/android/ui/theme/ThemeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,89:1\n75#2:90\n75#2:91\n1247#3,6:92\n*S KotlinDebug\n*F\n+ 1 Theme.kt\ncom/disney/id/android/ui/theme/ThemeKt\n*L\n57#1:90\n65#1:91\n67#1:92,6\n*E\n"})
public final class ThemeKt {

    @NotNull
    private static final e2 DarkColorScheme;

    @NotNull
    private static final e2 LightColorScheme;

    static {
        long purple80 = ColorKt.getPurple80();
        long purpleGrey80 = ColorKt.getPurpleGrey80();
        long pink80 = ColorKt.getPink80();
        i0.a aVar = i0.b;
        DarkColorScheme = h2.i(purple80, 0L, 0L, 0L, 0L, purpleGrey80, 0L, 0L, 0L, pink80, 0L, 0L, 0L, aVar.i(), aVar.g(), aVar.i(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -57890, 15, (Object) null);
        LightColorScheme = h2.p(ColorKt.getPurple40(), 0L, 0L, 0L, 0L, ColorKt.getPurpleGrey40(), 0L, 0L, 0L, ColorKt.getPink40(), 0L, 0L, 0L, aVar.i(), aVar.e(), aVar.i(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -57890, 15, (Object) null);
    }

    public static final void IdentityTheme(final boolean z, boolean z2, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i, final int i2) {
        int i3;
        e2 e2VarA;
        Intrinsics.checkNotNullParameter(function2, UXProxyConstants.FlowControl.CONTENT_KEY);
        m mVarA = mVar.A(-1114780289);
        if ((i & 6) == 0) {
            i3 = (((i2 & 1) == 0 && mVarA.t(z)) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.t(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function2) ? CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS : 128;
        }
        boolean z3 = true;
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                if ((i2 & 1) != 0) {
                    z = k0.a(mVarA, 0);
                    i3 &= -15;
                }
                if (i4 != 0) {
                    z2 = false;
                }
            } else {
                mVarA.n();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-1114780289, i3, -1, "com.disney.id.android.ui.theme.IdentityTheme (Theme.kt:53)");
            }
            if (z2 && Build.VERSION.SDK_INT >= 31) {
                mVarA.s(-1732139640);
                Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                e2VarA = z ? g6.a(context) : g6.d(context);
                mVarA.q();
            } else if (z) {
                mVarA.s(-1856985234);
                mVarA.q();
                e2VarA = DarkColorScheme;
            } else {
                mVarA.s(-1856984177);
                mVarA.q();
                e2VarA = LightColorScheme;
            }
            e2 e2Var = e2VarA;
            final View view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
            if (view.isInEditMode()) {
                mVarA.s(-1733966749);
            } else {
                mVarA.s(-1731829206);
                boolean zP = mVarA.P(view);
                if ((((i3 & 14) ^ 6) <= 4 || !mVarA.t(z)) && (i3 & 6) != 4) {
                    z3 = false;
                }
                boolean z4 = zP | z3;
                Object objN = mVarA.N();
                if (z4 || objN == m.a.a()) {
                    objN = new Function0() { // from class: tk.a
                        public final Object invoke() {
                            return ThemeKt.IdentityTheme$lambda$1$lambda$0(view, z);
                        }
                    };
                    mVarA.G(objN);
                }
                z0.i((Function0) objN, mVarA, 0);
            }
            mVarA.q();
            e8.g(e2Var, (tc) null, TypeKt.getTypography(), function2, mVarA, ((i3 << 3) & 7168) | 384, 2);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        final boolean z5 = z;
        final boolean z6 = z2;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: tk.b
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.IdentityTheme$lambda$2(z5, z6, function2, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdentityTheme$lambda$1$lambda$0(View view, boolean z) {
        Context context = view.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Window window = ((Activity) context).getWindow();
        f1.c(window, false);
        if (Build.VERSION.SDK_INT >= 30) {
            WindowInsetsController insetsController = window.getInsetsController();
            if (insetsController != null) {
                insetsController.setSystemBarsAppearance(z ? 0 : 8, 8);
            }
        } else {
            window.setStatusBarColor(androidx.compose.ui.graphics.k0.j(i0.b.i()));
            f1.b(window, view).d(!z);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdentityTheme$lambda$2(boolean z, boolean z2, Function2 function2, int i, int i2, m mVar, int i3) {
        IdentityTheme(z, z2, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
