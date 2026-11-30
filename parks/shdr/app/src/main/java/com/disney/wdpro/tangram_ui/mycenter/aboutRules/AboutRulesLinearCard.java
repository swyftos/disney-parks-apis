package com.disney.wdpro.tangram_ui.mycenter.aboutRules;

import android.content.Context;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.tangram.BaseTangramEngine;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.structure.card.LinearCard;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/tangram_ui/mycenter/aboutRules/AboutRulesLinearCard;", "Lcom/disney/wdpro/tangram/structure/card/LinearCard;", "<init>", "()V", "parseStyle", "", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AboutRulesLinearCard extends LinearCard {
    @Override // com.disney.wdpro.tangram.structure.card.LinearCard, com.disney.wdpro.tangram.dataparser.concrete.Card
    protected void parseStyle(SimpleStyle simpleStyle) {
        SimpleStyle.StyleBean styleBean;
        SimpleStyle.Layout layout;
        SimpleStyle.MarginWrap margin;
        SimpleStyle.Margin section;
        if (simpleStyle != null && (styleBean = simpleStyle.getStyleBean()) != null && (layout = styleBean.getLayout()) != null && (margin = layout.getMargin()) != null && (section = margin.getSection()) != null) {
            DensityUtils densityUtils = DensityUtils.INSTANCE;
            BaseTangramEngine<?, ?> engine = getEngine();
            Context context = engine != null ? engine.getContext() : null;
            Intrinsics.checkNotNull(context);
            section.setTop(Integer.valueOf(densityUtils.dipToPx(context, -5.0f)));
        }
        super.parseStyle(simpleStyle);
    }
}
