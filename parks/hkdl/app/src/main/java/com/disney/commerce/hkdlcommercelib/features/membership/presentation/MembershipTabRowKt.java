package com.disney.commerce.hkdlcommercelib.features.membership.presentation;

import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.extensions.ViewKt;
import g1.ce;
import g1.ud;
import g1.wd;
import g1.yd;
import java.util.List;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a_\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\rH\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"MembershipTabRow", C4Constants.LogDomain.DEFAULT, "modifier", "Landroidx/compose/ui/Modifier;", "tabLabelList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/TabLabelDisplayModel;", "containerColorRes", C4Constants.LogDomain.DEFAULT, "selectedColorRes", "unselectedColorRes", "selectedTabIndex", "onClickTab", "Lkotlin/Function1;", "(Landroidx/compose/ui/Modifier;Ljava/util/List;IIIILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMembershipTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembershipTabRow.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipTabRowKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,64:1\n1878#2,2:65\n1880#2:68\n1878#2,2:69\n1880#2:77\n113#3:67\n1282#4,6:71\n*S KotlinDebug\n*F\n+ 1 MembershipTabRow.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipTabRowKt\n*L\n32#1:65,2\n32#1:68\n49#1:69,2\n49#1:77\n37#1:67\n54#1:71,6\n*E\n"})
public final class MembershipTabRowKt {
    /* JADX WARN: Code duplicated, block: B:103:0x0128  */
    /* JADX WARN: Code duplicated, block: B:106:0x0180  */
    public static final void MembershipTabRow(Modifier modifier, final List<TabLabelDisplayModel> list, int i, int i2, int i3, final int i4, final Function1<? super Integer, Unit> function1, Composer composer, final int i5, final int i6) {
        Modifier modifier2;
        int i7;
        int i8;
        int i9;
        int i10;
        final Modifier modifier3;
        final int i11;
        final int i12;
        final int i13;
        Modifier modifier4;
        int i14;
        int i15;
        final int i16;
        final int i17;
        Intrinsics.checkNotNullParameter(list, "tabLabelList");
        Intrinsics.checkNotNullParameter(function1, "onClickTab");
        Composer composerD = composer.D(-383260140);
        int i18 = i6 & 1;
        if (i18 != 0) {
            i7 = i5 | 6;
            modifier2 = modifier;
        } else if ((i5 & 6) == 0) {
            modifier2 = modifier;
            i7 = (composerD.changed(modifier2) ? 4 : 2) | i5;
        } else {
            modifier2 = modifier;
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= composerD.R(list) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            if ((i6 & 4) == 0) {
                i8 = i;
                int i19 = composerD.z(i8) ? 256 : 128;
                i7 |= i19;
            } else {
                i8 = i;
            }
            i7 |= i19;
        } else {
            i8 = i;
        }
        if ((i5 & 3072) == 0) {
            if ((i6 & 8) == 0) {
                i9 = i2;
                int i20 = composerD.z(i9) ? 2048 : 1024;
                i7 |= i20;
            } else {
                i9 = i2;
            }
            i7 |= i20;
        } else {
            i9 = i2;
        }
        if ((i5 & 24576) == 0) {
            if ((i6 & 16) == 0) {
                i10 = i3;
                int i21 = composerD.z(i10) ? 16384 : 8192;
                i7 |= i21;
            } else {
                i10 = i3;
            }
            i7 |= i21;
        } else {
            i10 = i3;
        }
        if ((196608 & i5) == 0) {
            i7 |= composerD.z(i4) ? 131072 : 65536;
        }
        if ((1572864 & i5) == 0) {
            i7 |= composerD.R(function1) ? 1048576 : 524288;
        }
        if (composerD.g((599187 & i7) != 599186, i7 & 1)) {
            composerD.S();
            if ((i5 & 1) == 0 || composerD.s()) {
                modifier4 = i18 != 0 ? Modifier.a : modifier2;
                if ((i6 & 4) != 0) {
                    i7 &= -897;
                    i8 = R.color.white;
                }
                if ((i6 & 8) != 0) {
                    i7 &= -7169;
                    i9 = j70.c.hyperion_blue_700;
                }
                if ((i6 & 16) != 0) {
                    i14 = i8;
                    i15 = i7 & (-57345);
                    i16 = j70.c.hyperion_cool_gray_100;
                    i17 = i9;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-383260140, i15, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipTabRow (MembershipTabRow.kt:24)");
                }
                int i22 = i16;
                int i23 = i17;
                ce.c(i4, modifier4, b3.a.a(i14, composerD, (i15 >> 6) & 14), 0L, s1.v.e(-1532066900, true, new Function3() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.n0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MembershipTabRowKt.MembershipTabRow$lambda$0(i4, i17, i16, (List) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), ComposableSingletons$MembershipTabRowKt.INSTANCE.m175getLambda$1296454741$hkdl_commerce_lib_release(), s1.v.e(-496880212, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.o0
                    public final Object invoke(Object obj, Object obj2) {
                        return MembershipTabRowKt.MembershipTabRow$lambda$1(list, i17, i4, function1, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, ((i15 >> 15) & 14) | 1794048 | ((i15 << 3) & 112), 8);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                i13 = i22;
                modifier3 = modifier4;
                i11 = i14;
                i12 = i23;
            } else {
                composerD.r();
                if ((i6 & 4) != 0) {
                    i7 &= -897;
                }
                if ((i6 & 8) != 0) {
                    i7 &= -7169;
                }
                if ((i6 & 16) != 0) {
                    i7 &= -57345;
                }
                modifier4 = modifier2;
            }
            i14 = i8;
            i17 = i9;
            i15 = i7;
            i16 = i10;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-383260140, i15, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipTabRow (MembershipTabRow.kt:24)");
            }
            int i24 = i16;
            int i25 = i17;
            ce.c(i4, modifier4, b3.a.a(i14, composerD, (i15 >> 6) & 14), 0L, s1.v.e(-1532066900, true, new Function3() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.n0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MembershipTabRowKt.MembershipTabRow$lambda$0(i4, i17, i16, (List) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), ComposableSingletons$MembershipTabRowKt.INSTANCE.m175getLambda$1296454741$hkdl_commerce_lib_release(), s1.v.e(-496880212, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.o0
                public final Object invoke(Object obj, Object obj2) {
                    return MembershipTabRowKt.MembershipTabRow$lambda$1(list, i17, i4, function1, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, ((i15 >> 15) & 14) | 1794048 | ((i15 << 3) & 112), 8);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            i13 = i24;
            modifier3 = modifier4;
            i11 = i14;
            i12 = i25;
        } else {
            composerD.r();
            modifier3 = modifier2;
            i11 = i8;
            i12 = i9;
            i13 = i10;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.p0
                public final Object invoke(Object obj, Object obj2) {
                    return MembershipTabRowKt.MembershipTabRow$lambda$2(modifier3, list, i11, i12, i13, i4, function1, i5, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipTabRow$lambda$0(int i, int i2, int i3, List list, Composer composer, int i4) {
        long jA;
        Intrinsics.checkNotNullParameter(list, "tabPositions");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1532066900, i4, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipTabRow.<anonymous> (MembershipTabRow.kt:31)");
        }
        int i5 = 0;
        for (Object obj : list) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            wd wdVar = (wd) obj;
            boolean z = i5 == i;
            Modifier modifierI = g3.i(yd.a.f(Modifier.a, wdVar), u3.h.h(4));
            if (z) {
                composer.v(-415736402);
                jA = b3.a.a(i2, composer, 0);
                composer.t();
            } else {
                composer.v(-415636148);
                jA = b3.a.a(i3, composer, 0);
                composer.t();
            }
            androidx.compose.foundation.layout.p.b(androidx.compose.foundation.h.d(modifierI, jA, (x1) null, 2, (Object) null), composer, 0);
            i5 = i6;
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean] */
    public static final Unit MembershipTabRow$lambda$1(List list, int i, final int i2, final Function1 function1, Composer composer, int i3) {
        Composer composer2 = composer;
        int i4 = 0;
        boolean z = true;
        if (composer2.g((i3 & 3) != 2, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-496880212, i3, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipTabRow.<anonymous> (MembershipTabRow.kt:48)");
            }
            final int i5 = 0;
            for (Object obj : list) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final TabLabelDisplayModel tabLabelDisplayModel = (TabLabelDisplayModel) obj;
                Modifier semanticsDescription = ViewKt.setSemanticsDescription(Modifier.a, tabLabelDisplayModel.getAutomationKey());
                long jA = b3.a.a(i, composer2, i4);
                ?? r10 = i2 == i5 ? z : i4;
                boolean zChanged = composer2.changed(function1) | composer2.z(i5);
                Object objO = composer2.O();
                if (zChanged || objO == Composer.a.a()) {
                    objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.l0
                        public final Object invoke() {
                            return MembershipTabRowKt.MembershipTabRow$lambda$1$0$0$0(function1, i5);
                        }
                    };
                    composer2.I(objO);
                }
                ud.f((boolean) r10, (Function0) objO, semanticsDescription, false, s1.v.e(1225114339, z, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.m0
                    public final Object invoke(Object obj2, Object obj3) {
                        return MembershipTabRowKt.MembershipTabRow$lambda$1$0$1(tabLabelDisplayModel, i2, i5, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), (Function2) null, jA, 0L, (e0.m) null, composer2, 24576, 424);
                composer2 = composer;
                i5 = i6;
                z = z;
                i4 = i4;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipTabRow$lambda$1$0$0$0(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipTabRow$lambda$1$0$1(TabLabelDisplayModel tabLabelDisplayModel, int i, int i2, Composer composer, int i3) {
        if (composer.g((i3 & 3) != 2, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1225114339, i3, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipTabRow.<anonymous>.<anonymous>.<anonymous> (MembershipTabRow.kt:55)");
            }
            MembershipTabTextKt.MembershipTabText(tabLabelDisplayModel.getName(), i == i2, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipTabRow$lambda$2(Modifier modifier, List list, int i, int i2, int i3, int i4, Function1 function1, int i5, int i6, Composer composer, int i7) {
        MembershipTabRow(modifier, list, i, i2, i3, i4, function1, composer, k2.a(i5 | 1), i6);
        return Unit.INSTANCE;
    }
}
