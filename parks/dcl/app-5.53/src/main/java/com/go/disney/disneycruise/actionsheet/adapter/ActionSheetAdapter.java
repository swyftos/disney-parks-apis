package com.go.disney.disneycruise.actionsheet.adapter;

import android.view.View;
import androidx.collection.SparseArrayCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.adapter.BaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.actionsheet.model.ActionItem;
import com.go.disney.disneycruise.actionsheet.model.ActionSheetItemUiModel;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ActionSheetAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/actionsheet/adapter/ActionSheetAdapter;", "Lcom/disney/wdpro/commons/adapter/BaseRecyclerViewAdapter;", "style", "", "<init>", "(I)V", "setActionItems", "", "actionItems", "", "Lcom/go/disney/disneycruise/actionsheet/model/ActionItem;", "onBindViewHolder", "holder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "position", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nActionSheetAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionSheetAdapter.kt\ncom/go/disney/disneycruise/actionsheet/adapter/ActionSheetAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,50:1\n1557#2:51\n1628#2,3:52\n*S KotlinDebug\n*F\n+ 1 ActionSheetAdapter.kt\ncom/go/disney/disneycruise/actionsheet/adapter/ActionSheetAdapter\n*L\n27#1:51\n27#1:52,3\n*E\n"})
public final class ActionSheetAdapter extends BaseRecyclerViewAdapter {
    public ActionSheetAdapter(int i) {
        SparseArrayCompat sparseArrayCompat = new SparseArrayCompat(0, 1, (DefaultConstructorMarker) null);
        ((GenericBaseRecyclerViewAdapter) this).delegateAdapters = sparseArrayCompat;
        sparseArrayCompat.put(0, new ActionSheetItemDelegateAdapter(i));
    }

    public final void setActionItems(List<? extends ActionItem> actionItems) {
        Intrinsics.checkNotNullParameter(actionItems, "actionItems");
        List list = ((GenericBaseRecyclerViewAdapter) this).items;
        List<? extends ActionItem> list2 = actionItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (ActionItem actionItem : list2) {
            arrayList.add(new ActionSheetItemUiModel(actionItem.getTitle(), actionItem.getSubTitle(), actionItem.getAccessibilityText(), actionItem.getLottieIcon(), actionItem.getAnalyticsText(), actionItem.getAnalyticsData(), actionItem.getPeptasiaIcon(), actionItem.getAction(), actionItem.getActionItemData()));
        }
        list.addAll(arrayList);
        notifyDataSetChanged();
    }

    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindViewHolder(holder, position);
        View view = holder.itemView;
        Object obj = ((GenericBaseRecyclerViewAdapter) this).items.get(position);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.actionsheet.model.ActionSheetItemUiModel");
        String accessibilityText = ((ActionSheetItemUiModel) obj).getAccessibilityText();
        View view2 = holder.itemView;
        Intrinsics.checkNotNull(view2);
        String string = view2.getContext().getString(R$string.finder_list_adapter_position_in_list, Integer.valueOf(position + 1), Integer.valueOf(((GenericBaseRecyclerViewAdapter) this).items.size()));
        View view3 = holder.itemView;
        Intrinsics.checkNotNull(view3);
        AccessibilityUtil.setCompositeViewContentDescription(view, new String[]{accessibilityText, string, view3.getContext().getString(R.string.accessibility_button_suffix)});
    }
}
