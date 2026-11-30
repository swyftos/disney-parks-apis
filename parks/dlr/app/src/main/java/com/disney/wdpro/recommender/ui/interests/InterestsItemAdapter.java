package com.disney.wdpro.recommender.ui.interests;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.a;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.model.CategoryFiltersOption;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.model.PreferenceInterest;
import com.disney.wdpro.recommender.core.themer.MerlinIntType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.MenuItemBinding;
import com.disney.wdpro.recommender.ui.interests.InterestsItemAdapter;
import com.disney.wdpro.recommender.ui.interfaces.RecyclerViewItemClickListener;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l4.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 12\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00042341B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00065"}, d2 = {"Lcom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter$InterestsItemViewHolder;", "Lcom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter$InterestsItemViewType;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter$InterestsItemActions;", "actions", "Lcom/disney/wdpro/recommender/ui/interfaces/RecyclerViewItemClickListener;", "clickListener", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter$InterestsItemActions;Lcom/disney/wdpro/recommender/ui/interfaces/RecyclerViewItemClickListener;)V", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "updateContentDescription", "(Lcom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter$InterestsItemViewHolder;Lcom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter$InterestsItemViewType;)V", "", "getLocalizedDisplayName", "(Lcom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter$InterestsItemViewType;)Ljava/lang/String;", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter$InterestsItemViewHolder;", "onBindViewHolder", "Landroid/content/Context;", "Lcom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter$InterestsItemActions;", "Lcom/disney/wdpro/recommender/ui/interfaces/RecyclerViewItemClickListener;", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Companion", "InterestsItemActions", "InterestsItemViewType", "InterestsItemViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInterestsItemAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InterestsItemAdapter.kt\ncom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n295#2,2:167\n295#2,2:169\n295#2,2:172\n1#3:171\n*S KotlinDebug\n*F\n+ 1 InterestsItemAdapter.kt\ncom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter\n*L\n112#1:167,2\n154#1:169,2\n158#1:172,2\n*E\n"})
public final class InterestsItemAdapter implements c<InterestsItemViewHolder, InterestsItemViewType> {
    public static final int INTERESTS_ITEM_VIEW_TYPE = 10090;

    @NotNull
    private final InterestsItemActions actions;

    @NotNull
    private final RecyclerViewItemClickListener clickListener;

    @NotNull
    private final Context context;

    @Inject
    public FacilityManager facilityManager;

    @Inject
    public PicassoUtils picassoUtils;

