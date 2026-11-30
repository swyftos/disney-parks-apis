package com.disney.wdpro.recommender.ui.get_ea;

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
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.model.FacilityFacetIdKt;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.GetExpeditedAccessItemBinding;
import com.disney.wdpro.recommender.services.model.NextAvailEAExperience;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l4.h;
import n4.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 )2\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0003*+)B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/disney/wdpro/recommender/ui/get_ea/GetFlexExpeditedAccessStandbyItemAdapter;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/get_ea/GetFlexExpeditedAccessStandbyItemAdapter$GetExpeditedAccessStandbyItemViewHolder;", "Lcom/disney/wdpro/recommender/ui/get_ea/GetFlexExpeditedAccessStandbyItemAdapter$GetFlexExpeditedAccessStandbyViewItem;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "holder", "", "setUpAccessibility", "(Lcom/disney/wdpro/recommender/ui/get_ea/GetFlexExpeditedAccessStandbyItemAdapter$GetExpeditedAccessStandbyItemViewHolder;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/get_ea/GetFlexExpeditedAccessStandbyItemAdapter$GetExpeditedAccessStandbyItemViewHolder;", ScanAndGoApiPathConstants.PATH_ITEM, "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/get_ea/GetFlexExpeditedAccessStandbyItemAdapter$GetExpeditedAccessStandbyItemViewHolder;Lcom/disney/wdpro/recommender/ui/get_ea/GetFlexExpeditedAccessStandbyItemAdapter$GetFlexExpeditedAccessStandbyViewItem;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;)V", "Companion", "GetFlexExpeditedAccessStandbyViewItem", "GetExpeditedAccessStandbyItemViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetFlexExpeditedAccessStandbyItemAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetFlexExpeditedAccessStandbyItemAdapter.kt\ncom/disney/wdpro/recommender/ui/get_ea/GetFlexExpeditedAccessStandbyItemAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,122:1\n295#2,2:123\n*S KotlinDebug\n*F\n+ 1 GetFlexExpeditedAccessStandbyItemAdapter.kt\ncom/disney/wdpro/recommender/ui/get_ea/GetFlexExpeditedAccessStandbyItemAdapter\n*L\n80#1:123,2\n*E\n"})
public final class GetFlexExpeditedAccessStandbyItemAdapter extends AccessibleAdapter implements c<GetExpeditedAccessStandbyItemViewHolder, GetFlexExpeditedAccessStandbyViewItem> {
    public static final int VIEW_TYPE = 10077;

    @Inject
    public FacilityManager facilityManager;

    @Inject
    public PicassoUtils picassoUtils;

