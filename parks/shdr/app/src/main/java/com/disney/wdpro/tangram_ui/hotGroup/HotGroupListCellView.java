package com.disney.wdpro.tangram_ui.hotGroup;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.RouteData;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.support.ClickEventsSupport;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import com.disney.wdpro.tangram_ui.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J*\u0010\u001a\u001a\u00020\u00192\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!R\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/tangram_ui/hotGroup/HotGroupListCellView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "hotGroupListCellBg", "Landroid/widget/ImageView;", "getHotGroupListCellBg", "()Landroid/widget/ImageView;", "setHotGroupListCellBg", "(Landroid/widget/ImageView;)V", "hotGroupRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "getHotGroupRecycleView", "()Landroidx/recyclerview/widget/RecyclerView;", "setHotGroupRecycleView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "hotGroupRecycleAdapter", "Lcom/disney/wdpro/tangram_ui/hotGroup/HotGroupListCellAdapter;", "init", "", "setModels", "models", "", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "serviceManager", "Lcom/disney/wdpro/tangram/core/service/ServiceManager;", "router", "Lcom/disney/wdpro/tangram/config/model/RouteData;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HotGroupListCellView extends FrameLayout {
    public ImageView hotGroupListCellBg;
    private HotGroupListCellAdapter hotGroupRecycleAdapter;
    public RecyclerView hotGroupRecycleView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HotGroupListCellView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HotGroupListCellView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotGroupListCellView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    public /* synthetic */ HotGroupListCellView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void init(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_hot_group_list_cell, this);
        setHotGroupRecycleView((RecyclerView) viewInflate.findViewById(R.id.hotGroupRecycleView));
        setHotGroupListCellBg((ImageView) viewInflate.findViewById(R.id.hotGroupListCellBg));
    }

    public final ImageView getHotGroupListCellBg() {
        ImageView imageView = this.hotGroupListCellBg;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hotGroupListCellBg");
        return null;
    }

    public final RecyclerView getHotGroupRecycleView() {
        RecyclerView recyclerView = this.hotGroupRecycleView;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hotGroupRecycleView");
        return null;
    }

    public final void setHotGroupListCellBg(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.hotGroupListCellBg = imageView;
    }

    public final void setHotGroupRecycleView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.hotGroupRecycleView = recyclerView;
    }

    public final void setModels(List<BaseData> models, final ServiceManager serviceManager, final RouteData router) {
        HotGroupListCellAdapter hotGroupListCellAdapter = new HotGroupListCellAdapter();
        this.hotGroupRecycleAdapter = hotGroupListCellAdapter;
        hotGroupListCellAdapter.setModels(models);
        HotGroupListCellAdapter hotGroupListCellAdapter2 = this.hotGroupRecycleAdapter;
        if (hotGroupListCellAdapter2 != null) {
            hotGroupListCellAdapter2.setOnItemClickListener(new HotGroupListCellAdapter.HotGroupListItemClickListener() { // from class: com.disney.wdpro.tangram_ui.hotGroup.HotGroupListCellView.setModels.1
                @Override // com.disney.wdpro.tangram_ui.hotGroup.HotGroupListCellAdapter.HotGroupListItemClickListener
                public void itemOnClick(int position, BaseData baseData) {
                    if (baseData != null) {
                        baseData.setRouter(router);
                    }
                    ServiceManager serviceManager2 = serviceManager;
                    TrackEventsSupport trackEventsSupport = serviceManager2 != null ? (TrackEventsSupport) serviceManager2.getService(TrackEventsSupport.class) : null;
                    ServiceManager serviceManager3 = serviceManager;
                    ClickEventsSupport clickEventsSupport = serviceManager3 != null ? (ClickEventsSupport) serviceManager3.getService(ClickEventsSupport.class) : null;
                    if (trackEventsSupport != null) {
                        trackEventsSupport.onTracking(ViewGroupKt.get(this.getHotGroupRecycleView(), position), baseData, TrackEventsSupport.TrackType.ACTION);
                    }
                    if (clickEventsSupport != null) {
                        clickEventsSupport.onClicking(ViewGroupKt.get(this.getHotGroupRecycleView(), position), baseData, R.id.hotGroupRecycleView);
                    }
                }
            });
        }
        getHotGroupRecycleView().setAdapter(this.hotGroupRecycleAdapter);
    }
}
