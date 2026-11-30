package com.disney.wdpro.ma.orion.compose.ui.confirm;

import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.e;
import com.disney.wdpro.ma.orion.compose.ui.common.model.OrionLabelWithValue;
import com.disney.wdpro.ma.orion.compose.ui.confirm.ComposableSingletons$MAContactInfoSectionComposeKt;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$MAContactInfoSectionComposeKt {

    @NotNull
    public static final ComposableSingletons$MAContactInfoSectionComposeKt INSTANCE = new ComposableSingletons$MAContactInfoSectionComposeKt();

    @NotNull
    private static Function2<m, Integer, Unit> lambda$1417819907 = v.c(1417819907, false, new Function2() { // from class: rz.a
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MAContactInfoSectionComposeKt.lambda_1417819907$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1417819907$lambda$0(m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1417819907, i, -1, "com.disney.wdpro.ma.orion.compose.ui.confirm.ComposableSingletons$MAContactInfoSectionComposeKt.lambda$1417819907.<anonymous> (MAContactInfoSectionCompose.kt:67)");
            }
            MAContactInfoSectionComposeKt.MAContactInfoSectionCompose(i3.h(e.a, 0.0f, 1, (Object) null), new MAContactInfoSectionModel(new OrionLabelWithValue(new TextWithAccessibility("Email", "Email"), "test@abc.com")), mVar, 6, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function2<m, Integer, Unit> getLambda$1417819907$orion_compose_ui_release() {
        return lambda$1417819907;
    }
}
