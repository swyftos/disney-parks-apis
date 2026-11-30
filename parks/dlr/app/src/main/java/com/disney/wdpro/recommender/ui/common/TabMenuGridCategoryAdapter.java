package com.disney.wdpro.recommender.ui.common;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.RecommenderViewAnimUtils;
import com.disney.wdpro.recommender.core.utils.ViewUtils;
import com.disney.wdpro.recommender.databinding.TabMenuCategoryGridItemViewBinding;
import com.disney.wdpro.recommender.databinding.TabMenuCategoryGridViewBinding;
import com.disney.wdpro.recommender.ui.lottie.KaleidoscopeMenuExtKt;
import com.disney.wdpro.recommender.ui.tab.TabMenuCategoryGridModel;
import com.disney.wdpro.recommender.ui.tab.TabMenuGridCategoryRecyclerModel;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001a2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u001b\u001c\u001d\u001aB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/TabMenuGridCategoryAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/common/TabMenuGridCategoryAdapter$TabMenuGridCategoryViewHolder;", "Lcom/disney/wdpro/recommender/ui/common/TabMenuGridCategoryAdapter$TabMenuGridCategoryViewType;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/ui/common/TabMenuGridCategoryAdapter$Actions;", "actions", "<init>", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/recommender/ui/common/TabMenuGridCategoryAdapter$Actions;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/common/TabMenuGridCategoryAdapter$TabMenuGridCategoryViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/common/TabMenuGridCategoryAdapter$TabMenuGridCategoryViewHolder;Lcom/disney/wdpro/recommender/ui/common/TabMenuGridCategoryAdapter$TabMenuGridCategoryViewType;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/recommender/ui/common/TabMenuGridCategoryAdapter$Actions;", "getActions", "()Lcom/disney/wdpro/recommender/ui/common/TabMenuGridCategoryAdapter$Actions;", "", "spaceRecalculated", "Z", "Companion", "Actions", "TabMenuGridCategoryViewType", "TabMenuGridCategoryViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {2, 2, 0}, xi = 48)
public final class TabMenuGridCategoryAdapter implements com.disney.wdpro.commons.adapter.c<TabMenuGridCategoryViewHolder, TabMenuGridCategoryViewType> {
    private static final int LARGE_SCREEN_COLUMNS = 4;
    private static final int MAX_VISIBLE_ROWS = 2;
    private static final int SCREEN_RESOLUTION_PIXEL_THRESHOLD = 320;
    private static final int SMALL_SCREEN_COLUMNS = 3;
    public static final int TAB_MENU_GRID_CATEGORY_VIEW_TYPE = 1007;

    @NotNull
    private final Actions actions;

    @NotNull
    private final RecommenderThemer recommenderThemer;
    private boolean spaceRecalculated;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/TabMenuGridCategoryAdapter$Actions;", "", "onCategoryGridClicked", "", "categoryTabPosition", "", "categoryName", "", "onSeeAllCategoriesButtonClicked", "onSelectedItemsUpdated", "onTabGridWidthCalculated", "width", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {2, 2, 0}, xi = 48)
    public interface Actions {
        void onCategoryGridClicked(int categoryTabPosition, @NotNull String categoryName);

        void onSeeAllCategoriesButtonClicked();

        void onSelectedItemsUpdated();

