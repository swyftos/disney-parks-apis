package com.disney.wdpro.support.dashboard.recommender;

import com.disney.wdpro.support.dashboard.RecommenderCellCardItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J!\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/RecommenderCardDiffCallback;", "Landroidx/recyclerview/widget/h$b;", "", "Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "oldList", "newList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "getOldListSize", "()I", "getNewListSize", "oldItemPosition", "newItemPosition", "", "areItemsTheSame", "(II)Z", "oldPosition", "newPosition", "areContentsTheSame", "", "getChangePayload", "(II)Ljava/lang/Object;", "Ljava/util/List;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderCardDiffCallback extends androidx.recyclerview.widget.h.b {
    public static final int $stable = 8;

    @NotNull
    private final List<RecommenderCellCardItem> newList;

    @NotNull
    private final List<RecommenderCellCardItem> oldList;

    public RecommenderCardDiffCallback(@NotNull List<RecommenderCellCardItem> list, @NotNull List<RecommenderCellCardItem> list2) {
        Intrinsics.checkNotNullParameter(list, "oldList");
        Intrinsics.checkNotNullParameter(list2, "newList");
        this.oldList = list;
        this.newList = list2;
    }

    public boolean areContentsTheSame(int oldPosition, int newPosition) {
        RecommenderCellCardItem recommenderCellCardItem = this.oldList.get(oldPosition);
        RecommenderCellCardItem recommenderCellCardItem2 = this.newList.get(newPosition);
        recommenderCellCardItem2.setPlayAnimation(!Intrinsics.areEqual(recommenderCellCardItem, recommenderCellCardItem2) || recommenderCellCardItem.getPlayAnimation());
        return Intrinsics.areEqual(recommenderCellCardItem, recommenderCellCardItem2);
    }

    public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
        return Intrinsics.areEqual(this.oldList.get(oldItemPosition).getDynamicModuleId(), this.newList.get(newItemPosition).getDynamicModuleId());
    }

    @Nullable
    public Object getChangePayload(int oldPosition, int newPosition) {
        return super.getChangePayload(oldPosition, newPosition);
    }

    public int getNewListSize() {
        return this.newList.size();
    }

    public int getOldListSize() {
        return this.oldList.size();
    }
}
