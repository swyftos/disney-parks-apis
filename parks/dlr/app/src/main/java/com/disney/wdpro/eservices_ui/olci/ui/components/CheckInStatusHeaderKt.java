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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0004\u001a3\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u0010\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"", "title", "", "CompleteStatusHeader", "(Ljava/lang/String;Ln1/m;I)V", "IncompleteStatusHeader", "OptionalStatusHeader", "text", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "contentColor", "Lm2/d;", "icon", "StatusHeader-eopBjH0", "(Ljava/lang/String;JJLm2/d;Ln1/m;II)V", "StatusHeader", "CompleteStatusHeaderPreview", "(Ln1/m;I)V", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInStatusHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInStatusHeader.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInStatusHeaderKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,117:1\n113#2:118\n113#2:119\n113#2:163\n113#2:170\n1282#3,6:120\n1282#3,6:164\n99#4:126\n96#4,9:127\n106#4:174\n80#5,6:136\n87#5,3:151\n90#5,2:160\n94#5:173\n391#6,9:142\n400#6:162\n401#6,2:171\n4360#7,6:154\n*S KotlinDebug\n*F\n+ 1 CheckInStatusHeader.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInStatusHeaderKt\n*L\n74#1:118\n76#1:119\n86#1:163\n92#1:170\n77#1:120,6\n87#1:164,6\n71#1:126\n71#1:127,9\n71#1:174\n71#1:136,6\n71#1:151,3\n71#1:160,2\n71#1:173\n71#1:142,9\n71#1:162\n71#1:171,2\n71#1:154,6\n*E\n"})
public final class CheckInStatusHeaderKt {
    public static final void CompleteStatusHeader(@NotNull String str, @Nullable n1.m mVar, final int i) {
        int i2;
        final String str2;
        Intrinsics.checkNotNullParameter(str, "title");
        n1.m mVarA = mVar.A(-2077923509);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2077923509, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CompleteStatusHeader (CheckInStatusHeader.kt:33)");
            }
            str2 = str;
            m304StatusHeadereopBjH0(str2, e3.a.a(R.color.vista_primary_container_top, mVarA, 0), e3.a.a(R.color.vista_on_primary_container, mVarA, 0), e3.i.b(m2.d.k, R.drawable.icon_check, mVarA, 6), mVarA, i2 & 14, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            str2 = str;
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.n3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInStatusHeaderKt.CompleteStatusHeader$lambda$0(str2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CompleteStatusHeader$lambda$0(String str, int i, n1.m mVar, int i2) {
        CompleteStatusHeader(str, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void CompleteStatusHeaderPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1255119934);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1255119934, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CompleteStatusHeaderPreview (CheckInStatusHeader.kt:102)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInStatusHeaderKt.INSTANCE.getLambda$230476373$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.s3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInStatusHeaderKt.CompleteStatusHeaderPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CompleteStatusHeaderPreview$lambda$0(int i, n1.m mVar, int i2) {
        CompleteStatusHeaderPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void IncompleteStatusHeader(@NotNull String str, @Nullable n1.m mVar, final int i) {
        int i2;
        final String str2;
        Intrinsics.checkNotNullParameter(str, "title");
        n1.m mVarA = mVar.A(660613190);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(660613190, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.IncompleteStatusHeader (CheckInStatusHeader.kt:45)");
            }
            str2 = str;
            m304StatusHeadereopBjH0(str2, e3.a.a(R.color.vista_secondary_container_top, mVarA, 0), e3.a.a(R.color.vista_on_secondary_container, mVarA, 0), e3.i.b(m2.d.k, R.drawable.icon_hyphen, mVarA, 6), mVarA, i2 & 14, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            str2 = str;
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.r3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInStatusHeaderKt.IncompleteStatusHeader$lambda$0(str2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IncompleteStatusHeader$lambda$0(String str, int i, n1.m mVar, int i2) {
        IncompleteStatusHeader(str, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void OptionalStatusHeader(@NotNull String str, @Nullable n1.m mVar, final int i) {
        int i2;
        final String str2;
        Intrinsics.checkNotNullParameter(str, "title");
        n1.m mVarA = mVar.A(-1383703292);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1383703292, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.OptionalStatusHeader (CheckInStatusHeader.kt:55)");
            }
            str2 = str;
            m304StatusHeadereopBjH0(str2, e3.a.a(R.color.vista_color_optionals, mVarA, 0), e3.a.a(R.color.vista_on_tertiary_container, mVarA, 0), null, mVarA, i2 & 14, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            str2 = str;
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.m3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInStatusHeaderKt.OptionalStatusHeader$lambda$0(str2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionalStatusHeader$lambda$0(String str, int i, n1.m mVar, int i2) {
        OptionalStatusHeader(str, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:56:0x0105  */
    /* JADX WARN: Code duplicated, block: B:57:0x0109  */
    /* JADX WARN: Code duplicated, block: B:62:0x0136  */
    /* JADX WARN: Code duplicated, block: B:65:0x014f  */
    /* JADX WARN: Code duplicated, block: B:67:0x015b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0176  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: StatusHeader-eopBjH0, reason: not valid java name */
    private static final void m304StatusHeadereopBjH0(final String str, final long j, final long j2, m2.d dVar, n1.m mVar, final int i, final int i2) {
        String str2;
        int i3;
        m2.d dVar2;
        boolean z;
        final m2.d dVar3;
        n1.w3 w3VarC;
        m2.d dVar4;
        androidx.compose.ui.e.a aVar;
        Object objN;
        n1.m.a aVar2;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        Object objN2;
        n1.m mVarA2 = mVar.A(809746468);
        if ((i & 6) == 0) {
            str2 = str;
            i3 = (mVarA2.changed(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.x(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA2.x(j2) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                dVar2 = dVar;
                i3 |= mVarA2.changed(dVar2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i4 != 0) {
                    dVar4 = null;
                } else {
                    dVar4 = dVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(809746468, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.StatusHeader (CheckInStatusHeader.kt:69)");
                }
                aVar = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarP = androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(34)), j, (androidx.compose.ui.graphics.x1) null, 2, (Object) null), x3.h.h(16), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
                objN = mVarA2.N();
                aVar2 = n1.m.a;
                if (objN == aVar2.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.o3
                        public final Object invoke(Object obj) {
                            return CheckInStatusHeaderKt.StatusHeader_eopBjH0$lambda$0$0((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarE = g3.u.e(eVarP, true, (Function1) objN);
                x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarE);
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
                n1.z4.b(mVarA, d0VarB, aVar3.e());
                n1.z4.b(mVarA, i0VarF, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                n1.z4.b(mVarA, eVarE2, aVar3.f());
                androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                if (dVar4 == null) {
                    mVarA2.s(231814860);
                    mVarA2.q();
                } else {
                    mVarA2.s(231814861);
                    androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.i3.r(aVar, x3.h.h(10));
                    objN2 = mVarA2.N();
                    if (objN2 == aVar2.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.p3
                            public final Object invoke(Object obj) {
                                return CheckInStatusHeaderKt.StatusHeader_eopBjH0$lambda$1$0$0$0((g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    i1.p7.e(dVar4, (String) null, g3.u.f(eVarR, false, (Function1) objN2, 1, (Object) null), j2, mVarA2, ((i3 << 3) & 7168) | 48, 0);
                    mVarA2.q();
                }
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.w(aVar, x3.h.h(4)), mVarA2, 6);
                jg.j(str2, (androidx.compose.ui.e) null, j2, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().m(), mVarA2, i3 & 910, 0, 131066);
                mVarA2 = mVarA2;
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                dVar3 = dVar4;
            } else {
                mVarA2.n();
                dVar3 = dVar2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.q3
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInStatusHeaderKt.StatusHeader_eopBjH0$lambda$2(str, j, j2, dVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        dVar2 = dVar;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i4 != 0) {
                dVar4 = null;
            } else {
                dVar4 = dVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(809746468, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.StatusHeader (CheckInStatusHeader.kt:69)");
            }
            aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarP2 = androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(34)), j, (androidx.compose.ui.graphics.x1) null, 2, (Object) null), x3.h.h(16), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
            objN = mVarA2.N();
            aVar2 = n1.m.a;
            if (objN == aVar2.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.o3
                    public final Object invoke(Object obj) {
                        return CheckInStatusHeaderKt.StatusHeader_eopBjH0$lambda$0$0((g3.g0) obj);
                    }
                };
                mVarA2.G(objN);
            }
            androidx.compose.ui.e eVarE3 = g3.u.e(eVarP2, true, (Function1) objN);
            x2.d0 d0VarB2 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarE3);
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
            n1.z4.b(mVarA, eVarE4, aVar4.f());
            androidx.compose.foundation.layout.g3 g3Var2 = androidx.compose.foundation.layout.g3.a;
            if (dVar4 == null) {
                mVarA2.s(231814860);
                mVarA2.q();
            } else {
                mVarA2.s(231814861);
                androidx.compose.ui.e eVarR2 = androidx.compose.foundation.layout.i3.r(aVar, x3.h.h(10));
                objN2 = mVarA2.N();
                if (objN2 == aVar2.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.p3
                        public final Object invoke(Object obj) {
                            return CheckInStatusHeaderKt.StatusHeader_eopBjH0$lambda$1$0$0$0((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                i1.p7.e(dVar4, (String) null, g3.u.f(eVarR2, false, (Function1) objN2, 1, (Object) null), j2, mVarA2, ((i3 << 3) & 7168) | 48, 0);
                mVarA2.q();
            }
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.w(aVar, x3.h.h(4)), mVarA2, 6);
            jg.j(str2, (androidx.compose.ui.e) null, j2, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().m(), mVarA2, i3 & 910, 0, 131066);
            mVarA2 = mVarA2;
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            dVar3 = dVar4;
        } else {
            mVarA2.n();
            dVar3 = dVar2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.q3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInStatusHeaderKt.StatusHeader_eopBjH0$lambda$2(str, j, j2, dVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatusHeader_eopBjH0$lambda$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatusHeader_eopBjH0$lambda$1$0$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.v(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatusHeader_eopBjH0$lambda$2(String str, long j, long j2, m2.d dVar, int i, int i2, n1.m mVar, int i3) {
        m304StatusHeadereopBjH0(str, j, j2, dVar, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
