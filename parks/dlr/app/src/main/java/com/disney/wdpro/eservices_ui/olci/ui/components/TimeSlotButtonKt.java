package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import i1.jg;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a7\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "timeSlot", "", "isSelected", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/e;", "modifier", "TimeSlotButton", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Ln1/m;II)V", "TimeSlotButtonPreview", "(Ln1/m;I)V", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimeSlotButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeSlotButton.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/TimeSlotButtonKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,90:1\n113#2:91\n113#2:92\n113#2:93\n113#2:94\n113#2:132\n87#3:95\n85#3,8:96\n94#3:187\n80#4,6:104\n87#4,3:119\n90#4,2:128\n80#4,6:144\n87#4,3:159\n90#4,2:168\n94#4:181\n94#4:186\n391#5,9:110\n400#5:130\n391#5,9:150\n400#5:170\n401#5,2:179\n401#5,2:184\n4360#6,6:122\n4360#6,6:162\n1869#7:131\n1869#7:171\n1870#7:178\n1870#7:183\n99#8:133\n95#8,10:134\n106#8:182\n1282#9,6:172\n*S KotlinDebug\n*F\n+ 1 TimeSlotButton.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/TimeSlotButtonKt\n*L\n35#1:91\n50#1:92\n73#1:93\n74#1:94\n77#1:132\n72#1:95\n72#1:96,8\n72#1:187\n72#1:104,6\n72#1:119,3\n72#1:128,2\n77#1:144,6\n77#1:159,3\n77#1:168,2\n77#1:181\n72#1:186\n72#1:110,9\n72#1:130\n77#1:150,9\n77#1:170\n77#1:179,2\n72#1:184,2\n72#1:122,6\n77#1:162,6\n76#1:131\n78#1:171\n78#1:178\n76#1:183\n77#1:133\n77#1:134,10\n77#1:182\n82#1:172,6\n*E\n"})
public final class TimeSlotButtonKt {
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:56:0x010b  */
    /* JADX WARN: Code duplicated, block: B:57:0x011b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0157  */
    /* JADX WARN: Code duplicated, block: B:62:0x015d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0168  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public static final void TimeSlotButton(@NotNull final String str, final boolean z, @NotNull final Function0<Unit> function0, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z2;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        n1.w3 w3VarC;
        androidx.compose.ui.e eVar4;
        long jI;
        long jA;
        long jA2;
        Intrinsics.checkNotNullParameter(str, "timeSlot");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        n1.m mVarA = mVar.A(613753792);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.t(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (mVarA.e(z2, i3 & 1)) {
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(613753792, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.TimeSlotButton (TimeSlotButton.kt:31)");
                }
                androidx.compose.ui.e eVarK = androidx.compose.foundation.layout.i3.k(eVar4, x3.h.h(40), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
                o0.g gVarG = o0.h.g();
                int i5 = i3;
                i1.r0 r0Var = i1.r0.a;
                if (z) {
                    mVarA.s(663787803);
                    jI = e3.a.a(R.color.vista_on_surface, mVarA, 0);
                    mVarA.q();
                } else {
                    mVarA.s(663863505);
                    mVarA.q();
                    jI = androidx.compose.ui.graphics.i0.b.i();
                }
                if (z) {
                    mVarA.s(663957435);
                    jA = e3.a.a(R.color.vista_on_primary, mVarA, 0);
                    mVarA.q();
                } else {
                    mVarA.s(664033819);
                    jA = e3.a.a(R.color.vista_on_surface, mVarA, 0);
                    mVarA.q();
                }
                androidx.compose.ui.e eVar5 = eVar4;
                i1.q0 q0VarU = r0Var.u(jI, jA, 0L, 0L, mVarA, i1.r0.r << 12, 12);
                float fH = x3.h.h(1);
                if (z) {
                    mVarA.s(664208411);
                    jA2 = e3.a.a(R.color.vista_on_surface, mVarA, 0);
                    mVarA.q();
                } else {
                    mVarA.s(664285260);
                    jA2 = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA, 0);
                    mVarA.q();
                }
                i1.y0.k(function0, eVarK, false, gVarG, q0VarU, (i1.s0) null, androidx.compose.foundation.u.a(fH, jA2), (androidx.compose.foundation.layout.s2) null, (f0.m) null, v1.v.e(-2113087438, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.n8
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return TimeSlotButtonKt.TimeSlotButton$lambda$0(str, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i5 >> 6) & 14) | 805306368, 420);
                mVar2 = mVarA;
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar5;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.o8
                    public final Object invoke(Object obj, Object obj2) {
                        return TimeSlotButtonKt.TimeSlotButton$lambda$1(str, z, function0, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        eVar2 = eVar;
        if ((i3 & 1171) != 1170) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (mVarA.e(z2, i3 & 1)) {
            if (i4 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(613753792, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.TimeSlotButton (TimeSlotButton.kt:31)");
            }
            androidx.compose.ui.e eVarK2 = androidx.compose.foundation.layout.i3.k(eVar4, x3.h.h(40), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
            o0.g gVarG2 = o0.h.g();
            int i6 = i3;
            i1.r0 r0Var2 = i1.r0.a;
            if (z) {
                mVarA.s(663787803);
                jI = e3.a.a(R.color.vista_on_surface, mVarA, 0);
                mVarA.q();
            } else {
                mVarA.s(663863505);
                mVarA.q();
                jI = androidx.compose.ui.graphics.i0.b.i();
            }
            if (z) {
                mVarA.s(663957435);
                jA = e3.a.a(R.color.vista_on_primary, mVarA, 0);
                mVarA.q();
            } else {
                mVarA.s(664033819);
                jA = e3.a.a(R.color.vista_on_surface, mVarA, 0);
                mVarA.q();
            }
            androidx.compose.ui.e eVar6 = eVar4;
            i1.q0 q0VarU2 = r0Var2.u(jI, jA, 0L, 0L, mVarA, i1.r0.r << 12, 12);
            float fH2 = x3.h.h(1);
            if (z) {
                mVarA.s(664208411);
                jA2 = e3.a.a(R.color.vista_on_surface, mVarA, 0);
                mVarA.q();
            } else {
                mVarA.s(664285260);
                jA2 = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA, 0);
                mVarA.q();
            }
            i1.y0.k(function0, eVarK2, false, gVarG2, q0VarU2, (i1.s0) null, androidx.compose.foundation.u.a(fH2, jA2), (androidx.compose.foundation.layout.s2) null, (f0.m) null, v1.v.e(-2113087438, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.n8
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TimeSlotButtonKt.TimeSlotButton$lambda$0(str, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, ((i6 >> 6) & 14) | 805306368, 420);
            mVar2 = mVarA;
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar6;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.o8
                public final Object invoke(Object obj, Object obj2) {
                    return TimeSlotButtonKt.TimeSlotButton$lambda$1(str, z, function0, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeSlotButton$lambda$0(String str, androidx.compose.foundation.layout.f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$OutlinedButton");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2113087438, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.TimeSlotButton.<anonymous> (TimeSlotButton.kt:57)");
            }
            jg.j(str, (androidx.compose.ui.e) null, 0L, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(TypeKt.getVistaTypography().e(), 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), mVar, 0, 0, 130046);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeSlotButton$lambda$1(String str, boolean z, Function0 function0, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        TimeSlotButton(str, z, function0, eVar, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void TimeSlotButtonPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-120555390);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-120555390, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.TimeSlotButtonPreview (TimeSlotButton.kt:67)");
            }
            final List listListOf = CollectionsKt.listOf(new String[]{"8:00 AM", "10:00 AM", "12:00 PM", "2:00 PM", "4:00 PM", "Despues de la Medianoche", "8:00 PM"});
            final String str = "12:00 PM";
            ThemeKt.VistaTheme(v1.v.e(-1066192181, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.l8
                public final Object invoke(Object obj, Object obj2) {
                    return TimeSlotButtonKt.TimeSlotButtonPreview$lambda$0(listListOf, str, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.m8
                public final Object invoke(Object obj, Object obj2) {
                    return TimeSlotButtonKt.TimeSlotButtonPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeSlotButtonPreview$lambda$0(List list, String str, n1.m mVar, int i) {
        n1.m mVar2 = mVar;
        if (mVar2.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1066192181, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.TimeSlotButtonPreview.<anonymous> (TimeSlotButton.kt:71)");
            }
            androidx.compose.ui.e eVarN = androidx.compose.foundation.layout.p2.n(androidx.compose.ui.e.a, x3.h.h(16));
            float f = 12;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.r(x3.h.h(f)), b2.e.a.k(), mVar2, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVar2, 0));
            n1.i0 i0VarF = mVar2.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar2, eVarN);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A);
            } else {
                mVar2.g();
            }
            n1.m mVarA = n1.z4.a(mVar2);
            n1.z4.b(mVarA, d0VarA, aVar.e());
            n1.z4.b(mVarA, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            mVar2.s(483953579);
            for (List<String> list2 : CollectionsKt.chunked(list, 2)) {
                androidx.compose.foundation.layout.j.f fVarR = androidx.compose.foundation.layout.j.a.r(x3.h.h(f));
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(fVarR, b2.e.a.l(), mVar2, 6);
                int iHashCode2 = Long.hashCode(n1.h.b(mVar2, 0));
                n1.i0 i0VarF2 = mVar2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar2, aVar2);
                z2.g.a aVar3 = z2.g.k0;
                Function0 function0A2 = aVar3.a();
                if (mVar2.B() == null) {
                    n1.h.d();
                }
                mVar2.k();
                if (mVar2.z()) {
                    mVar2.T(function0A2);
                } else {
                    mVar2.g();
                }
                n1.m mVarA2 = n1.z4.a(mVar2);
                n1.z4.b(mVarA2, d0VarB, aVar3.e());
                n1.z4.b(mVarA2, i0VarF2, aVar3.g());
                Function2 function2B2 = aVar3.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                n1.z4.b(mVarA2, eVarE2, aVar3.f());
                androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                mVar2.s(1057615856);
                for (String str2 : list2) {
                    boolean zAreEqual = Intrinsics.areEqual(str2, str);
                    Object objN = mVar2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k8
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVar2.G(objN);
                    }
                    TimeSlotButton(str2, zAreEqual, (Function0) objN, androidx.compose.foundation.layout.f3.d(g3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), mVar2, 384, 0);
                    mVar2 = mVar;
                }
                mVar.q();
                mVar.i();
                mVar2 = mVar;
            }
            mVar.q();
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
    public static final Unit TimeSlotButtonPreview$lambda$1(int i, n1.m mVar, int i2) {
        TimeSlotButtonPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
