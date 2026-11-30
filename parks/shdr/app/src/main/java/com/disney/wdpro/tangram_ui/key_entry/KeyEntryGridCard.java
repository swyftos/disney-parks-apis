package com.disney.wdpro.tangram_ui.key_entry;

import android.content.Context;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.tangram.BaseTangramEngine;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.card.grid.GridCard;
import com.disney.wdpro.tangram.structure.card.grid.GridStyle;
import com.disney.wdpro.tangram.vlayout.LayoutHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/tangram_ui/key_entry/KeyEntryGridCard;", "Lcom/disney/wdpro/tangram/structure/card/grid/GridCard;", "mColumn", "", "<init>", "(I)V", "parseStyle", "", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "convertLayoutHelper", "Lcom/disney/wdpro/tangram/vlayout/LayoutHelper;", "oldHelper", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class KeyEntryGridCard extends GridCard {
    private final int mColumn;

    public KeyEntryGridCard() {
        this(0, 1, null);
    }

    public KeyEntryGridCard(int i) {
        super(i);
        this.mColumn = i;
    }

    public /* synthetic */ KeyEntryGridCard(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 5 : i);
    }

    @Override // com.disney.wdpro.tangram.structure.card.grid.GridCard, com.disney.wdpro.tangram.dataparser.concrete.Card
    public LayoutHelper convertLayoutHelper(LayoutHelper oldHelper) {
        Context context;
        int[] margin;
        int[] margin2;
        LayoutHelper layoutHelperConvertLayoutHelper = super.convertLayoutHelper(oldHelper);
        getGridHelper().setAutoExpand(getMCells().size() < this.mColumn);
        BaseTangramEngine<?, ?> engine = getEngine();
        if (engine != null && (context = engine.getContext()) != null) {
            Style style = getStyle();
            if (style != null && (margin2 = style.getMargin()) != null) {
                margin2[0] = DensityUtils.INSTANCE.dipToPx(context, 12.0f);
            }
            Style style2 = getStyle();
            if (style2 != null && (margin = style2.getMargin()) != null) {
                margin[2] = DensityUtils.INSTANCE.dipToPx(context, 12.0f);
            }
        }
        return layoutHelperConvertLayoutHelper;
    }

    @Override // com.disney.wdpro.tangram.structure.card.grid.GridCard, com.disney.wdpro.tangram.dataparser.concrete.Card
    protected void parseStyle(SimpleStyle simpleStyle) {
        Context context;
        super.parseStyle(simpleStyle);
        BaseTangramEngine<?, ?> engine = getEngine();
        if (engine == null || (context = engine.getContext()) == null) {
            return;
        }
        Style style = getStyle();
        GridStyle gridStyle = style instanceof GridStyle ? (GridStyle) style : null;
        if (gridStyle != null) {
            gridStyle.setVGap(DensityUtils.INSTANCE.dipToPx(context, 8.0f));
        }
        Style style2 = getStyle();
        GridStyle gridStyle2 = style2 instanceof GridStyle ? (GridStyle) style2 : null;
        if (gridStyle2 != null) {
            gridStyle2.setHGap(0);
        }
    }
}
