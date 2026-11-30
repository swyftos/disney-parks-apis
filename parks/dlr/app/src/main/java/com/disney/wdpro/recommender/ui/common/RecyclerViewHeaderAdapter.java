package com.disney.wdpro.recommender.ui.common;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.recommender.core.model.PrePlanningType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.RecyclerViewHeaderBinding;
import com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem;
import com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0019\u001a\u0018B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/RecyclerViewHeaderAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/common/RecyclerViewHeaderAdapter$RecyclerViewHeaderViewHolder;", "Lcom/disney/wdpro/recommender/ui/common/RecyclerViewHeaderAdapter$RecyclerViewHeaderViewType;", "", "layout", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Landroid/content/Context;", "context", "<init>", "(ILcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/common/RecyclerViewHeaderAdapter$RecyclerViewHeaderViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/common/RecyclerViewHeaderAdapter$RecyclerViewHeaderViewHolder;Lcom/disney/wdpro/recommender/ui/common/RecyclerViewHeaderAdapter$RecyclerViewHeaderViewType;)V", "I", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Landroid/content/Context;", "Companion", "RecyclerViewHeaderViewType", "RecyclerViewHeaderViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecyclerViewHeaderAdapter implements com.disney.wdpro.commons.adapter.c<RecyclerViewHeaderViewHolder, RecyclerViewHeaderViewType> {
    public static final int RECYCLER_VIEW_HEADER_VIEW_TYPE = 1006;

    @NotNull
    private final Context context;
    private final int layout;

    @NotNull
    private final RecommenderThemer recommenderThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/RecyclerViewHeaderAdapter$RecyclerViewHeaderViewHolder;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/recommender/databinding/RecyclerViewHeaderBinding;", "<init>", "(Lcom/disney/wdpro/recommender/databinding/RecyclerViewHeaderBinding;)V", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/RecyclerViewHeaderBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class RecyclerViewHeaderViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final RecyclerViewHeaderBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public RecyclerViewHeaderViewHolder(@NotNull RecyclerViewHeaderBinding recyclerViewHeaderBinding) {
            Intrinsics.checkNotNullParameter(recyclerViewHeaderBinding, "binding");
            ConstraintLayout root = recyclerViewHeaderBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = recyclerViewHeaderBinding;
        }

        @NotNull
        public final RecyclerViewHeaderBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PrePlanningType.values().length];
            try {
                iArr[PrePlanningType.MUST_DOS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RecyclerViewHeaderAdapter(int i, @NotNull RecommenderThemer recommenderThemer, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(context, "context");
        this.layout = i;
        this.recommenderThemer = recommenderThemer;
        this.context = context;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public RecyclerViewHeaderViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        RecyclerViewHeaderBinding recyclerViewHeaderBindingInflate = RecyclerViewHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(recyclerViewHeaderBindingInflate, "inflate(...)");
        return new RecyclerViewHeaderViewHolder(recyclerViewHeaderBindingInflate);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/RecyclerViewHeaderAdapter$RecyclerViewHeaderViewType;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleRecyclerViewItem;", "preplanningType", "Lcom/disney/wdpro/recommender/core/model/PrePlanningType;", "selectionLimit", "", "<init>", "(Lcom/disney/wdpro/recommender/core/model/PrePlanningType;I)V", "getPreplanningType", "()Lcom/disney/wdpro/recommender/core/model/PrePlanningType;", "getSelectionLimit", "()I", "getViewType", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class RecyclerViewHeaderViewType extends AccessibleRecyclerViewItem {
        public static final int $stable = 8;

        @NotNull
        private final PrePlanningType preplanningType;
        private final int selectionLimit;

        public RecyclerViewHeaderViewType(@NotNull PrePlanningType prePlanningType, int i) {
            Intrinsics.checkNotNullParameter(prePlanningType, "preplanningType");
            this.preplanningType = prePlanningType;
            this.selectionLimit = i;
        }

        @NotNull
        public final PrePlanningType getPreplanningType() {
            return this.preplanningType;
        }

        public final int getSelectionLimit() {
            return this.selectionLimit;
        }

        @Override // com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem
        public int getViewType() {
            return RecyclerViewHeaderAdapter.RECYCLER_VIEW_HEADER_VIEW_TYPE;
        }

        public /* synthetic */ RecyclerViewHeaderViewType(PrePlanningType prePlanningType, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(prePlanningType, (i2 & 2) != 0 ? 3 : i);
        }
    }

    public void onBindViewHolder(@NotNull RecyclerViewHeaderViewHolder holder, @NotNull RecyclerViewHeaderViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        if (WhenMappings.$EnumSwitchMapping$0[item.getPreplanningType().ordinal()] == 1) {
            holder.getBinding().recyclerViewTitle.setText(this.recommenderThemer.getString(MerlinStringType.ExperiencesScreenTitle));
            holder.getBinding().recyclerViewTitle.setVisibility(8);
            holder.getBinding().recyclerViewDescription.setText(this.recommenderThemer.getString(MerlinStringType.ExperiencesSelectDescription));
            holder.getBinding().recyclerViewDescription.setVisibility(0);
        }
    }
}
