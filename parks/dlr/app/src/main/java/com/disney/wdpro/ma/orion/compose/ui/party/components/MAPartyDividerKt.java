package com.disney.wdpro.ma.orion.compose.ui.party.components;

import androidx.compose.foundation.layout.p2;
import c1.h1;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "MAPartyDivider", "(Landroidx/compose/ui/e;Ln1/m;II)V", "MAPartyDividerPreview", "(Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPartyDivider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPartyDivider.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/components/MAPartyDividerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,32:1\n113#2:33\n113#2:34\n*S KotlinDebug\n*F\n+ 1 MAPartyDivider.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/components/MAPartyDividerKt\n*L\n21#1:33\n29#1:34\n*E\n"})
public final class MAPartyDividerKt {
    public static final void MAPartyDivider(@Nullable final androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        n1.m mVarA = mVar.A(-133770201);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if (mVarA.e((i3 & 3) != 2, i3 & 1)) {
            if (i4 != 0) {
                eVar = androidx.compose.ui.e.a;
            }
            androidx.compose.ui.e eVar2 = eVar;
            if (n1.w.P()) {
                n1.w.Y(-133770201, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyDivider (MAPartyDivider.kt:16)");
            }
            h1.b(eVar2, MAHyperionColors.INSTANCE.getCoolGrey().getColor300-0d7_KjU(), x3.h.h(1), 0.0f, mVarA, (i3 & 14) | 384, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar = eVar2;
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.u
                public final Object invoke(Object obj, Object obj2) {
                    return MAPartyDividerKt.MAPartyDivider$lambda$0(eVar, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyDivider$lambda$0(androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        MAPartyDivider(eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MAPartyDividerPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-895107630);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-895107630, i, -1, "com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyDividerPreview (MAPartyDivider.kt:26)");
            }
            float f = 16;
            MAPartyDivider(p2.r(androidx.compose.ui.e.a, x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null), mVarA, 6, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.v
                public final Object invoke(Object obj, Object obj2) {
                    return MAPartyDividerKt.MAPartyDividerPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyDividerPreview$lambda$0(int i, n1.m mVar, int i2) {
        MAPartyDividerPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
