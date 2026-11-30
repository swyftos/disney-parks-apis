package com.disney.wdpro.tangram.structure;

import android.graphics.Color;
import android.view.View;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.tangram.TangramEngine;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\rH\u0014J\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000H\u0017¢\u0006\u0002\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0014H'¢\u0006\u0002\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0018H'¢\u0006\u0002\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000H\u0017¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u001b\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000H\u0017¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000H\u0017¢\u0006\u0002\u0010\u000fJ\b\u0010\u001d\u001a\u00020\rH\u0014J\u0013\u0010\u001e\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u001f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0002\u0010\u000fJ\u001a\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020#H\u0007R\u001b\u0010\u0006\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006%"}, d2 = {"Lcom/disney/wdpro/tangram/structure/StructuralCell;", "V", "Landroid/view/View;", "Lcom/disney/wdpro/tangram/structure/BaseCell;", "<init>", "()V", "tangramEngine", "Lcom/disney/wdpro/tangram/TangramEngine;", "getTangramEngine", "()Lcom/disney/wdpro/tangram/TangramEngine;", "tangramEngine$delegate", "Lkotlin/Lazy;", "bindView", "", "view", "(Landroid/view/View;)V", "onAdded", "initView", "parseCellViewStyle", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "(Landroid/view/View;Lcom/disney/wdpro/tangram/config/model/SimpleStyle;)V", "parseCellViewData", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "(Landroid/view/View;Lcom/disney/wdpro/tangram/config/model/BaseData;)V", "onViewCreated", "beforeUnBindView", "unbindView", "onRemoved", "postBindView", "postUnBindView", "readerColor", "", "colorStr", "", MapController.DEFAULT_LAYER_TAG, "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StructuralCell<V extends View> extends BaseCell<V> {

    /* JADX INFO: renamed from: tangramEngine$delegate, reason: from kotlin metadata */
    private final Lazy tangramEngine;

    public StructuralCell() {
        super(null, 1, null);
        this.tangramEngine = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.tangram.structure.StructuralCell$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return StructuralCell.tangramEngine_delegate$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TangramEngine tangramEngine_delegate$lambda$0(StructuralCell structuralCell) {
        ServiceManager serviceManager = structuralCell.getServiceManager();
        Intrinsics.checkNotNull(serviceManager, "null cannot be cast to non-null type com.disney.wdpro.tangram.TangramEngine");
        return (TangramEngine) serviceManager;
    }

    public void beforeUnBindView(V view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.disney.wdpro.tangram.structure.BaseCell
    public final void bindView(V view) {
        Intrinsics.checkNotNullParameter(view, "view");
        initView(view);
        super.bindView(view);
        SimpleStyle simpleStyle = getBaseData().getSimpleStyle();
        if (simpleStyle != null) {
            parseCellViewStyle(view, simpleStyle);
        }
        parseCellViewData(view, getBaseData());
    }

    public final TangramEngine getTangramEngine() {
        return (TangramEngine) this.tangramEngine.getValue();
    }

    public void initView(V view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.ComponentLifecycle
    protected void onAdded() {
        super.onAdded();
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.ComponentLifecycle
    protected void onRemoved() {
        super.onRemoved();
    }

    public void onViewCreated(V view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public abstract void parseCellViewData(V view, BaseData baseData);

    public abstract void parseCellViewStyle(V view, SimpleStyle simpleStyle);

    @Override // com.disney.wdpro.tangram.structure.BaseCell
    public final void postBindView(V view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.postBindView(view);
        onViewCreated(view);
    }

    @Override // com.disney.wdpro.tangram.structure.BaseCell
    public final void postUnBindView(V view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.postUnBindView(view);
        beforeUnBindView(view);
    }

    public final int readerColor(String colorStr, String str) {
        Intrinsics.checkNotNullParameter(str, "default");
        Style.Companion companion = Style.INSTANCE;
        if (colorStr == null) {
            colorStr = str;
        }
        return companion.parseColor(colorStr, Color.parseColor(str));
    }

    @Override // com.disney.wdpro.tangram.structure.BaseCell
    public void unbindView(V view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.unbindView(view);
    }
}
