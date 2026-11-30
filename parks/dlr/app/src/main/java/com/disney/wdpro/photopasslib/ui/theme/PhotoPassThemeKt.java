package com.disney.wdpro.photopasslib.ui.theme;

import androidx.compose.ui.graphics.v1;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassThemeKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import i1.e2;
import i1.e8;
import i1.fj;
import i1.jg;
import i1.tc;
import j2.g;
import j3.g3;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n1.b3;
import n1.h0;
import n1.m;
import n1.w3;
import n1.x2;
import n3.a0;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q3.e;
import u3.a;
import u3.h;
import u3.k;
import u3.q;
import u3.s;
import u3.u;
import v1.v;
import x3.w;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lj3/g3;", "textStyle", "Lcom/disney/wdpro/photopasslib/ui/theme/PhotoPassFontSizes;", "fontSizes", "Lkotlin/Function0;", "", "content", "PhotoPassTheme", "(Lj3/g3;Lcom/disney/wdpro/photopasslib/ui/theme/PhotoPassFontSizes;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Li1/fj;", "InspireTypography", "Li1/fj;", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassThemeKt {

    @NotNull
    private static final fj InspireTypography = TypographyExtensionsKt.withFontFamily(new fj((g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, 32767, (DefaultConstructorMarker) null), PhotoPassExtensionsUtils.getInspireFontFamily());

    public static final void PhotoPassTheme(@Nullable g3 g3Var, @Nullable PhotoPassFontSizes photoPassFontSizes, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i, final int i2) {
        g3 g3Var2;
        int i3;
        final g3 g3Var3;
        final g3 g3Var4;
        final PhotoPassFontSizes photoPassFontSizes2 = photoPassFontSizes;
        Intrinsics.checkNotNullParameter(function2, "content");
        m mVarA = mVar.A(30168241);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                g3Var2 = g3Var;
                int i4 = mVarA.changed(g3Var2) ? 4 : 2;
                i3 = i4 | i;
            } else {
                g3Var2 = g3Var;
            }
            i3 = i4 | i;
        } else {
            g3Var2 = g3Var;
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? mVarA.changed(photoPassFontSizes2) : mVarA.P(photoPassFontSizes2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function2) ? 256 : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                if ((i2 & 1) != 0) {
                    g3Var4 = new g3(0L, w.i(16), (e0) null, (z) null, (a0) null, PhotoPassExtensionsUtils.getInspireFontFamily(), (String) null, w.g(0.5d), (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, new o0(true), (h) null, 0, 0, (u) null, 16252765, (DefaultConstructorMarker) null);
                    i3 &= -15;
                } else {
                    g3Var4 = g3Var2;
                }
                if (i5 != 0) {
                    photoPassFontSizes2 = PhotoPassFontSizesImpl.INSTANCE;
                }
            } else {
                mVarA.n();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
                g3Var4 = g3Var2;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(30168241, i3, -1, "com.disney.wdpro.photopasslib.ui.theme.PhotoPassTheme (PhotoPassTheme.kt:27)");
            }
            e8.g((e2) null, (tc) null, InspireTypography, v.e(-161807779, true, new Function2() { // from class: y40.c
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassThemeKt.PhotoPassTheme$lambda$0(g3Var4, photoPassFontSizes2, function2, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 3456, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
            g3Var3 = g3Var4;
        } else {
            mVarA.n();
            g3Var3 = g3Var2;
        }
        final PhotoPassFontSizes photoPassFontSizes3 = photoPassFontSizes2;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: y40.d
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassThemeKt.PhotoPassTheme$lambda$1(g3Var3, photoPassFontSizes3, function2, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassTheme$lambda$0(g3 g3Var, PhotoPassFontSizes photoPassFontSizes, final Function2 function2, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-161807779, i, -1, "com.disney.wdpro.photopasslib.ui.theme.PhotoPassTheme.<anonymous> (PhotoPassTheme.kt:29)");
            }
            h0.d(new x2[]{jg.q().d(g3Var), PhotoPassFontSizesKt.getLocalPhotoPassFontSizes().d(photoPassFontSizes)}, v.e(1636169501, true, new Function2() { // from class: y40.e
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassThemeKt.PhotoPassTheme$lambda$0$0(function2, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, x2.i | 48);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassTheme$lambda$0$0(Function2 function2, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1636169501, i, -1, "com.disney.wdpro.photopasslib.ui.theme.PhotoPassTheme.<anonymous>.<anonymous> (PhotoPassTheme.kt:33)");
            }
            function2.invoke(mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassTheme$lambda$1(g3 g3Var, PhotoPassFontSizes photoPassFontSizes, Function2 function2, int i, int i2, m mVar, int i3) {
        PhotoPassTheme(g3Var, photoPassFontSizes, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
