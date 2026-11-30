package wj0;

import android.content.Context;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import g3.g0;
import g3.u;
import i1.jg;
import i1.z7;
import j3.g3;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.h0;
import n1.i0;
import n1.w;
import n1.w3;
import n1.x2;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p004xi0.w2;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a5\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "termsAndConditions", "", "readOnly", "displayValidationErrors", "", "e", "(Landroidx/compose/ui/e;Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;ZZLn1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTermsAndConditionsField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TermsAndConditionsField.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/fields/TermsAndConditionsFieldKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,85:1\n75#2:86\n75#2:87\n1282#3,6:88\n87#4:94\n84#4,9:95\n94#4:134\n80#5,6:104\n87#5,3:119\n90#5,2:128\n94#5:133\n391#6,9:110\n400#6,3:130\n4360#7,6:122\n*S KotlinDebug\n*F\n+ 1 TermsAndConditionsField.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/fields/TermsAndConditionsFieldKt\n*L\n32#1:86\n33#1:87\n38#1:88,6\n35#1:94\n35#1:95,9\n35#1:134\n35#1:104,6\n35#1:119,3\n35#1:128,2\n35#1:133\n35#1:110,9\n35#1:130,3\n35#1:122,6\n*E\n"})
public final class t {
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x0111  */
    /* JADX WARN: Code duplicated, block: B:70:0x011d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0121  */
    /* JADX WARN: Code duplicated, block: B:74:0x0140  */
    /* JADX WARN: Code duplicated, block: B:76:0x014e  */
    /* JADX WARN: Code duplicated, block: B:79:0x016b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0175  */
    /* JADX WARN: Code duplicated, block: B:84:0x019b  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:89:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:94:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    public static final void e(@Nullable androidx.compose.ui.e eVar, @NotNull final TermsAndConditions termsAndConditions, boolean z, boolean z2, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        final androidx.compose.ui.e eVar3;
        final boolean z6;
        final boolean z7;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        boolean z8;
        ui0.l lVar;
        final Context context;
        boolean zP;
        Object objN;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        final String label;
        Intrinsics.checkNotNullParameter(termsAndConditions, "termsAndConditions");
        n1.m mVarA2 = mVar.A(149841277);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA2.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.P(termsAndConditions) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                z3 = z;
                i3 |= mVarA2.t(z3) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z4 = z2;
                    if (mVarA2.t(z4)) {
                        i5 = NewHope.SENDB_BYTES;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) != 1170) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i3 & 1)) {
                    if (i6 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i7 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i4 != 0) {
                        z8 = false;
                    } else {
                        z8 = z4;
                    }
                    if (w.P()) {
                        w.Y(149841277, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.TermsAndConditionsField (TermsAndConditionsField.kt:30)");
                    }
                    lVar = (ui0.l) mVarA2.l(w2.c());
                    context = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                    androidx.compose.ui.e eVarH = i3.h(eVar4, 0.0f, 1, (Object) null);
                    zP = mVarA2.P(termsAndConditions) | mVarA2.P(context);
                    objN = mVarA2.N();
                    if (zP || objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: wj0.p
                            public final Object invoke(Object obj) {
                                return t.f(termsAndConditions, context, (g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    androidx.compose.ui.e eVarE = u.e(eVarH, true, (Function1) objN);
                    d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    i0 i0VarF = mVarA2.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarE);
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
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarA, aVar.e());
                    z4.b(mVarA, i0VarF, aVar.g());
                    function2B = aVar.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE2, aVar.f());
                    androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                    label = termsAndConditions.getLabel();
                    if (label == null) {
                        mVarA2.s(-1872469287);
                    } else {
                        mVarA2.s(-1872469286);
                        lVar.b(label, v.e(51004163, true, new Function2() { // from class: wj0.q
                            public final Object invoke(Object obj, Object obj2) {
                                return t.g(label, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA2, 54), mVarA2, 48);
                    }
                    mVarA2.q();
                    if (Intrinsics.areEqual(termsAndConditions.isTermsAndConditionsRequired(), Boolean.TRUE)) {
                        mVarA2.s(-1871976200);
                        vj0.e.e(termsAndConditions, l2.r.c(androidx.compose.ui.e.a, mVarA2, 6), z8, z6, false, mVarA2, ((i3 >> 3) & 910) | ((i3 << 3) & 7168), 16);
                    } else {
                        mVarA2.s(-1874665605);
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    z7 = z8;
                    eVar3 = eVar4;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    z6 = z3;
                    z7 = z4;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: wj0.r
                        public final Object invoke(Object obj, Object obj2) {
                            return t.i(eVar3, termsAndConditions, z6, z7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z4 = z2;
            if ((i3 & 1171) != 1170) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA2.e(z5, i3 & 1)) {
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i7 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i4 != 0) {
                    z8 = false;
                } else {
                    z8 = z4;
                }
                if (w.P()) {
                    w.Y(149841277, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.TermsAndConditionsField (TermsAndConditionsField.kt:30)");
                }
                lVar = (ui0.l) mVarA2.l(w2.c());
                context = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                androidx.compose.ui.e eVarH2 = i3.h(eVar4, 0.0f, 1, (Object) null);
                zP = mVarA2.P(termsAndConditions) | mVarA2.P(context);
                objN = mVarA2.N();
                if (zP) {
                    objN = new Function1() { // from class: wj0.p
                        public final Object invoke(Object obj) {
                            return t.f(termsAndConditions, context, (g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                } else {
                    objN = new Function1() { // from class: wj0.p
                        public final Object invoke(Object obj) {
                            return t.f(termsAndConditions, context, (g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarE3 = u.e(eVarH2, true, (Function1) objN);
                d0 d0VarA2 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                i0 i0VarF2 = mVarA2.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarE3);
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
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA2, aVar2.e());
                z4.b(mVarA, i0VarF2, aVar2.g());
                function2B = aVar2.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE4, aVar2.f());
                androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
                label = termsAndConditions.getLabel();
                if (label == null) {
                    mVarA2.s(-1872469287);
                } else {
                    mVarA2.s(-1872469286);
                    lVar.b(label, v.e(51004163, true, new Function2() { // from class: wj0.q
                        public final Object invoke(Object obj, Object obj2) {
                            return t.g(label, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54), mVarA2, 48);
                }
                mVarA2.q();
                if (Intrinsics.areEqual(termsAndConditions.isTermsAndConditionsRequired(), Boolean.TRUE)) {
                    mVarA2.s(-1871976200);
                    vj0.e.e(termsAndConditions, l2.r.c(androidx.compose.ui.e.a, mVarA2, 6), z8, z6, false, mVarA2, ((i3 >> 3) & 910) | ((i3 << 3) & 7168), 16);
                } else {
                    mVarA2.s(-1874665605);
                }
                mVarA2.q();
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                z7 = z8;
                eVar3 = eVar4;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                z6 = z3;
                z7 = z4;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: wj0.r
                    public final Object invoke(Object obj, Object obj2) {
                        return t.i(eVar3, termsAndConditions, z6, z7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        z3 = z;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z4 = z2;
                if (mVarA2.t(z4)) {
                    i5 = NewHope.SENDB_BYTES;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA2.e(z5, i3 & 1)) {
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i7 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i4 != 0) {
                    z8 = false;
                } else {
                    z8 = z4;
                }
                if (w.P()) {
                    w.Y(149841277, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.TermsAndConditionsField (TermsAndConditionsField.kt:30)");
                }
                lVar = (ui0.l) mVarA2.l(w2.c());
                context = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                androidx.compose.ui.e eVarH3 = i3.h(eVar4, 0.0f, 1, (Object) null);
                zP = mVarA2.P(termsAndConditions) | mVarA2.P(context);
                objN = mVarA2.N();
                if (zP) {
                    objN = new Function1() { // from class: wj0.p
                        public final Object invoke(Object obj) {
                            return t.f(termsAndConditions, context, (g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                } else {
                    objN = new Function1() { // from class: wj0.p
                        public final Object invoke(Object obj) {
                            return t.f(termsAndConditions, context, (g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarE5 = u.e(eVarH3, true, (Function1) objN);
                d0 d0VarA3 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                i0 i0VarF3 = mVarA2.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA2, eVarE5);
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
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA3, aVar3.e());
                z4.b(mVarA, i0VarF3, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE6, aVar3.f());
                androidx.compose.foundation.layout.g0 g0Var3 = androidx.compose.foundation.layout.g0.a;
                label = termsAndConditions.getLabel();
                if (label == null) {
                    mVarA2.s(-1872469287);
                } else {
                    mVarA2.s(-1872469286);
                    lVar.b(label, v.e(51004163, true, new Function2() { // from class: wj0.q
                        public final Object invoke(Object obj, Object obj2) {
                            return t.g(label, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54), mVarA2, 48);
                }
                mVarA2.q();
                if (Intrinsics.areEqual(termsAndConditions.isTermsAndConditionsRequired(), Boolean.TRUE)) {
                    mVarA2.s(-1871976200);
                    vj0.e.e(termsAndConditions, l2.r.c(androidx.compose.ui.e.a, mVarA2, 6), z8, z6, false, mVarA2, ((i3 >> 3) & 910) | ((i3 << 3) & 7168), 16);
                } else {
                    mVarA2.s(-1874665605);
                }
                mVarA2.q();
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                z7 = z8;
                eVar3 = eVar4;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                z6 = z3;
                z7 = z4;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: wj0.r
                    public final Object invoke(Object obj, Object obj2) {
                        return t.i(eVar3, termsAndConditions, z6, z7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z4 = z2;
        if ((i3 & 1171) != 1170) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA2.e(z5, i3 & 1)) {
            if (i6 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i7 != 0) {
                z6 = false;
            } else {
                z6 = z3;
            }
            if (i4 != 0) {
                z8 = false;
            } else {
                z8 = z4;
            }
            if (w.P()) {
                w.Y(149841277, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.TermsAndConditionsField (TermsAndConditionsField.kt:30)");
            }
            lVar = (ui0.l) mVarA2.l(w2.c());
            context = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
            androidx.compose.ui.e eVarH4 = i3.h(eVar4, 0.0f, 1, (Object) null);
            zP = mVarA2.P(termsAndConditions) | mVarA2.P(context);
            objN = mVarA2.N();
            if (zP) {
                objN = new Function1() { // from class: wj0.p
                    public final Object invoke(Object obj) {
                        return t.f(termsAndConditions, context, (g0) obj);
                    }
                };
                mVarA2.G(objN);
            } else {
                objN = new Function1() { // from class: wj0.p
                    public final Object invoke(Object obj) {
                        return t.f(termsAndConditions, context, (g0) obj);
                    }
                };
                mVarA2.G(objN);
            }
            androidx.compose.ui.e eVarE7 = u.e(eVarH4, true, (Function1) objN);
            d0 d0VarA4 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            i0 i0VarF4 = mVarA2.f();
            androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA2, eVarE7);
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
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarA4, aVar4.e());
            z4.b(mVarA, i0VarF4, aVar4.g());
            function2B = aVar4.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE8, aVar4.f());
            androidx.compose.foundation.layout.g0 g0Var4 = androidx.compose.foundation.layout.g0.a;
            label = termsAndConditions.getLabel();
            if (label == null) {
                mVarA2.s(-1872469287);
            } else {
                mVarA2.s(-1872469286);
                lVar.b(label, v.e(51004163, true, new Function2() { // from class: wj0.q
                    public final Object invoke(Object obj, Object obj2) {
                        return t.g(label, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54), mVarA2, 48);
            }
            mVarA2.q();
            if (Intrinsics.areEqual(termsAndConditions.isTermsAndConditionsRequired(), Boolean.TRUE)) {
                mVarA2.s(-1871976200);
                vj0.e.e(termsAndConditions, l2.r.c(androidx.compose.ui.e.a, mVarA2, 6), z8, z6, false, mVarA2, ((i3 >> 3) & 910) | ((i3 << 3) & 7168), 16);
            } else {
                mVarA2.s(-1874665605);
            }
            mVarA2.q();
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
            z7 = z8;
            eVar3 = eVar4;
        } else {
            mVarA2.n();
            eVar3 = eVar2;
            z6 = z3;
            z7 = z4;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: wj0.r
                public final Object invoke(Object obj, Object obj2) {
                    return t.i(eVar3, termsAndConditions, z6, z7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(TermsAndConditions termsAndConditions, Context context, g0 g0Var) {
        String string;
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        if (termsAndConditions.isChecked()) {
            string = context.getString(ui0.h.s1);
            Intrinsics.checkNotNull(string);
        } else {
            string = context.getString(ui0.h.u1);
            Intrinsics.checkNotNull(string);
        }
        g3.d0.f0(g0Var, string);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(final String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(51004163, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.TermsAndConditionsField.<anonymous>.<anonymous>.<anonymous> (TermsAndConditionsField.kt:48)");
            }
            n1.w2 w2VarQ = jg.q();
            z7 z7Var = z7.a;
            int i2 = z7.b;
            h0.c(w2VarQ.d(g3.c(z7Var.e(mVar, i2).e(), zj0.k.j(z7Var, mVar, i2).getPreChat().getPrechatText(), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null)), v.e(-1056229821, true, new Function2() { // from class: wj0.s
                public final Object invoke(Object obj, Object obj2) {
                    return t.h(str, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, x2.i | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1056229821, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.TermsAndConditionsField.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TermsAndConditionsField.kt:53)");
            }
            lg0.p.e(null, str, null, null, null, null, mVar, 0, 61);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(androidx.compose.ui.e eVar, TermsAndConditions termsAndConditions, boolean z, boolean z2, int i, int i2, n1.m mVar, int i3) {
        e(eVar, termsAndConditions, z, z2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
