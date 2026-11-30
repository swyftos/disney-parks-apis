package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import i1.jg;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001au\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0013\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "value", "label", "", "options", "", "expanded", "Lkotlin/Function1;", "", "onExpandChange", "Lkotlin/Function0;", "onDismiss", "onValueChange", "DropdownMenu", "(Landroidx/compose/ui/e;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "CustomDropDownTrailingIcon", "(ZLn1/m;I)V", "DropdownMenuPreview", "(Ln1/m;I)V", "Lx3/h;", "trailingIconSize", "F", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInDropDownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInDropDownMenu.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInDropDownMenuKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,120:1\n1#2:121\n1282#3,6:122\n1282#3,6:129\n1869#4:128\n1870#4:135\n113#5:136\n*S KotlinDebug\n*F\n+ 1 CheckInDropDownMenu.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInDropDownMenuKt\n*L\n46#1:122,6\n68#1:129,6\n60#1:128\n60#1:135\n24#1:136\n*E\n"})
public final class CheckInDropDownMenuKt {
    private static final float trailingIconSize = x3.h.h(25);

    public static final void CustomDropDownTrailingIcon(final boolean z, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(-1135428916);
        if ((i & 6) == 0) {
            i2 = (mVarA.t(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1135428916, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CustomDropDownTrailingIcon (CheckInDropDownMenu.kt:77)");
            }
            if (z) {
                mVarA.s(1599674813);
                l2.d dVarC = e3.d.c(R.drawable.ic_det_arrow_up_orange, mVarA, 0);
                long jA = e3.a.a(R.color.vista_border_checkbox, mVarA, 0);
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                float f = trailingIconSize;
                i1.p7.d(dVarC, "", androidx.compose.foundation.layout.i3.t(aVar, f, f), jA, mVarA, 432, 0);
                mVarA.q();
            } else {
                mVarA.s(1599975451);
                l2.d dVarC2 = e3.d.c(R.drawable.ic_det_arrow_down_orange, mVarA, 0);
                long jA2 = e3.a.a(R.color.vista_border_checkbox, mVarA, 0);
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                float f2 = trailingIconSize;
                i1.p7.d(dVarC2, "", androidx.compose.foundation.layout.i3.t(aVar2, f2, f2), jA2, mVarA, 432, 0);
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInDropDownMenuKt.CustomDropDownTrailingIcon$lambda$0(z, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomDropDownTrailingIcon$lambda$0(boolean z, int i, n1.m mVar, int i2) {
        CustomDropDownTrailingIcon(z, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void DropdownMenu(@Nullable androidx.compose.ui.e eVar, @NotNull final String str, @NotNull final String str2, @NotNull final List<String> list, final boolean z, @NotNull final Function1<? super Boolean, Unit> function1, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super String, Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        boolean z2;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(str, "value");
        Intrinsics.checkNotNullParameter(str2, "label");
        Intrinsics.checkNotNullParameter(list, "options");
        Intrinsics.checkNotNullParameter(function1, "onExpandChange");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function2, "onValueChange");
        n1.m mVarA = mVar.A(1097384754);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(list) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            z2 = z;
            i3 |= mVarA.t(z2) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        } else {
            z2 = z;
        }
        if ((196608 & i) == 0) {
            i3 |= mVarA.P(function1) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= mVarA.P(function0) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= mVarA.P(function2) ? 8388608 : 4194304;
        }
        if (mVarA.e((4793491 & i3) != 4793490, i3 & 1)) {
            final androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(1097384754, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.DropdownMenu (CheckInDropDownMenu.kt:37)");
            }
            final boolean z3 = z2;
            androidx.compose.ui.e eVar5 = eVar4;
            int i5 = i3 >> 12;
            androidx.compose.material3.e.h(z, function1, (androidx.compose.ui.e) null, v1.v.e(785600860, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.e1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInDropDownMenuKt.DropdownMenu$lambda$0(str, eVar4, str2, z3, function0, list, function2, (androidx.compose.material3.c) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, (i5 & 14) | 3072 | (i5 & 112), 4);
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
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.f1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInDropDownMenuKt.DropdownMenu$lambda$1(eVar3, str, str2, list, z, function1, function0, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownMenu$lambda$0(String str, androidx.compose.ui.e eVar, String str2, final boolean z, Function0 function0, final List list, final Function1 function1, androidx.compose.material3.c cVar, n1.m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(cVar, "$this$ExposedDropdownMenuBox");
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? mVar.changed(cVar) : mVar.P(cVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(785600860, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.DropdownMenu.<anonymous> (CheckInDropDownMenu.kt:43)");
            }
            String str3 = str.length() > 0 ? str : null;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = str3;
            androidx.compose.ui.e eVarL = androidx.compose.material3.c.l(cVar, eVar, androidx.compose.material3.b.b.b(), false, 2, (Object) null);
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h1
                    public final Object invoke(Object obj) {
                        return CheckInDropDownMenuKt.DropdownMenu$lambda$0$1$0((String) obj);
                    }
                };
                mVar.G(objN);
            }
            CheckInTextFieldKt.CheckInTextField(str4, (Function1) objN, eVarL, str2, false, null, null, true, v1.v.e(-2048934425, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInDropDownMenuKt.DropdownMenu$lambda$0$2(z, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), null, false, null, null, mVar, 113246256, 0, 7792);
            cVar.d(z, function0, androidx.compose.foundation.h.d(androidx.compose.ui.e.a, androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), (androidx.compose.foundation.w2) null, false, (androidx.compose.ui.graphics.x1) null, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, v1.v.e(-311602722, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInDropDownMenuKt.DropdownMenu$lambda$0$3(list, function1, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 384, (androidx.compose.material3.c.a << 3) | 6 | ((i2 << 3) & 112), 1016);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownMenu$lambda$0$1$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownMenu$lambda$0$2(boolean z, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2048934425, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.DropdownMenu.<anonymous>.<anonymous> (CheckInDropDownMenu.kt:50)");
            }
            CustomDropDownTrailingIcon(z, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownMenu$lambda$0$3(List list, final Function1 function1, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        n1.m mVar2 = mVar;
        Intrinsics.checkNotNullParameter(f0Var, "$this$ExposedDropdownMenu");
        if (mVar2.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-311602722, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.DropdownMenu.<anonymous>.<anonymous> (CheckInDropDownMenu.kt:59)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final String str = (String) it.next();
                v1.b bVarE = v1.v.e(-108004514, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.c1
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInDropDownMenuKt.DropdownMenu$lambda$0$3$0$0(str, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVar2, 54);
                boolean zChanged = mVar2.changed(function1) | mVar2.changed(str);
                Object objN = mVar2.N();
                if (zChanged || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.d1
                        public final Object invoke() {
                            return CheckInDropDownMenuKt.DropdownMenu$lambda$0$3$0$1$0(function1, str);
                        }
                    };
                    mVar2.G(objN);
                }
                i1.o.e(bVarE, (Function0) objN, (androidx.compose.ui.e) null, (Function2) null, (Function2) null, false, (i1.g8) null, (androidx.compose.foundation.layout.s2) null, (f0.m) null, mVar2, 6, 508);
                mVar2 = mVar;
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
    public static final Unit DropdownMenu$lambda$0$3$0$0(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-108004514, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.DropdownMenu.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckInDropDownMenu.kt:62)");
            }
            jg.j(str, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface_variant, mVar, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().c(), mVar, 0, 0, 131066);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownMenu$lambda$0$3$0$1$0(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownMenu$lambda$1(androidx.compose.ui.e eVar, String str, String str2, List list, boolean z, Function1 function1, Function0 function0, Function1 function2, int i, int i2, n1.m mVar, int i3) {
        DropdownMenu(eVar, str, str2, list, z, function1, function0, function2, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void DropdownMenuPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1740796251);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1740796251, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.DropdownMenuPreview (CheckInDropDownMenu.kt:98)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInDropDownMenuKt.INSTANCE.getLambda$1779024828$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInDropDownMenuKt.DropdownMenuPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownMenuPreview$lambda$0(int i, n1.m mVar, int i2) {
        DropdownMenuPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