    @Inject
    public RecommenderThemer themer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/get_ea/GetFlexExpeditedAccessStandbyItemAdapter$GetExpeditedAccessStandbyItemViewHolder;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/recommender/databinding/GetExpeditedAccessItemBinding;", "<init>", "(Lcom/disney/wdpro/recommender/databinding/GetExpeditedAccessItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/GetExpeditedAccessItemBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class GetExpeditedAccessStandbyItemViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final GetExpeditedAccessItemBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public GetExpeditedAccessStandbyItemViewHolder(@NotNull GetExpeditedAccessItemBinding getExpeditedAccessItemBinding) {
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

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/recommender/ui/get_ea/GetFlexExpeditedAccessStandbyItemAdapter$GetFlexExpeditedAccessStandbyViewItem;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleRecyclerViewItem;", "unavailableEAExperience", "Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", ScanAndGoApiPathConstants.PATH_FACILITY, "Lcom/disney/wdpro/facility/model/Facility;", "<init>", "(Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;Lcom/disney/wdpro/facility/model/Facility;)V", "getUnavailableEAExperience", "()Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", "getFacility", "()Lcom/disney/wdpro/facility/model/Facility;", "getViewType", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class GetFlexExpeditedAccessStandbyViewItem extends AccessibleRecyclerViewItem {
        public static final int $stable = 8;

        @NotNull
        private final Facility facility;

        @Nullable
        private final NextAvailEAExperience unavailableEAExperience;

        public GetFlexExpeditedAccessStandbyViewItem(@Nullable NextAvailEAExperience nextAvailEAExperience, @NotNull Facility facility) {
            Intrinsics.checkNotNullParameter(facility, ScanAndGoApiPathConstants.PATH_FACILITY);
            this.unavailableEAExperience = nextAvailEAExperience;
            this.facility = facility;
        }

        @NotNull
        public final Facility getFacility() {
            return this.facility;
        }

        @Nullable
        public final NextAvailEAExperience getUnavailableEAExperience() {
            return this.unavailableEAExperience;
        }

        @Override // com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem
        public int getViewType() {
            return GetFlexExpeditedAccessStandbyItemAdapter.VIEW_TYPE;
        }
    }

    public GetFlexExpeditedAccessStandbyItemAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    private final void setUpAccessibility(GetExpeditedAccessStandbyItemViewHolder holder) {
        b.z(holder.getBinding().heightWaitTimeAccessibilityContainer, new String[]{holder.getBinding().heightRestrictions.getText().toString()});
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

    public final void setThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.themer = recommenderThemer;
    }

    @NotNull
    public GetExpeditedAccessStandbyItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        GetExpeditedAccessItemBinding getExpeditedAccessItemBindingInflate = GetExpeditedAccessItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(getExpeditedAccessItemBindingInflate, "inflate(...)");
        return new GetExpeditedAccessStandbyItemViewHolder(getExpeditedAccessItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull GetExpeditedAccessStandbyItemViewHolder holder, @NotNull GetFlexExpeditedAccessStandbyViewItem item) {
        Object next;
        FacilityFacet facilityFacet;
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
        binding.experienceName.setText(facility.getName());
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
            facilityFacet = (FacilityFacet) next;
            if (FacilityFacetIdKt.isCategoryHeight(facilityFacet.getCategory())) {
                break;
            }
        } while (!FacilityFacetIdKt.isCategoryAnyHeight(facilityFacet.getCategory()));
        FacilityFacet facilityFacet2 = (FacilityFacet) next;
        if (facilityFacet2 != null) {
            binding.heightRestrictions.setText(facilityFacet2.getValue());
            binding.heightRestrictions.setVisibility(0);
        }
        float dimension = binding.experienceImage.getResources().getDimension(R.dimen.recommender_corner_radius_normal);
        String listImageUrl = facility.getListImageUrl();
        if (listImageUrl != null && !StringsKt.isBlank(listImageUrl)) {
            PicassoUtils picassoUtils = getPicassoUtils();
            String listImageUrl2 = facility.getListImageUrl();
            Intrinsics.checkNotNullExpressionValue(listImageUrl2, "getListImageUrl(...)");
            ImageView imageView = binding.experienceImage;
            Intrinsics.checkNotNullExpressionValue(imageView, "experienceImage");
            picassoUtils.loadRoundedCornerImage(listImageUrl2, imageView, dimension, null);
        } else {
            Drawable drawableF = h.f(binding.experienceImage.getResources(), R.drawable.option_placeholder, (Resources.Theme) null);
            Intrinsics.checkNotNull(drawableF, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            Drawable drawableA = e.a(Resources.getSystem(), ((BitmapDrawable) drawableF).getBitmap());
            Intrinsics.checkNotNullExpressionValue(drawableA, "create(...)");
            drawableA.e(true);
            drawableA.f(dimension);
            binding.experienceImage.setImageDrawable(drawableA);
        }
        setUpAccessibility(holder);
        NextAvailEAExperience unavailableEAExperience = item.getUnavailableEAExperience();
        if (unavailableEAExperience != null ? Intrinsics.areEqual(unavailableEAExperience.isMustDo(), Boolean.TRUE) : false) {
            binding.mustDoIcon.setText(getThemer().getPeptasiaIcon(MerlinIconType.JoinVirtualQueueMustDoIcon));
            binding.mustDoMessage.setText(getThemer().getString(MerlinStringType.JoinVirtualQueueMustDoMessage));
            binding.mustDoContainer.setContentDescription(binding.mustDoMessage.getText());
            binding.mustDoContainer.setVisibility(0);
        }
    }
}
