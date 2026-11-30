package com.disney.wdpro.ma.orion.compose.ui.experiences.modify;

import androidx.compose.ui.graphics.k0;
import c1.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "OrionModifyExperienceDividerComposable", "(Landroidx/compose/ui/e;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionModifyExperienceDividerComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionModifyExperienceDividerComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionModifyExperienceDividerComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,18:1\n113#2:19\n*S KotlinDebug\n*F\n+ 1 OrionModifyExperienceDividerComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionModifyExperienceDividerComposableKt\n*L\n16#1:19\n*E\n"})
public final class OrionModifyExperienceDividerComposableKt {
    public static final void OrionModifyExperienceDividerComposable(@Nullable final androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        n1.m mVarA = mVar.A(-2111965318);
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
                n1.w.Y(-2111965318, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionModifyExperienceDividerComposable (OrionModifyExperienceDividerComposable.kt:11)");
            }
            h1.b(eVar2, k0.d(4293718516L), x3.h.h(8), 0.0f, mVarA, (i3 & 14) | 432, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar = eVar2;
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.b0
                public final Object invoke(Object obj, Object obj2) {
                    return OrionModifyExperienceDividerComposableKt.OrionModifyExperienceDividerComposable$lambda$0(eVar, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionModifyExperienceDividerComposable$lambda$0(androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        OrionModifyExperienceDividerComposable(eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
