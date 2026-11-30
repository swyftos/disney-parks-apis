package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select;

import androidx.compose.foundation.layout.p2;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "LegalDisclaimerItem", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLegalDisclaimerItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegalDisclaimerItem.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/LegalDisclaimerItemKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,26:1\n113#2:27\n*S KotlinDebug\n*F\n+ 1 LegalDisclaimerItem.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/LegalDisclaimerItemKt\n*L\n23#1:27\n*E\n"})
public final class LegalDisclaimerItemKt {
    public static final void LegalDisclaimerItem(@NotNull final TextWithAccessibility textWithAccessibility, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        n1.m mVarA = mVar.A(1900396364);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(textWithAccessibility) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1900396364, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.LegalDisclaimerItem (LegalDisclaimerItem.kt:13)");
            }
            mVar2 = mVarA;
            float f = 16;
            oa.l(textWithAccessibility.getText(), p2.q(androidx.compose.ui.e.a, x3.h.h(f), x3.h.h(25), x3.h.h(f), x3.h.h(15)), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getCoolGrey().getColor800-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar2, 0, 0, 65532);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.i
                public final Object invoke(Object obj, Object obj2) {
                    return LegalDisclaimerItemKt.LegalDisclaimerItem$lambda$0(textWithAccessibility, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LegalDisclaimerItem$lambda$0(TextWithAccessibility textWithAccessibility, int i, n1.m mVar, int i2) {
        LegalDisclaimerItem(textWithAccessibility, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