        void onTabGridWidthCalculated(int width);
    }

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010#\u001a\u00020\b8B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/TabMenuGridCategoryAdapter$TabMenuGridCategoryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/TabMenuCategoryGridViewBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/ui/common/TabMenuGridCategoryAdapter;Lcom/disney/wdpro/recommender/databinding/TabMenuCategoryGridViewBinding;)V", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuGridCategoryRecyclerModel;", "model", "", "position", "totalItems", "", "isSelected", "Landroid/view/View;", "createNewChildCategoryView", "(Lcom/disney/wdpro/recommender/ui/tab/TabMenuGridCategoryRecyclerModel;IIZ)Landroid/view/View;", "Landroid/content/res/Resources;", "resources", "", "getItemContentDescription", "(Landroid/content/res/Resources;Lcom/disney/wdpro/recommender/ui/tab/TabMenuGridCategoryRecyclerModel;IIZ)Ljava/lang/CharSequence;", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuCategoryGridModel;", ScanAndGoApiPathConstants.PATH_ITEM, "", "bind", "(Lcom/disney/wdpro/recommender/ui/tab/TabMenuCategoryGridModel;)V", "Lcom/disney/wdpro/recommender/databinding/TabMenuCategoryGridViewBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/TabMenuCategoryGridViewBinding;", "Landroid/widget/GridLayout;", "categoryGridView", "Landroid/widget/GridLayout;", "Landroid/widget/TextView;", "showAllCategoriesButton", "Landroid/widget/TextView;", "maxColumnCount", "I", "getMaxColumnCount", "()I", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTabMenuGridCategoryAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabMenuGridCategoryAdapter.kt\ncom/disney/wdpro/recommender/ui/common/TabMenuGridCategoryAdapter$TabMenuGridCategoryViewHolder\n+ 2 ViewExtension.kt\ncom/disney/wdpro/recommender/core/utils/ViewUtils\n+ 3 ViewAnimationExtension.kt\ncom/disney/wdpro/recommender/core/utils/RecommenderViewAnimUtils\n*L\n1#1,248:1\n60#2,11:249\n102#3,7:260\n*S KotlinDebug\n*F\n+ 1 TabMenuGridCategoryAdapter.kt\ncom/disney/wdpro/recommender/ui/common/TabMenuGridCategoryAdapter$TabMenuGridCategoryViewHolder\n*L\n152#1:249,11\n116#1:260,7\n*E\n"})
    public final class TabMenuGridCategoryViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TabMenuCategoryGridViewBinding binding;

        @NotNull
        private final GridLayout categoryGridView;
        private int maxColumnCount;

