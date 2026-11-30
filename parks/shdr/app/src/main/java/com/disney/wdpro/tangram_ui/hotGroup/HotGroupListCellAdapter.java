package com.disney.wdpro.tangram_ui.hotGroup;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.glide.RoundedCornersTransformation;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0018\u0019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bJ\u001c\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010\u0014\u001a\u00020\r2\n\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/tangram_ui/hotGroup/HotGroupListCellAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/disney/wdpro/tangram_ui/hotGroup/HotGroupListCellAdapter$HotGroupListCellHolder;", "<init>", "()V", "imageRadius", "", "modelList", "", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "hotGroupListItemClickListener", "Lcom/disney/wdpro/tangram_ui/hotGroup/HotGroupListCellAdapter$HotGroupListItemClickListener;", "setModels", "", "models", "onCreateViewHolder", "viewGroup", "Landroid/view/ViewGroup;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "onBindViewHolder", "holder", "getItemCount", "setOnItemClickListener", "HotGroupListCellHolder", "HotGroupListItemClickListener", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HotGroupListCellAdapter extends RecyclerView.Adapter {
    private HotGroupListItemClickListener hotGroupListItemClickListener;
    private final double imageRadius = 15.0d;
    private List<BaseData> modelList;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/tangram_ui/hotGroup/HotGroupListCellAdapter$HotGroupListCellHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/disney/wdpro/tangram_ui/hotGroup/HotGroupListCellAdapter;Landroid/view/View;)V", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class HotGroupListCellHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ HotGroupListCellAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HotGroupListCellHolder(HotGroupListCellAdapter hotGroupListCellAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = hotGroupListCellAdapter;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/tangram_ui/hotGroup/HotGroupListCellAdapter$HotGroupListItemClickListener;", "", "itemOnClick", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface HotGroupListItemClickListener {
        void itemOnClick(int position, BaseData baseData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onBindViewHolder$lambda$2$lambda$0(HotGroupListCellAdapter hotGroupListCellAdapter, int i, BaseData baseData, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        HotGroupListItemClickListener hotGroupListItemClickListener = hotGroupListCellAdapter.hotGroupListItemClickListener;
        if (hotGroupListItemClickListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hotGroupListItemClickListener");
            hotGroupListItemClickListener = null;
        }
        hotGroupListItemClickListener.itemOnClick(i, baseData);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<BaseData> list = this.modelList;
        if ((list != null ? Integer.valueOf(list.size()) : null) != null) {
            List<BaseData> list2 = this.modelList;
            Integer numValueOf = list2 != null ? Integer.valueOf(list2.size()) : null;
            Intrinsics.checkNotNull(numValueOf);
            if (numValueOf.intValue() > 3) {
                return 3;
            }
        }
        List<BaseData> list3 = this.modelList;
        if (list3 != null) {
            return list3.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i);
        onBindViewHolder((HotGroupListCellHolder) viewHolder, i);
    }

    public void onBindViewHolder(HotGroupListCellHolder holder, final int position) {
        List<BaseData> list;
        final BaseData baseData;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!(holder.itemView instanceof HotGroupListItemCellView) || (list = this.modelList) == null || (baseData = list.get(position)) == null) {
            return;
        }
        View view = holder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.disney.wdpro.tangram_ui.hotGroup.HotGroupListItemCellView");
        HotGroupListItemCellView hotGroupListItemCellView = (HotGroupListItemCellView) view;
        AccessibilityUtil.setAccessibilityDelegate(hotGroupListItemCellView, baseData.getTitle(), Button.class.getName());
        hotGroupListItemCellView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.tangram_ui.hotGroup.HotGroupListCellAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HotGroupListCellAdapter.onBindViewHolder$lambda$2$lambda$0(this.f$0, position, baseData, view2);
            }
        });
        String title = baseData.getTitle();
        if (title != null) {
            hotGroupListItemCellView.getTitleTextView().setText(title);
        }
        String image = baseData.getImage();
        if (image == null || !(!StringsKt.isBlank(image))) {
            return;
        }
        int iDp2px = Style.INSTANCE.dp2px(this.imageRadius);
        Context context = hotGroupListItemCellView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Glide.with(hotGroupListItemCellView.getContext()).load(baseData.getImage()).transform(new CenterCrop(), new RoundedCornersTransformation(context, iDp2px, 0, RoundedCornersTransformation.CornerType.ALL)).into(hotGroupListItemCellView.getImageView());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public HotGroupListCellHolder onCreateViewHolder(ViewGroup viewGroup, int position) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new HotGroupListCellHolder(this, new HotGroupListItemCellView(context, null, 0, 6, null));
    }

    public final void setModels(List<BaseData> models) {
        this.modelList = models;
        notifyDataSetChanged();
    }

    public final void setOnItemClickListener(HotGroupListItemClickListener hotGroupListItemClickListener) {
        Intrinsics.checkNotNullParameter(hotGroupListItemClickListener, "hotGroupListItemClickListener");
        this.hotGroupListItemClickListener = hotGroupListItemClickListener;
    }
}
