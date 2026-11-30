package com.disney.wdpro.recommender.ui.peek_views.expedited_access;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.GetExpeditedAccessItemBinding;
import com.disney.wdpro.recommender.ui.utils.AccessibleAdapter;
import com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem;
import com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.util.b;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l4.h;
import n4.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 *2\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0003+,*B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010'\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010\u0014\u001a\u0004\b(\u0010\u0016\"\u0004\b)\u0010\u0018¨\u0006-"}, d2 = {"Lcom/disney/wdpro/recommender/ui/peek_views/expedited_access/PeekViewExpeditedAccessItemAdapter;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/peek_views/expedited_access/PeekViewExpeditedAccessItemAdapter$PeekViewExpeditedAccessItemViewHolder;", "Lcom/disney/wdpro/recommender/ui/peek_views/expedited_access/PeekViewExpeditedAccessItemAdapter$PeekViewExpeditedAccessViewItem;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/peek_views/expedited_access/PeekViewExpeditedAccessItemAdapter$PeekViewExpeditedAccessItemViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/peek_views/expedited_access/PeekViewExpeditedAccessItemAdapter$PeekViewExpeditedAccessItemViewHolder;Lcom/disney/wdpro/recommender/ui/peek_views/expedited_access/PeekViewExpeditedAccessItemAdapter$PeekViewExpeditedAccessViewItem;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;)V", "recommenderThemer", "getRecommenderThemer", "setRecommenderThemer", "Companion", "PeekViewExpeditedAccessViewItem", "PeekViewExpeditedAccessItemViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPeekViewExpeditedAccessItemAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeekViewExpeditedAccessItemAdapter.kt\ncom/disney/wdpro/recommender/ui/peek_views/expedited_access/PeekViewExpeditedAccessItemAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,113:1\n295#2,2:114\n*S KotlinDebug\n*F\n+ 1 PeekViewExpeditedAccessItemAdapter.kt\ncom/disney/wdpro/recommender/ui/peek_views/expedited_access/PeekViewExpeditedAccessItemAdapter\n*L\n78#1:114,2\n*E\n"})
public final class PeekViewExpeditedAccessItemAdapter extends AccessibleAdapter implements c<PeekViewExpeditedAccessItemViewHolder, PeekViewExpeditedAccessViewItem> {
    public static final int VIEW_TYPE = 10071;

    @Inject
    public FacilityManager facilityManager;

    @Inject
    public PicassoUtils picassoUtils;

    @Inject
    public RecommenderThemer recommenderThemer;

    @Inject
    public RecommenderThemer themer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/peek_views/expedited_access/PeekViewExpeditedAccessItemAdapter$PeekViewExpeditedAccessItemViewHolder;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/recommender/databinding/GetExpeditedAccessItemBinding;", "<init>", "(Lcom/disney/wdpro/recommender/databinding/GetExpeditedAccessItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/GetExpeditedAccessItemBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class PeekViewExpeditedAccessItemViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final GetExpeditedAccessItemBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public PeekViewExpeditedAccessItemViewHolder(@NotNull GetExpeditedAccessItemBinding getExpeditedAccessItemBinding) {
            Intrinsics.checkNotNullParameter(getExpeditedAccessItemBinding, "binding");
            ConstraintLayout root = getExpeditedAccessItemBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = getExpeditedAccessItemBinding;
        }

        @NotNull
        public final GetExpeditedAccessItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/peek_views/expedited_access/PeekViewExpeditedAccessItemAdapter$PeekViewExpeditedAccessViewItem;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleRecyclerViewItem;", ScanAndGoApiPathConstants.PATH_FACILITY, "Lcom/disney/wdpro/facility/model/Facility;", "<init>", "(Lcom/disney/wdpro/facility/model/Facility;)V", "getFacility", "()Lcom/disney/wdpro/facility/model/Facility;", "setFacility", "getViewType", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class PeekViewExpeditedAccessViewItem extends AccessibleRecyclerViewItem {
        public static final int $stable = 8;

        @NotNull
        private Facility facility;

        public PeekViewExpeditedAccessViewItem(@NotNull Facility facility) {
            Intrinsics.checkNotNullParameter(facility, ScanAndGoApiPathConstants.PATH_FACILITY);
            this.facility = facility;
        }

        @NotNull
        public final Facility getFacility() {
            return this.facility;
        }

        @Override // com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem
        public int getViewType() {
            return 10071;
        }

        public final void setFacility(@NotNull Facility facility) {
            Intrinsics.checkNotNullParameter(facility, "<set-?>");
            this.facility = facility;
        }
    }

    public PeekViewExpeditedAccessItemAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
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

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setPicassoUtils(@NotNull PicassoUtils picassoUtils) {
        Intrinsics.checkNotNullParameter(picassoUtils, "<set-?>");
        this.picassoUtils = picassoUtils;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    public final void setThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.themer = recommenderThemer;
    }

    @NotNull
    public PeekViewExpeditedAccessItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        GetExpeditedAccessItemBinding getExpeditedAccessItemBindingInflate = GetExpeditedAccessItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(getExpeditedAccessItemBindingInflate, "inflate(...)");
        return new PeekViewExpeditedAccessItemViewHolder(getExpeditedAccessItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull PeekViewExpeditedAccessItemViewHolder holder, @NotNull PeekViewExpeditedAccessViewItem item) {
        Object next;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        GetExpeditedAccessItemBinding binding = holder.getBinding();
        binding.heightRestrictions.setVisibility(8);
        binding.waitTimeContainer.setVisibility(8);
        binding.redeemTimeContainer.setVisibility(8);
        binding.mustDoContainer.setVisibility(8);
        binding.priceContainer.setVisibility(8);
        binding.purchaseButton.setVisibility(8);
        Facility facility = item.getFacility();
        binding.experienceName.setText(item.getFacility().getName());
        b.z(binding.experienceName, new String[]{facility.getName()});
        List facets = facility.getFacets();
        Intrinsics.checkNotNullExpressionValue(facets, "getFacets(...)");
        Iterator it = facets.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((FacilityFacet) next).getCategory(), "height"));
        FacilityFacet facilityFacet = (FacilityFacet) next;
        if (facilityFacet != null) {
            binding.heightRestrictions.setText(facilityFacet.getValue());
            binding.heightRestrictions.setVisibility(0);
        }
        RecommenderThemer recommenderThemer = getRecommenderThemer();
        String ancestorThemeParkId = facility.getAncestorThemeParkId();
        String str = (ancestorThemeParkId == null || (listSplit$default = StringsKt.split$default(ancestorThemeParkId, new String[]{ScanAndGoConstantsKt.SEMI_COLON_CHARACTER}, false, 0, 6, (Object) null)) == null) ? null : (String) CollectionsKt.firstOrNull(listSplit$default);
        if (str == null) {
            str = "";
        }
        ItineraryParkHeaderData itineraryParkHeader = recommenderThemer.getItineraryParkHeader(str);
        String parkName = itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null;
        binding.parkName.setText(parkName != null ? parkName : "");
        binding.parkName.setVisibility(0);
        float dimension = binding.experienceImage.getResources().getDimension(R.dimen.recommender_corner_radius_normal);
        String listImageUrl = facility.getListImageUrl();
        if (listImageUrl != null && !StringsKt.isBlank(listImageUrl)) {
            PicassoUtils picassoUtils = getPicassoUtils();
            String listImageUrl2 = facility.getListImageUrl();
            Intrinsics.checkNotNullExpressionValue(listImageUrl2, "getListImageUrl(...)");
            ImageView imageView = holder.getBinding().experienceImage;
            Intrinsics.checkNotNullExpressionValue(imageView, "experienceImage");
            picassoUtils.loadRoundedCornerImage(listImageUrl2, imageView, dimension, null);
        } else {
            Drawable drawableF = h.f(holder.getBinding().experienceImage.getResources(), R.drawable.option_placeholder, (Resources.Theme) null);
            Intrinsics.checkNotNull(drawableF, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            Drawable drawableA = e.a(Resources.getSystem(), ((BitmapDrawable) drawableF).getBitmap());
            Intrinsics.checkNotNullExpressionValue(drawableA, "create(...)");
            drawableA.e(true);
            drawableA.f(dimension);
            holder.getBinding().experienceImage.setImageDrawable(drawableA);
        }
        b.z(binding.heightWaitTimeAccessibilityContainer, new String[]{binding.parkName.getText().toString(), binding.heightRestrictions.getText().toString(), ((Object) binding.waitTimeLabel.getText()) + " " + ((Object) binding.waitTimeDetail.getText())});
    }
}