        @NotNull
        private final TextView showAllCategoriesButton;
        final /* synthetic */ TabMenuGridCategoryAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TabMenuGridCategoryViewHolder(@NotNull TabMenuGridCategoryAdapter tabMenuGridCategoryAdapter, TabMenuCategoryGridViewBinding tabMenuCategoryGridViewBinding) {
            super(tabMenuCategoryGridViewBinding.getRoot());
            Intrinsics.checkNotNullParameter(tabMenuCategoryGridViewBinding, "binding");
            this.this$0 = tabMenuGridCategoryAdapter;
            this.binding = tabMenuCategoryGridViewBinding;
            GridLayout gridLayout = tabMenuCategoryGridViewBinding.tabMenuCategoryGrid;
            Intrinsics.checkNotNullExpressionValue(gridLayout, "tabMenuCategoryGrid");
            this.categoryGridView = gridLayout;
            TextView textView = tabMenuCategoryGridViewBinding.tabMenuCategoryGridMoreButton;
            Intrinsics.checkNotNullExpressionValue(textView, "tabMenuCategoryGridMoreButton");
            this.showAllCategoriesButton = textView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(TabMenuCategoryGridModel tabMenuCategoryGridModel, final TabMenuGridCategoryViewHolder tabMenuGridCategoryViewHolder, TabMenuGridCategoryAdapter tabMenuGridCategoryAdapter, final List list, final int i, final int i2, View view) {
            tabMenuCategoryGridModel.setShowAllCategoriesButton$recommender_lib_release(true);
            final Resources resources = tabMenuGridCategoryViewHolder.categoryGridView.getContext().getResources();
            ViewUtils.forEachView(tabMenuGridCategoryViewHolder.categoryGridView, new Function2() { // from class: com.disney.wdpro.recommender.ui.common.p
                public final Object invoke(Object obj, Object obj2) {
                    return TabMenuGridCategoryAdapter.TabMenuGridCategoryViewHolder.bind$lambda$0$0(this.a, resources, list, i, ((Integer) obj).intValue(), (View) obj2);
                }
            });
            ObjectAnimator objectAnimatorAnimatorFadeOut$default = RecommenderViewAnimUtils.animatorFadeOut$default(tabMenuGridCategoryViewHolder.showAllCategoriesButton, 0L, 0.0f, 0.0f, 7, (Object) null);
            objectAnimatorAnimatorFadeOut$default.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.recommender.ui.common.TabMenuGridCategoryAdapter$TabMenuGridCategoryViewHolder$bind$lambda$0$$inlined$addOnEndAnimationListener$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    ViewUtils.setAsGone(this.this$0.showAllCategoriesButton);
                    long j = 0;
                    for (int i3 = i2; i3 < i; i3++) {
                        View viewCreateNewChildCategoryView = this.this$0.createNewChildCategoryView((TabMenuGridCategoryRecyclerModel) list.get(i3), i3, i, false);
                        ViewUtils.scaleDown(viewCreateNewChildCategoryView);
                        this.this$0.categoryGridView.addView(viewCreateNewChildCategoryView);
                        AnimatorSet animatorSetScaleSequentially = RecommenderViewAnimUtils.scaleSequentially(viewCreateNewChildCategoryView, new Pair[]{TuplesKt.to(Float.valueOf(1.02f), 300L), TuplesKt.to(Float.valueOf(0.95f), 100L), TuplesKt.to(Float.valueOf(1.0f), 100L)});
                        animatorSetScaleSequentially.setStartDelay(j);
                        animatorSetScaleSequentially.start();
                        j += (long) 30;
                    }
                }
            });
            objectAnimatorAnimatorFadeOut$default.start();
            tabMenuGridCategoryAdapter.getActions().onSeeAllCategoriesButtonClicked();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$0(TabMenuGridCategoryViewHolder tabMenuGridCategoryViewHolder, Resources resources, List list, int i, int i2, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNull(resources);
            view.setContentDescription(tabMenuGridCategoryViewHolder.getItemContentDescription(resources, (TabMenuGridCategoryRecyclerModel) list.get(i2), i2, i, false));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final View createNewChildCategoryView(final TabMenuGridCategoryRecyclerModel model, final int position, int totalItems, boolean isSelected) {
            final TabMenuCategoryGridItemViewBinding tabMenuCategoryGridItemViewBindingInflate = TabMenuCategoryGridItemViewBinding.inflate(LayoutInflater.from(this.binding.tabMenuCategoryGridContainer.getContext()), this.binding.tabMenuCategoryGridContainer, false);
            final TabMenuGridCategoryAdapter tabMenuGridCategoryAdapter = this.this$0;
            tabMenuCategoryGridItemViewBindingInflate.tabMenuGridTitle.setText(model.getTitle());
            ViewGroup.LayoutParams layoutParams = tabMenuCategoryGridItemViewBindingInflate.tabMenuCategoryGridItemViewContainer.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = model.getLeftMargin();
            marginLayoutParams.rightMargin = model.getRightMargin();
            tabMenuCategoryGridItemViewBindingInflate.tabMenuCategoryGridItemViewContainer.setLayoutParams(marginLayoutParams);
            LottieAnimationView lottieAnimationView = tabMenuCategoryGridItemViewBindingInflate.tabMenuGridLottie;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "tabMenuGridLottie");
            KaleidoscopeMenuExtKt.loadLottieOrDefault$default(lottieAnimationView, model.getLottieUrl(), false, 2, null);
            if (isSelected) {
                tabMenuCategoryGridItemViewBindingInflate.tabMenuGridLottie.u();
                tabMenuCategoryGridItemViewBindingInflate.tabMenuGridTitle.setTextColor(l4.h.d(((RecyclerView.g0) this).itemView.getResources(), R.color.recommender_error_message_background_blue, (Resources.Theme) null));
                tabMenuCategoryGridItemViewBindingInflate.tabMenuGridTitle.setTypeface(l4.h.h(((RecyclerView.g0) this).itemView.getContext(), R.font.twdc_font_heavy));
            }
            tabMenuCategoryGridItemViewBindingInflate.tabMenuCategoryGridItemViewContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.common.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TabMenuGridCategoryAdapter.TabMenuGridCategoryViewHolder.createNewChildCategoryView$lambda$0$0(model, tabMenuCategoryGridItemViewBindingInflate, tabMenuGridCategoryAdapter, position, view);
                }
            });
            ConstraintLayout constraintLayout = tabMenuCategoryGridItemViewBindingInflate.tabMenuCategoryGridItemViewContainer;
            Resources resources = constraintLayout.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            constraintLayout.setContentDescription(getItemContentDescription(resources, model, position, totalItems, isSelected));
            ConstraintLayout root = tabMenuCategoryGridItemViewBindingInflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            return root;
        }

        static /* synthetic */ View createNewChildCategoryView$default(TabMenuGridCategoryViewHolder tabMenuGridCategoryViewHolder, TabMenuGridCategoryRecyclerModel tabMenuGridCategoryRecyclerModel, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 8) != 0) {
                z = false;
            }
            return tabMenuGridCategoryViewHolder.createNewChildCategoryView(tabMenuGridCategoryRecyclerModel, i, i2, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void createNewChildCategoryView$lambda$0$0(TabMenuGridCategoryRecyclerModel tabMenuGridCategoryRecyclerModel, TabMenuCategoryGridItemViewBinding tabMenuCategoryGridItemViewBinding, TabMenuGridCategoryAdapter tabMenuGridCategoryAdapter, int i, View view) {
            tabMenuCategoryGridItemViewBinding.getRoot().announceForAccessibility(tabMenuGridCategoryAdapter.recommenderThemer.getString(MerlinStringType.CommonAccessibilitySelected, MapsKt.mapOf(TuplesKt.to("text", StringsKt.replace$default(tabMenuGridCategoryRecyclerModel.getTitle(), "\n", " ", false, TabMenuGridCategoryAdapter.LARGE_SCREEN_COLUMNS, (Object) null)))));
            tabMenuGridCategoryAdapter.getActions().onCategoryGridClicked(i, tabMenuGridCategoryRecyclerModel.getTitle());
        }

        private final CharSequence getItemContentDescription(Resources resources, TabMenuGridCategoryRecyclerModel model, int position, int totalItems, boolean isSelected) {
            return this.this$0.recommenderThemer.getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to("text", this.this$0.recommenderThemer.getString(MerlinStringType.ExperiencesAccessibilityTab, MapsKt.mapOf(new Pair[]{TuplesKt.to("text", StringsKt.replace$default(model.getTitle(), "\n", " ", false, TabMenuGridCategoryAdapter.LARGE_SCREEN_COLUMNS, (Object) null)), TuplesKt.to("index", Integer.valueOf(position + 1)), TuplesKt.to("total", Integer.valueOf(totalItems))}))))) + ", " + this.this$0.recommenderThemer.getString(MerlinStringType.ExperiencesAccessibilityHintSkip, MapsKt.mapOf(TuplesKt.to("text", StringsKt.replace$default(model.getTitle(), "\n", " ", false, TabMenuGridCategoryAdapter.LARGE_SCREEN_COLUMNS, (Object) null))));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getMaxColumnCount() {
            if (this.maxColumnCount == 0) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                Context context = this.binding.tabMenuCategoryGridContainer.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                this.maxColumnCount = displayMetrics.widthPixels > TabMenuGridCategoryAdapter.SCREEN_RESOLUTION_PIXEL_THRESHOLD ? TabMenuGridCategoryAdapter.LARGE_SCREEN_COLUMNS : TabMenuGridCategoryAdapter.SMALL_SCREEN_COLUMNS;
            }
            return this.maxColumnCount;
        }

        public final void bind(@NotNull final TabMenuCategoryGridModel item) {
            final int i;
            boolean z;
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
            final List<TabMenuGridCategoryRecyclerModel> categories = item.getCategories();
            final int size = categories.size();
            int currentPosition = item.getCurrentPosition();
            int maxColumnCount = getMaxColumnCount() * 2;
            this.categoryGridView.removeAllViews();
            this.categoryGridView.setColumnCount(getMaxColumnCount());
            if (!item.getIsShowAllCategoriesEnabled() || item.getShowAllCategoriesButton() || size <= maxColumnCount) {
                i = size;
                z = false;
            } else {
                i = maxColumnCount;
                z = true;
            }
            int i2 = 0;
            while (i2 < i) {
                this.categoryGridView.addView(createNewChildCategoryView(categories.get(i2), i2, i, i2 == currentPosition));
                i2++;
            }
            this.showAllCategoriesButton.setVisibility(z ? 0 : 8);
            TextView textView = this.showAllCategoriesButton;
            final TabMenuGridCategoryAdapter tabMenuGridCategoryAdapter = this.this$0;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.common.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TabMenuGridCategoryAdapter.TabMenuGridCategoryViewHolder.bind$lambda$0(item, this, tabMenuGridCategoryAdapter, categories, size, i, view);
                }
            });
            this.categoryGridView.setVisibility(size > 1 ? 0 : 8);
            this.binding.bottomDivider.setVisibility(size <= 1 ? 8 : 0);
            if (this.this$0.spaceRecalculated) {
                return;
            }
            final LinearLayout root = this.binding.getRoot();
            final TabMenuGridCategoryAdapter tabMenuGridCategoryAdapter2 = this.this$0;
            root.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.recommender.ui.common.TabMenuGridCategoryAdapter$TabMenuGridCategoryViewHolder$bind$$inlined$afterMeasured$1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (root.getMeasuredWidth() <= 0 || root.getMeasuredHeight() <= 0) {
                        if (ViewUtils.isVisible(root)) {
                            return;
                        }
                        root.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        return;
                    }
                    root.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    tabMenuGridCategoryAdapter2.spaceRecalculated = true;
                    if (this.categoryGridView.getRowCount() != 1 || size >= this.getMaxColumnCount()) {
                        return;
                    }
                    int width = ((RecyclerView.g0) this).itemView.getWidth();
                    int width2 = this.categoryGridView.getWidth();
                    tabMenuGridCategoryAdapter2.getActions().onTabGridWidthCalculated(width);
                    int i3 = width - width2;
                    if (i3 > 0) {
                        int i4 = size;
                        final int i5 = i3 / i4;
                        final int i6 = width2 / i4;
                        GridLayout gridLayout = this.categoryGridView;
                        final List list = categories;
                        ViewUtils.forEachView(gridLayout, new Function2<Integer, View, Unit>() { // from class: com.disney.wdpro.recommender.ui.common.TabMenuGridCategoryAdapter$TabMenuGridCategoryViewHolder$bind$2$1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke(((Number) obj).intValue(), (View) obj2);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(int i7, View view) {
                                Intrinsics.checkNotNullParameter(view, "view");
                                int width3 = (i5 + (i6 - view.getWidth())) / 2;
                                list.get(i7).setLeftMargin(width3);
                                list.get(i7).setRightMargin(width3);
                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                marginLayoutParams.leftMargin = width3;
                                marginLayoutParams.rightMargin = width3;
                                view.setLayoutParams(marginLayoutParams);
                            }
                        });
                    }
                }
            });
        }

        @NotNull
        public final TabMenuCategoryGridViewBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/TabMenuGridCategoryAdapter$TabMenuGridCategoryViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuCategoryGridModel;", "tabMenuCategoryGridModel", "<init>", "(Lcom/disney/wdpro/recommender/ui/tab/TabMenuCategoryGridModel;)V", "", "getViewType", "()I", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuCategoryGridModel;", "getTabMenuCategoryGridModel", "()Lcom/disney/wdpro/recommender/ui/tab/TabMenuCategoryGridModel;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {2, 2, 0}, xi = 48)
    public static final class TabMenuGridCategoryViewType implements com.disney.wdpro.commons.adapter.g {
        public static final int $stable = 8;

        @NotNull
        private final TabMenuCategoryGridModel tabMenuCategoryGridModel;

        public TabMenuGridCategoryViewType(@NotNull TabMenuCategoryGridModel tabMenuCategoryGridModel) {
            Intrinsics.checkNotNullParameter(tabMenuCategoryGridModel, "tabMenuCategoryGridModel");
            this.tabMenuCategoryGridModel = tabMenuCategoryGridModel;
        }

        @NotNull
        public final TabMenuCategoryGridModel getTabMenuCategoryGridModel() {
            return this.tabMenuCategoryGridModel;
        }

        public int getViewType() {
            return TabMenuGridCategoryAdapter.TAB_MENU_GRID_CATEGORY_VIEW_TYPE;
        }
    }

    public TabMenuGridCategoryAdapter(@NotNull RecommenderThemer recommenderThemer, @NotNull Actions actions) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.recommenderThemer = recommenderThemer;
        this.actions = actions;
    }

    @NotNull
    public final Actions getActions() {
        return this.actions;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public TabMenuGridCategoryViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        TabMenuCategoryGridViewBinding tabMenuCategoryGridViewBindingInflate = TabMenuCategoryGridViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(tabMenuCategoryGridViewBindingInflate, "inflate(...)");
        return new TabMenuGridCategoryViewHolder(this, tabMenuCategoryGridViewBindingInflate);
    }

    public void onBindViewHolder(@NotNull TabMenuGridCategoryViewHolder holder, @NotNull TabMenuGridCategoryViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        holder.bind(item.getTabMenuCategoryGridModel());
    }
}
