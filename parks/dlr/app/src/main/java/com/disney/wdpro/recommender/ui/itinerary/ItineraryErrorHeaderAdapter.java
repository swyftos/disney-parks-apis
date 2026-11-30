package com.disney.wdpro.recommender.ui.itinerary;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.interfaces.ItineraryErrorActions;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.ItineraryErrorHeaderBinding;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003 !\u001fB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryErrorHeaderAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryErrorHeaderAdapter$ItineraryErrorHeaderAdapterViewHolder;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryErrorHeaderAdapter$ItineraryErrorHeaderAdapterViewType;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryErrorHeaderAdapter$ItineraryErrorHeaderAdapterViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryErrorHeaderAdapter$ItineraryErrorHeaderAdapterViewHolder;Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryErrorHeaderAdapter$ItineraryErrorHeaderAdapterViewType;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "itineraryAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "getItineraryAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "setItineraryAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;)V", "Companion", "ItineraryErrorHeaderAdapterViewType", "ItineraryErrorHeaderAdapterViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ItineraryErrorHeaderAdapter implements com.disney.wdpro.commons.adapter.c<ItineraryErrorHeaderAdapterViewHolder, ItineraryErrorHeaderAdapterViewType> {
    public static final int ITINERARY_ERROR_HEADER_VIEW_TYPE = 1035;

    @Inject
    public ItineraryAnalytics itineraryAnalytics;

    @Inject
    public RecommenderThemer recommenderThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryErrorHeaderAdapter$ItineraryErrorHeaderAdapterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/ItineraryErrorHeaderBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/ItineraryErrorHeaderBinding;)V", "Lcom/disney/wdpro/recommender/databinding/ItineraryErrorHeaderBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ItineraryErrorHeaderBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ItineraryErrorHeaderAdapterViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final ItineraryErrorHeaderBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItineraryErrorHeaderAdapterViewHolder(@NotNull ItineraryErrorHeaderBinding itineraryErrorHeaderBinding) {
            super(itineraryErrorHeaderBinding.getRoot());
            Intrinsics.checkNotNullParameter(itineraryErrorHeaderBinding, "binding");
            this.binding = itineraryErrorHeaderBinding;
        }

        @NotNull
        public final ItineraryErrorHeaderBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0016J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\rHÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryErrorHeaderAdapter$ItineraryErrorHeaderAdapterViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "itineraryErrorActions", "Lcom/disney/wdpro/recommender/core/interfaces/ItineraryErrorActions;", "selectedParkId", "", "<init>", "(Lcom/disney/wdpro/recommender/core/interfaces/ItineraryErrorActions;Ljava/lang/String;)V", "getItineraryErrorActions", "()Lcom/disney/wdpro/recommender/core/interfaces/ItineraryErrorActions;", "getSelectedParkId", "()Ljava/lang/String;", "getViewType", "", "compareContentTo", "", "other", "isTheSameAs", "component1", "component2", "copy", "equals", "", "hashCode", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ItineraryErrorHeaderAdapterViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final ItineraryErrorActions itineraryErrorActions;

        @Nullable
        private final String selectedParkId;

        public ItineraryErrorHeaderAdapterViewType(@NotNull ItineraryErrorActions itineraryErrorActions, @Nullable String str) {
            Intrinsics.checkNotNullParameter(itineraryErrorActions, "itineraryErrorActions");
            this.itineraryErrorActions = itineraryErrorActions;
            this.selectedParkId = str;
        }

        public static /* synthetic */ ItineraryErrorHeaderAdapterViewType copy$default(ItineraryErrorHeaderAdapterViewType itineraryErrorHeaderAdapterViewType, ItineraryErrorActions itineraryErrorActions, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                itineraryErrorActions = itineraryErrorHeaderAdapterViewType.itineraryErrorActions;
            }
            if ((i & 2) != 0) {
                str = itineraryErrorHeaderAdapterViewType.selectedParkId;
            }
            return itineraryErrorHeaderAdapterViewType.copy(itineraryErrorActions, str);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ItineraryErrorActions getItineraryErrorActions() {
            return this.itineraryErrorActions;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSelectedParkId() {
            return this.selectedParkId;
        }

        @NotNull
        public final ItineraryErrorHeaderAdapterViewType copy(@NotNull ItineraryErrorActions itineraryErrorActions, @Nullable String selectedParkId) {
            Intrinsics.checkNotNullParameter(itineraryErrorActions, "itineraryErrorActions");
            return new ItineraryErrorHeaderAdapterViewType(itineraryErrorActions, selectedParkId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItineraryErrorHeaderAdapterViewType)) {
                return false;
            }
            ItineraryErrorHeaderAdapterViewType itineraryErrorHeaderAdapterViewType = (ItineraryErrorHeaderAdapterViewType) other;
            return Intrinsics.areEqual(this.itineraryErrorActions, itineraryErrorHeaderAdapterViewType.itineraryErrorActions) && Intrinsics.areEqual(this.selectedParkId, itineraryErrorHeaderAdapterViewType.selectedParkId);
        }

        @NotNull
        public final ItineraryErrorActions getItineraryErrorActions() {
            return this.itineraryErrorActions;
        }

        @Nullable
        public final String getSelectedParkId() {
            return this.selectedParkId;
        }

        public int getViewType() {
            return ItineraryErrorHeaderAdapter.ITINERARY_ERROR_HEADER_VIEW_TYPE;
        }

        public int hashCode() {
            int iHashCode = this.itineraryErrorActions.hashCode() * 31;
            String str = this.selectedParkId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof ItineraryErrorHeaderAdapterViewType;
        }

        @NotNull
        public String toString() {
            return "ItineraryErrorHeaderAdapterViewType(itineraryErrorActions=" + this.itineraryErrorActions + ", selectedParkId=" + this.selectedParkId + ")";
        }
    }

    public ItineraryErrorHeaderAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(ItineraryErrorHeaderAdapterViewType itineraryErrorHeaderAdapterViewType, View view) {
        itineraryErrorHeaderAdapterViewType.getItineraryErrorActions().reloadItinerary();
    }

    @NotNull
    public final ItineraryAnalytics getItineraryAnalytics() {
        ItineraryAnalytics itineraryAnalytics = this.itineraryAnalytics;
        if (itineraryAnalytics != null) {
            return itineraryAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itineraryAnalytics");
        return null;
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

    public final void setItineraryAnalytics(@NotNull ItineraryAnalytics itineraryAnalytics) {
        Intrinsics.checkNotNullParameter(itineraryAnalytics, "<set-?>");
        this.itineraryAnalytics = itineraryAnalytics;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    @NotNull
    public ItineraryErrorHeaderAdapterViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItineraryErrorHeaderBinding itineraryErrorHeaderBindingInflate = ItineraryErrorHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itineraryErrorHeaderBindingInflate, "inflate(...)");
        return new ItineraryErrorHeaderAdapterViewHolder(itineraryErrorHeaderBindingInflate);
    }

    public void onBindViewHolder(@NotNull ItineraryErrorHeaderAdapterViewHolder holder, @NotNull final ItineraryErrorHeaderAdapterViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        ItineraryErrorHeaderBinding binding = holder.getBinding();
        binding.itineraryErrorIcon.setText(getRecommenderThemer().getPeptasiaIcon(MerlinIconType.ItineraryErrorIcon).toString());
        binding.itineraryErrorIcon.setTextColor(Color.parseColor(getRecommenderThemer().getString(MerlinStringType.ItineraryErrorIconColor)));
        binding.itineraryErrorIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getRecommenderThemer().getString(MerlinStringType.ItineraryErrorIconBackgroundColor))));
        TextView textView = binding.itineraryErrorHeaderText;
        RecommenderThemer recommenderThemer = getRecommenderThemer();
        MerlinStringType merlinStringType = MerlinStringType.ItineraryErrorHeader;
        textView.setText(recommenderThemer.getString(merlinStringType));
        TextView textView2 = binding.itineraryErrorDescriptionText;
        RecommenderThemer recommenderThemer2 = getRecommenderThemer();
        MerlinStringType merlinStringType2 = MerlinStringType.ItineraryErrorDescription;
        textView2.setText(recommenderThemer2.getString(merlinStringType2));
        com.disney.wdpro.support.util.b.z(binding.itineraryErrorHeader, new String[]{binding.itineraryErrorHeaderText.getText().toString(), binding.itineraryErrorDescriptionText.getText().toString()});
        binding.itineraryReloadButton.setText(getRecommenderThemer().getString(MerlinStringType.ItineraryReloadDescription));
        binding.itineraryReloadButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.itinerary.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ItineraryErrorHeaderAdapter.onBindViewHolder$lambda$0$0(item, view);
            }
        });
        RecommenderThemer recommenderThemer3 = getRecommenderThemer();
        String selectedParkId = item.getSelectedParkId();
        String strSubstringBefore$default = selectedParkId != null ? StringsKt.substringBefore$default(selectedParkId, ScanAndGoConstantsKt.SEMI_COLON_CHARACTER, (String) null, 2, (Object) null) : null;
        if (strSubstringBefore$default == null) {
            strSubstringBefore$default = "";
        }
        ItineraryParkHeaderData itineraryParkHeader = recommenderThemer3.getItineraryParkHeader(strSubstringBefore$default);
        String parkName = itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null;
        getItineraryAnalytics().trackItineraryLoadError(parkName != null ? parkName : "", getRecommenderThemer().getString(merlinStringType), getRecommenderThemer().getString(merlinStringType2));
    }
}
