package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.model.ParkSelectItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$Header;", "item", "", "HeaderItem", "(Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$Header;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeaderItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeaderItem.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/HeaderItemKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,35:1\n113#2:36\n*S KotlinDebug\n*F\n+ 1 HeaderItem.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/HeaderItemKt\n*L\n31#1:36\n*E\n"})
public final class HeaderItemKt {
    public static final void HeaderItem(@NotNull final ParkSelectItem.Header header, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(header, "item");
        n1.m mVarA = mVar.A(-1903740906);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(header) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1903740906, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.HeaderItem (HeaderItem.kt:17)");
            }
            mVar2 = mVarA;
            oa.l(header.getText().getText(), i3.h(p2.o(androidx.compose.foundation.h.d(androidx.compose.ui.e.a, k0.d(4293982461L), (x1) null, 2, (Object) null), x3.h.h(16), x3.h.h(10)), 0.0f, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, x3.w.g(-0.011d), (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.BLACK_900, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVar2, 0, 0, 65404);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.h
                public final Object invoke(Object obj, Object obj2) {
                    return HeaderItemKt.HeaderItem$lambda$0(header, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeaderItem$lambda$0(ParkSelectItem.Header header, int i, n1.m mVar, int i2) {
        HeaderItem(header, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
