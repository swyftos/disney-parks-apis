package com.disney.wdpro.photopasslib.common.ui;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.common.ui.SheetDragHandleKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassColorsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.h;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a'\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lx3/h;", "width", "height", "", "SheetDragHandle-73KfpEQ", "(Landroidx/compose/ui/e;FFLn1/m;I)V", "SheetDragHandle", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSheetDragHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SheetDragHandle.kt\ncom/disney/wdpro/photopasslib/common/ui/SheetDragHandleKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,32:1\n70#2:33\n67#2,9:34\n77#2:73\n80#3,6:43\n87#3,3:58\n90#3,2:67\n94#3:72\n391#4,9:49\n400#4,3:69\n4360#5,6:61\n*S KotlinDebug\n*F\n+ 1 SheetDragHandle.kt\ncom/disney/wdpro/photopasslib/common/ui/SheetDragHandleKt\n*L\n21#1:33\n21#1:34,9\n21#1:73\n21#1:43,6\n21#1:58,3\n21#1:67,2\n21#1:72\n21#1:49,9\n21#1:69,3\n21#1:61,6\n*E\n"})
public final class SheetDragHandleKt {
    /* JADX INFO: renamed from: SheetDragHandle-73KfpEQ, reason: not valid java name */
    public static final void m47SheetDragHandle73KfpEQ(@NotNull final e eVar, final float f, final float f2, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(eVar, "modifier");
        m mVarA = mVar.A(-1078483633);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.u(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.u(f2) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (w.P()) {
                w.Y(-1078483633, i2, -1, "com.disney.wdpro.photopasslib.common.ui.SheetDragHandle (SheetDragHandle.kt:19)");
            }
            b2.e.a aVar = b2.e.a;
            d0 d0VarI = q.i(aVar.o(), false);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVar);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            l3.a(androidx.compose.foundation.h.c(androidx.compose.foundation.layout.w.a.h(i3.i(i3.w(e.a, f), f2), aVar.e()), PhotoPassColorsKt.getPhotoPass_DragHandlerColor(), o0.h.d(e3.e.a(R.dimen.pp_draggable_icon_corner_radius, mVarA, 0))), mVarA, 0);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: t40.a
                public final Object invoke(Object obj, Object obj2) {
                    return SheetDragHandleKt.SheetDragHandle_73KfpEQ$lambda$1(eVar, f, f2, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SheetDragHandle_73KfpEQ$lambda$1(e eVar, float f, float f2, int i, m mVar, int i2) {
        m47SheetDragHandle73KfpEQ(eVar, f, f2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
