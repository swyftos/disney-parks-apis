package com.disney.wdpro.photopasslib.ui.compose.widget;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.x1;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassFontSizes;
import i1.jg;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a5\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"", "text", "Lcom/disney/wdpro/photopasslib/ui/theme/PhotoPassFontSizes;", "photoPassFontSizes", "Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "", "onClick", "ButtonPrimary", "(Ljava/lang/String;Lcom/disney/wdpro/photopasslib/ui/theme/PhotoPassFontSizes;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "ButtonSecondary", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComponentButtonUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComponentButtonUi.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/ComponentButtonUiKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,82:1\n1282#2,6:83\n1282#2,6:89\n1282#2,6:137\n1282#2,6:143\n70#3:95\n68#3,8:96\n77#3:135\n70#3:149\n68#3,8:150\n77#3:189\n80#4,6:104\n87#4,3:119\n90#4,2:128\n94#4:134\n80#4,6:158\n87#4,3:173\n90#4,2:182\n94#4:188\n391#5,9:110\n400#5:130\n401#5,2:132\n391#5,9:164\n400#5:184\n401#5,2:186\n4360#6,6:122\n4360#6,6:176\n113#7:131\n113#7:136\n113#7:185\n*S KotlinDebug\n*F\n+ 1 ComponentButtonUi.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/ComponentButtonUiKt\n*L\n37#1:83,6\n41#1:89,6\n64#1:137,6\n68#1:143,6\n31#1:95\n31#1:96,8\n31#1:135\n58#1:149\n58#1:150,8\n58#1:189\n31#1:104,6\n31#1:119,3\n31#1:128,2\n31#1:134\n58#1:158,6\n58#1:173,3\n58#1:182,2\n58#1:188\n31#1:110,9\n31#1:130\n31#1:132,2\n58#1:164,9\n58#1:184\n58#1:186,2\n31#1:122,6\n58#1:176,6\n46#1:131\n62#1:136\n73#1:185\n*E\n"})
public final class ComponentButtonUiKt {
    public static final void ButtonPrimary(@NotNull final String str, @NotNull final PhotoPassFontSizes photoPassFontSizes, @NotNull final androidx.compose.ui.e eVar, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(photoPassFontSizes, "photoPassFontSizes");
        Intrinsics.checkNotNullParameter(eVar, "modifier");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        n1.m mVarA = mVar.A(441180706);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? mVarA.changed(photoPassFontSizes) : mVarA.P(photoPassFontSizes) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(eVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function0) ? 2048 : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(441180706, i2, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.ButtonPrimary (ComponentButtonUi.kt:29)");
            }
            b2.e eVarE = b2.e.a.e();
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(i3.f(eVar, 0.0f, 1, (Object) null), e3.a.a(R.color.pp_blue, mVarA, 0), (x1) null, 2, (Object) null);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = f0.l.a();
                mVarA.G(objN);
            }
            f0.m mVar3 = (f0.m) objN;
            boolean z = (i2 & 7168) == 2048;
            Object objN2 = mVarA.N();
            if (z || objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.a
                    public final Object invoke() {
                        return ComponentButtonUiKt.ButtonPrimary$lambda$1$0(function0);
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarF = androidx.compose.foundation.z.f(eVarD, mVar3, (androidx.compose.foundation.e1) null, false, (String) null, (g3.j) null, (Function0) objN2, 28, (Object) null);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(eVarE, false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarF);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            float f = 12;
            mVar2 = mVarA;
            jg.j(str, p2.r(androidx.compose.ui.e.a, x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null), e3.a.a(R.color.pp_white, mVarA, 0), (p0.i3) null, photoPassFontSizes.mo445getButtonMediumXSAIIZE(), (n3.z) null, (n3.e0) null, n3.n.c(new n3.l[]{n3.t.b(R.font.twdc_font_heavy, (n3.e0) null, 0, 0, 14, (Object) null)}), 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar2, (i2 & 14) | 48, 0, 261992);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.b
                public final Object invoke(Object obj, Object obj2) {
                    return ComponentButtonUiKt.ButtonPrimary$lambda$3(str, photoPassFontSizes, eVar, function0, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonPrimary$lambda$1$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonPrimary$lambda$3(String str, PhotoPassFontSizes photoPassFontSizes, androidx.compose.ui.e eVar, Function0 function0, int i, n1.m mVar, int i2) {
        ButtonPrimary(str, photoPassFontSizes, eVar, function0, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ButtonSecondary(@NotNull final String str, @NotNull final PhotoPassFontSizes photoPassFontSizes, @NotNull final androidx.compose.ui.e eVar, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(photoPassFontSizes, "photoPassFontSizes");
        Intrinsics.checkNotNullParameter(eVar, "modifier");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        n1.m mVarA = mVar.A(-1255275116);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? mVarA.changed(photoPassFontSizes) : mVarA.P(photoPassFontSizes) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(eVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function0) ? 2048 : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1255275116, i2, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.ButtonSecondary (ComponentButtonUi.kt:55)");
            }
            b2.e eVarE = b2.e.a.e();
            androidx.compose.ui.e eVarI = androidx.compose.foundation.m.i(i3.f(eVar, 0.0f, 1, (Object) null), x3.h.h(1), e3.a.a(R.color.pp_blue, mVarA, 0), (x1) null, 4, (Object) null);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = f0.l.a();
                mVarA.G(objN);
            }
            f0.m mVar3 = (f0.m) objN;
            boolean z = (i2 & 7168) == 2048;
            Object objN2 = mVarA.N();
            if (z || objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.c
                    public final Object invoke() {
                        return ComponentButtonUiKt.ButtonSecondary$lambda$1$0(function0);
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarF = androidx.compose.foundation.z.f(eVarI, mVar3, (androidx.compose.foundation.e1) null, false, (String) null, (g3.j) null, (Function0) objN2, 28, (Object) null);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(eVarE, false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarF);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            float f = 12;
            mVar2 = mVarA;
            jg.j(str, p2.r(androidx.compose.ui.e.a, x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null), e3.a.a(R.color.pp_blue, mVarA, 0), (p0.i3) null, photoPassFontSizes.mo445getButtonMediumXSAIIZE(), (n3.z) null, n3.e0.b.b(), n3.n.c(new n3.l[]{n3.t.b(R.font.twdc_font_heavy, (n3.e0) null, 0, 0, 14, (Object) null)}), 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar2, (i2 & 14) | 1572912, 0, 261928);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d
                public final Object invoke(Object obj, Object obj2) {
                    return ComponentButtonUiKt.ButtonSecondary$lambda$3(str, photoPassFontSizes, eVar, function0, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonSecondary$lambda$1$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonSecondary$lambda$3(String str, PhotoPassFontSizes photoPassFontSizes, androidx.compose.ui.e eVar, Function0 function0, int i, n1.m mVar, int i2) {
        ButtonSecondary(str, photoPassFontSizes, eVar, function0, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
