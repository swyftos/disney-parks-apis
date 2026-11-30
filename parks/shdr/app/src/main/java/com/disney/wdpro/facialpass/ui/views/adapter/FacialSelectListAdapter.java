package com.disney.wdpro.facialpass.ui.views.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.ui.views.adapter.model.FacialSelectModel;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0017\u0018B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0012H\u0016R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/adapter/FacialSelectListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", FinderAnalyticsConstants.MAIN_MAP_LIST_SCREEN_TYPE, "", "Lcom/disney/wdpro/facialpass/ui/views/adapter/model/FacialSelectModel;", "<init>", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "onSelectItemClickListener", "Lcom/disney/wdpro/facialpass/ui/views/adapter/FacialSelectListAdapter$OnSelectItemClickListener;", "setOnSelectItemClickListener", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemCount", "onBindViewHolder", "holder", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "OnSelectItemClickListener", "FacialSelectListViewHolder", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialSelectListAdapter extends RecyclerView.Adapter {
    private final List<FacialSelectModel> list;
    private OnSelectItemClickListener onSelectItemClickListener;

    @NBSInstrumented
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/adapter/FacialSelectListAdapter$FacialSelectListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Lcom/disney/wdpro/facialpass/ui/views/adapter/FacialSelectListAdapter;Landroid/view/View;)V", "getView", "()Landroid/view/View;", "itemTextView", "Landroid/widget/TextView;", "getItemTextView", "()Landroid/widget/TextView;", "setItemTextView", "(Landroid/widget/TextView;)V", "resetAllListStatus", "", "textView", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class FacialSelectListViewHolder extends RecyclerView.ViewHolder {
        private TextView itemTextView;
        final /* synthetic */ FacialSelectListAdapter this$0;
        private final View view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacialSelectListViewHolder(final FacialSelectListAdapter facialSelectListAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = facialSelectListAdapter;
            this.view = view;
            TextView textView = (TextView) view.findViewById(R.id.item_text_view);
            this.itemTextView = textView;
            if (textView != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.views.adapter.FacialSelectListAdapter$FacialSelectListViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        FacialSelectListAdapter.FacialSelectListViewHolder._init_$lambda$0(this.f$0, facialSelectListAdapter, view2);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void _init_$lambda$0(FacialSelectListViewHolder facialSelectListViewHolder, FacialSelectListAdapter facialSelectListAdapter, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            facialSelectListViewHolder.resetAllListStatus(facialSelectListViewHolder.itemTextView);
            facialSelectListAdapter.getList().get(facialSelectListViewHolder.getLayoutPosition()).setSelected(true);
            OnSelectItemClickListener onSelectItemClickListener = facialSelectListAdapter.onSelectItemClickListener;
            if (onSelectItemClickListener != null) {
                onSelectItemClickListener.onSelectItemClick(facialSelectListViewHolder.getLayoutPosition(), facialSelectListAdapter.getList().get(facialSelectListViewHolder.getLayoutPosition()).getValue(), facialSelectListViewHolder.itemTextView);
            }
            facialSelectListAdapter.notifyDataSetChanged();
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        private final void resetAllListStatus(TextView textView) {
            for (FacialSelectModel facialSelectModel : this.this$0.getList()) {
                if (textView != null) {
                    textView.setTextColor(textView.getContext().getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray));
                }
                facialSelectModel.setSelected(false);
            }
        }

        public final TextView getItemTextView() {
            return this.itemTextView;
        }

        public final View getView() {
            return this.view;
        }

        public final void setItemTextView(TextView textView) {
            this.itemTextView = textView;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/adapter/FacialSelectListAdapter$OnSelectItemClickListener;", "", "onSelectItemClick", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", UIProperty.action_value, "", "view", "Landroid/view/View;", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnSelectItemClickListener {
        void onSelectItemClick(int position, String value, View view);
    }

    public FacialSelectListAdapter(List<FacialSelectModel> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.list.size();
    }

    public final List<FacialSelectModel> getList() {
        return this.list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        Intrinsics.checkNotNullParameter(holder, "holder");
        FacialSelectModel facialSelectModel = this.list.get(position);
        FacialSelectListViewHolder facialSelectListViewHolder = (FacialSelectListViewHolder) holder;
        TextView itemTextView = facialSelectListViewHolder.getItemTextView();
        if (itemTextView != null) {
            itemTextView.setText(facialSelectModel.getValue());
        }
        TextView itemTextView2 = facialSelectListViewHolder.getItemTextView();
        if (itemTextView2 != null) {
            itemTextView2.setTextAppearance(facialSelectModel.getSelected() ? R.style.facialOptOutItemSelect : R.style.facialOptOutItemUnSelect);
        }
        if (position == 0) {
            TextView itemTextView3 = facialSelectListViewHolder.getItemTextView();
            if (itemTextView3 != null) {
                itemTextView3.setBackgroundResource(facialSelectModel.getSelected() ? R.drawable.bg_item_top_selected : R.drawable.bg_item_top_unselect);
                return;
            }
            return;
        }
        if (position == this.list.size() - 1) {
            TextView itemTextView4 = facialSelectListViewHolder.getItemTextView();
            if (itemTextView4 != null) {
                itemTextView4.setBackgroundResource(facialSelectModel.getSelected() ? R.drawable.bg_item_bottom_selected : R.drawable.bg_item_bottom_unselect);
                return;
            }
            return;
        }
        TextView itemTextView5 = facialSelectListViewHolder.getItemTextView();
        if (itemTextView5 != null) {
            itemTextView5.setBackgroundResource(facialSelectModel.getSelected() ? R.drawable.bg_item_center_selected : R.drawable.bg_item_center_unselect);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_select_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new FacialSelectListViewHolder(this, viewInflate);
    }

    public final void setOnSelectItemClickListener(OnSelectItemClickListener onSelectItemClickListener) {
        Intrinsics.checkNotNullParameter(onSelectItemClickListener, "onSelectItemClickListener");
        this.onSelectItemClickListener = onSelectItemClickListener;
    }
}
