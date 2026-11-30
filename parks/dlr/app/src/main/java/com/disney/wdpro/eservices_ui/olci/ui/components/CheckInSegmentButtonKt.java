package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import i1.bc;
import i1.gc;
import i1.gf;
import i1.jd;
import i1.jg;
import i1.nc;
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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\b\u001a9\u0010\b\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"", "", "options", "Lkotlin/Function1;", "", "", "onOptionSelected", "selectedIndex", "CheckInSegmentButton", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;ILn1/m;I)V", "CheckInSegmentButtonPreview", "(Ln1/m;I)V", "CheckInSegmentButtonPreviewSp", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInSegmentButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInSegmentButton.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInSegmentButtonKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,112:1\n113#2:113\n113#2:114\n113#2:115\n113#2:118\n1878#3,2:116\n1880#3:125\n1282#4,6:119\n*S KotlinDebug\n*F\n+ 1 CheckInSegmentButton.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInSegmentButtonKt\n*L\n36#1:113\n41#1:114\n42#1:115\n46#1:118\n44#1:116,2\n44#1:125\n47#1:119,6\n*E\n"})
public final class CheckInSegmentButtonKt {
    public static final void CheckInSegmentButton(@NotNull final List<String> list, @NotNull final Function1<? super Integer, Unit> function1, final int i, @Nullable n1.m mVar, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(list, "options");
        Intrinsics.checkNotNullParameter(function1, "onOptionSelected");
        n1.m mVarA = mVar.A(771215234);
        if ((i2 & 6) == 0) {
            i3 = (mVarA.P(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= mVarA.P(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= mVarA.w(i) ? 256 : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(771215234, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInSegmentButton (CheckInSegmentButton.kt:32)");
            }
            gf.c((androidx.compose.ui.e) null, o0.h.d(x3.h.h(999)), e3.a.a(R.color.vista_segmented_button_container, mVarA, 0), 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, v1.v.e(-685588281, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInSegmentButtonKt.CheckInSegmentButton$lambda$0(list, i, function1, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 12582912, 121);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.l3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInSegmentButtonKt.CheckInSegmentButton$lambda$1(list, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInSegmentButton$lambda$0(final List list, final int i, final Function1 function1, n1.m mVar, int i2) {
        if (mVar.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-685588281, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInSegmentButton.<anonymous> (CheckInSegmentButton.kt:37)");
            }
            nc.l(androidx.compose.foundation.layout.p2.n(androidx.compose.foundation.layout.i3.k(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(44), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null), x3.h.h(4)), ResortKeyFragment.ALPHA_INVISIBLE, v1.v.e(610706652, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInSegmentButtonKt.CheckInSegmentButton$lambda$0$0(list, i, function1, (jd) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 390, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInSegmentButton$lambda$0$0(List list, int i, final Function1 function1, jd jdVar, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(jdVar, "$this$SingleChoiceSegmentedButtonRow");
        int i3 = (i2 & 6) == 0 ? i2 | (mVar.changed(jdVar) ? 4 : 2) : i2;
        boolean z = true;
        if (mVar.e((i3 & 19) != 18, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(610706652, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInSegmentButton.<anonymous>.<anonymous> (CheckInSegmentButton.kt:43)");
            }
            int i4 = 0;
            for (Object obj : list) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final String str = (String) obj;
                o0.g gVarD = o0.h.d(x3.h.h(999));
                boolean z2 = i4 == i ? z : false;
                int i6 = i3;
                gc gcVar = gc.a;
                androidx.compose.ui.graphics.i0.a aVar = androidx.compose.ui.graphics.i0.b;
                final int i7 = i4;
                bc bcVarJ = gcVar.j(aVar.k(), 0L, aVar.i(), aVar.i(), 0L, aVar.i(), 0L, 0L, 0L, 0L, 0L, 0L, mVar, 200070, 384, 4050);
                boolean zChanged = mVar.changed(function1) | mVar.w(i7);
                Object objN = mVar.N();
                if (zChanged || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.f3
                        public final Object invoke() {
                            return CheckInSegmentButtonKt.CheckInSegmentButton$lambda$0$0$0$0$0(function1, i7);
                        }
                    };
                    mVar.G(objN);
                }
                nc.g(jdVar, z2, (Function0) objN, gVarD, (androidx.compose.ui.e) null, false, bcVarJ, (androidx.compose.foundation.t) null, (androidx.compose.foundation.layout.s2) null, (f0.m) null, ComposableSingletons$CheckInSegmentButtonKt.INSTANCE.m316getLambda$1409092846$resort_olci_release(), v1.v.e(-1667065596, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g3
                    public final Object invoke(Object obj2, Object obj3) {
                        return CheckInSegmentButtonKt.CheckInSegmentButton$lambda$0$0$0$1(str, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVar, 54), mVar, i6 & 14, 54, 472);
                z = true;
                i4 = i5;
                i3 = i6;
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInSegmentButton$lambda$0$0$0$0$0(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInSegmentButton$lambda$0$0$0$1(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1667065596, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInSegmentButton.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckInSegmentButton.kt:49)");
            }
            jg.j(str, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_segmented_button_label, mVar, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, true, 0, 0, (Function1) null, j3.g3.c(TypeKt.getVistaTypography().y(), 0L, 0L, n3.e0.b.g(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), mVar, 0, 3072, 122874);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInSegmentButton$lambda$1(List list, Function1 function1, int i, int i2, n1.m mVar, int i3) {
        CheckInSegmentButton(list, function1, i, mVar, n1.b3.a(i2 | 1));
        return Unit.INSTANCE;
    }

    private static final void CheckInSegmentButtonPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(548966604);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(548966604, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInSegmentButtonPreview (CheckInSegmentButton.kt:73)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInSegmentButtonKt.INSTANCE.m315getLambda$1150212715$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInSegmentButtonKt.CheckInSegmentButtonPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInSegmentButtonPreview$lambda$0(int i, n1.m mVar, int i2) {
        CheckInSegmentButtonPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void CheckInSegmentButtonPreviewSp(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-174439479);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-174439479, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInSegmentButtonPreviewSp (CheckInSegmentButton.kt:94)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInSegmentButtonKt.INSTANCE.m317getLambda$998192558$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInSegmentButtonKt.CheckInSegmentButtonPreviewSp$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInSegmentButtonPreviewSp$lambda$0(int i, n1.m mVar, int i2) {
        CheckInSegmentButtonPreviewSp(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
