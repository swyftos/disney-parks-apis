package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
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
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u001aE\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "value", "Lkotlin/Function0;", "", "onDecrement", "onIncrease", "minValue", "maxValue", "Stepper", "(ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;IILn1/m;II)V", "CompleteStatusHeaderPreview", "(Ln1/m;I)V", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInStepper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInStepper.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInStepperKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,108:1\n113#2:109\n113#2:110\n113#2:150\n113#2:161\n113#2:162\n99#3,6:111\n106#3:160\n80#4,6:117\n87#4,3:132\n90#4,2:141\n94#4:159\n391#5,9:123\n400#5:143\n401#5,2:157\n4360#6,6:135\n1282#7,6:144\n1282#7,6:151\n*S KotlinDebug\n*F\n+ 1 CheckInStepper.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInStepperKt\n*L\n38#1:109\n40#1:110\n63#1:150\n55#1:161\n75#1:162\n37#1:111,6\n37#1:160\n37#1:117,6\n37#1:132,3\n37#1:141,2\n37#1:159\n37#1:123,9\n37#1:143\n37#1:157,2\n37#1:135,6\n47#1:144,6\n67#1:151,6\n*E\n"})
public final class CheckInStepperKt {
    private static final void CompleteStatusHeaderPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1992074688);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1992074688, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CompleteStatusHeaderPreview (CheckInStepper.kt:82)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInStepperKt.INSTANCE.m318getLambda$333874743$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.t3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInStepperKt.CompleteStatusHeaderPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CompleteStatusHeaderPreview$lambda$0(int i, n1.m mVar, int i2) {
        CompleteStatusHeaderPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x00de  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:65:0x011b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0134  */
    /* JADX WARN: Code duplicated, block: B:69:0x0136  */
    /* JADX WARN: Code duplicated, block: B:71:0x0139  */
    /* JADX WARN: Code duplicated, block: B:72:0x013b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0150  */
    /* JADX WARN: Code duplicated, block: B:76:0x0152  */
    /* JADX WARN: Code duplicated, block: B:81:0x0161  */
    /* JADX WARN: Code duplicated, block: B:84:0x0212  */
    /* JADX WARN: Code duplicated, block: B:85:0x0214  */
    /* JADX WARN: Code duplicated, block: B:90:0x0223  */
    /* JADX WARN: Code duplicated, block: B:93:0x0252  */
    /* JADX WARN: Code duplicated, block: B:95:0x0258  */
    /* JADX WARN: Code duplicated, block: B:98:0x0262  */
    public static final void Stepper(final int i, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, int i2, final int i3, @Nullable n1.m mVar, final int i4, final int i5) {
        int i6;
        int i7;
        boolean z;
        final int i8;
        n1.w3 w3VarC;
        int i9;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        final boolean z2;
        boolean z3;
        boolean z4;
        Object objN;
        boolean z5;
        Object objN2;
        int i10;
        Intrinsics.checkNotNullParameter(function0, "onDecrement");
        Intrinsics.checkNotNullParameter(function1, "onIncrease");
        n1.m mVarA2 = mVar.A(1543029566);
        if ((i4 & 6) == 0) {
            i6 = (mVarA2.w(i) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= mVarA2.P(function0) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= mVarA2.P(function1) ? 256 : 128;
        }
        int i11 = i5 & 8;
        if (i11 == 0) {
            if ((i4 & 3072) == 0) {
                i7 = i2;
                i6 |= mVarA2.w(i7) ? 2048 : 1024;
            }
            if ((i4 & 24576) == 0) {
                if (mVarA2.w(i3)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = 8192;
                }
                i6 |= i10;
            }
            if ((i6 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i6 & 1)) {
                if (i11 != 0) {
                    i9 = 0;
                } else {
                    i9 = i7;
                }
                if (n1.w.P()) {
                    n1.w.Y(1543029566, i6, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.Stepper (CheckInStepper.kt:35)");
                }
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarW = androidx.compose.foundation.layout.i3.w(aVar, x3.h.h(120));
                x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.r(x3.h.h(8)), b2.e.a.i(), mVarA2, 54);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarW);
                z2.g.a aVar2 = z2.g.k0;
                function0A = aVar2.a();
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
                n1.z4.b(mVarA, d0VarB, aVar2.e());
                n1.z4.b(mVarA, i0VarF, aVar2.g());
                function2B = aVar2.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                n1.z4.b(mVarA, eVarE, aVar2.f());
                androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                if (i > i9) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i < i3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                androidx.compose.ui.e eVarD = androidx.compose.foundation.layout.f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null);
                if ((i6 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objN = mVarA2.N();
                if (z4 || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.u3
                        public final Object invoke() {
                            return CheckInStepperKt.Stepper$lambda$0$0$0(function0);
                        }
                    };
                    mVarA2.G(objN);
                }
                final boolean z6 = z3;
                int i12 = i9;
                i1.l7.c((Function0) objN, eVarD, z2, (i1.h7) null, (f0.m) null, (androidx.compose.ui.graphics.x1) null, v1.v.e(-1504477188, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.v3
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInStepperKt.Stepper$lambda$0$1(z2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54), mVarA2, 1572864, 56);
                jg.j(String.valueOf(i), androidx.compose.foundation.layout.p2.r(androidx.compose.foundation.layout.f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(4), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), e3.a.a(R.color.vista_label, mVarA2, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().C(), mVarA2, 0, 0, 130040);
                mVarA2 = mVarA2;
                androidx.compose.ui.e eVarD2 = androidx.compose.foundation.layout.f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null);
                if ((i6 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objN2 = mVarA2.N();
                if (z5 || objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.w3
                        public final Object invoke() {
                            return CheckInStepperKt.Stepper$lambda$0$2$0(function1);
                        }
                    };
                    mVarA2.G(objN2);
                }
                i1.l7.c((Function0) objN2, eVarD2, z6, (i1.h7) null, (f0.m) null, (androidx.compose.ui.graphics.x1) null, v1.v.e(811756453, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.x3
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInStepperKt.Stepper$lambda$0$3(z6, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54), mVarA2, 1572864, 56);
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                i8 = i12;
            } else {
                mVarA2.n();
                i8 = i7;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.y3
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInStepperKt.Stepper$lambda$1(i, function0, function1, i8, i3, i4, i5, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i6 |= 3072;
        i7 = i2;
        if ((i4 & 24576) == 0) {
            if (mVarA2.w(i3)) {
                i10 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i10 = 8192;
            }
            i6 |= i10;
        }
        if ((i6 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i6 & 1)) {
            if (i11 != 0) {
                i9 = 0;
            } else {
                i9 = i7;
            }
            if (n1.w.P()) {
                n1.w.Y(1543029566, i6, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.Stepper (CheckInStepper.kt:35)");
            }
            androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarW2 = androidx.compose.foundation.layout.i3.w(aVar3, x3.h.h(120));
            x2.d0 d0VarB2 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.r(x3.h.h(8)), b2.e.a.i(), mVarA2, 54);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarW2);
            z2.g.a aVar4 = z2.g.k0;
            function0A = aVar4.a();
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
            n1.z4.b(mVarA, d0VarB2, aVar4.e());
            n1.z4.b(mVarA, i0VarF2, aVar4.g());
            function2B = aVar4.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE2, aVar4.f());
            androidx.compose.foundation.layout.g3 g3Var2 = androidx.compose.foundation.layout.g3.a;
            if (i > i9) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i < i3) {
                z3 = true;
            } else {
                z3 = false;
            }
            androidx.compose.ui.e eVarD3 = androidx.compose.foundation.layout.f3.d(g3Var2, aVar3, 1.0f, false, 2, (Object) null);
            if ((i6 & 112) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            objN = mVarA2.N();
            if (z4) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.u3
                    public final Object invoke() {
                        return CheckInStepperKt.Stepper$lambda$0$0$0(function0);
                    }
                };
                mVarA2.G(objN);
            } else {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.u3
                    public final Object invoke() {
                        return CheckInStepperKt.Stepper$lambda$0$0$0(function0);
                    }
                };
                mVarA2.G(objN);
            }
            final boolean z7 = z3;
            int i13 = i9;
            i1.l7.c((Function0) objN, eVarD3, z2, (i1.h7) null, (f0.m) null, (androidx.compose.ui.graphics.x1) null, v1.v.e(-1504477188, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.v3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInStepperKt.Stepper$lambda$0$1(z2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA2, 54), mVarA2, 1572864, 56);
            jg.j(String.valueOf(i), androidx.compose.foundation.layout.p2.r(androidx.compose.foundation.layout.f3.d(g3Var2, aVar3, 1.0f, false, 2, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(4), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), e3.a.a(R.color.vista_label, mVarA2, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().C(), mVarA2, 0, 0, 130040);
            mVarA2 = mVarA2;
            androidx.compose.ui.e eVarD4 = androidx.compose.foundation.layout.f3.d(g3Var2, aVar3, 1.0f, false, 2, (Object) null);
            if ((i6 & 896) == 256) {
                z5 = true;
            } else {
                z5 = false;
            }
            objN2 = mVarA2.N();
            if (z5) {
                objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.w3
                    public final Object invoke() {
                        return CheckInStepperKt.Stepper$lambda$0$2$0(function1);
                    }
                };
                mVarA2.G(objN2);
            } else {
                objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.w3
                    public final Object invoke() {
                        return CheckInStepperKt.Stepper$lambda$0$2$0(function1);
                    }
                };
                mVarA2.G(objN2);
            }
            i1.l7.c((Function0) objN2, eVarD4, z7, (i1.h7) null, (f0.m) null, (androidx.compose.ui.graphics.x1) null, v1.v.e(811756453, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.x3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInStepperKt.Stepper$lambda$0$3(z7, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA2, 54), mVarA2, 1572864, 56);
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            i8 = i13;
        } else {
            mVarA2.n();
            i8 = i7;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.y3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInStepperKt.Stepper$lambda$1(i, function0, function1, i8, i3, i4, i5, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Stepper$lambda$0$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Stepper$lambda$0$1(boolean z, n1.m mVar, int i) {
        long jA;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1504477188, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.Stepper.<anonymous>.<anonymous> (CheckInStepper.kt:49)");
            }
            m2.d dVarB = e3.i.b(m2.d.k, com.disney.wdpro.eservices_ui.olci.R.drawable.icon_decrease, mVar, 6);
            if (z) {
                mVar.s(1601407712);
                jA = e3.a.a(R.color.vista_primary, mVar, 0);
                mVar.q();
            } else {
                mVar.s(1601409573);
                jA = e3.a.a(R.color.vista_info_surface, mVar, 0);
                mVar.q();
            }
            i1.p7.e(dVarB, (String) null, androidx.compose.foundation.layout.p2.n(androidx.compose.ui.e.a, x3.h.h(2)), jA, mVar, 432, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Stepper$lambda$0$2$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Stepper$lambda$0$3(boolean z, n1.m mVar, int i) {
        long jA;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(811756453, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.Stepper.<anonymous>.<anonymous> (CheckInStepper.kt:69)");
            }
            m2.d dVarB = e3.i.b(m2.d.k, com.disney.wdpro.eservices_ui.olci.R.drawable.icon_increase, mVar, 6);
            if (z) {
                mVar.s(-1586089911);
                jA = e3.a.a(R.color.vista_primary, mVar, 0);
                mVar.q();
            } else {
                mVar.s(-1586088050);
                jA = e3.a.a(R.color.vista_info_surface, mVar, 0);
                mVar.q();
            }
            i1.p7.e(dVarB, (String) null, androidx.compose.foundation.layout.p2.n(androidx.compose.ui.e.a, x3.h.h(2)), jA, mVar, 432, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Stepper$lambda$1(int i, Function0 function0, Function0 function1, int i2, int i3, int i4, int i5, n1.m mVar, int i6) {
        Stepper(i, function0, function1, i2, i3, mVar, n1.b3.a(i4 | 1), i5);
        return Unit.INSTANCE;
    }
}
