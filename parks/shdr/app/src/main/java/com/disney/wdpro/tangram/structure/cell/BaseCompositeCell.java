package com.disney.wdpro.tangram.structure.cell;

import android.view.View;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.StructuralCell;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 \"*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u0004:\u0001\"B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0013\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00028\u0000¢\u0006\u0002\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\bH&¢\u0006\u0002\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\bH&¢\u0006\u0002\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u001cH\u0016¢\u0006\u0002\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00020 H\u0016¢\u0006\u0002\u0010!R \u0010\u0007\u001a\u00020\bX\u0084.¢\u0006\u0014\n\u0000\u0012\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006#"}, d2 = {"Lcom/disney/wdpro/tangram/structure/cell/BaseCompositeCell;", "T", "Landroid/view/View;", "Lcom/disney/wdpro/tangram/structure/StructuralCell;", "Lcom/disney/wdpro/tangram/structure/cell/CardAgency;", "<init>", "()V", "wrapperCardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "getWrapperCardData$annotations", "getWrapperCardData", "()Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "setWrapperCardData", "(Lcom/disney/wdpro/tangram/config/model/SegmentBean;)V", "initCompositeCell", "", "cardData", "parseStyleBySelf", "", "initView", "view", "(Landroid/view/View;)V", "initHeader", "wrapperView", "(Landroid/view/View;Lcom/disney/wdpro/tangram/config/model/SegmentBean;)V", "initWrapperView", "parseCellViewStyle", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "(Landroid/view/View;Lcom/disney/wdpro/tangram/config/model/SimpleStyle;)V", "parseCellViewData", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "(Landroid/view/View;Lcom/disney/wdpro/tangram/config/model/BaseData;)V", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseCompositeCell<T extends View> extends StructuralCell<T> implements CardAgency {
    public static final String SUFFIX_KEY = "_T_CELL_COMPOSITE";
    protected SegmentBean wrapperCardData;

    protected static /* synthetic */ void getWrapperCardData$annotations() {
    }

    public Style getCardStyle() {
        return CardAgency.DefaultImpls.getCardStyle(this);
    }

    protected final SegmentBean getWrapperCardData() {
        SegmentBean segmentBean = this.wrapperCardData;
        if (segmentBean != null) {
            return segmentBean;
        }
        Intrinsics.throwUninitializedPropertyAccessException("wrapperCardData");
        return null;
    }

    public void initCompositeCell(SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        setWrapperCardData(cardData);
    }

    public abstract void initHeader(T wrapperView, SegmentBean cardData);

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public final void initView(T view) {
        Intrinsics.checkNotNullParameter(view, "view");
        initHeader(view, getWrapperCardData());
        initWrapperView(view, getWrapperCardData());
    }

    public abstract void initWrapperView(T wrapperView, SegmentBean cardData);

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewData(T view, BaseData baseData) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(baseData, "baseData");
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewStyle(T view, SimpleStyle simpleStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(simpleStyle, "simpleStyle");
    }

    @Override // com.disney.wdpro.tangram.structure.BaseCell
    public boolean parseStyleBySelf() {
        return false;
    }

    protected final void setWrapperCardData(SegmentBean segmentBean) {
        Intrinsics.checkNotNullParameter(segmentBean, "<set-?>");
        this.wrapperCardData = segmentBean;
    }
}
