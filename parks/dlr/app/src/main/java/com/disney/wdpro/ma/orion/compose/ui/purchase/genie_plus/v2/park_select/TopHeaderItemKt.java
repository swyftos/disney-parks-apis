package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select;

import androidx.compose.foundation.layout.p2;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import j3.g3;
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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "padding", "Lj3/g3;", ComposeSessionReplayConstants.CSS.STYLE, "", "TopHeaderItem", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;Lj3/g3;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTopHeaderItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopHeaderItem.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/TopHeaderItemKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,45:1\n113#2:46\n113#2:47\n*S KotlinDebug\n*F\n+ 1 TopHeaderItem.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/TopHeaderItemKt\n*L\n30#1:46\n31#1:47\n*E\n"})
public final class TopHeaderItemKt {
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:56:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:59:0x0109  */
    /* JADX WARN: Code duplicated, block: B:62:0x0110  */
    /* JADX WARN: Code duplicated, block: B:65:0x011d  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public static final void TopHeaderItem(@NotNull final TextWithAccessibility textWithAccessibility, @Nullable MAPadding mAPadding, @Nullable g3 g3Var, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        g3 g3Var2;
        boolean z;
        n1.m mVar2;
        final g3 g3Var3;
        final MAPadding mAPadding2;
        w3 w3VarC;
        g3 g3Var4;
        androidx.compose.ui.e eVarO;
        g3 g3Var5;
        MAPadding mAPadding3 = mAPadding;
        Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        n1.m mVarA = mVar.A(-687767065);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(textWithAccessibility) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? mVarA.changed(mAPadding3) : mVarA.P(mAPadding3) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                g3Var2 = g3Var;
                i3 |= mVarA.changed(g3Var2) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i4 != 0) {
                    mAPadding3 = null;
                }
                if (i5 != 0) {
                    g3Var4 = null;
                } else {
                    g3Var4 = g3Var2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-687767065, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.TopHeaderItem (TopHeaderItem.kt:19)");
                }
                if (mAPadding3 != null) {
                    eVarO = p2.q(androidx.compose.ui.e.a, mAPadding3.getStart-D9Ej5fM(), mAPadding3.getTop-D9Ej5fM(), mAPadding3.getEnd-D9Ej5fM(), mAPadding3.getBottom-D9Ej5fM());
                } else {
                    eVarO = p2.o(androidx.compose.ui.e.a, x3.h.h(16), x3.h.h(20));
                }
                androidx.compose.ui.e eVar = eVarO;
                String text = textWithAccessibility.getText();
                if (g3Var4 == null) {
                    g3Var5 = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 20, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 30, 8, (Object) null);
                } else {
                    g3Var5 = g3Var4;
                }
                mVar2 = mVarA;
                oa.l(text, eVar, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var5, mVar2, 0, 0, 65532);
                if (n1.w.P()) {
                    n1.w.X();
                }
                g3Var3 = g3Var4;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                g3Var3 = g3Var2;
            }
            mAPadding2 = mAPadding3;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.w
                    public final Object invoke(Object obj, Object obj2) {
                        return TopHeaderItemKt.TopHeaderItem$lambda$0(textWithAccessibility, mAPadding2, g3Var3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        g3Var2 = g3Var;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i4 != 0) {
                mAPadding3 = null;
            }
            if (i5 != 0) {
                g3Var4 = null;
            } else {
                g3Var4 = g3Var2;
            }
            if (n1.w.P()) {
                n1.w.Y(-687767065, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.TopHeaderItem (TopHeaderItem.kt:19)");
            }
            if (mAPadding3 != null) {
                eVarO = p2.q(androidx.compose.ui.e.a, mAPadding3.getStart-D9Ej5fM(), mAPadding3.getTop-D9Ej5fM(), mAPadding3.getEnd-D9Ej5fM(), mAPadding3.getBottom-D9Ej5fM());
            } else {
                eVarO = p2.o(androidx.compose.ui.e.a, x3.h.h(16), x3.h.h(20));
            }
            androidx.compose.ui.e eVar2 = eVarO;
            String text2 = textWithAccessibility.getText();
            if (g3Var4 == null) {
                g3Var5 = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 20, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 30, 8, (Object) null);
            } else {
                g3Var5 = g3Var4;
            }
            mVar2 = mVarA;
            oa.l(text2, eVar2, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var5, mVar2, 0, 0, 65532);
            if (n1.w.P()) {
                n1.w.X();
            }
            g3Var3 = g3Var4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            g3Var3 = g3Var2;
        }
        mAPadding2 = mAPadding3;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.w
                public final Object invoke(Object obj, Object obj2) {
                    return TopHeaderItemKt.TopHeaderItem$lambda$0(textWithAccessibility, mAPadding2, g3Var3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopHeaderItem$lambda$0(TextWithAccessibility textWithAccessibility, MAPadding mAPadding, g3 g3Var, int i, int i2, n1.m mVar, int i3) {
        TopHeaderItem(textWithAccessibility, mAPadding, g3Var, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
