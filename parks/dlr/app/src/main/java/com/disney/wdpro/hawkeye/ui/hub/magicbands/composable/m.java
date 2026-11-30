package com.disney.wdpro.hawkeye.ui.hub.magicbands.composable;

import com.disney.wdpro.dine.mvvm.common.adapter.DineAdapterConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a;", "data", "", "b", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a;Ln1/m;II)V", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class m {
    public static final void b(@Nullable final androidx.compose.ui.e eVar, @Nullable final com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a aVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        n1.m mVarA = mVar.A(40322498);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(aVar) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                eVar = androidx.compose.ui.e.a;
            }
            androidx.compose.ui.e eVar3 = eVar;
            if (n1.w.P()) {
                n1.w.Y(40322498, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeMagicBandPlusListComposable (HawkeyeMagicBandPlusListComposable.kt:13)");
            }
            if (aVar instanceof com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListEmptyState) {
                mVarA.s(95220703);
                int i5 = i3;
                eVar2 = eVar3;
                q.d(eVar2, (com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListEmptyState) aVar, 0L, mVarA, i5 & 126, 4);
                mVarA.q();
            } else {
                int i6 = i3;
                eVar2 = eVar3;
                if (aVar instanceof com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListError) {
                    mVarA.s(-1343027448);
                    t.c((com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListError) aVar, eVar2, 0L, mVarA, ((i6 >> 3) & 14) | ((i6 << 3) & DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE), 4);
                    eVar2 = eVar2;
                    mVarA.q();
                } else if (aVar instanceof com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListWithProducts) {
                    mVarA.s(95227105);
                    f0.l(eVar2, (com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListWithProducts) aVar, 0L, mVarA, i6 & 126, 4);
                    mVarA.q();
                } else {
                    if (aVar != null) {
                        mVarA.s(95219223);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(-1342848671);
                    mVarA.q();
                }
            }
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar = eVar2;
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.l
                public final Object invoke(Object obj, Object obj2) {
                    return m.c(eVar, aVar, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(androidx.compose.ui.e eVar, com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a aVar, int i, int i2, n1.m mVar, int i3) {
        b(eVar, aVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
