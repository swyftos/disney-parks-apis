package com.disney.wdpro.recommender.ui.common;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.databinding.ItineraryGeniePlusReminderHeaderBinding;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/RecommenderSectionHeaderWithIconAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/common/RecommenderSectionHeaderWithIconAdapter$ViewHolder;", "Lcom/disney/wdpro/recommender/ui/common/RecommenderSectionHeaderWithIconAdapter$ViewType;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/common/RecommenderSectionHeaderWithIconAdapter$ViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/common/RecommenderSectionHeaderWithIconAdapter$ViewHolder;Lcom/disney/wdpro/recommender/ui/common/RecommenderSectionHeaderWithIconAdapter$ViewType;)V", "ViewType", "ViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderSectionHeaderWithIconAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, ViewType> {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/RecommenderSectionHeaderWithIconAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/ItineraryGeniePlusReminderHeaderBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/ItineraryGeniePlusReminderHeaderBinding;)V", "Lcom/disney/wdpro/recommender/databinding/ItineraryGeniePlusReminderHeaderBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ItineraryGeniePlusReminderHeaderBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final ItineraryGeniePlusReminderHeaderBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ItineraryGeniePlusReminderHeaderBinding itineraryGeniePlusReminderHeaderBinding) {
            super(itineraryGeniePlusReminderHeaderBinding.getRoot());
            Intrinsics.checkNotNullParameter(itineraryGeniePlusReminderHeaderBinding, "binding");
            this.binding = itineraryGeniePlusReminderHeaderBinding;
        }

        @NotNull
        public final ItineraryGeniePlusReminderHeaderBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0001H\u0016J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0001H\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\tHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/RecommenderSectionHeaderWithIconAdapter$ViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "reminderItem", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "<init>", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "getReminderItem", "()Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "getViewType", "", "compareContentTo", "", "other", "isTheSameAs", "component1", "copy", "equals", "", "hashCode", "toString", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final UIRecommenderItem reminderItem;

        public ViewType(@NotNull UIRecommenderItem uIRecommenderItem) {
            Intrinsics.checkNotNullParameter(uIRecommenderItem, "reminderItem");
            this.reminderItem = uIRecommenderItem;
        }

        public static /* synthetic */ ViewType copy$default(ViewType viewType, UIRecommenderItem uIRecommenderItem, int i, Object obj) {
            if ((i & 1) != 0) {
                uIRecommenderItem = viewType.reminderItem;
            }
            return viewType.copy(uIRecommenderItem);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UIRecommenderItem getReminderItem() {
            return this.reminderItem;
        }

        @NotNull
        public final ViewType copy(@NotNull UIRecommenderItem reminderItem) {
            Intrinsics.checkNotNullParameter(reminderItem, "reminderItem");
            return new ViewType(reminderItem);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ViewType) && Intrinsics.areEqual(this.reminderItem, ((ViewType) other).reminderItem);
        }

        @NotNull
        public final UIRecommenderItem getReminderItem() {
            return this.reminderItem;
        }

        public int getViewType() {
            return RecommenderAdapterViewTypes.ITINERARY_GENIE_PLUS_REMINDER_HEADER_VIEW_TYPE;
        }

        public int hashCode() {
            return this.reminderItem.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof ViewType) && Intrinsics.areEqual(this.reminderItem.getId(), ((ViewType) other).reminderItem.getId());
        }

        @NotNull
        public String toString() {
            return "ViewType(reminderItem=" + this.reminderItem + ")";
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItineraryGeniePlusReminderHeaderBinding itineraryGeniePlusReminderHeaderBindingInflate = ItineraryGeniePlusReminderHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itineraryGeniePlusReminderHeaderBindingInflate, "inflate(...)");
        return new ViewHolder(itineraryGeniePlusReminderHeaderBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull ViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        ItineraryGeniePlusReminderHeaderBinding binding = holder.getBinding();
        UIRecommenderItem reminderItem = item.getReminderItem();
        TextView textView = binding.geniePlusReminderHeaderImage;
        String activityTypeIcon = reminderItem.getActivityTypeIcon();
        textView.setText(activityTypeIcon != null ? StringExtensionsKt.fromHtml(activityTypeIcon) : null);
        binding.geniePlusReminderHeaderTitle.setText(reminderItem.getRecommendedArrivalHeader());
        binding.geniePlusReminderHeaderSubtitle.setText(reminderItem.getShowtimeReservationTimeHeader());
    }
}