    @Inject
    public RecommenderThemer recommenderThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter$InterestsItemActions;", "", "onItemClicked", "", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter$InterestsItemViewType;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface InterestsItemActions {
        void onItemClicked(@NotNull InterestsItemViewType item);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter$InterestsItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/MenuItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/MenuItemBinding;)V", "Lcom/disney/wdpro/recommender/databinding/MenuItemBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/MenuItemBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class InterestsItemViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final MenuItemBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InterestsItemViewHolder(@NotNull MenuItemBinding menuItemBinding) {
            super(menuItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(menuItemBinding, "binding");
            this.binding = menuItemBinding;
        }

        @NotNull
        public final MenuItemBinding getBinding() {
            return this.binding;
        }
    }

    public InterestsItemAdapter(@NotNull Context context, @NotNull InterestsItemActions interestsItemActions, @NotNull RecyclerViewItemClickListener recyclerViewItemClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(interestsItemActions, "actions");
        Intrinsics.checkNotNullParameter(recyclerViewItemClickListener, "clickListener");
        this.context = context;
        this.actions = interestsItemActions;
        this.clickListener = recyclerViewItemClickListener;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    private final String getLocalizedDisplayName(InterestsItemViewType item) {
        Facility facility;
        List facets;
        String value;
        Object next;
        String value2;
        String facetId = item.getMenuItemData().getFacetId();
        if (facetId == null) {
            return item.getMenuItemData().getDisplayName();
        }
        List<CategoryFiltersOption> filterOptions = item.getFilterOptions();
        Object obj = null;
        if (filterOptions != null) {
            Iterator<T> it = filterOptions.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((CategoryFiltersOption) next).getFacetId(), facetId));
            CategoryFiltersOption categoryFiltersOption = (CategoryFiltersOption) next;
            if (categoryFiltersOption != null && (value2 = categoryFiltersOption.getValue()) != null) {
                return value2;
            }
        }
        List facilitiesWithFacetId = getFacilityManager().getFacilitiesWithFacetId(facetId);
        if (facilitiesWithFacetId != null && (facility = (Facility) CollectionsKt.firstOrNull(facilitiesWithFacetId)) != null && (facets = facility.getFacets()) != null) {
            for (Object obj2 : facets) {
                if (Intrinsics.areEqual(((FacilityFacet) obj2).getFacetId(), facetId)) {
                    obj = obj2;
                    break;
                }
            }
            FacilityFacet facilityFacet = (FacilityFacet) obj;
            if (facilityFacet != null && (value = facilityFacet.getValue()) != null) {
                return value;
            }
        }
        return item.getMenuItemData().getDisplayName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(InterestsItemViewType interestsItemViewType, InterestsItemViewHolder interestsItemViewHolder, InterestsItemAdapter interestsItemAdapter, View view) {
        boolean z = interestsItemViewType.getSelectedItems().contains(interestsItemViewType) || interestsItemViewType.getSelected();
        if (z) {
            interestsItemViewHolder.getBinding().menuItemCheckMark.setImageDrawable(a.getDrawable(interestsItemAdapter.context, R.drawable.item_default));
            interestsItemViewType.getSelectedItems().remove(interestsItemViewType);
        } else {
            int i = interestsItemAdapter.getRecommenderThemer().getInt(MerlinIntType.InterestsSelectionLimit);
            if (i != -1 && interestsItemViewType.getSelectedItems().size() >= i) {
                RecyclerViewItemClickListener recyclerViewItemClickListener = interestsItemAdapter.clickListener;
                View view2 = ((RecyclerView.g0) interestsItemViewHolder).itemView;
                Intrinsics.checkNotNullExpressionValue(view2, "itemView");
                recyclerViewItemClickListener.onTooManyItemsSelected(view2, interestsItemViewType);
                return;
            }
            interestsItemViewHolder.getBinding().menuItemCheckMark.setImageDrawable(a.getDrawable(interestsItemAdapter.context, R.drawable.item_selected));
            interestsItemViewType.getSelectedItems().add(interestsItemViewType);
        }
        interestsItemViewType.setSelected(!z);
        interestsItemAdapter.actions.onItemClicked(interestsItemViewType);
        RecyclerViewItemClickListener recyclerViewItemClickListener2 = interestsItemAdapter.clickListener;
        View view3 = ((RecyclerView.g0) interestsItemViewHolder).itemView;
        Intrinsics.checkNotNullExpressionValue(view3, "itemView");
        recyclerViewItemClickListener2.onMenuItemCLick(view3, interestsItemViewType);
        interestsItemAdapter.updateContentDescription(interestsItemViewHolder, interestsItemViewType);
    }

    private final void updateContentDescription(InterestsItemViewHolder holder, InterestsItemViewType item) {
        holder.getBinding().getRoot().setContentDescription(getRecommenderThemer().getString(MerlinStringType.ExperiencesAccessibilityCheckbox, MapsKt.mapOf(new Pair[]{TuplesKt.to("checked", item.getSelected() ? getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityChecked) : getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityUnchecked)), TuplesKt.to("text", getLocalizedDisplayName(item)), TuplesKt.to("index", Integer.valueOf(item.getItemIndex() + 1)), TuplesKt.to("total", Integer.valueOf(item.getTotalItems()))})));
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

    @NotNull
    public InterestsItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        MenuItemBinding menuItemBindingInflate = MenuItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(menuItemBindingInflate, "inflate(...)");
        return new InterestsItemViewHolder(menuItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull final InterestsItemViewHolder holder, @NotNull final InterestsItemViewType item) {
        List<CategoryFiltersOption> filterOptions;
        Object next;
        String mediaUrl;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        if (!item.getSelectedItems().contains(item) && !item.getSelected()) {
            holder.getBinding().menuItemCheckMark.setImageDrawable(a.getDrawable(this.context, R.drawable.item_default));
        } else {
            holder.getBinding().menuItemCheckMark.setImageDrawable(a.getDrawable(this.context, R.drawable.item_selected));
        }
        item.getMenuItemData();
        updateContentDescription(holder, item);
        holder.getBinding().menuItemTitle.setText(getLocalizedDisplayName(item));
        holder.getBinding().getRoot().setOnClickListener(new View.OnClickListener() { // from class: s50.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InterestsItemAdapter.onBindViewHolder$lambda$0(item, holder, this, view);
            }
        });
        String facetId = item.getMenuItemData().getFacetId();
        if (facetId != null && (filterOptions = item.getFilterOptions()) != null) {
            Iterator<T> it = filterOptions.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((CategoryFiltersOption) next).getFacetId(), facetId));
            CategoryFiltersOption categoryFiltersOption = (CategoryFiltersOption) next;
            if (categoryFiltersOption != null && (mediaUrl = categoryFiltersOption.getMediaUrl()) != null && !StringsKt.isBlank(mediaUrl)) {
                float dimension = holder.getBinding().menuItemImage.getResources().getDimension(R.dimen.recommender_corner_radius_large);
                PicassoUtils picassoUtils = getPicassoUtils();
                String mediaUrl2 = categoryFiltersOption.getMediaUrl();
                Intrinsics.checkNotNullExpressionValue(mediaUrl2, "getMediaUrl(...)");
                ImageView imageView = holder.getBinding().menuItemImage;
                Intrinsics.checkNotNullExpressionValue(imageView, "menuItemImage");
                picassoUtils.loadRoundedCornerImage(mediaUrl2, imageView, dimension, null);
                return;
            }
        }
        holder.getBinding().menuItemImage.setImageDrawable(h.f(holder.getBinding().menuItemButton.getResources(), R.drawable.option_placeholder, (Resources.Theme) null));
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\"\u0010\u001d\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010!R\"\u0010\"\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\u000e\"\u0004\b$\u0010!¨\u0006%"}, d2 = {"Lcom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter$InterestsItemViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/recommender/core/model/PreferenceInterest;", "menuItemData", "", "selected", "", "selectedItems", "Lcom/disney/wdpro/facility/model/CategoryFiltersOption;", "filterOptions", "<init>", "(Lcom/disney/wdpro/recommender/core/model/PreferenceInterest;ZLjava/util/List;Ljava/util/List;)V", "", "getViewType", "()I", "Lcom/disney/wdpro/recommender/core/model/PreferenceInterest;", "getMenuItemData", "()Lcom/disney/wdpro/recommender/core/model/PreferenceInterest;", "Z", "getSelected", "()Z", "setSelected", "(Z)V", "Ljava/util/List;", "getSelectedItems", "()Ljava/util/List;", "setSelectedItems", "(Ljava/util/List;)V", "getFilterOptions", "totalItems", "I", "getTotalItems", "setTotalItems", "(I)V", "itemIndex", "getItemIndex", "setItemIndex", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class InterestsItemViewType implements g {
        public static final int $stable = 8;

        @Nullable
        private final List<CategoryFiltersOption> filterOptions;
        private int itemIndex;

        @NotNull
        private final PreferenceInterest menuItemData;
        private boolean selected;

        @NotNull
        private List<InterestsItemViewType> selectedItems;
        private int totalItems;

        public InterestsItemViewType(@NotNull PreferenceInterest preferenceInterest, boolean z, @NotNull List<InterestsItemViewType> list, @Nullable List<CategoryFiltersOption> list2) {
            Intrinsics.checkNotNullParameter(preferenceInterest, "menuItemData");
            Intrinsics.checkNotNullParameter(list, "selectedItems");
            this.menuItemData = preferenceInterest;
            this.selected = z;
            this.selectedItems = list;
            this.filterOptions = list2;
        }

        @Nullable
        public final List<CategoryFiltersOption> getFilterOptions() {
            return this.filterOptions;
        }

        public final int getItemIndex() {
            return this.itemIndex;
        }

        @NotNull
        public final PreferenceInterest getMenuItemData() {
            return this.menuItemData;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        @NotNull
        public final List<InterestsItemViewType> getSelectedItems() {
            return this.selectedItems;
        }

        public final int getTotalItems() {
            return this.totalItems;
        }

        public int getViewType() {
            return InterestsItemAdapter.INTERESTS_ITEM_VIEW_TYPE;
        }

        public final void setItemIndex(int i) {
            this.itemIndex = i;
        }

        public final void setSelected(boolean z) {
            this.selected = z;
        }

        public final void setSelectedItems(@NotNull List<InterestsItemViewType> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.selectedItems = list;
        }

        public final void setTotalItems(int i) {
            this.totalItems = i;
        }

        public /* synthetic */ InterestsItemViewType(PreferenceInterest preferenceInterest, boolean z, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(preferenceInterest, (i & 2) != 0 ? false : z, list, (i & 8) != 0 ? null : list2);
        }
    }
}
