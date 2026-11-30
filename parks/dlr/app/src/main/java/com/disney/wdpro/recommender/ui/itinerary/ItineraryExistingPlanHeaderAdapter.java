package com.disney.wdpro.recommender.ui.itinerary;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.ItineraryExistingPlanHeaderBinding;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0019\u001a\u0018B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryExistingPlanHeaderAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryExistingPlanHeaderAdapter$ItineraryExistingPlanHeaderAdapterViewHolder;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryExistingPlanHeaderAdapter$ItineraryExistingPlanHeaderAdapterViewType;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryExistingPlanHeaderAdapter$ItineraryExistingPlanHeaderAdapterViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryExistingPlanHeaderAdapter$ItineraryExistingPlanHeaderAdapterViewHolder;Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryExistingPlanHeaderAdapter$ItineraryExistingPlanHeaderAdapterViewType;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Companion", "ItineraryExistingPlanHeaderAdapterViewType", "ItineraryExistingPlanHeaderAdapterViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ItineraryExistingPlanHeaderAdapter implements com.disney.wdpro.commons.adapter.c<ItineraryExistingPlanHeaderAdapterViewHolder, ItineraryExistingPlanHeaderAdapterViewType> {
    public static final int ITINERARY_EXISTING_PLAN_HEADER_VIEW_TYPE = 1041;

    @Inject
    public RecommenderThemer recommenderThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryExistingPlanHeaderAdapter$ItineraryExistingPlanHeaderAdapterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/ItineraryExistingPlanHeaderBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/ItineraryExistingPlanHeaderBinding;)V", "Lcom/disney/wdpro/recommender/databinding/ItineraryExistingPlanHeaderBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ItineraryExistingPlanHeaderBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ItineraryExistingPlanHeaderAdapterViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final ItineraryExistingPlanHeaderBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItineraryExistingPlanHeaderAdapterViewHolder(@NotNull ItineraryExistingPlanHeaderBinding itineraryExistingPlanHeaderBinding) {
            super(itineraryExistingPlanHeaderBinding.getRoot());
            Intrinsics.checkNotNullParameter(itineraryExistingPlanHeaderBinding, "binding");
            this.binding = itineraryExistingPlanHeaderBinding;
        }

        @NotNull
        public final ItineraryExistingPlanHeaderBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0001H\u0016J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0001H\u0016J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryExistingPlanHeaderAdapter$ItineraryExistingPlanHeaderAdapterViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "planCount", "", "<init>", "(I)V", "getPlanCount", "()I", "getViewType", "compareContentTo", "", "other", "isTheSameAs", "component1", "copy", "equals", "", "hashCode", "toString", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ItineraryExistingPlanHeaderAdapterViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 0;
        private final int planCount;

        public ItineraryExistingPlanHeaderAdapterViewType() {
            this(0, 1, null);
        }

        public static /* synthetic */ ItineraryExistingPlanHeaderAdapterViewType copy$default(ItineraryExistingPlanHeaderAdapterViewType itineraryExistingPlanHeaderAdapterViewType, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = itineraryExistingPlanHeaderAdapterViewType.planCount;
            }
            return itineraryExistingPlanHeaderAdapterViewType.copy(i);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPlanCount() {
            return this.planCount;
        }

        @NotNull
        public final ItineraryExistingPlanHeaderAdapterViewType copy(int planCount) {
            return new ItineraryExistingPlanHeaderAdapterViewType(planCount);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ItineraryExistingPlanHeaderAdapterViewType) && this.planCount == ((ItineraryExistingPlanHeaderAdapterViewType) other).planCount;
        }

        public final int getPlanCount() {
            return this.planCount;
        }

        public int getViewType() {
            return ItineraryExistingPlanHeaderAdapter.ITINERARY_EXISTING_PLAN_HEADER_VIEW_TYPE;
        }

        public int hashCode() {
            return Integer.hashCode(this.planCount);
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof ItineraryExistingPlanHeaderAdapterViewType;
        }

        @NotNull
        public String toString() {
            return "ItineraryExistingPlanHeaderAdapterViewType(planCount=" + this.planCount + ")";
        }

        public ItineraryExistingPlanHeaderAdapterViewType(int i) {
            this.planCount = i;
        }

        public /* synthetic */ ItineraryExistingPlanHeaderAdapterViewType(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 1 : i);
        }
    }

    public ItineraryExistingPlanHeaderAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    @NotNull
    public ItineraryExistingPlanHeaderAdapterViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItineraryExistingPlanHeaderBinding itineraryExistingPlanHeaderBindingInflate = ItineraryExistingPlanHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itineraryExistingPlanHeaderBindingInflate, "inflate(...)");
        return new ItineraryExistingPlanHeaderAdapterViewHolder(itineraryExistingPlanHeaderBindingInflate);
    }

    public void onBindViewHolder(@NotNull ItineraryExistingPlanHeaderAdapterViewHolder holder, @NotNull ItineraryExistingPlanHeaderAdapterViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        holder.getBinding().existingPlanHeaderText.setText(getRecommenderThemer().getString(MerlinStringType.ItineraryExistingPlanHeaderLabel));
        holder.getBinding().getRoot().setContentDescription(getRecommenderThemer().getString(MerlinStringType.ItineraryExistingPlanHeaderAccessibility));
    }
}
