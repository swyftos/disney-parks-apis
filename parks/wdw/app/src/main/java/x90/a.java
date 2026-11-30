package x90;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import c1.b4;
import c1.l0;
import c1.n0;
import c1.qa;
import c1.s6;
import c1.v0;
import c1.z3;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import n1.h0;
import n1.m;
import n1.w;
import n1.w3;
import n1.x2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\r\u001a\u00020\f*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroid/content/Context;", "context", "", "readColors", "readTypography", "Lc1/s6;", "shapes", "Lkotlin/Function0;", "", "content", "a", "(Landroid/content/Context;ZZLc1/s6;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Lx90/e;", "b", "(Landroid/content/Context;ZZ)Lx90/e;", "appcompat-theme_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
@JvmName(name = "AppCompatTheme")
public final class a {

    /* JADX INFO: renamed from: x90.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    static final class C0048a extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ Function2<m, Integer, Unit> l;
        final /* synthetic */ int p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0048a(Function2<? super m, ? super Integer, Unit> function2, int i) {
            super(2);
            this.l = function2;
            this.p = i;
        }

        public final void a(@Nullable m mVar, int i) {
            if ((i & 11) == 2 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-2029017619, i, -1, "com.google.accompanist.appcompattheme.AppCompatTheme.<anonymous> (AppCompatTheme.kt:117)");
            }
            h0.d(new x2[]{v0.a().d(i0.m(z3.a.a(mVar, 8).e()))}, this.l, mVar, ((this.p >> 9) & 112) | 8);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    static final class b extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ Context l;
        final /* synthetic */ boolean p;
        final /* synthetic */ boolean q;
        final /* synthetic */ s6 r;
        final /* synthetic */ Function2<m, Integer, Unit> s;
        final /* synthetic */ int t;
        final /* synthetic */ int u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, boolean z, boolean z2, s6 s6Var, Function2<? super m, ? super Integer, Unit> function2, int i, int i2) {
            super(2);
            this.l = context;
            this.p = z;
            this.q = z2;
            this.r = s6Var;
            this.s = function2;
            this.t = i;
            this.u = i2;
        }

        public final void a(@Nullable m mVar, int i) {
            a.a(this.l, this.p, this.q, this.r, this.s, mVar, this.t | 1, this.u);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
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
    public static final void a(@Nullable Context context, boolean z, boolean z2, @Nullable s6 s6Var, @NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, int i, int i2) {
        boolean z3;
        s6 s6VarB;
        int i3;
        boolean z4;
        boolean zChanged;
        Object objN;
        l0 colors;
        qa typography;
        boolean z5;
        s6 s6Var2;
        boolean z6;
        Context context2;
        w3 w3VarC;
        Intrinsics.checkNotNullParameter(function2, "content");
        m mVarA = mVar.A(1198302489);
        int i4 = i2 & 1;
        int i5 = i4 != 0 ? i | 2 : i;
        int i6 = i2 & 2;
        if (i6 != 0) {
            i5 |= 48;
        } else if ((i & 112) == 0) {
            i5 |= mVarA.t(z) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 896) == 0) {
                z3 = z2;
                i5 |= mVarA.t(z3) ? 256 : 128;
            }
            if ((i & 7168) == 0) {
                if ((i2 & 8) == 0) {
                    s6VarB = s6Var;
                    int i8 = mVarA.changed(s6VarB) ? 2048 : 1024;
                    i5 |= i8;
                } else {
                    s6VarB = s6Var;
                }
                i5 |= i8;
            } else {
                s6VarB = s6Var;
            }
            if ((i2 & 16) != 0) {
                i5 |= 24576;
            } else if ((57344 & i) == 0) {
                if (mVarA.changed(function2)) {
                    i3 = 16384;
                } else {
                    i3 = 8192;
                }
                i5 |= i3;
            }
            if (i4 != 1 && (46811 & i5) == 9362 && mVarA.b()) {
                mVarA.n();
                z5 = z3;
                s6Var2 = s6VarB;
                context2 = context;
                z6 = z;
            } else {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if (i4 != 0) {
                        context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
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
                        s6VarB = z3.a.b(mVarA, 8);
                    }
                } else {
                    mVarA.n();
                    if (i4 != 0) {
                        i5 &= -15;
                    }
                    if ((i2 & 8) != 0) {
                        i5 &= -7169;
                    }
                }
                z4 = z3;
                mVarA.H();
                if (w.P()) {
                    w.Y(1198302489, i5, -1, "com.google.accompanist.appcompattheme.AppCompatTheme (AppCompatTheme.kt:99)");
                }
                Resources.Theme theme = context.getTheme();
                mVarA.L(1157296644);
                zChanged = mVarA.changed(theme);
                objN = mVarA.N();
                if (zChanged || objN == m.a.a()) {
                    objN = b(context, z, z4);
                    mVarA.G(objN);
                }
                mVarA.X();
                ThemeParameters themeParameters = (ThemeParameters) objN;
                colors = themeParameters.getColors();
                mVarA.L(1804679037);
                if (colors == null) {
                    colors = z3.a.a(mVarA, 8);
                }
                l0 l0Var = colors;
                mVarA.X();
                typography = themeParameters.getTypography();
                if (typography == null) {
                    typography = z3.a.c(mVarA, 8);
                }
                s6 s6Var3 = s6VarB;
                b4.b(l0Var, typography, s6Var3, v.b(mVarA, -2029017619, true, new C0048a(function2, i5)), mVarA, ((i5 >> 3) & 896) | 3072, 0);
                if (w.P()) {
                    w.X();
                }
                z5 = z4;
                s6Var2 = s6Var3;
                z6 = z;
                context2 = context;
            }
            w3VarC = mVarA.C();
            if (w3VarC == null) {
                return;
            }
            w3VarC.a(new b(context2, z6, z5, s6Var2, function2, i, i2));
        }
        i5 |= 384;
        z3 = z2;
        if ((i & 7168) == 0) {
            if ((i2 & 8) == 0) {
                s6VarB = s6Var;
                if (mVarA.changed(s6VarB)) {
                }
                i5 |= i8;
            } else {
                s6VarB = s6Var;
            }
            i5 |= i8;
        } else {
            s6VarB = s6Var;
        }
        if ((i2 & 16) != 0) {
            i5 |= 24576;
        } else if ((57344 & i) == 0) {
            if (mVarA.changed(function2)) {
                i3 = 16384;
            } else {
                i3 = 8192;
            }
            i5 |= i3;
        }
        if (i4 != 1) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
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
                    s6VarB = z3.a.b(mVarA, 8);
                }
            } else {
                if (i4 != 0) {
                    context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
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
                    s6VarB = z3.a.b(mVarA, 8);
                }
            }
            z4 = z3;
            mVarA.H();
            if (w.P()) {
                w.Y(1198302489, i5, -1, "com.google.accompanist.appcompattheme.AppCompatTheme (AppCompatTheme.kt:99)");
            }
            Resources.Theme theme2 = context.getTheme();
            mVarA.L(1157296644);
            zChanged = mVarA.changed(theme2);
            objN = mVarA.N();
            if (zChanged) {
                objN = b(context, z, z4);
                mVarA.G(objN);
            } else {
                objN = b(context, z, z4);
                mVarA.G(objN);
            }
            mVarA.X();
            ThemeParameters themeParameters2 = (ThemeParameters) objN;
            colors = themeParameters2.getColors();
            mVarA.L(1804679037);
            if (colors == null) {
                colors = z3.a.a(mVarA, 8);
            }
            l0 l0Var2 = colors;
            mVarA.X();
            typography = themeParameters2.getTypography();
            if (typography == null) {
                typography = z3.a.c(mVarA, 8);
            }
            s6 s6Var4 = s6VarB;
            b4.b(l0Var2, typography, s6Var4, v.b(mVarA, -2029017619, true, new C0048a(function2, i5)), mVarA, ((i5 >> 3) & 896) | 3072, 0);
            if (w.P()) {
                w.X();
            }
            z5 = z4;
            s6Var2 = s6Var4;
            z6 = z;
            context2 = context;
        } else {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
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
                    s6VarB = z3.a.b(mVarA, 8);
                }
            } else {
                if (i4 != 0) {
                    context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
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
                    s6VarB = z3.a.b(mVarA, 8);
                }
            }
            z4 = z3;
            mVarA.H();
            if (w.P()) {
                w.Y(1198302489, i5, -1, "com.google.accompanist.appcompattheme.AppCompatTheme (AppCompatTheme.kt:99)");
            }
            Resources.Theme theme3 = context.getTheme();
            mVarA.L(1157296644);
            zChanged = mVarA.changed(theme3);
            objN = mVarA.N();
            if (zChanged) {
                objN = b(context, z, z4);
                mVarA.G(objN);
            } else {
                objN = b(context, z, z4);
                mVarA.G(objN);
            }
            mVarA.X();
            ThemeParameters themeParameters3 = (ThemeParameters) objN;
            colors = themeParameters3.getColors();
            mVarA.L(1804679037);
            if (colors == null) {
                colors = z3.a.a(mVarA, 8);
            }
            l0 l0Var3 = colors;
            mVarA.X();
            typography = themeParameters3.getTypography();
            if (typography == null) {
                typography = z3.a.c(mVarA, 8);
            }
            s6 s6Var5 = s6VarB;
            b4.b(l0Var3, typography, s6Var5, v.b(mVarA, -2029017619, true, new C0048a(function2, i5)), mVarA, ((i5 >> 3) & 896) | 3072, 0);
            if (w.P()) {
                w.X();
            }
            z5 = z4;
            s6Var2 = s6Var5;
            z6 = z;
            context2 = context;
        }
        w3VarC = mVarA.C();
        if (w3VarC == null) {
            return;
        }
        w3VarC.a(new b(context2, z6, z5, s6Var2, function2, i, i2));
    }

    @NotNull
    public static final ThemeParameters b(@NotNull Context context, boolean z, boolean z2) {
        l0 l0VarB;
        Intrinsics.checkNotNullParameter(context, "<this>");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(d.AppCompatThemeAdapterTheme);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(R…pCompatThemeAdapterTheme)");
        if (!typedArrayObtainStyledAttributes.hasValue(d.AppCompatThemeAdapterTheme_windowActionBar)) {
            throw new IllegalArgumentException("createAppCompatTheme requires the host context's theme to extend Theme.AppCompat");
        }
        qa qaVar = null;
        if (z) {
            l0 l0VarJ = typedArrayObtainStyledAttributes.getBoolean(d.AppCompatThemeAdapterTheme_isLightTheme, true) ? n0.j(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 4095, (Object) null) : n0.f(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 4095, (Object) null);
            long jC = f.c(typedArrayObtainStyledAttributes, d.AppCompatThemeAdapterTheme_colorPrimary, 0L, 2, null);
            long jC2 = f.c(typedArrayObtainStyledAttributes, d.AppCompatThemeAdapterTheme_colorPrimaryDark, 0L, 2, null);
            long jB = x90.b.b(jC);
            long jC3 = f.c(typedArrayObtainStyledAttributes, d.AppCompatThemeAdapterTheme_colorAccent, 0L, 2, null);
            long jB2 = x90.b.b(jC3);
            long jC4 = f.c(typedArrayObtainStyledAttributes, d.AppCompatThemeAdapterTheme_android_textColorPrimary, 0L, 2, null);
            long jQ = !i0.s(jC4, i0.b.j()) ? i0.q(jC4, 1.0f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14, (Object) null) : jC4;
            long jN = l0VarJ.n();
            long jC5 = x90.b.c(jN, jQ);
            long jC6 = f.c(typedArrayObtainStyledAttributes, d.AppCompatThemeAdapterTheme_android_colorBackground, 0L, 2, null);
            long jC7 = x90.b.c(jC6, jQ);
            long jC8 = f.c(typedArrayObtainStyledAttributes, d.AppCompatThemeAdapterTheme_colorError, 0L, 2, null);
            l0VarB = l0.b(l0VarJ, jC, jC2, jC3, jC3, jC6, jN, jC8, jB, jB2, jC7, jC5, x90.b.b(jC8), false, 4096, (Object) null);
        } else {
            l0VarB = null;
        }
        if (z2) {
            FontFamilyWithWeight fontFamilyWithWeightD = f.d(typedArrayObtainStyledAttributes, d.AppCompatThemeAdapterTheme_fontFamily);
            if (fontFamilyWithWeightD == null) {
                fontFamilyWithWeightD = f.d(typedArrayObtainStyledAttributes, d.AppCompatThemeAdapterTheme_android_fontFamily);
            }
            if (fontFamilyWithWeightD != null) {
                qaVar = new qa(fontFamilyWithWeightD.getFontFamily(), (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, 16382, (DefaultConstructorMarker) null);
            }
        }
        ThemeParameters themeParameters = new ThemeParameters(l0VarB, qaVar);
        typedArrayObtainStyledAttributes.recycle();
        return themeParameters;
    }
}
