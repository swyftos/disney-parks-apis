package com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006*\u00018\b\u0007\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0002<;B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0010\u001a\u00020\u000e*\u00020\u000b2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001d\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\"\u001a\u00020\u000e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u000e¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u000e¢\u0006\u0004\b*\u0010%J\u001d\u0010-\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u0007¢\u0006\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u00102R\u0014\u00103\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView;", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabAdapter$OppMenuTabClickListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Lkotlin/Function2;", "Landroidx/recyclerview/widget/RecyclerView$g0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "action", "forEachVisibleItem", "(Landroidx/recyclerview/widget/LinearLayoutManager;Lkotlin/jvm/functions/Function2;)V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView$MenuTabsListener;", "menuTabsListener", "setMenuTabsListener", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView$MenuTabsListener;)V", "categoryPosition", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "categoryName", "onTabClicked", "(ILjava/lang/String;)V", "url", "categoryId", "onCategoryIconLoadError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabModel;", "tabs", "setTabs", "(Ljava/util/List;)V", "revealTabs", "()V", "Landroid/graphics/Canvas;", "c", "onDraw", "(Landroid/graphics/Canvas;)V", "hideTabs", "prevCategoryTabPosition", "currentCategoryTabPosition", "changeSelectedCategory", "(II)V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabAdapter;", "menuTabsAdapter", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabAdapter;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView$MenuTabsListener;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/graphics/drawable/TransitionDrawable;", "crossfadeBackground", "Landroid/graphics/drawable/TransitionDrawable;", "com/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView$tabsGoneAnimator$1", "tabsGoneAnimator", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView$tabsGoneAnimator$1;", "Companion", "MenuTabsListener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenuTabsView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuTabsView.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView\n+ 2 ViewExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewExtensionKt\n*L\n1#1,174:1\n54#2,11:175\n*S KotlinDebug\n*F\n+ 1 MenuTabsView.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView\n*L\n61#1:175,11\n*E\n"})
public final class MenuTabsView extends RecyclerView implements MenuTabAdapter.OppMenuTabClickListener {
    private static final long ANIMATION_DURATION = 300;
    private static final int ANIMATION_DURATION_ENTER_CROSSFADE = 300;
    private static final int ANIMATION_DURATION_EXIT_CROSSFADE = 500;
    private static final long ANIMATION_TAB_INTERVAL = 30;

    @NotNull
    private final TransitionDrawable crossfadeBackground;

    @NotNull
    private final LinearLayoutManager linearLayoutManager;

    @NotNull
    private final MenuTabAdapter menuTabsAdapter;

    @Nullable
    private MenuTabsListener menuTabsListener;

    @NotNull
    private final MenuTabsView$tabsGoneAnimator$1 tabsGoneAnimator;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J&\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView$MenuTabsListener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onTabClicked", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "categoryPosition", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "categoryName", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onCategoryScrolledChanged", "onCategoryIconLoadError", "url", "categoryId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface MenuTabsListener {
        void onCategoryIconLoadError(@Nullable String url, @Nullable String categoryName, @Nullable String categoryId);

        void onCategoryScrolledChanged(@NotNull String categoryName);

