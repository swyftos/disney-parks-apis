package com.disney.wdpro.park.actionsheet.adapter;

import android.view.View;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import bp.m;
import com.disney.wdpro.commons.adapter.b;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.model.DynamicActionSheetItemUiModel;
import com.disney.wdpro.park.model.DynamicActionItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import w00.o6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/park/actionsheet/adapter/ActionSheetAdapter;", "Lcom/disney/wdpro/commons/adapter/b;", "<init>", "()V", "", "Lcom/disney/wdpro/park/model/DynamicActionItem;", "actionItems", "", "setActionItems", "(Ljava/util/List;)V", "Landroidx/recyclerview/widget/RecyclerView$f0;", "holder", "", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$f0;I)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActionSheetAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionSheetAdapter.kt\ncom/disney/wdpro/park/actionsheet/adapter/ActionSheetAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n1563#2:43\n1634#2,3:44\n*S KotlinDebug\n*F\n+ 1 ActionSheetAdapter.kt\ncom/disney/wdpro/park/actionsheet/adapter/ActionSheetAdapter\n*L\n28#1:43\n28#1:44,3\n*E\n"})
public final class ActionSheetAdapter extends b {
    public static final int $stable = 8;

    public ActionSheetAdapter() {
        m1 m1Var = new m1(0, 1, (DefaultConstructorMarker) null);
        ((e) this).delegateAdapters = m1Var;
        m1Var.m(0, new ActionSheetItemDelegateAdapter());
    }

    public void onBindViewHolder(RecyclerView.f0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindViewHolder(holder, position);
        View view = holder.itemView;
        Object obj = ((e) this).items.get(position);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.park.actionsheet.model.DynamicActionSheetItemUiModel");
        v80.b.r(view, new String[]{((DynamicActionSheetItemUiModel) obj).getAccessibilityText(), m.e(holder.itemView.getContext().getString(o6.finder_list_adapter_position_in_list), new Object[]{Integer.valueOf(position + 1), Integer.valueOf(((e) this).items.size())}), holder.itemView.getContext().getString(o6.accessibility_button_suffix)});
    }

    public final void setActionItems(List<? extends DynamicActionItem> actionItems) {
        Intrinsics.checkNotNullParameter(actionItems, "actionItems");
        ((e) this).items.clear();
        List list = ((e) this).items;
        List<? extends DynamicActionItem> list2 = actionItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (DynamicActionItem dynamicActionItem : list2) {
            arrayList.add(new DynamicActionSheetItemUiModel(dynamicActionItem.getTitle(), dynamicActionItem.getSubTitle(), dynamicActionItem.getAccessibilityText(), dynamicActionItem.getStringIcon(), dynamicActionItem.getLottieIcon(), dynamicActionItem.getLottieURL(), dynamicActionItem.getNavigationEntry(), dynamicActionItem.getAnalyticsText()));
        }
        list.addAll(arrayList);
        notifyDataSetChanged();
    }
}
