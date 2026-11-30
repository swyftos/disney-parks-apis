package com.disney.wdpro.recommender.ui.experiences;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.MustDoExperienceItemBinding;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import l4.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u001c\u001d\u001e\u001bB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/experiences/UnavailableExperiencesItemAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/experiences/UnavailableExperiencesItemAdapter$UnavailableExperiencesItemViewHolder;", "Lcom/disney/wdpro/recommender/ui/experiences/UnavailableExperiencesItemAdapter$UnavailableExperiencesItemViewType;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/experiences/UnavailableExperiencesItemAdapter$UnavailableExperiencesItemViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/experiences/UnavailableExperiencesItemAdapter$UnavailableExperiencesItemViewHolder;Lcom/disney/wdpro/recommender/ui/experiences/UnavailableExperiencesItemAdapter$UnavailableExperiencesItemViewType;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;)V", "Companion", "ExperiencesItemActions", "UnavailableExperiencesItemViewType", "UnavailableExperiencesItemViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class UnavailableExperiencesItemAdapter implements com.disney.wdpro.commons.adapter.c<UnavailableExperiencesItemViewHolder, UnavailableExperiencesItemViewType> {
    public static final int UNAVAILABLE_EXPERIENCES_ITEM_VIEW_TYPE = 1019;

    @Inject
    public PicassoUtils picassoUtils;

    @NotNull
    private final RecommenderThemer recommenderThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/experiences/UnavailableExperiencesItemAdapter$ExperiencesItemActions;", "", "experienceSelectionUpdated", "", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/recommender/ui/experiences/UnavailableExperiencesItemAdapter$UnavailableExperiencesItemViewType;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface ExperiencesItemActions {
        void experienceSelectionUpdated(@NotNull UnavailableExperiencesItemViewType item);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/experiences/UnavailableExperiencesItemAdapter$UnavailableExperiencesItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/MustDoExperienceItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/MustDoExperienceItemBinding;)V", "Lcom/disney/wdpro/recommender/databinding/MustDoExperienceItemBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/MustDoExperienceItemBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class UnavailableExperiencesItemViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final MustDoExperienceItemBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnavailableExperiencesItemViewHolder(@NotNull MustDoExperienceItemBinding mustDoExperienceItemBinding) {
            super(mustDoExperienceItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(mustDoExperienceItemBinding, "binding");
            this.binding = mustDoExperienceItemBinding;
        }

        @NotNull
        public final MustDoExperienceItemBinding getBinding() {
            return this.binding;
        }
    }

    public UnavailableExperiencesItemAdapter(@NotNull Context context, @NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        this.recommenderThemer = recommenderThemer;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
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

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setPicassoUtils(@NotNull PicassoUtils picassoUtils) {
        Intrinsics.checkNotNullParameter(picassoUtils, "<set-?>");
        this.picassoUtils = picassoUtils;
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\u001e¨\u0006\""}, d2 = {"Lcom/disney/wdpro/recommender/ui/experiences/UnavailableExperiencesItemAdapter$UnavailableExperiencesItemViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/facility/model/Facility;", "experienceItem", "", "unavailableDetail", "<init>", "(Lcom/disney/wdpro/facility/model/Facility;Ljava/lang/String;)V", "", "getViewType", "()I", "Lcom/disney/wdpro/facility/model/Facility;", "getExperienceItem", "()Lcom/disney/wdpro/facility/model/Facility;", "setExperienceItem", "(Lcom/disney/wdpro/facility/model/Facility;)V", "Ljava/lang/String;", "getUnavailableDetail", "()Ljava/lang/String;", "", "available", "Z", "getAvailable", "()Z", "setAvailable", "(Z)V", "itemCount", "I", "getItemCount", "setItemCount", "(I)V", "itemIndex", "getItemIndex", "setItemIndex", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class UnavailableExperiencesItemViewType implements g {
        public static final int $stable = 8;
        private boolean available;

        @NotNull
        private Facility experienceItem;
        private int itemCount;
        private int itemIndex;

        @Nullable
        private final String unavailableDetail;

        public UnavailableExperiencesItemViewType(@NotNull Facility facility, @Nullable String str) {
            Intrinsics.checkNotNullParameter(facility, "experienceItem");
            this.experienceItem = facility;
            this.unavailableDetail = str;
            this.itemIndex = 1;
        }

        public final boolean getAvailable() {
            return this.available;
        }

        @NotNull
        public final Facility getExperienceItem() {
            return this.experienceItem;
        }

        public final int getItemCount() {
            return this.itemCount;
        }

        public final int getItemIndex() {
            return this.itemIndex;
        }

        @Nullable
        public final String getUnavailableDetail() {
            return this.unavailableDetail;
        }

        public int getViewType() {
            return UnavailableExperiencesItemAdapter.UNAVAILABLE_EXPERIENCES_ITEM_VIEW_TYPE;
        }

        public final void setAvailable(boolean z) {
            this.available = z;
        }

        public final void setExperienceItem(@NotNull Facility facility) {
            Intrinsics.checkNotNullParameter(facility, "<set-?>");
            this.experienceItem = facility;
        }

        public final void setItemCount(int i) {
            this.itemCount = i;
        }

        public final void setItemIndex(int i) {
            this.itemIndex = i;
        }

        public /* synthetic */ UnavailableExperiencesItemViewType(Facility facility, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(facility, (i & 2) != 0 ? null : str);
        }
    }

    @NotNull
    public UnavailableExperiencesItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        MustDoExperienceItemBinding mustDoExperienceItemBindingInflate = MustDoExperienceItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(mustDoExperienceItemBindingInflate, "inflate(...)");
        return new UnavailableExperiencesItemViewHolder(mustDoExperienceItemBindingInflate);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x006d  */
    public void onBindViewHolder(@NotNull UnavailableExperiencesItemViewHolder holder, @NotNull UnavailableExperiencesItemViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        Facility experienceItem = item.getExperienceItem();
        holder.getBinding().experienceName.setText(experienceItem.getName());
        holder.getBinding().experienceHeight.setVisibility(8);
        String listImageUrl = experienceItem.getListImageUrl();
        if (listImageUrl == null || listImageUrl.length() == 0) {
            holder.getBinding().experienceImage.setImageDrawable(h.f(holder.getBinding().getRoot().getResources(), R.drawable.option_placeholder, (Resources.Theme) null));
        } else {
            String listImageUrl2 = experienceItem.getListImageUrl();
            Intrinsics.checkNotNullExpressionValue(listImageUrl2, "getListImageUrl(...)");
            if (!StringsKt.isBlank(listImageUrl2)) {
                float dimension = holder.getBinding().experienceImage.getResources().getDimension(R.dimen.recommender_corner_radius_normal);
                PicassoUtils picassoUtils = getPicassoUtils();
                String listImageUrl3 = experienceItem.getListImageUrl();
                Intrinsics.checkNotNullExpressionValue(listImageUrl3, "getListImageUrl(...)");
                ImageView imageView = holder.getBinding().experienceImage;
                Intrinsics.checkNotNullExpressionValue(imageView, "experienceImage");
                picassoUtils.loadRoundedCornerImage(listImageUrl3, imageView, dimension, null);
            } else {
                holder.getBinding().experienceImage.setImageDrawable(h.f(holder.getBinding().getRoot().getResources(), R.drawable.option_placeholder, (Resources.Theme) null));
            }
        }
        holder.getBinding().experienceDivider.setVisibility(item.getItemIndex() == item.getItemCount() + (-1) ? 8 : 0);
        holder.getBinding().experienceCheckBox.setEnabled(item.getAvailable());
        String unavailableDetail = item.getUnavailableDetail();
        if (unavailableDetail != null && !StringsKt.isBlank(unavailableDetail)) {
            holder.getBinding().experienceStatusContent.setVisibility(0);
            holder.getBinding().experienceStatusIcon.setText(this.recommenderThemer.getPeptasiaIcon(MerlinIconType.ExperiencesUnavailableExperiencesIcon));
            holder.getBinding().experienceStatusText.setText(item.getUnavailableDetail());
        } else {
            holder.getBinding().experienceStatusContent.setVisibility(8);
        }
        CharSequence text = holder.getBinding().experienceName.getText();
        CharSequence text2 = holder.getBinding().experienceStatusText.getText();
        Intrinsics.checkNotNull(text2);
        CharSequence charSequence = StringsKt.isBlank(text2) ? null : text2;
        if (charSequence != null) {
            text = ((Object) text) + ", " + ((Object) charSequence);
        }
        holder.getBinding().getRoot().setContentDescription(this.recommenderThemer.getString(MerlinStringType.ExperiencesAccessibilityCheckbox, MapsKt.mapOf(new Pair[]{TuplesKt.to("checked", this.recommenderThemer.getString(MerlinStringType.CommonAccessibilityUnchecked)), TuplesKt.to("text", text), TuplesKt.to("index", Integer.valueOf(item.getItemIndex() + 1)), TuplesKt.to("total", Integer.valueOf(item.getItemCount()))})));
    }
}
