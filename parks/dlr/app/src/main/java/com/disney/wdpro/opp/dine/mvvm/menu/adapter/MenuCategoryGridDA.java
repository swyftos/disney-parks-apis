package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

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
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.kaleidoscope.Kaleidoscope;
import com.disney.wdpro.opp.dine.databinding.OppDineMenuCategoryGridItemViewBinding;
import com.disney.wdpro.opp.dine.databinding.OppDineMenuCategoryGridViewBinding;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.presentation.lottie.KaleidoscopeMenuExtKt;
import com.disney.wdpro.opp.dine.ui.model.MenuCategoryGridModel;
import com.disney.wdpro.opp.dine.ui.model.MenuGridCategoryRecyclerModel;
import com.disney.wdpro.opp.dine.ui.util.ViewAnimationExtensionKt;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00142\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0014\u0015\u0016B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryGridDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryGridDA$MenuCategoryGridViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuCategoryGridModel;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryGridDA$Actions;", "actions", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryGridDA$Actions;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryGridDA$MenuCategoryGridViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryGridDA$MenuCategoryGridViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/MenuCategoryGridModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryGridDA$Actions;", "getActions", "()Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryGridDA$Actions;", "Companion", "Actions", "MenuCategoryGridViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuCategoryGridDA implements com.disney.wdpro.commons.adapter.c<MenuCategoryGridViewHolder, MenuCategoryGridModel> {
    private static final int LARGE_SCREEN_COLUMNS = 4;
    private static final int MAX_VISIBLE_ROWS = 2;
    private static final int SCREEN_RESOLUTION_PIXEL_THRESHOLD = 320;
    private static final int SMALL_SCREEN_COLUMNS = 3;
    public static final int VIEW_TYPE = 1002;

    @NotNull
    private final Actions actions;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J&\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryGridDA$Actions;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onCategoryGridClicked", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "categoryTabPosition", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "categoryName", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onSeeAllCategoriesButtonClicked", "onCategoryGridIconLoadError", "url", "categoryId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Actions {
        void onCategoryGridClicked(int categoryTabPosition, @NotNull String categoryName);

        void onCategoryGridIconLoadError(@Nullable String url, @Nullable String categoryName, @Nullable String categoryId);

        void onSeeAllCategoriesButtonClicked();
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u00020\b8B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryGridDA$MenuCategoryGridViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineMenuCategoryGridViewBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryGridDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineMenuCategoryGridViewBinding;)V", "Lcom/disney/wdpro/opp/dine/ui/model/MenuGridCategoryRecyclerModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "position", "totalItems", "Landroid/view/View;", "createNewChildCategoryView", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuGridCategoryRecyclerModel;II)Landroid/view/View;", "Landroid/content/res/Resources;", "resources", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getItemContentDescription", "(Landroid/content/res/Resources;Lcom/disney/wdpro/opp/dine/ui/model/MenuGridCategoryRecyclerModel;II)Ljava/lang/CharSequence;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuCategoryGridModel;", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuCategoryGridModel;)V", "Lcom/disney/wdpro/opp/dine/databinding/OppDineMenuCategoryGridViewBinding;", "getBinding", "()Lcom/disney/wdpro/opp/dine/databinding/OppDineMenuCategoryGridViewBinding;", "Landroid/widget/GridLayout;", "categoryGridView", "Landroid/widget/GridLayout;", "Landroid/widget/TextView;", "showAllCategoriesButton", "Landroid/widget/TextView;", "maxColumnCount", "I", "getMaxColumnCount", "()I", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMenuCategoryGridDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuCategoryGridDA.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryGridDA$MenuCategoryGridViewHolder\n+ 2 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt\n*L\n1#1,206:1\n115#2,7:207\n*S KotlinDebug\n*F\n+ 1 MenuCategoryGridDA.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryGridDA$MenuCategoryGridViewHolder\n*L\n136#1:207,7\n*E\n"})
    public final class MenuCategoryGridViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OppDineMenuCategoryGridViewBinding binding;

        @NotNull
        private final GridLayout categoryGridView;
        private int maxColumnCount;

        @NotNull
        private final TextView showAllCategoriesButton;
        final /* synthetic */ MenuCategoryGridDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MenuCategoryGridViewHolder(@NotNull MenuCategoryGridDA menuCategoryGridDA, OppDineMenuCategoryGridViewBinding oppDineMenuCategoryGridViewBinding) {
            super(oppDineMenuCategoryGridViewBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineMenuCategoryGridViewBinding, "binding");
            this.this$0 = menuCategoryGridDA;
            this.binding = oppDineMenuCategoryGridViewBinding;
            GridLayout gridLayout = oppDineMenuCategoryGridViewBinding.oppDineMenuCategoryGrid;
            Intrinsics.checkNotNullExpressionValue(gridLayout, "oppDineMenuCategoryGrid");
            this.categoryGridView = gridLayout;
            TextView textView = oppDineMenuCategoryGridViewBinding.oppDineMenuCategoryGridMoreButton;
            Intrinsics.checkNotNullExpressionValue(textView, "oppDineMenuCategoryGridMoreButton");
            this.showAllCategoriesButton = textView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(MenuCategoryGridModel menuCategoryGridModel, final MenuCategoryGridViewHolder menuCategoryGridViewHolder, MenuCategoryGridDA menuCategoryGridDA, final List list, final int i, final int i2, View view) {
            menuCategoryGridModel.setShowAllCategoriesButton$opp_dine_ui_release(true);
            final Resources resources = menuCategoryGridViewHolder.categoryGridView.getContext().getResources();
            ViewExtensionKt.forEachView(menuCategoryGridViewHolder.categoryGridView, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.a
                public final Object invoke(Object obj, Object obj2) {
                    return MenuCategoryGridDA.MenuCategoryGridViewHolder.bind$lambda$0$0(this.a, resources, list, i, ((Integer) obj).intValue(), (View) obj2);
                }
            });
            ObjectAnimator objectAnimatorAnimatorFadeOut$default = ViewAnimationExtensionKt.animatorFadeOut$default(menuCategoryGridViewHolder.showAllCategoriesButton, 0L, 0.0f, 0.0f, 7, (Object) null);
            objectAnimatorAnimatorFadeOut$default.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuCategoryGridDA$MenuCategoryGridViewHolder$bind$lambda$0$$inlined$addOnEndAnimationListener$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    ViewExtensionKt.setAsGone(this.this$0.showAllCategoriesButton);
                    long j = 0;
                    for (int i3 = i2; i3 < i; i3++) {
                        View viewCreateNewChildCategoryView = this.this$0.createNewChildCategoryView((MenuGridCategoryRecyclerModel) list.get(i3), i3, i);
                        ViewExtensionKt.scaleDown(viewCreateNewChildCategoryView);
                        this.this$0.categoryGridView.addView(viewCreateNewChildCategoryView);
                        AnimatorSet animatorSetScaleSequentially = ViewAnimationExtensionKt.scaleSequentially(viewCreateNewChildCategoryView, new Pair[]{TuplesKt.to(Float.valueOf(1.02f), 300L), TuplesKt.to(Float.valueOf(0.95f), 100L), TuplesKt.to(Float.valueOf(1.0f), 100L)});
                        animatorSetScaleSequentially.setStartDelay(j);
                        animatorSetScaleSequentially.start();
                        j += (long) 30;
                    }
                    GridLayout gridLayout = this.this$0.categoryGridView;
                    final MenuCategoryGridDA.MenuCategoryGridViewHolder menuCategoryGridViewHolder2 = this.this$0;
                    final int i4 = i2;
                    ViewExtensionKt.postDelayed(gridLayout, 300L, new Function0<Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuCategoryGridDA$MenuCategoryGridViewHolder$bind$1$2$2
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m202invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m202invoke() {
                            View childAt = menuCategoryGridViewHolder2.categoryGridView.getChildAt(i4);
                            if (childAt != null) {
                                childAt.sendAccessibilityEvent(8);
                            }
                        }
                    });
                }
            });
            objectAnimatorAnimatorFadeOut$default.start();
            menuCategoryGridDA.getActions().onSeeAllCategoriesButtonClicked();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$0(MenuCategoryGridViewHolder menuCategoryGridViewHolder, Resources resources, List list, int i, int i2, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNull(resources);
            view.setContentDescription(menuCategoryGridViewHolder.getItemContentDescription(resources, (MenuGridCategoryRecyclerModel) list.get(i2), i2, i));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final View createNewChildCategoryView(final MenuGridCategoryRecyclerModel model, int position, int totalItems) {
            OppDineMenuCategoryGridItemViewBinding oppDineMenuCategoryGridItemViewBindingInflate = OppDineMenuCategoryGridItemViewBinding.inflate(LayoutInflater.from(this.binding.getRoot().getContext()), this.binding.getRoot(), false);
            final MenuCategoryGridDA menuCategoryGridDA = this.this$0;
            ConstraintLayout root = oppDineMenuCategoryGridItemViewBindingInflate.getRoot();
            oppDineMenuCategoryGridItemViewBindingInflate.oppMenuGridTitle.setText(model.getTitle());
            LottieAnimationView lottieAnimationView = oppDineMenuCategoryGridItemViewBindingInflate.oppMenuGridLottie;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "oppMenuGridLottie");
            KaleidoscopeMenuExtKt.loadLottieOrDefault(lottieAnimationView, model.getLottieUrl(), new Kaleidoscope.Listener() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuCategoryGridDA$MenuCategoryGridViewHolder$createNewChildCategoryView$1$1$1
                public void onError(String url) {
                    menuCategoryGridDA.getActions().onCategoryGridIconLoadError(model.getLottieUrl(), model.getTitle(), model.getId());
                }
            });
            root.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MenuCategoryGridDA.MenuCategoryGridViewHolder.createNewChildCategoryView$lambda$0$0$0(menuCategoryGridDA, model, view);
                }
            });
            Resources resources = root.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            root.setContentDescription(getItemContentDescription(resources, model, position, totalItems));
            Intrinsics.checkNotNullExpressionValue(root, "with(...)");
            return root;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void createNewChildCategoryView$lambda$0$0$0(MenuCategoryGridDA menuCategoryGridDA, MenuGridCategoryRecyclerModel menuGridCategoryRecyclerModel, View view) {
            menuCategoryGridDA.getActions().onCategoryGridClicked(menuGridCategoryRecyclerModel.getCategoryPosition(), menuGridCategoryRecyclerModel.getTitle());
        }

        private final CharSequence getItemContentDescription(Resources resources, MenuGridCategoryRecyclerModel model, int position, int totalItems) {
            String string = resources.getString(R.string.opp_dine_accessibility_menu_categories_grid_item, model.getTitle(), Integer.valueOf(position + 1), Integer.valueOf(totalItems));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        private final int getMaxColumnCount() {
            if (this.maxColumnCount == 0) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                Context context = ((RecyclerView.g0) this).itemView.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                this.maxColumnCount = (displayMetrics.widthPixels <= MenuCategoryGridDA.SCREEN_RESOLUTION_PIXEL_THRESHOLD || displayMetrics.densityDpi > 480) ? 3 : 4;
            }
            return this.maxColumnCount;
        }

        public final void bind(@NotNull final MenuCategoryGridModel item) {
            boolean z;
            final int i;
            Intrinsics.checkNotNullParameter(item, "item");
            final List categories = item.getCategories();
            final int size = categories.size();
            int maxColumnCount = getMaxColumnCount() * 2;
            this.categoryGridView.removeAllViews();
            this.categoryGridView.setColumnCount(getMaxColumnCount());
            if (!item.isShowAllCategoriesEnabled$opp_dine_ui_release() || item.getShowAllCategoriesButton$opp_dine_ui_release() || size <= maxColumnCount) {
                z = false;
                i = size;
            } else {
                z = true;
                i = maxColumnCount;
            }
            for (int i2 = 0; i2 < i; i2++) {
                this.categoryGridView.addView(createNewChildCategoryView((MenuGridCategoryRecyclerModel) categories.get(i2), i2, i));
            }
            this.showAllCategoriesButton.setText(item.getCopyModel().getSeeAllCategoriesCta());
            this.showAllCategoriesButton.setVisibility(z ? 0 : 8);
            TextView textView = this.showAllCategoriesButton;
            final MenuCategoryGridDA menuCategoryGridDA = this.this$0;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MenuCategoryGridDA.MenuCategoryGridViewHolder.bind$lambda$0(item, this, menuCategoryGridDA, categories, size, i, view);
                }
            });
        }

        @NotNull
        public final OppDineMenuCategoryGridViewBinding getBinding() {
            return this.binding;
        }
    }

    public MenuCategoryGridDA(@NotNull Actions actions) {
        Intrinsics.checkNotNullParameter(actions, "actions");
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
    public MenuCategoryGridViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineMenuCategoryGridViewBinding oppDineMenuCategoryGridViewBindingInflate = OppDineMenuCategoryGridViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineMenuCategoryGridViewBindingInflate, "inflate(...)");
        return new MenuCategoryGridViewHolder(this, oppDineMenuCategoryGridViewBindingInflate);
    }

    public void onBindViewHolder(@NotNull MenuCategoryGridViewHolder holder, @NotNull MenuCategoryGridModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
