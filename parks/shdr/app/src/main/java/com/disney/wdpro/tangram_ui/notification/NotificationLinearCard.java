package com.disney.wdpro.tangram_ui.notification;

import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.card.LinearCard;
import com.disney.wdpro.tangram.vlayout.LayoutHelper;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/tangram_ui/notification/NotificationLinearCard;", "Lcom/disney/wdpro/tangram/structure/card/LinearCard;", "<init>", "()V", "defaultDivideHeight", "", "getDefaultDivideHeight", "()I", "convertLayoutHelper", "Lcom/disney/wdpro/tangram/vlayout/LayoutHelper;", "oldHelper", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotificationLinearCard extends LinearCard {
    private final int defaultDivideHeight;

    @Override // com.disney.wdpro.tangram.structure.card.LinearCard, com.disney.wdpro.tangram.dataparser.concrete.Card
    public LayoutHelper convertLayoutHelper(LayoutHelper oldHelper) {
        int[] margin;
        int[] margin2;
        int[] margin3;
        int[] margin4;
        Style style = getStyle();
        if (style != null && (margin4 = style.getMargin()) != null) {
            margin4[0] = getDefaultDivideHeight();
        }
        Style style2 = getStyle();
        if (style2 != null && (margin3 = style2.getMargin()) != null) {
            margin3[1] = getDefaultDivideHeight();
        }
        Style style3 = getStyle();
        if (style3 != null && (margin2 = style3.getMargin()) != null) {
            margin2[2] = getDefaultDivideHeight();
        }
        Style style4 = getStyle();
        if (style4 != null && (margin = style4.getMargin()) != null) {
            margin[3] = getDefaultDivideHeight();
        }
        return super.convertLayoutHelper(oldHelper);
    }

    @Override // com.disney.wdpro.tangram.structure.card.LinearCard
    public int getDefaultDivideHeight() {
        return this.defaultDivideHeight;
    }
}
