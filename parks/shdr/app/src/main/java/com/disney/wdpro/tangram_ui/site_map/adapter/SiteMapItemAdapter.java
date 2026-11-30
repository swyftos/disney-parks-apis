package com.disney.wdpro.tangram_ui.site_map.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.util.glide.GlideUtilKt;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram_ui.R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0015\u0016B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001c\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u000e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\tR\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/tangram_ui/site_map/adapter/SiteMapItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/disney/wdpro/tangram_ui/site_map/adapter/SiteMapItemAdapter$ViewHolder;", "lists", "", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "<init>", "(Ljava/util/List;)V", "siteMapItemClickListener", "Lcom/disney/wdpro/tangram_ui/site_map/adapter/SiteMapItemAdapter$SiteMapItemClickListener;", "onCreateViewHolder", "viewGroup", "Landroid/view/ViewGroup;", CmcdData.Factory.OBJECT_TYPE_INIT_SEGMENT, "", "onBindViewHolder", "", "viewHolder", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "getItemCount", "setOnItemClickListener", "ViewHolder", "SiteMapItemClickListener", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class SiteMapItemAdapter extends RecyclerView.Adapter {
    private final List<BaseData> lists;
    private SiteMapItemClickListener siteMapItemClickListener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/tangram_ui/site_map/adapter/SiteMapItemAdapter$SiteMapItemClickListener;", "", "itemOnClick", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface SiteMapItemClickListener {
        void itemOnClick(int position);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/tangram_ui/site_map/adapter/SiteMapItemAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Lcom/disney/wdpro/tangram_ui/site_map/adapter/SiteMapItemAdapter;Landroid/view/View;)V", "itemTextView", "Landroid/widget/TextView;", "getItemTextView", "()Landroid/widget/TextView;", "setItemTextView", "(Landroid/widget/TextView;)V", "itemImageView", "Landroid/widget/ImageView;", "getItemImageView", "()Landroid/widget/ImageView;", "setItemImageView", "(Landroid/widget/ImageView;)V", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private ImageView itemImageView;
        private TextView itemTextView;
        final /* synthetic */ SiteMapItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(SiteMapItemAdapter siteMapItemAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = siteMapItemAdapter;
            View viewFindViewById = view.findViewById(R.id.site_map_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.itemTextView = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.site_map_image);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.itemImageView = (ImageView) viewFindViewById2;
        }

        public final ImageView getItemImageView() {
            return this.itemImageView;
        }

        public final TextView getItemTextView() {
            return this.itemTextView;
        }

        public final void setItemImageView(ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "<set-?>");
            this.itemImageView = imageView;
        }

        public final void setItemTextView(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.itemTextView = textView;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SiteMapItemAdapter(List<? extends BaseData> list) {
        this.lists = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onBindViewHolder$lambda$1$lambda$0(SiteMapItemAdapter siteMapItemAdapter, int i, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        SiteMapItemClickListener siteMapItemClickListener = siteMapItemAdapter.siteMapItemClickListener;
        if (siteMapItemClickListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("siteMapItemClickListener");
            siteMapItemClickListener = null;
        }
        siteMapItemClickListener.itemOnClick(i);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<BaseData> list = this.lists;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i);
        onBindViewHolder((ViewHolder) viewHolder, i);
    }

    public void onBindViewHolder(ViewHolder viewHolder, final int position) {
        BaseData baseData;
        BaseData baseData2;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.tangram_ui.site_map.adapter.SiteMapItemAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SiteMapItemAdapter.onBindViewHolder$lambda$1$lambda$0(this.f$0, position, view);
            }
        });
        TextView itemTextView = viewHolder.getItemTextView();
        List<BaseData> list = this.lists;
        itemTextView.setText((list == null || (baseData2 = list.get(position)) == null) ? null : baseData2.getTitle());
        ImageView itemImageView = viewHolder.getItemImageView();
        List<BaseData> list2 = this.lists;
        GlideUtilKt.loadUriWithDisneySmallStyle$default(itemImageView, (list2 == null || (baseData = list2.get(position)) == null) ? null : baseData.getImage(), null, 2, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_site_map_item, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    public final void setOnItemClickListener(SiteMapItemClickListener siteMapItemClickListener) {
        Intrinsics.checkNotNullParameter(siteMapItemClickListener, "siteMapItemClickListener");
        this.siteMapItemClickListener = siteMapItemClickListener;
    }
}
