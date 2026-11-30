package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInButtonKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import i1.jg;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001a7\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\r\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\r\u0010\f\u001a\u000f\u0010\u000e\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u000f\u0010\u0011\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"", "title", "description", "Lkotlin/Function0;", "", "button", "Landroidx/compose/ui/e;", "modifier", "CheckInErrorScreen", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/e;Ln1/m;II)V", "onClick", "CheckInErrorPrimaryButton", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "CheckInErrorTextButton", "CheckInErrorWeakConnectionPreview", "(Ln1/m;I)V", "CheckInErrorLoadingPreview", "CheckInErrorGuestPreview", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInErrorScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInErrorScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInErrorScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,140:1\n113#2:141\n113#2:175\n113#2:176\n113#2:225\n113#2:226\n113#2:275\n113#2:276\n87#3,6:142\n94#3:180\n87#3:187\n83#3,10:188\n94#3:230\n87#3:237\n83#3,10:238\n94#3:280\n80#4,6:148\n87#4,3:163\n90#4,2:172\n94#4:179\n80#4,6:198\n87#4,3:213\n90#4,2:222\n94#4:229\n80#4,6:248\n87#4,3:263\n90#4,2:272\n94#4:279\n391#5,9:154\n400#5:174\n401#5,2:177\n391#5,9:204\n400#5:224\n401#5,2:227\n391#5,9:254\n400#5:274\n401#5,2:277\n4360#6,6:166\n4360#6,6:216\n4360#6,6:266\n1282#7,6:181\n1282#7,6:231\n*S KotlinDebug\n*F\n+ 1 CheckInErrorScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInErrorScreenKt\n*L\n42#1:141\n48#1:175\n54#1:176\n71#1:225\n77#1:226\n88#1:275\n94#1:276\n36#1:142,6\n36#1:180\n70#1:187\n70#1:188,10\n70#1:230\n87#1:237\n87#1:238,10\n87#1:280\n36#1:148,6\n36#1:163,3\n36#1:172,2\n36#1:179\n70#1:198,6\n70#1:213,3\n70#1:222,2\n70#1:229\n87#1:248,6\n87#1:263,3\n87#1:272,2\n87#1:279\n36#1:154,9\n36#1:174\n36#1:177,2\n70#1:204,9\n70#1:224\n70#1:227,2\n87#1:254,9\n87#1:274\n87#1:277,2\n36#1:166,6\n70#1:216,6\n87#1:266,6\n68#1:181,6\n85#1:231,6\n*E\n"})
public final class CheckInErrorScreenKt {
    private static final void CheckInErrorGuestPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1706935723);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1706935723, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInErrorGuestPreview (CheckInErrorScreen.kt:128)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInErrorScreenKt.INSTANCE.m335getLambda$847760524$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.y1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInErrorScreenKt.CheckInErrorGuestPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInErrorGuestPreview$lambda$0(int i, n1.m mVar, int i2) {
        CheckInErrorGuestPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void CheckInErrorLoadingPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1625598543);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1625598543, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInErrorLoadingPreview (CheckInErrorScreen.kt:114)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInErrorScreenKt.INSTANCE.m332getLambda$1011168808$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.a2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInErrorScreenKt.CheckInErrorLoadingPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInErrorLoadingPreview$lambda$0(int i, n1.m mVar, int i2) {
        CheckInErrorLoadingPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CheckInErrorPrimaryButton(@NotNull String str, @Nullable final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        final String str2;
        Intrinsics.checkNotNullParameter(str, "title");
        n1.m mVarA = mVar.A(-1812411754);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                Object objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.u1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN);
                }
                function0 = (Function0) objN;
            }
            Function0<Unit> function1 = function0;
            if (n1.w.P()) {
                n1.w.Y(-1812411754, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInErrorPrimaryButton (CheckInErrorScreen.kt:68)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, aVar);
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
            n1.m mVarA2 = n1.z4.a(mVarA);
            n1.z4.b(mVarA2, d0VarA, aVar2.e());
            n1.z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(32)), mVarA, 6);
            str2 = str;
            CheckInButtonKt.CheckInButton(function1, str2, androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(56)), null, mVarA, ((i3 >> 3) & 14) | 384 | ((i3 << 3) & 112), 8);
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            function0 = function1;
        } else {
            str2 = str;
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.v1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInErrorScreenKt.CheckInErrorPrimaryButton$lambda$2(str2, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInErrorPrimaryButton$lambda$2(String str, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        CheckInErrorPrimaryButton(str, function0, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0077  */
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087  */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:59:0x011e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0212  */
    /* JADX WARN: Code duplicated, block: B:64:0x0218  */
    /* JADX WARN: Code duplicated, block: B:67:0x0222  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    public static final void CheckInErrorScreen(@NotNull final String str, @NotNull final String str2, @NotNull Function2<? super n1.m, ? super Integer, Unit> function2, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        boolean z;
        final androidx.compose.ui.e eVar3;
        n1.w3 w3VarC;
        androidx.compose.ui.e eVar4;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        Function2<? super n1.m, ? super Integer, Unit> function3 = function2;
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "description");
        Intrinsics.checkNotNullParameter(function3, "button");
        n1.m mVarA2 = mVar.A(-386016121);
        if ((i & 6) == 0) {
            i3 = (mVarA2.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA2.P(function3) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 2048 : 1024;
            }
            i4 = i3;
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i4 & 1)) {
                if (i5 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-386016121, i4, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInErrorScreen (CheckInErrorScreen.kt:34)");
                }
                androidx.compose.foundation.layout.j.f fVarE = androidx.compose.foundation.layout.j.a.e();
                b2.e.b bVarG = b2.e.a.g();
                float f = 16;
                androidx.compose.ui.e eVarP = androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.f(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), e3.a.a(R.color.vista_on_primary, mVarA2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), x3.h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
                x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(fVarE, bVarG, mVarA2, 54);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarP);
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
                androidx.compose.ui.e eVar5 = eVar4;
                androidx.compose.foundation.d1.d(e3.i.b(m2.d.k, R.drawable.icon_error_alert, mVarA2, 6), (String) null, (androidx.compose.ui.e) null, (b2.e) null, (x2.h) null, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.ui.graphics.j0) null, mVarA2, 48, 124);
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar2, x3.h.h(f)), mVarA2, 6);
                jg.j(str, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface, mVarA2, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().w(), mVarA2, i4 & 14, 0, 131066);
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar2, x3.h.h(12)), mVarA2, 6);
                jg.j(str2, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().c(), mVarA2, (i4 >> 3) & 14, 0, 130042);
                mVarA2 = mVarA2;
                function3 = function2;
                function3.invoke(mVarA2, Integer.valueOf((i4 >> 6) & 14));
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar5;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final Function2<? super n1.m, ? super Integer, Unit> function4 = function3;
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.b2
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInErrorScreenKt.CheckInErrorScreen$lambda$1(str, str2, function4, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        eVar2 = eVar;
        i4 = i3;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i4 & 1)) {
            if (i5 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(-386016121, i4, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInErrorScreen (CheckInErrorScreen.kt:34)");
            }
            androidx.compose.foundation.layout.j.f fVarE2 = androidx.compose.foundation.layout.j.a.e();
            b2.e.b bVarG2 = b2.e.a.g();
            float f2 = 16;
            androidx.compose.ui.e eVarP2 = androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.f(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), e3.a.a(R.color.vista_on_primary, mVarA2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), x3.h.h(f2), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(fVarE2, bVarG2, mVarA2, 54);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarP2);
            z2.g.a aVar3 = z2.g.k0;
            function0A = aVar3.a();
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
            n1.z4.b(mVarA, d0VarA2, aVar3.e());
            n1.z4.b(mVarA, i0VarF2, aVar3.g());
            function2B = aVar3.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e eVar6 = eVar4;
            androidx.compose.foundation.d1.d(e3.i.b(m2.d.k, R.drawable.icon_error_alert, mVarA2, 6), (String) null, (androidx.compose.ui.e) null, (b2.e) null, (x2.h) null, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.ui.graphics.j0) null, mVarA2, 48, 124);
            androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar4, x3.h.h(f2)), mVarA2, 6);
            jg.j(str, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface, mVarA2, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().w(), mVarA2, i4 & 14, 0, 131066);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar4, x3.h.h(12)), mVarA2, 6);
            jg.j(str2, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().c(), mVarA2, (i4 >> 3) & 14, 0, 130042);
            mVarA2 = mVarA2;
            function3 = function2;
            function3.invoke(mVarA2, Integer.valueOf((i4 >> 6) & 14));
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar6;
        } else {
            mVarA2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            final Function2 function5 = function3;
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.b2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInErrorScreenKt.CheckInErrorScreen$lambda$1(str, str2, function5, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInErrorScreen$lambda$1(String str, String str2, Function2 function2, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        CheckInErrorScreen(str, str2, function2, eVar, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void CheckInErrorTextButton(@NotNull String str, @Nullable final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        final String str2;
        Intrinsics.checkNotNullParameter(str, "title");
        n1.m mVarA = mVar.A(1892245849);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                Object objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.w1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN);
                }
                function0 = (Function0) objN;
            }
            Function0<Unit> function1 = function0;
            if (n1.w.P()) {
                n1.w.Y(1892245849, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInErrorTextButton (CheckInErrorScreen.kt:85)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, aVar);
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
            n1.m mVarA2 = n1.z4.a(mVarA);
            n1.z4.b(mVarA2, d0VarA, aVar2.e());
            n1.z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(16)), mVarA, 6);
            str2 = str;
            CheckInButtonKt.CheckInTextButton(function1, str2, androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(56)), mVarA, ((i3 >> 3) & 14) | 384 | ((i3 << 3) & 112), 0);
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            function0 = function1;
        } else {
            str2 = str;
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.x1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInErrorScreenKt.CheckInErrorTextButton$lambda$2(str2, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInErrorTextButton$lambda$2(String str, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        CheckInErrorTextButton(str, function0, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void CheckInErrorWeakConnectionPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1948398085);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1948398085, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInErrorWeakConnectionPreview (CheckInErrorScreen.kt:100)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInErrorScreenKt.INSTANCE.getLambda$1211617874$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.z1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInErrorScreenKt.CheckInErrorWeakConnectionPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInErrorWeakConnectionPreview$lambda$0(int i, n1.m mVar, int i2) {
        CheckInErrorWeakConnectionPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
