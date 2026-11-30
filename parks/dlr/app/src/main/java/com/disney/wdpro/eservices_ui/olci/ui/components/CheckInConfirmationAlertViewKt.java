package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import i1.jg;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u001aK\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "title", "description", "confirmButtonText", "Lkotlin/Function0;", "", "onConfirm", "dismissButtonText", "onDismiss", "CheckInConfirmationAlertView", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "ConfirmationAlertViewPreview", "(Ln1/m;I)V", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInConfirmationAlertView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInConfirmationAlertView.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInConfirmationAlertViewKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,101:1\n113#2:102\n113#2:147\n113#2:148\n113#2:149\n1282#3,6:103\n87#4:109\n83#4,10:110\n94#4:153\n80#5,6:120\n87#5,3:135\n90#5,2:144\n94#5:152\n391#6,9:126\n400#6:146\n401#6,2:150\n4360#7,6:138\n*S KotlinDebug\n*F\n+ 1 CheckInConfirmationAlertView.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInConfirmationAlertViewKt\n*L\n37#1:102\n60#1:147\n66#1:148\n71#1:149\n35#1:103,6\n55#1:109\n55#1:110,10\n55#1:153\n55#1:120,6\n55#1:135,3\n55#1:144,2\n55#1:152\n55#1:126,9\n55#1:146\n55#1:150,2\n55#1:138,6\n*E\n"})
public final class CheckInConfirmationAlertViewKt {
    public static final void CheckInConfirmationAlertView(@NotNull final String str, @NotNull final String str2, @NotNull final String str3, @NotNull final Function0<Unit> function0, @NotNull final String str4, @NotNull final Function0<Unit> function1, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "description");
        Intrinsics.checkNotNullParameter(str3, "confirmButtonText");
        Intrinsics.checkNotNullParameter(function0, "onConfirm");
        Intrinsics.checkNotNullParameter(str4, "dismissButtonText");
        Intrinsics.checkNotNullParameter(function1, "onDismiss");
        n1.m mVarA = mVar.A(560471866);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(str3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.changed(str4) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.P(function1) ? 131072 : 65536;
        }
        if (mVarA.e((74899 & i2) != 74898, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(560471866, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInConfirmationAlertView (CheckInConfirmationAlertView.kt:32)");
            }
            androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.i3.h(androidx.compose.foundation.layout.p2.o(androidx.compose.ui.e.a, x3.h.h(24), x3.h.h(16)), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
            o0.a aVarE = i1.z7.a.d(mVarA, i1.z7.b).e();
            long jA = e3.a.a(R.color.vista_on_primary, mVarA, 0);
            androidx.compose.ui.window.j jVar = new androidx.compose.ui.window.j(false, false, false, 3, (DefaultConstructorMarker) null);
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.n0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            mVar2 = mVarA;
            i1.k.b((Function0) objN, v1.v.e(309033458, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.o0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInConfirmationAlertViewKt.CheckInConfirmationAlertView$lambda$1(function1, str4, function0, str3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), eVarH, (Function2) null, (Function2) null, v1.v.e(161864302, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.p0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInConfirmationAlertViewKt.CheckInConfirmationAlertView$lambda$2(str, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), v1.v.e(-2022411635, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.q0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInConfirmationAlertViewKt.CheckInConfirmationAlertView$lambda$3(str2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), aVarE, jA, 0L, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, jVar, mVar2, 1769910, 3072, 7704);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.r0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInConfirmationAlertViewKt.CheckInConfirmationAlertView$lambda$4(str, str2, str3, function0, str4, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInConfirmationAlertView$lambda$1(Function0 function0, String str, Function0 function1, String str2, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(309033458, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInConfirmationAlertView.<anonymous> (CheckInConfirmationAlertView.kt:54)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = n1.z4.a(mVar);
            n1.z4.b(mVarA, d0VarA, aVar2.e());
            n1.z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            float f = 40;
            CheckInButtonKt.CheckInButton(function0, str, androidx.compose.foundation.layout.i3.h(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(f)), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), j3.g3.c(TypeKt.getVistaTypography().c(), 0L, 0L, TypeKt.getVistaTypography().C().o(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), mVar, 384, 0);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.n(aVar, x3.h.h(8)), mVar, 6);
            CheckInButtonKt.CheckInOutlinedButton(function1, str2, androidx.compose.foundation.layout.i3.h(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(f)), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), j3.g3.c(TypeKt.getVistaTypography().c(), 0L, 0L, TypeKt.getVistaTypography().C().o(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), mVar, 384, 0);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInConfirmationAlertView$lambda$2(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(161864302, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInConfirmationAlertView.<anonymous> (CheckInConfirmationAlertView.kt:39)");
            }
            jg.j(str, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface, mVar, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().w(), mVar, 0, 0, 131066);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInConfirmationAlertView$lambda$3(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2022411635, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInConfirmationAlertView.<anonymous> (CheckInConfirmationAlertView.kt:46)");
            }
            jg.j(str, androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), e3.a.a(R.color.vista_on_surface_variant, mVar, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().c(), mVar, 48, 0, 131064);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInConfirmationAlertView$lambda$4(String str, String str2, String str3, Function0 function0, String str4, Function0 function1, int i, n1.m mVar, int i2) {
        CheckInConfirmationAlertView(str, str2, str3, function0, str4, function1, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ConfirmationAlertViewPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-272009619);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-272009619, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.ConfirmationAlertViewPreview (CheckInConfirmationAlertView.kt:86)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInConfirmationAlertViewKt.INSTANCE.getLambda$656487364$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.s0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInConfirmationAlertViewKt.ConfirmationAlertViewPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfirmationAlertViewPreview$lambda$0(int i, n1.m mVar, int i2) {
        ConfirmationAlertViewPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
