package com.disney.wdpro.tangram_ui.mycenter;

import android.content.Context;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.tangram.BaseTangramEngine;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.card.LinearCard;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram.vlayout.LayoutHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterLinearCard;", "Lcom/disney/wdpro/tangram/structure/card/LinearCard;", "<init>", "()V", "convertLayoutHelper", "Lcom/disney/wdpro/tangram/vlayout/LayoutHelper;", "oldHelper", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyCenterLinearCard extends LinearCard {
    @Override // com.disney.wdpro.tangram.structure.card.LinearCard, com.disney.wdpro.tangram.dataparser.concrete.Card
    public LayoutHelper convertLayoutHelper(LayoutHelper oldHelper) {
        int[] margin;
        float f = !TangramUtils.INSTANCE.isHeaderCell(getMCells().get(0).getBaseData().getStringType()) ? 5.0f : -1.0f;
        Style style = getStyle();
        if (style != null && (margin = style.getMargin()) != null) {
            DensityUtils densityUtils = DensityUtils.INSTANCE;
            BaseTangramEngine<?, ?> engine = getEngine();
            Context context = engine != null ? engine.getContext() : null;
            Intrinsics.checkNotNull(context);
            margin[1] = densityUtils.dipToPx(context, f);
        }
        return super.convertLayoutHelper(oldHelper);
    }
}