        void onTabClicked(int categoryPosition, @NotNull String categoryName);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MenuTabsView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void forEachVisibleItem(LinearLayoutManager linearLayoutManager, Function2<? super Integer, ? super RecyclerView.g0, Unit> function2) {
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            RecyclerView.g0 g0VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            if (g0VarFindViewHolderForAdapterPosition == null) {
                return;
            }
            function2.invoke(Integer.valueOf(iFindFirstVisibleItemPosition), g0VarFindViewHolderForAdapterPosition);
            if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                return;
            } else {
                iFindFirstVisibleItemPosition++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideTabs$lambda$0(final MenuTabsView menuTabsView) {
        final int iFindLastVisibleItemPosition = menuTabsView.linearLayoutManager.findLastVisibleItemPosition();
        menuTabsView.forEachVisibleItem(menuTabsView.linearLayoutManager, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.c
            public final Object invoke(Object obj, Object obj2) {
                return MenuTabsView.hideTabs$lambda$0$0(this.a, iFindLastVisibleItemPosition, ((Integer) obj).intValue(), (RecyclerView.g0) obj2);
            }
        });
        menuTabsView.crossfadeBackground.reverseTransition(ANIMATION_DURATION_EXIT_CROSSFADE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit hideTabs$lambda$0$0(MenuTabsView menuTabsView, int i, int i2, RecyclerView.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "vh");
        ViewPropertyAnimator duration = g0Var.itemView.animate().setStartDelay(((long) i2) * ANIMATION_TAB_INTERVAL).translationY(-menuTabsView.getMeasuredHeight()).setDuration(ANIMATION_DURATION);
        if (i2 == i) {
            duration.setListener(menuTabsView.tabsGoneAnimator);
        }
        duration.start();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit revealTabs$lambda$0(int i, RecyclerView.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "vh");
        View view = g0Var.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        Animation animation = view.getAnimation();
        if (animation != null) {
            animation.cancel();
        }
        view.clearAnimation();
        view.setTranslationY(0.0f);
        return Unit.INSTANCE;
    }

    public final void changeSelectedCategory(int prevCategoryTabPosition, int currentCategoryTabPosition) {
        RecyclerView.h adapter = getAdapter();
        if (adapter == null || adapter.getItemCount() != 0) {
            smoothScrollToPosition(currentCategoryTabPosition);
            MenuTabModel itemAtIndex = this.menuTabsAdapter.getItemAtIndex(currentCategoryTabPosition);
            MenuTabsListener menuTabsListener = this.menuTabsListener;
            if (menuTabsListener != null) {
                menuTabsListener.onCategoryScrolledChanged(itemAtIndex.getName());
            }
            this.menuTabsAdapter.selectCategoryByPosition(prevCategoryTabPosition, currentCategoryTabPosition);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hideTabs() {
        RecyclerView.h adapter = getAdapter();
        if (adapter == null || adapter.getItemCount() != 0) {
            this.menuTabsAdapter.setupExitAnimation();
            post(new Runnable() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.b
                @Override // java.lang.Runnable
                public final void run() {
                    MenuTabsView.hideTabs$lambda$0(this.a);
                }
            });
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.MenuTabAdapter.OppMenuTabClickListener
    public void onCategoryIconLoadError(@Nullable String url, @Nullable String categoryName, @Nullable String categoryId) {
        MenuTabsListener menuTabsListener = this.menuTabsListener;
        if (menuTabsListener != null) {
            menuTabsListener.onCategoryIconLoadError(url, categoryName, categoryId);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(@NotNull Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        super.onDraw(c);
        if (this.menuTabsAdapter.getItemCount() <= 0 || getMeasuredHeight() != 0) {
            return;
        }
        this.menuTabsAdapter.notifyDataSetChanged();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.MenuTabAdapter.OppMenuTabClickListener
    public void onTabClicked(int categoryPosition, @NotNull String categoryName) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        MenuTabsListener menuTabsListener = this.menuTabsListener;
        if (menuTabsListener != null) {
            menuTabsListener.onTabClicked(categoryPosition, categoryName);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void revealTabs() {
        RecyclerView.h adapter = getAdapter();
        if (adapter == null || adapter.getItemCount() != 0) {
            forEachVisibleItem(this.linearLayoutManager, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.d
                public final Object invoke(Object obj, Object obj2) {
                    return MenuTabsView.revealTabs$lambda$0(((Integer) obj).intValue(), (RecyclerView.g0) obj2);
                }
            });
            ViewExtensionKt.setAsVisible(this);
            scheduleLayoutAnimation();
            this.menuTabsAdapter.setupEnterAnimation();
            this.crossfadeBackground.startTransition(ANIMATION_DURATION_ENTER_CROSSFADE);
        }
    }

    public final void setMenuTabsListener(@NotNull MenuTabsListener menuTabsListener) {
        Intrinsics.checkNotNullParameter(menuTabsListener, "menuTabsListener");
        this.menuTabsListener = menuTabsListener;
    }

    public final void setTabs(@NotNull List<MenuTabModel> tabs) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        MenuTabAdapter menuTabAdapter = this.menuTabsAdapter;
        menuTabAdapter.setItems(tabs);
        menuTabAdapter.notifyDataSetChanged();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MenuTabsView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.MenuTabsView$tabsGoneAnimator$1] */
    @JvmOverloads
    public MenuTabsView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        MenuTabAdapter menuTabAdapter = new MenuTabAdapter(this);
        this.menuTabsAdapter = menuTabAdapter;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
        this.linearLayoutManager = linearLayoutManager;
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{new ColorDrawable(0), androidx.core.content.a.getDrawable(context, R.drawable.menu_tabs_background)});
        transitionDrawable.setCrossFadeEnabled(true);
        this.crossfadeBackground = transitionDrawable;
        this.tabsGoneAnimator = new com.disney.wdpro.facilityui.activities.a() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.MenuTabsView$tabsGoneAnimator$1
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ViewExtensionKt.setAsGone(this.this$0);
            }
        };
        setHasFixedSize(true);
        setLayoutManager(linearLayoutManager);
        setLayoutAnimation(AnimationUtils.loadLayoutAnimation(context, R.anim.menu_tab_layout_animation_enter));
        setAdapter(menuTabAdapter);
        setBackground(transitionDrawable);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.MenuTabsView$special$$inlined$afterMeasured$1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (this.getMeasuredWidth() > 0 && this.getMeasuredHeight() > 0) {
                    this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    ((MenuTabsView) this).scheduleLayoutAnimation();
                } else {
                    if (ViewExtensionKt.isVisible(this)) {
                        return;
                    }
                    this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            }
        });
        ViewExtensionKt.setAsInvisible(this);
    }

    public /* synthetic */ MenuTabsView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
