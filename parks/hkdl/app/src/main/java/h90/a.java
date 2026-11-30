package h90;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b1.d0;
import b1.f0;
import b1.m0;
import b1.s2;
import b1.u2;
import b1.w3;
import b1.z5;
import g3.z2;
import k1.b0;
import k1.d3;
import k1.h2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\r\u001a\u00020\f*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroid/content/Context;", "context", "", "readColors", "readTypography", "Lb1/w3;", "shapes", "Lkotlin/Function0;", "", "content", "a", "(Landroid/content/Context;ZZLb1/w3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Lh90/e;", "b", "(Landroid/content/Context;ZZ)Lh90/e;", "appcompat-theme_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
@JvmName(name = "AppCompatTheme")
public final class a {

    /* JADX INFO: renamed from: h90.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    static final class C0028a extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function2<Composer, Integer, Unit> a;
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0028a(Function2<? super Composer, ? super Integer, Unit> function2, int i) {
            super(2);
            this.a = function2;
            this.b = i;
        }

        public final void a(Composer composer, int i) {
            if ((i & 11) == 2 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2029017619, i, -1, "com.google.accompanist.appcompattheme.AppCompatTheme.<anonymous> (AppCompatTheme.kt:117)");
            }
            b0.d(new h2[]{m0.a().d(i0.l(s2.a.a(composer, 8).e()))}, this.a, composer, ((this.b >> 9) & 112) | 8);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    static final class b extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;
        final /* synthetic */ w3 d;
        final /* synthetic */ Function2<Composer, Integer, Unit> e;
        final /* synthetic */ int f;
        final /* synthetic */ int g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, boolean z, boolean z2, w3 w3Var, Function2<? super Composer, ? super Integer, Unit> function2, int i, int i2) {
            super(2);
            this.a = context;
            this.b = z;
            this.c = z2;
            this.d = w3Var;
            this.e = function2;
            this.f = i;
            this.g = i2;
        }

        public final void a(Composer composer, int i) {
            a.a(this.a, this.b, this.c, this.d, this.e, composer, this.f | 1, this.g);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x007d  */
    /* JADX WARN: Code duplicated, block: B:56:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:84:0x0107  */
    /* JADX WARN: Code duplicated, block: B:87:0x011f  */
    /* JADX WARN: Code duplicated, block: B:90:0x012f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0153  */
    /* JADX WARN: Code duplicated, block: B:97:0x0160 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:98:0x0161  */
    public static final void a(Context context, boolean z, boolean z2, w3 w3Var, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i, int i2) {
        boolean z3;
        w3 w3VarB;
        int i3;
        boolean z4;
        boolean zChanged;
        Object objO;
        d0 colors;
        z5 typography;
        boolean z5;
        w3 w3Var2;
        boolean z6;
        Context context2;
        d3 d3VarF;
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer composerD = composer.D(1198302489);
        int i4 = i2 & 1;
        int i5 = i4 != 0 ? i | 2 : i;
        int i6 = i2 & 2;
        if (i6 != 0) {
            i5 |= 48;
        } else if ((i & 112) == 0) {
            i5 |= composerD.w(z) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 896) == 0) {
                z3 = z2;
                i5 |= composerD.w(z3) ? 256 : 128;
            }
            if ((i & 7168) == 0) {
                if ((i2 & 8) == 0) {
                    w3VarB = w3Var;
                    int i8 = composerD.changed(w3VarB) ? 2048 : 1024;
                    i5 |= i8;
                } else {
                    w3VarB = w3Var;
                }
                i5 |= i8;
            } else {
                w3VarB = w3Var;
            }
            if ((i2 & 16) != 0) {
                i5 |= 24576;
            } else if ((57344 & i) == 0) {
                if (composerD.changed(function2)) {
                    i3 = 16384;
                } else {
                    i3 = 8192;
                }
                i5 |= i3;
            }
            if (i4 != 1 && (46811 & i5) == 9362 && composerD.c()) {
                composerD.r();
                z5 = z3;
                w3Var2 = w3VarB;
                context2 = context;
                z6 = z;
            } else {
                composerD.S();
                if ((i & 1) != 0 || composerD.s()) {
                    if (i4 != 0) {
                        context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                        i5 &= -15;
                    }
                    if (i6 != 0) {
                        z = true;
                    }
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 8) != 0) {
                        i5 &= -7169;
                        w3VarB = s2.a.b(composerD, 8);
                    }
                } else {
                    composerD.r();
                    if (i4 != 0) {
                        i5 &= -15;
                    }
                    if ((i2 & 8) != 0) {
                        i5 &= -7169;
                    }
                }
                z4 = z3;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1198302489, i5, -1, "com.google.accompanist.appcompattheme.AppCompatTheme (AppCompatTheme.kt:99)");
                }
                Resources.Theme theme = context.getTheme();
                composerD.N(1157296644);
                zChanged = composerD.changed(theme);
                objO = composerD.O();
                if (zChanged || objO == Composer.a.a()) {
                    objO = b(context, z, z4);
                    composerD.I(objO);
                }
                composerD.Z();
                ThemeParameters themeParameters = (ThemeParameters) objO;
                colors = themeParameters.getColors();
                composerD.N(1804679037);
                if (colors == null) {
                    colors = s2.a.a(composerD, 8);
                }
                d0 d0Var = colors;
                composerD.Z();
                typography = themeParameters.getTypography();
                if (typography == null) {
                    typography = s2.a.c(composerD, 8);
                }
                w3 w3Var3 = w3VarB;
                u2.b(d0Var, typography, w3Var3, v.b(composerD, -2029017619, true, new C0028a(function2, i5)), composerD, ((i5 >> 3) & 896) | 3072, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z5 = z4;
                w3Var2 = w3Var3;
                z6 = z;
                context2 = context;
            }
            d3VarF = composerD.F();
            if (d3VarF == null) {
                return;
            }
            d3VarF.a(new b(context2, z6, z5, w3Var2, function2, i, i2));
        }
        i5 |= 384;
        z3 = z2;
        if ((i & 7168) == 0) {
            if ((i2 & 8) == 0) {
                w3VarB = w3Var;
                if (composerD.changed(w3VarB)) {
                }
                i5 |= i8;
            } else {
                w3VarB = w3Var;
            }
            i5 |= i8;
        } else {
            w3VarB = w3Var;
        }
        if ((i2 & 16) != 0) {
            i5 |= 24576;
        } else if ((57344 & i) == 0) {
            if (composerD.changed(function2)) {
                i3 = 16384;
            } else {
                i3 = 8192;
            }
            i5 |= i3;
        }
        if (i4 != 1) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                    i5 &= -15;
                }
                if (i6 != 0) {
                    z = true;
                }
                if (i7 != 0) {
                    z3 = true;
                }
                if ((i2 & 8) != 0) {
                    i5 &= -7169;
                    w3VarB = s2.a.b(composerD, 8);
                }
            } else {
                if (i4 != 0) {
                    context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                    i5 &= -15;
                }
                if (i6 != 0) {
                    z = true;
                }
                if (i7 != 0) {
                    z3 = true;
                }
                if ((i2 & 8) != 0) {
                    i5 &= -7169;
                    w3VarB = s2.a.b(composerD, 8);
                }
            }
            z4 = z3;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1198302489, i5, -1, "com.google.accompanist.appcompattheme.AppCompatTheme (AppCompatTheme.kt:99)");
            }
            Resources.Theme theme2 = context.getTheme();
            composerD.N(1157296644);
            zChanged = composerD.changed(theme2);
            objO = composerD.O();
            if (zChanged) {
                objO = b(context, z, z4);
                composerD.I(objO);
            } else {
                objO = b(context, z, z4);
                composerD.I(objO);
            }
            composerD.Z();
            ThemeParameters themeParameters2 = (ThemeParameters) objO;
            colors = themeParameters2.getColors();
            composerD.N(1804679037);
            if (colors == null) {
                colors = s2.a.a(composerD, 8);
            }
            d0 d0Var2 = colors;
            composerD.Z();
            typography = themeParameters2.getTypography();
            if (typography == null) {
                typography = s2.a.c(composerD, 8);
            }
            w3 w3Var4 = w3VarB;
            u2.b(d0Var2, typography, w3Var4, v.b(composerD, -2029017619, true, new C0028a(function2, i5)), composerD, ((i5 >> 3) & 896) | 3072, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            z5 = z4;
            w3Var2 = w3Var4;
            z6 = z;
            context2 = context;
        } else {
            composerD.S();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                    i5 &= -15;
                }
                if (i6 != 0) {
                    z = true;
                }
                if (i7 != 0) {
                    z3 = true;
                }
                if ((i2 & 8) != 0) {
                    i5 &= -7169;
                    w3VarB = s2.a.b(composerD, 8);
                }
            } else {
                if (i4 != 0) {
                    context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                    i5 &= -15;
                }
                if (i6 != 0) {
                    z = true;
                }
                if (i7 != 0) {
                    z3 = true;
                }
                if ((i2 & 8) != 0) {
                    i5 &= -7169;
                    w3VarB = s2.a.b(composerD, 8);
                }
            }
            z4 = z3;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1198302489, i5, -1, "com.google.accompanist.appcompattheme.AppCompatTheme (AppCompatTheme.kt:99)");
            }
            Resources.Theme theme3 = context.getTheme();
            composerD.N(1157296644);
            zChanged = composerD.changed(theme3);
            objO = composerD.O();
            if (zChanged) {
                objO = b(context, z, z4);
                composerD.I(objO);
            } else {
                objO = b(context, z, z4);
                composerD.I(objO);
            }
            composerD.Z();
            ThemeParameters themeParameters3 = (ThemeParameters) objO;
            colors = themeParameters3.getColors();
            composerD.N(1804679037);
            if (colors == null) {
                colors = s2.a.a(composerD, 8);
            }
            d0 d0Var3 = colors;
            composerD.Z();
            typography = themeParameters3.getTypography();
            if (typography == null) {
                typography = s2.a.c(composerD, 8);
            }
            w3 w3Var5 = w3VarB;
            u2.b(d0Var3, typography, w3Var5, v.b(composerD, -2029017619, true, new C0028a(function2, i5)), composerD, ((i5 >> 3) & 896) | 3072, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            z5 = z4;
            w3Var2 = w3Var5;
            z6 = z;
            context2 = context;
        }
        d3VarF = composerD.F();
        if (d3VarF == null) {
            return;
        }
        d3VarF.a(new b(context2, z6, z5, w3Var2, function2, i, i2));
    }

    public static final ThemeParameters b(Context context, boolean z, boolean z2) {
        d0 d0VarB;
        Intrinsics.checkNotNullParameter(context, "<this>");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(d.q);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(R…pCompatThemeAdapterTheme)");
        if (!typedArrayObtainStyledAttributes.hasValue(d.A)) {
            throw new IllegalArgumentException("createAppCompatTheme requires the host context's theme to extend Theme.AppCompat");
        }
        z5 z5Var = null;
        if (z) {
            d0 d0VarJ = typedArrayObtainStyledAttributes.getBoolean(d.z, true) ? f0.j(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 4095, (Object) null) : f0.f(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 4095, (Object) null);
            long jC = f.c(typedArrayObtainStyledAttributes, d.w, 0L, 2, null);
            long jC2 = f.c(typedArrayObtainStyledAttributes, d.x, 0L, 2, null);
            long jB = h90.b.b(jC);
            long jC3 = f.c(typedArrayObtainStyledAttributes, d.u, 0L, 2, null);
            long jB2 = h90.b.b(jC3);
            long jC4 = f.c(typedArrayObtainStyledAttributes, d.s, 0L, 2, null);
            long jP = !i0.r(jC4, i0.b.i()) ? i0.p(jC4, 1.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : jC4;
            long jN = d0VarJ.n();
            long jC5 = h90.b.c(jN, jP);
            long jC6 = f.c(typedArrayObtainStyledAttributes, d.r, 0L, 2, null);
            long jC7 = h90.b.c(jC6, jP);
            long jC8 = f.c(typedArrayObtainStyledAttributes, d.v, 0L, 2, null);
            d0VarB = d0.b(d0VarJ, jC, jC2, jC3, jC3, jC6, jN, jC8, jB, jB2, jC7, jC5, h90.b.b(jC8), false, 4096, (Object) null);
        } else {
            d0VarB = null;
        }
        if (z2) {
            FontFamilyWithWeight fontFamilyWithWeightD = f.d(typedArrayObtainStyledAttributes, d.y);
            if (fontFamilyWithWeightD == null) {
                fontFamilyWithWeightD = f.d(typedArrayObtainStyledAttributes, d.t);
            }
            if (fontFamilyWithWeightD != null) {
                z5Var = new z5(fontFamilyWithWeightD.getFontFamily(), (z2) null, (z2) null, (z2) null, (z2) null, (z2) null, (z2) null, (z2) null, (z2) null, (z2) null, (z2) null, (z2) null, (z2) null, (z2) null, 16382, (DefaultConstructorMarker) null);
            }
        }
        ThemeParameters themeParameters = new ThemeParameters(d0VarB, z5Var);
        typedArrayObtainStyledAttributes.recycle();
        return themeParameters;
    }
}
