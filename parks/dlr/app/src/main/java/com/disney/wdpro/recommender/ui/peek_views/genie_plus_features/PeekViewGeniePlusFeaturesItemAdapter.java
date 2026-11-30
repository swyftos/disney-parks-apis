package com.disney.wdpro.recommender.ui.peek_views.genie_plus_features;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.recommender.cms.database.dto.model.GeniePlusFeaturePeekViewData;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.GeniePlusFeaturesItemBinding;
import com.disney.wdpro.recommender.ui.peek_views.genie_plus_features.PeekViewGeniePlusFeaturesItemAdapter;
import com.disney.wdpro.recommender.ui.utils.AccessibleAdapter;
import com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem;
import com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.business.DestinationCode;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 *2\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0004+,-*B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006."}, d2 = {"Lcom/disney/wdpro/recommender/ui/peek_views/genie_plus_features/PeekViewGeniePlusFeaturesItemAdapter;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/peek_views/genie_plus_features/PeekViewGeniePlusFeaturesItemAdapter$PeekViewGeniePlusFeaturesItemViewHolder;", "Lcom/disney/wdpro/recommender/ui/peek_views/genie_plus_features/PeekViewGeniePlusFeaturesItemAdapter$PeekViewGeniePlusFeaturesViewItem;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/ui/peek_views/genie_plus_features/PeekViewGeniePlusFeaturesItemAdapter$GeniePlusFeaturesActions;", "actions", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/ui/peek_views/genie_plus_features/PeekViewGeniePlusFeaturesItemAdapter$GeniePlusFeaturesActions;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/peek_views/genie_plus_features/PeekViewGeniePlusFeaturesItemAdapter$PeekViewGeniePlusFeaturesItemViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/peek_views/genie_plus_features/PeekViewGeniePlusFeaturesItemAdapter$PeekViewGeniePlusFeaturesItemViewHolder;Lcom/disney/wdpro/recommender/ui/peek_views/genie_plus_features/PeekViewGeniePlusFeaturesItemAdapter$PeekViewGeniePlusFeaturesViewItem;)V", "Lcom/disney/wdpro/recommender/ui/peek_views/genie_plus_features/PeekViewGeniePlusFeaturesItemAdapter$GeniePlusFeaturesActions;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "getDestinationCode", "()Lcom/disney/wdpro/service/business/DestinationCode;", "setDestinationCode", "(Lcom/disney/wdpro/service/business/DestinationCode;)V", "Companion", "PeekViewGeniePlusFeaturesViewItem", "PeekViewGeniePlusFeaturesItemViewHolder", "GeniePlusFeaturesActions", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class PeekViewGeniePlusFeaturesItemAdapter extends AccessibleAdapter implements c<PeekViewGeniePlusFeaturesItemViewHolder, PeekViewGeniePlusFeaturesViewItem> {
    public static final int VIEW_TYPE = 10110;

    @NotNull
    private final GeniePlusFeaturesActions actions;

    @Inject
    public DestinationCode destinationCode;

    @Inject
    public FacilityManager facilityManager;

    @Inject
    public RecommenderThemer themer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/peek_views/genie_plus_features/PeekViewGeniePlusFeaturesItemAdapter$GeniePlusFeaturesActions;", "", "onGeniePlusFeatureClicked", "", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturePeekViewData;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface GeniePlusFeaturesActions {
        void onGeniePlusFeatureClicked(@NotNull GeniePlusFeaturePeekViewData item);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/peek_views/genie_plus_features/PeekViewGeniePlusFeaturesItemAdapter$PeekViewGeniePlusFeaturesItemViewHolder;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/recommender/databinding/GeniePlusFeaturesItemBinding;", "<init>", "(Lcom/disney/wdpro/recommender/databinding/GeniePlusFeaturesItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/GeniePlusFeaturesItemBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class PeekViewGeniePlusFeaturesItemViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final GeniePlusFeaturesItemBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public PeekViewGeniePlusFeaturesItemViewHolder(@NotNull GeniePlusFeaturesItemBinding geniePlusFeaturesItemBinding) {
            Intrinsics.checkNotNullParameter(geniePlusFeaturesItemBinding, "binding");
            LinearLayout root = geniePlusFeaturesItemBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = geniePlusFeaturesItemBinding;
        }

        @NotNull
        public final GeniePlusFeaturesItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/peek_views/genie_plus_features/PeekViewGeniePlusFeaturesItemAdapter$PeekViewGeniePlusFeaturesViewItem;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleRecyclerViewItem;", "geniePlusFeature", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturePeekViewData;", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturePeekViewData;)V", "getGeniePlusFeature", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturePeekViewData;", "setGeniePlusFeature", "getViewType", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class PeekViewGeniePlusFeaturesViewItem extends AccessibleRecyclerViewItem {
        public static final int $stable = 8;

        @NotNull
        private GeniePlusFeaturePeekViewData geniePlusFeature;

        public PeekViewGeniePlusFeaturesViewItem(@NotNull GeniePlusFeaturePeekViewData geniePlusFeaturePeekViewData) {
            Intrinsics.checkNotNullParameter(geniePlusFeaturePeekViewData, "geniePlusFeature");
            this.geniePlusFeature = geniePlusFeaturePeekViewData;
        }

        @NotNull
        public final GeniePlusFeaturePeekViewData getGeniePlusFeature() {
            return this.geniePlusFeature;
        }

        @Override // com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem
        public int getViewType() {
            return PeekViewGeniePlusFeaturesItemAdapter.VIEW_TYPE;
        }

        public final void setGeniePlusFeature(@NotNull GeniePlusFeaturePeekViewData geniePlusFeaturePeekViewData) {
            Intrinsics.checkNotNullParameter(geniePlusFeaturePeekViewData, "<set-?>");
            this.geniePlusFeature = geniePlusFeaturePeekViewData;
        }
    }

    public PeekViewGeniePlusFeaturesItemAdapter(@NotNull Context context, @NotNull GeniePlusFeaturesActions geniePlusFeaturesActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(geniePlusFeaturesActions, "actions");
        this.actions = geniePlusFeaturesActions;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(PeekViewGeniePlusFeaturesItemAdapter peekViewGeniePlusFeaturesItemAdapter, GeniePlusFeaturePeekViewData geniePlusFeaturePeekViewData, View view) {
        peekViewGeniePlusFeaturesItemAdapter.actions.onGeniePlusFeatureClicked(geniePlusFeaturePeekViewData);
    }

    @NotNull
    public final DestinationCode getDestinationCode() {
        DestinationCode destinationCode = this.destinationCode;
        if (destinationCode != null) {
            return destinationCode;
        }
        Intrinsics.throwUninitializedPropertyAccessException("destinationCode");
        return null;
    }

    @NotNull
    public final FacilityManager getFacilityManager() {
        FacilityManager facilityManager = this.facilityManager;
        if (facilityManager != null) {
            return facilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    @NotNull
    public final RecommenderThemer getThemer() {
        RecommenderThemer recommenderThemer = this.themer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themer");
        return null;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setDestinationCode(@NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(destinationCode, "<set-?>");
        this.destinationCode = destinationCode;
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.themer = recommenderThemer;
    }

    @NotNull
    public PeekViewGeniePlusFeaturesItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        GeniePlusFeaturesItemBinding geniePlusFeaturesItemBindingInflate = GeniePlusFeaturesItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(geniePlusFeaturesItemBindingInflate, "inflate(...)");
        return new PeekViewGeniePlusFeaturesItemViewHolder(geniePlusFeaturesItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull PeekViewGeniePlusFeaturesItemViewHolder holder, @NotNull PeekViewGeniePlusFeaturesViewItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        GeniePlusFeaturesItemBinding binding = holder.getBinding();
        final GeniePlusFeaturePeekViewData geniePlusFeature = item.getGeniePlusFeature();
        binding.icon.setText(getThemer().getSpannedTextForHtmlChar(geniePlusFeature.getIcon()));
        binding.title.setText(geniePlusFeature.getTitle());
        ((RecyclerView.g0) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: w50.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PeekViewGeniePlusFeaturesItemAdapter.onBindViewHolder$lambda$0$0(this.a, geniePlusFeature, view);
            }
        });
    }
}
