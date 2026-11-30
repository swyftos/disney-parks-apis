package com.disney.wdpro.recommender.ui.itinerary;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.interfaces.ItineraryActions;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.ItineraryMustDosParkSeparatorBinding;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 $2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003%&$B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosParkSeparatorAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosParkSeparatorAdapter$ViewHolder;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosParkSeparatorAdapter$ViewType;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "itineraryActions", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosParkSeparatorAdapter$ViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosParkSeparatorAdapter$ViewHolder;Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosParkSeparatorAdapter$ViewType;)V", "Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "getItineraryActions", "()Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Companion", "ViewType", "ViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ItineraryMustDosParkSeparatorAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, ViewType> {

    @NotNull
    private static final String RESORTS = "resorts";

    @NotNull
    private final ItineraryActions itineraryActions;

    @Inject
    public PicassoUtils picassoUtils;

    @Inject
    public RecommenderThemer recommenderThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosParkSeparatorAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/ItineraryMustDosParkSeparatorBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/ItineraryMustDosParkSeparatorBinding;)V", "Lcom/disney/wdpro/recommender/databinding/ItineraryMustDosParkSeparatorBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ItineraryMustDosParkSeparatorBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final ItineraryMustDosParkSeparatorBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ItineraryMustDosParkSeparatorBinding itineraryMustDosParkSeparatorBinding) {
            super(itineraryMustDosParkSeparatorBinding.getRoot());
            Intrinsics.checkNotNullParameter(itineraryMustDosParkSeparatorBinding, "binding");
            this.binding = itineraryMustDosParkSeparatorBinding;
        }

        @NotNull
        public final ItineraryMustDosParkSeparatorBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0001H\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0001H\u0016J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosParkSeparatorAdapter$ViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "facilityId", "", "ancestorName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFacilityId", "()Ljava/lang/String;", "setFacilityId", "(Ljava/lang/String;)V", "getAncestorName", "setAncestorName", "getViewType", "", "compareContentTo", "", "other", "isTheSameAs", "component1", "component2", "copy", "equals", "", "hashCode", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @Nullable
        private String ancestorName;

        @Nullable
        private String facilityId;

        public ViewType(@Nullable String str, @Nullable String str2) {
            this.facilityId = str;
            this.ancestorName = str2;
        }

        public static /* synthetic */ ViewType copy$default(ViewType viewType, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = viewType.facilityId;
            }
            if ((i & 2) != 0) {
                str2 = viewType.ancestorName;
            }
            return viewType.copy(str, str2);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAncestorName() {
            return this.ancestorName;
        }

        @NotNull
        public final ViewType copy(@Nullable String facilityId, @Nullable String ancestorName) {
            return new ViewType(facilityId, ancestorName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewType)) {
                return false;
            }
            ViewType viewType = (ViewType) other;
            return Intrinsics.areEqual(this.facilityId, viewType.facilityId) && Intrinsics.areEqual(this.ancestorName, viewType.ancestorName);
        }

        @Nullable
        public final String getAncestorName() {
            return this.ancestorName;
        }

        @Nullable
        public final String getFacilityId() {
            return this.facilityId;
        }

        public int getViewType() {
            return 1040;
        }

        public int hashCode() {
            String str = this.facilityId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.ancestorName;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof ViewType;
        }

        public final void setAncestorName(@Nullable String str) {
            this.ancestorName = str;
        }

        public final void setFacilityId(@Nullable String str) {
            this.facilityId = str;
        }

        @NotNull
        public String toString() {
            return "ViewType(facilityId=" + this.facilityId + ", ancestorName=" + this.ancestorName + ")";
        }
    }

    public ItineraryMustDosParkSeparatorAdapter(@NotNull Context context, @NotNull ItineraryActions itineraryActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itineraryActions, "itineraryActions");
        this.itineraryActions = itineraryActions;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    @NotNull
    public final ItineraryActions getItineraryActions() {
        return this.itineraryActions;
    }

    @NotNull
    public final PicassoUtils getPicassoUtils() {
        PicassoUtils picassoUtils = this.picassoUtils;
        if (picassoUtils != null) {
            return picassoUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("picassoUtils");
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

    public final void setPicassoUtils(@NotNull PicassoUtils picassoUtils) {
        Intrinsics.checkNotNullParameter(picassoUtils, "<set-?>");
        this.picassoUtils = picassoUtils;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItineraryMustDosParkSeparatorBinding itineraryMustDosParkSeparatorBindingInflate = ItineraryMustDosParkSeparatorBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itineraryMustDosParkSeparatorBindingInflate, "inflate(...)");
        return new ViewHolder(itineraryMustDosParkSeparatorBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull ViewType item) {
        ItineraryParkHeaderData itineraryParkHeader;
        List listSplit$default;
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        holder.getBinding().mustDosParkSeparatorCaption.setText(getRecommenderThemer().getString(MerlinStringType.ItineraryMustDosParkSeparatorCaption));
        String facilityId = item.getFacilityId();
        if (facilityId == null || (listSplit$default = StringsKt.split$default(facilityId, new String[]{ScanAndGoConstantsKt.SEMI_COLON_CHARACTER}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt.firstOrNull(listSplit$default)) == null || (itineraryParkHeader = getRecommenderThemer().getItineraryParkHeader(str)) == null) {
            itineraryParkHeader = getRecommenderThemer().getItineraryParkHeader(RESORTS);
        }
        if (itineraryParkHeader != null) {
            TextView textView = holder.getBinding().mustDosParkSeparatorParkName;
            String parkName = itineraryParkHeader.getParkName();
            if (parkName.length() == 0) {
                parkName = item.getAncestorName();
            }
            textView.setText(parkName);
            PicassoUtils picassoUtils = getPicassoUtils();
            String imageUrl = getRecommenderThemer().getImageUrl(itineraryParkHeader.getLocationIcon());
            ImageView imageView = holder.getBinding().mustDosParkSeparatorImage;
            Intrinsics.checkNotNullExpressionValue(imageView, "mustDosParkSeparatorImage");
            picassoUtils.loadImage(imageUrl, imageView, null);
        }
    }
}
