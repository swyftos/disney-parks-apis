package com.disney.wdpro.support.dashboard.recommender;

import androidx.recyclerview.widget.DiffUtil;
import com.disney.wdpro.support.dashboard.RecommenderCellCardItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TemplateViewHolderVerticalModuleDashboardCard.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0017J\b\u0010\u0011\u001a\u00020\nH\u0016J\b\u0010\u0012\u001a\u00020\nH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/RecommenderCardDiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$Callback;", "oldList", "", "Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "newList", "(Ljava/util/List;Ljava/util/List;)V", "areContentsTheSame", "", "oldPosition", "", "newPosition", "areItemsTheSame", "oldItemPosition", "newItemPosition", "getChangePayload", "", "getNewListSize", "getOldListSize", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RecommenderCardDiffCallback extends DiffUtil.Callback {
    private final List<RecommenderCellCardItem> newList;
    private final List<RecommenderCellCardItem> oldList;

    public RecommenderCardDiffCallback(List<RecommenderCellCardItem> list, List<RecommenderCellCardItem> list2) {
        Intrinsics.checkNotNullParameter(list, "oldList");
        Intrinsics.checkNotNullParameter(list2, "newList");
        this.oldList = list;
        this.newList = list2;
    }

    public int getOldListSize() {
        return this.oldList.size();
    }

    public int getNewListSize() {
        return this.newList.size();
    }

    public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
        return Intrinsics.areEqual(this.oldList.get(oldItemPosition).getDynamicModuleId(), this.newList.get(newItemPosition).getDynamicModuleId());
    }

    public boolean areContentsTheSame(int oldPosition, int newPosition) {
        RecommenderCellCardItem recommenderCellCardItem = this.oldList.get(oldPosition);
        RecommenderCellCardItem recommenderCellCardItem2 = this.newList.get(newPosition);
        recommenderCellCardItem2.setPlayAnimation(!Intrinsics.areEqual(recommenderCellCardItem, recommenderCellCardItem2) || recommenderCellCardItem.getPlayAnimation());
        return Intrinsics.areEqual(recommenderCellCardItem, recommenderCellCardItem2);
    }

    public Object getChangePayload(int oldPosition, int newPosition) {
        return super.getChangePayload(oldPosition, newPosition);
    }
}
