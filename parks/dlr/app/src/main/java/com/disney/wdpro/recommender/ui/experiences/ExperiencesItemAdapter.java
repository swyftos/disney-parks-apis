package com.disney.wdpro.recommender.ui.experiences;

import android.content.Context;
import android.content.res.Resources;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.RecommenderAccessibilityUtils;
import com.disney.wdpro.recommender.databinding.MustDoExperienceItemBinding;
import com.disney.wdpro.recommender.databinding.ToDoFacetInfoBinding;
import com.disney.wdpro.recommender.ui.interfaces.RecyclerViewItemClickListener;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.recommender.ui.utils.RecommenderViewUtilsKt;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 >2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004?@A>B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u001a\u001a\u00020\u00192\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00032\n\u0010 \u001a\u00060\u001ej\u0002`\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0003H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010,R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006B"}, d2 = {"Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter$ExperiencesItemViewHolder;", "Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter$ExperiencesItemViewType;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter$ExperiencesItemActions;", "actions", "Lcom/disney/wdpro/recommender/ui/interfaces/RecyclerViewItemClickListener;", "clickListener", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter$ExperiencesItemActions;Lcom/disney/wdpro/recommender/ui/interfaces/RecyclerViewItemClickListener;)V", "", "title", "Landroid/text/Spanned;", "icon", "Lcom/disney/wdpro/recommender/databinding/ToDoFacetInfoBinding;", "createToDoFacetInfoBinding", "(Ljava/lang/String;Landroid/text/Spanned;)Lcom/disney/wdpro/recommender/databinding/ToDoFacetInfoBinding;", "", "selectedItems", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "type", "", "getExperienceCount", "(Ljava/util/List;Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;)I", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "facetTitleStringBuilder", "", "updateContentDescription", "(Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter$ExperiencesItemViewHolder;Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter$ExperiencesItemViewType;Ljava/lang/StringBuilder;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter$ExperiencesItemViewHolder;", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter$ExperiencesItemViewHolder;Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter$ExperiencesItemViewType;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter$ExperiencesItemActions;", "Lcom/disney/wdpro/recommender/ui/interfaces/RecyclerViewItemClickListener;", "getClickListener", "()Lcom/disney/wdpro/recommender/ui/interfaces/RecyclerViewItemClickListener;", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;)V", "Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapterUtils;", "experiencesItemAdapterUtils", "Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapterUtils;", "getExperiencesItemAdapterUtils", "()Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapterUtils;", "setExperiencesItemAdapterUtils", "(Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapterUtils;)V", "Companion", "ExperiencesItemActions", "ExperiencesItemViewType", "ExperiencesItemViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExperiencesItemAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExperiencesItemAdapter.kt\ncom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,254:1\n1869#2,2:255\n1788#2,4:257\n*S KotlinDebug\n*F\n+ 1 ExperiencesItemAdapter.kt\ncom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter\n*L\n97#1:255,2\n209#1:257,4\n*E\n"})
public final class ExperiencesItemAdapter implements com.disney.wdpro.commons.adapter.c<ExperiencesItemViewHolder, ExperiencesItemViewType> {
    public static final int EXPERIENCES_ITEM_VIEW_TYPE = 1013;

    @NotNull
    private final ExperiencesItemActions actions;

    @NotNull
    private final RecyclerViewItemClickListener clickListener;

    @NotNull
    private final Context context;

    @Inject
    public ExperiencesItemAdapterUtils experiencesItemAdapterUtils;

    @Inject
    public PicassoUtils picassoUtils;

    @NotNull
    private final RecommenderThemer recommenderThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter$ExperiencesItemActions;", "", "experienceSelectionUpdated", "", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter$ExperiencesItemViewType;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface ExperiencesItemActions {
        void experienceSelectionUpdated(@NotNull ExperiencesItemViewType item);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter$ExperiencesItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/MustDoExperienceItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/MustDoExperienceItemBinding;)V", "Lcom/disney/wdpro/recommender/databinding/MustDoExperienceItemBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/MustDoExperienceItemBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ExperiencesItemViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final MustDoExperienceItemBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExperiencesItemViewHolder(@NotNull MustDoExperienceItemBinding mustDoExperienceItemBinding) {
            super(mustDoExperienceItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(mustDoExperienceItemBinding, "binding");
            this.binding = mustDoExperienceItemBinding;
        }

        @NotNull
        public final MustDoExperienceItemBinding getBinding() {
            return this.binding;
        }
    }

    public ExperiencesItemAdapter(@NotNull Context context, @NotNull RecommenderThemer recommenderThemer, @NotNull ExperiencesItemActions experiencesItemActions, @NotNull RecyclerViewItemClickListener recyclerViewItemClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(experiencesItemActions, "actions");
        Intrinsics.checkNotNullParameter(recyclerViewItemClickListener, "clickListener");
        this.context = context;
        this.recommenderThemer = recommenderThemer;
        this.actions = experiencesItemActions;
        this.clickListener = recyclerViewItemClickListener;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    private final ToDoFacetInfoBinding createToDoFacetInfoBinding(String title, Spanned icon) {
        ToDoFacetInfoBinding toDoFacetInfoBindingInflate = ToDoFacetInfoBinding.inflate(LayoutInflater.from(this.context));
        Intrinsics.checkNotNullExpressionValue(toDoFacetInfoBindingInflate, "inflate(...)");
        ViewGroup.LayoutParams layoutParams = toDoFacetInfoBindingInflate.facetTitle.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        toDoFacetInfoBindingInflate.facetTitle.setText(title);
        if (icon == null) {
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.bottomMargin = RecommenderViewUtilsKt.toDp(8, this.context);
            toDoFacetInfoBindingInflate.facetIcon.setVisibility(8);
        } else {
            toDoFacetInfoBindingInflate.facetIcon.setVisibility(0);
            toDoFacetInfoBindingInflate.facetIcon.setText(icon);
        }
        toDoFacetInfoBindingInflate.facetTitle.setLayoutParams(marginLayoutParams);
        return toDoFacetInfoBindingInflate;
    }

    private final int getExperienceCount(List<ExperiencesItemViewType> selectedItems, Facility.FacilityDataType type) {
        List<ExperiencesItemViewType> list = selectedItems;
        int i = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((ExperiencesItemViewType) it.next()).getExperienceItem().getType() == type && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$1(ExperiencesItemViewType experiencesItemViewType, ExperiencesItemAdapter experiencesItemAdapter, ExperiencesItemViewHolder experiencesItemViewHolder, StringBuilder sb, int i, View view) {
        Map<String, ? extends Object> map;
        MerlinStringType merlinStringType;
        Map<String, ? extends Object> mapMapOf;
        boolean selected = experiencesItemViewType.getSelected();
        Map<String, ? extends Object> mapEmptyMap = MapsKt.emptyMap();
        Map<String, ? extends Object> mapEmptyMap2 = MapsKt.emptyMap();
        MerlinStringType merlinStringType2 = MerlinStringType.ExperiencesMaxLimitErrorDescription;
        MerlinStringType merlinStringType3 = MerlinStringType.ExperiencesMaxLimitErrorHeader;
        int size = experiencesItemViewType.getSelectedItems().size();
        List<ExperiencesItemViewType> selectedItems = experiencesItemViewType.getSelectedItems();
        Facility.FacilityDataType type = experiencesItemViewType.getExperienceItem().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        boolean z = false;
        if (experiencesItemAdapter.getExperienceCount(selectedItems, type) < experiencesItemViewType.getTypeLimit()) {
            if (size >= i) {
                mapMapOf = MapsKt.mapOf(TuplesKt.to("numExperiences", Integer.valueOf(experiencesItemViewType.getItemLimit())));
            } else {
                map = mapEmptyMap2;
                merlinStringType = merlinStringType3;
                z = true;
            }
            if (z && !selected) {
                RecyclerViewItemClickListener recyclerViewItemClickListener = experiencesItemAdapter.clickListener;
                View view2 = ((RecyclerView.g0) experiencesItemViewHolder).itemView;
                Intrinsics.checkNotNullExpressionValue(view2, "itemView");
                recyclerViewItemClickListener.onTooManyItemsSelected(view2, experiencesItemViewType, merlinStringType2, mapEmptyMap, merlinStringType, map);
                return;
            }
            experiencesItemViewHolder.getBinding().experienceCheckBox.setChecked(!selected);
            experiencesItemViewType.setSelected(!selected);
            experiencesItemAdapter.actions.experienceSelectionUpdated(experiencesItemViewType);
            RecyclerViewItemClickListener recyclerViewItemClickListener2 = experiencesItemAdapter.clickListener;
            View view3 = ((RecyclerView.g0) experiencesItemViewHolder).itemView;
            Intrinsics.checkNotNullExpressionValue(view3, "itemView");
            recyclerViewItemClickListener2.onMenuItemCLick(view3, experiencesItemViewType);
            experiencesItemAdapter.updateContentDescription(experiencesItemViewHolder, experiencesItemViewType, sb);
            RecommenderAccessibilityUtils.Companion companion = RecommenderAccessibilityUtils.Companion;
            LinearLayout root = experiencesItemViewHolder.getBinding().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            companion.announceContentDescription(root);
        }
        merlinStringType3 = MerlinStringType.ExperiencesTypeMaxLimitErrorDescription;
        mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("numExperiences", Integer.valueOf(experiencesItemViewType.getTypeLimit())), TuplesKt.to("type", experiencesItemViewType.getTypeTitle())});
        map = mapMapOf;
        merlinStringType = merlinStringType3;
        if (z) {
        }
        experiencesItemViewHolder.getBinding().experienceCheckBox.setChecked(!selected);
        experiencesItemViewType.setSelected(!selected);
        experiencesItemAdapter.actions.experienceSelectionUpdated(experiencesItemViewType);
        RecyclerViewItemClickListener recyclerViewItemClickListener3 = experiencesItemAdapter.clickListener;
        View view4 = ((RecyclerView.g0) experiencesItemViewHolder).itemView;
        Intrinsics.checkNotNullExpressionValue(view4, "itemView");
        recyclerViewItemClickListener3.onMenuItemCLick(view4, experiencesItemViewType);
        experiencesItemAdapter.updateContentDescription(experiencesItemViewHolder, experiencesItemViewType, sb);
        RecommenderAccessibilityUtils.Companion companion2 = RecommenderAccessibilityUtils.Companion;
        LinearLayout root2 = experiencesItemViewHolder.getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        companion2.announceContentDescription(root2);
    }

    private final void updateContentDescription(ExperiencesItemViewHolder holder, ExperiencesItemViewType item, StringBuilder facetTitleStringBuilder) {
        String string = item.getSelected() ? this.recommenderThemer.getString(MerlinStringType.CommonAccessibilityChecked) : this.recommenderThemer.getString(MerlinStringType.CommonAccessibilityUnchecked);
        CharSequence text = holder.getBinding().experienceName.getText();
        CharSequence text2 = holder.getBinding().experienceHeight.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        if (!StringsKt.isBlank(text2)) {
            text = ((Object) text) + ", " + ((Object) holder.getBinding().experienceHeight.getText());
        }
        CharSequence text3 = holder.getBinding().experienceStatusText.getText();
        Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
        if (!StringsKt.isBlank(text3)) {
            text = ((Object) text) + ", " + ((Object) holder.getBinding().experienceStatusText.getText());
        }
        if (item.getIsVQCapable()) {
            text = ((Object) text) + ", " + this.recommenderThemer.getString(MerlinStringType.ExperiencesVqAccessibility);
        }
        String string2 = facetTitleStringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        if (string2.length() != 0) {
            text = ((Object) text) + ", " + string2;
        }
        holder.getBinding().getRoot().setContentDescription(this.recommenderThemer.getString(MerlinStringType.ExperiencesAccessibilityCheckbox, MapsKt.mapOf(new Pair[]{TuplesKt.to("checked", string), TuplesKt.to("text", text), TuplesKt.to("index", Integer.valueOf(item.getItemIndex() + 1)), TuplesKt.to("total", Integer.valueOf(item.getItemCount()))})));
    }

    @NotNull
    public final RecyclerViewItemClickListener getClickListener() {
        return this.clickListener;
    }

    @NotNull
    public final ExperiencesItemAdapterUtils getExperiencesItemAdapterUtils() {
        ExperiencesItemAdapterUtils experiencesItemAdapterUtils = this.experiencesItemAdapterUtils;
        if (experiencesItemAdapterUtils != null) {
            return experiencesItemAdapterUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("experiencesItemAdapterUtils");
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

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setExperiencesItemAdapterUtils(@NotNull ExperiencesItemAdapterUtils experiencesItemAdapterUtils) {
        Intrinsics.checkNotNullParameter(experiencesItemAdapterUtils, "<set-?>");
        this.experiencesItemAdapterUtils = experiencesItemAdapterUtils;
    }

    public final void setPicassoUtils(@NotNull PicassoUtils picassoUtils) {
        Intrinsics.checkNotNullParameter(picassoUtils, "<set-?>");
        this.picassoUtils = picassoUtils;
    }

    @NotNull
    public ExperiencesItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        MustDoExperienceItemBinding mustDoExperienceItemBindingInflate = MustDoExperienceItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(mustDoExperienceItemBindingInflate, "inflate(...)");
        return new ExperiencesItemViewHolder(mustDoExperienceItemBindingInflate);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x00f0  */
    public void onBindViewHolder(@NotNull final ExperiencesItemViewHolder holder, @NotNull final ExperiencesItemViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        Facility experienceItem = item.getExperienceItem();
        final int itemLimit = item.getItemLimit();
        holder.getBinding().experienceName.setText(experienceItem.getName());
        LinearLayout linearLayout = holder.getBinding().facetsContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "facetsContainer");
        final StringBuilder sb = new StringBuilder();
        linearLayout.removeAllViews();
        holder.getBinding().experienceHeight.setVisibility(8);
        holder.getBinding().experienceHeight.setText((CharSequence) null);
        ExperiencesItemAdapterUtils experiencesItemAdapterUtils = getExperiencesItemAdapterUtils();
        List<FacilityFacet> facets = experienceItem.getFacets();
        Intrinsics.checkNotNullExpressionValue(facets, "getFacets(...)");
        for (DisplayableFacetAdapterItem displayableFacetAdapterItem : experiencesItemAdapterUtils.getDisplayableFacetsForItem(facets, item.getShowHeight())) {
            ToDoFacetInfoBinding toDoFacetInfoBindingCreateToDoFacetInfoBinding = createToDoFacetInfoBinding(displayableFacetAdapterItem.getTitle(), displayableFacetAdapterItem.getIcon());
            sb.append(ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE);
            sb.append(displayableFacetAdapterItem.getTitle());
            linearLayout.addView(toDoFacetInfoBindingCreateToDoFacetInfoBinding.getRoot());
        }
        holder.getBinding().experienceStatusContent.setVisibility(8);
        holder.getBinding().getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.experiences.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExperiencesItemAdapter.onBindViewHolder$lambda$1(item, this, holder, sb, itemLimit, view);
            }
        });
        String listImageUrl = experienceItem.getListImageUrl();
        if (listImageUrl == null || listImageUrl.length() == 0) {
            holder.getBinding().experienceImage.setImageDrawable(h.f(((RecyclerView.g0) holder).itemView.getResources(), R.drawable.option_placeholder, (Resources.Theme) null));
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
                holder.getBinding().experienceImage.setImageDrawable(h.f(((RecyclerView.g0) holder).itemView.getResources(), R.drawable.option_placeholder, (Resources.Theme) null));
            }
        }
        if (Intrinsics.areEqual(item.getIsEaFlexable(), Boolean.TRUE)) {
            ToDoFacetInfoBinding toDoFacetInfoBindingInflate = ToDoFacetInfoBinding.inflate(LayoutInflater.from(this.context));
            Intrinsics.checkNotNullExpressionValue(toDoFacetInfoBindingInflate, "inflate(...)");
            toDoFacetInfoBindingInflate.facetIcon.setText(this.recommenderThemer.getPeptasiaIcon(MerlinIconType.MustDoExpeditedAccess));
            toDoFacetInfoBindingInflate.facetTitle.setText(this.recommenderThemer.getString(MerlinStringType.MustDoEaFlexable));
            linearLayout.addView(toDoFacetInfoBindingInflate.getRoot());
            sb.append(ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE);
            sb.append(toDoFacetInfoBindingInflate.facetTitle.getText());
        }
        if (item.getIsVQCapable()) {
            holder.getBinding().experienceStatusContent.setVisibility(0);
            holder.getBinding().experienceStatusIcon.setText(this.recommenderThemer.getPeptasiaIcon(MerlinIconType.ExperiencesVqIcon));
            holder.getBinding().experienceStatusIcon.setTextColor(((RecyclerView.g0) holder).itemView.getResources().getColor(R.color.hyperion_slate_900, null));
            holder.getBinding().experienceStatusIcon.setBackground(null);
            holder.getBinding().experienceStatusIcon.setPadding(0, holder.getBinding().experienceStatusIcon.getPaddingTop(), 0, 0);
            holder.getBinding().experienceStatusText.setText(this.recommenderThemer.getString(MerlinStringType.ExperiencesVqDescription));
            holder.getBinding().experienceStatusText.setTextColor(((RecyclerView.g0) holder).itemView.getResources().getColor(R.color.hyperion_slate_900, null));
        } else {
            holder.getBinding().experienceStatusContent.setVisibility(8);
        }
        holder.getBinding().experienceDivider.setVisibility(item.getItemIndex() != item.getItemCount() + (-1) ? 0 : 8);
        holder.getBinding().experienceCheckBox.setChecked(item.getSelected());
        holder.getBinding().getRoot().setEnabled(item.getAvailable());
        updateContentDescription(holder, item, sb);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b/\b\u0007\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0005\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010%\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010+\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R\"\u0010.\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001a\u001a\u0004\b/\u0010\u0010\"\u0004\b0\u00101R\"\u00102\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001a\u001a\u0004\b3\u0010\u0010\"\u0004\b4\u00101R\"\u00105\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010&\u001a\u0004\b6\u0010(\"\u0004\b7\u0010*R\"\u00108\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010&\u001a\u0004\b8\u0010(\"\u0004\b9\u0010*¨\u0006:"}, d2 = {"Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter$ExperiencesItemViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/facility/model/Facility;", "experienceItem", "", "isEaFlexable", "", "itemLimit", "typeLimit", "", "typeTitle", "", "selectedItems", "<init>", "(Lcom/disney/wdpro/facility/model/Facility;Ljava/lang/Boolean;IILjava/lang/String;Ljava/util/List;)V", "getViewType", "()I", "Lcom/disney/wdpro/facility/model/Facility;", "getExperienceItem", "()Lcom/disney/wdpro/facility/model/Facility;", "setExperienceItem", "(Lcom/disney/wdpro/facility/model/Facility;)V", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setEaFlexable", "(Ljava/lang/Boolean;)V", "I", "getItemLimit", "getTypeLimit", "Ljava/lang/String;", "getTypeTitle", "()Ljava/lang/String;", "Ljava/util/List;", "getSelectedItems", "()Ljava/util/List;", "setSelectedItems", "(Ljava/util/List;)V", "selected", "Z", "getSelected", "()Z", "setSelected", "(Z)V", "available", "getAvailable", "setAvailable", "itemCount", "getItemCount", "setItemCount", "(I)V", "itemIndex", "getItemIndex", "setItemIndex", "showHeight", "getShowHeight", "setShowHeight", "isVQCapable", "setVQCapable", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ExperiencesItemViewType implements g {
        public static final int $stable = 8;
        private boolean available;

        @NotNull
        private Facility experienceItem;

        @Nullable
        private Boolean isEaFlexable;
        private boolean isVQCapable;
        private int itemCount;
        private int itemIndex;
        private final int itemLimit;
        private boolean selected;

        @NotNull
        private List<ExperiencesItemViewType> selectedItems;
        private boolean showHeight;
        private final int typeLimit;

        @NotNull
        private final String typeTitle;

        public ExperiencesItemViewType(@NotNull Facility facility, @Nullable Boolean bool, int i, int i2, @NotNull String str, @NotNull List<ExperiencesItemViewType> list) {
            Intrinsics.checkNotNullParameter(facility, "experienceItem");
            Intrinsics.checkNotNullParameter(str, "typeTitle");
            Intrinsics.checkNotNullParameter(list, "selectedItems");
            this.experienceItem = facility;
            this.isEaFlexable = bool;
            this.itemLimit = i;
            this.typeLimit = i2;
            this.typeTitle = str;
            this.selectedItems = list;
            this.available = true;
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

        public final int getItemLimit() {
            return this.itemLimit;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        @NotNull
        public final List<ExperiencesItemViewType> getSelectedItems() {
            return this.selectedItems;
        }

        public final boolean getShowHeight() {
            return this.showHeight;
        }

        public final int getTypeLimit() {
            return this.typeLimit;
        }

        @NotNull
        public final String getTypeTitle() {
            return this.typeTitle;
        }

        public int getViewType() {
            return ExperiencesItemAdapter.EXPERIENCES_ITEM_VIEW_TYPE;
        }

        @Nullable
        /* JADX INFO: renamed from: isEaFlexable, reason: from getter */
        public final Boolean getIsEaFlexable() {
            return this.isEaFlexable;
        }

        /* JADX INFO: renamed from: isVQCapable, reason: from getter */
        public final boolean getIsVQCapable() {
            return this.isVQCapable;
        }

        public final void setAvailable(boolean z) {
            this.available = z;
        }

        public final void setEaFlexable(@Nullable Boolean bool) {
            this.isEaFlexable = bool;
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

        public final void setSelected(boolean z) {
            this.selected = z;
        }

        public final void setSelectedItems(@NotNull List<ExperiencesItemViewType> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.selectedItems = list;
        }

        public final void setShowHeight(boolean z) {
            this.showHeight = z;
        }

        public final void setVQCapable(boolean z) {
            this.isVQCapable = z;
        }

        public /* synthetic */ ExperiencesItemViewType(Facility facility, Boolean bool, int i, int i2, String str, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(facility, bool, (i3 & 4) != 0 ? -1 : i, i2, str, list);
        }
    }
}
