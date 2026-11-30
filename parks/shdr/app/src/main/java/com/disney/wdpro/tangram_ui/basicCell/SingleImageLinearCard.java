package com.disney.wdpro.tangram_ui.basicCell;

import com.disney.wdpro.tangram.BaseTangramEngine;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.structure.card.LinearCard;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram.vlayout.LayoutHelper;
import com.google.gson.JsonElement;
import java.util.Iterator;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000bH\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/tangram_ui/basicCell/SingleImageLinearCard;", "Lcom/disney/wdpro/tangram/structure/card/LinearCard;", "<init>", "()V", "defaultDivideHeight", "", "getDefaultDivideHeight", "()I", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "parseStyle", "", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "convertLayoutHelper", "Lcom/disney/wdpro/tangram/vlayout/LayoutHelper;", "oldHelper", "onRemoved", "SingleImageCardStyle", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SingleImageLinearCard extends LinearCard {
    private final int defaultDivideHeight = Style.INSTANCE.dp2px(TangramUtils.DEFAULT_ZERO_MARGIN);
    private final CoroutineScope coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/tangram_ui/basicCell/SingleImageLinearCard$SingleImageCardStyle;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "<init>", "()V", "defaultMarginBottom", "", "getDefaultMarginBottom", "()D", "defaultMarginRight", "getDefaultMarginRight", "defaultMarginTop", "getDefaultMarginTop", "defaultMarginLeft", "getDefaultMarginLeft", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SingleImageCardStyle extends Style {
        private final double defaultMarginBottom = 14.0d;
        private final double defaultMarginLeft;
        private final double defaultMarginRight;
        private final double defaultMarginTop;

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginBottom() {
            return this.defaultMarginBottom;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginLeft() {
            return this.defaultMarginLeft;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginRight() {
            return this.defaultMarginRight;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginTop() {
            return this.defaultMarginTop;
        }
    }

    @Override // com.disney.wdpro.tangram.structure.card.LinearCard, com.disney.wdpro.tangram.dataparser.concrete.Card
    public LayoutHelper convertLayoutHelper(LayoutHelper oldHelper) {
        Iterator<T> it = getMCells().iterator();
        while (it.hasNext()) {
            BaseCell baseCell = (BaseCell) it.next();
            JsonElement customDataJsonElement = baseCell.getBaseData().getCustomDataJsonElement();
            if ((customDataJsonElement != null ? customDataJsonElement.getAsJsonObject() : null) == null) {
                BaseTangramEngine<?, ?> engine = baseCell.getEngine();
                BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new SingleImageLinearCard$convertLayoutHelper$1$1(baseCell, engine != null ? engine.getContext() : null, null), 3, null);
            }
        }
        return super.convertLayoutHelper(oldHelper);
    }

    @Override // com.disney.wdpro.tangram.structure.card.LinearCard
    public int getDefaultDivideHeight() {
        return this.defaultDivideHeight;
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card, com.disney.wdpro.tangram.dataparser.concrete.ComponentLifecycle
    protected void onRemoved() {
        super.onRemoved();
        CoroutineScopeKt.cancel$default(this.coroutineScope, null, 1, null);
    }

    @Override // com.disney.wdpro.tangram.structure.card.LinearCard, com.disney.wdpro.tangram.dataparser.concrete.Card
    protected void parseStyle(SimpleStyle simpleStyle) {
        SingleImageCardStyle singleImageCardStyle = new SingleImageCardStyle();
        singleImageCardStyle.parseWith(simpleStyle);
        setStyle(singleImageCardStyle);
    }
}
