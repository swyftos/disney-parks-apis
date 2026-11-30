package com.disney.wdpro.recommender.ui.tab;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.utils.ViewUtils;
import com.disney.wdpro.recommender.services.model.Preference;
import com.disney.wdpro.recommender.ui.interfaces.TabMenuClickListener;
import com.disney.wdpro.recommender.ui.interfaces.TabsMenuListener;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u0001B\b\u0007\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0001EB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001c\u001a\u00020\u000b*\u00020\u00182\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b0\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u001b\u0010(\u001a\u00020\u000b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u00020\u000b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012¢\u0006\u0004\b*\u0010)J\u0015\u0010,\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u0007¢\u0006\u0004\b,\u0010\u0011J\r\u0010-\u001a\u00020\u000b¢\u0006\u0004\b-\u0010\rJ\u0017\u00100\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u000b¢\u0006\u0004\b2\u0010\rJ\u0015\u00104\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u0007¢\u0006\u0004\b4\u0010\u0011J\u0015\u00106\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u0007¢\u0006\u0004\b6\u0010\u0011R\u0017\u00108\u001a\u0002078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010<R\u0014\u0010=\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lcom/disney/wdpro/recommender/ui/tab/TabMenuView;", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/recommender/ui/interfaces/TabMenuClickListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "setupTabsEnterAnimation", "()V", "setupTabsExitAnimation", "index", "invalidateItem", "(I)V", "", "Lcom/disney/wdpro/recommender/services/model/Preference;", "items", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuModel;", "convertPreferenceCategoryToTabMenuModels", "(Ljava/util/List;)Ljava/util/List;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Lkotlin/Function2;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "action", "forEachVisibleItem", "(Landroidx/recyclerview/widget/LinearLayoutManager;Lkotlin/jvm/functions/Function2;)V", "Lcom/disney/wdpro/recommender/ui/interfaces/TabsMenuListener;", "tabsMenuListener", "setTabsMenuListener", "(Lcom/disney/wdpro/recommender/ui/interfaces/TabsMenuListener;)V", "categoryPosition", "", "categoryName", "onTabClicked", "(ILjava/lang/String;)V", "tabs", "setTabs", "(Ljava/util/List;)V", "setItems", "tabGridWidth", "setTabGridWidth", "revealTabs", "Landroid/graphics/Canvas;", "c", "onDraw", "(Landroid/graphics/Canvas;)V", "hideTabs", "currentCategoryTabPosition", "changeSelectedCategory", "currentCategoryPosition", "selectCategoryByPosition", "Lcom/disney/wdpro/recommender/ui/tab/TabsMenuViewAdapter;", "tabsMenuViewAdapter", "Lcom/disney/wdpro/recommender/ui/tab/TabsMenuViewAdapter;", "getTabsMenuViewAdapter", "()Lcom/disney/wdpro/recommender/ui/tab/TabsMenuViewAdapter;", "Lcom/disney/wdpro/recommender/ui/interfaces/TabsMenuListener;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/graphics/drawable/TransitionDrawable;", "crossfadeBackground", "Landroid/graphics/drawable/TransitionDrawable;", "com/disney/wdpro/recommender/ui/tab/TabMenuView$animationListenerToHideTabs$1", "animationListenerToHideTabs", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuView$animationListenerToHideTabs$1;", "Companion", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTabMenuView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabMenuView.kt\ncom/disney/wdpro/recommender/ui/tab/TabMenuView\n+ 2 ViewExtension.kt\ncom/disney/wdpro/recommender/core/utils/ViewUtils\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,261:1\n60#2,11:262\n1878#3,3:273\n1878#3,3:276\n*S KotlinDebug\n*F\n+ 1 TabMenuView.kt\ncom/disney/wdpro/recommender/ui/tab/TabMenuView\n*L\n45#1:262,11\n210#1:273,3\n237#1:276,3\n*E\n"})
public final class TabMenuView extends RecyclerView implements TabMenuClickListener {
    private static final long ANIMATION_DURATION = 300;
    private static final int ANIMATION_DURATION_ENTER_CROSSFADE = 300;
    private static final int ANIMATION_DURATION_EXIT_CROSSFADE = 500;
    private static final long ANIMATION_TAB_INTERVAL = 30;

    @NotNull
    private final TabMenuView$animationListenerToHideTabs$1 animationListenerToHideTabs;

    @NotNull
    private final TransitionDrawable crossfadeBackground;

    @NotNull
    private final LinearLayoutManager linearLayoutManager;

    @Nullable
    private TabsMenuListener tabsMenuListener;

    @NotNull
    private final TabsMenuViewAdapter tabsMenuViewAdapter;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TabMenuView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(View view) {
    }

    private final List<TabMenuModel> convertPreferenceCategoryToTabMenuModels(List<Preference> items) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String displayName = ((Preference) obj).getDisplayName();
            if (StringsKt.isBlank(displayName)) {
                displayName = "";
            }
            arrayList.add(new TabMenuModel(displayName, "", null, false, false, 28, null));
            i = i2;
        }
        return arrayList;
    }

    private final void forEachVisibleItem(LinearLayoutManager linearLayoutManager, Function2<? super Integer, ? super RecyclerView.g0, Unit> function2) {
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            RecyclerView.g0 g0VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            if (g0VarFindViewHolderForAdapterPosition != null) {
                function2.invoke(Integer.valueOf(iFindFirstVisibleItemPosition), g0VarFindViewHolderForAdapterPosition);
            }
            if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                return;
            } else {
                iFindFirstVisibleItemPosition++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit hideTabs$lambda$0(TabMenuView tabMenuView, int i, int i2, RecyclerView.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "vh");
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(tabMenuView.getContext(), R.anim.tab_menu_item_exit_animation);
        animationLoadAnimation.setStartOffset(((long) i2) * ANIMATION_TAB_INTERVAL);
        animationLoadAnimation.setFillAfter(true);
        g0Var.itemView.startAnimation(animationLoadAnimation);
        if (i2 == i) {
            animationLoadAnimation.setAnimationListener(tabMenuView.animationListenerToHideTabs);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void invalidateItem(int index) throws NoWhenBranchMatchedException {
        List<TabMenuModel> items$recommender_lib_release = this.tabsMenuViewAdapter.getItems$recommender_lib_release();
        RecyclerView.g0 g0VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(index);
        TabsMenuViewAdapter.TabMenuViewHolder tabMenuViewHolder = g0VarFindViewHolderForAdapterPosition instanceof TabsMenuViewAdapter.TabMenuViewHolder ? (TabsMenuViewAdapter.TabMenuViewHolder) g0VarFindViewHolderForAdapterPosition : null;
        if (tabMenuViewHolder != null) {
            tabMenuViewHolder.updateItem(index, items$recommender_lib_release.get(index));
        } else {
            this.tabsMenuViewAdapter.notifyItemChanged(index);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x002f  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit setTabGridWidth$lambda$0$0(int i, int i2, int i3, final TabMenuView tabMenuView, final int i4, final RecyclerView.g0 g0Var) {
        int i5;
        Intrinsics.checkNotNullParameter(g0Var, "vh");
        int width = (i + (i2 - g0Var.itemView.getWidth())) / 2;
        ViewGroup.LayoutParams layoutParams = g0Var.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (i3 <= 0) {
            i5 = width;
        } else if (i4 == 0) {
            int i6 = i3 + width;
            i5 = width;
            width = i6;
        } else if (i4 == tabMenuView.getChildCount() - 1) {
            i5 = i3 + width;
        } else {
            i5 = width;
        }
        tabMenuView.tabsMenuViewAdapter.getItemAtIndex(i4).setLeftMargin(width);
        tabMenuView.tabsMenuViewAdapter.getItemAtIndex(i4).setRightMargin(i5);
        ViewTreeObserver viewTreeObserver = g0Var.itemView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.recommender.ui.tab.TabMenuView$setTabGridWidth$2$1$1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (this.this$0.getTabsMenuViewAdapter().getItemAtIndex(i4).getWidth() <= 0) {
                        this.this$0.getTabsMenuViewAdapter().getItemAtIndex(i4).setWidth(g0Var.itemView.getWidth());
                    }
                    ViewTreeObserver viewTreeObserver2 = g0Var.itemView.getViewTreeObserver();
                    if (viewTreeObserver2 != null) {
                        viewTreeObserver2.removeOnGlobalLayoutListener(this);
                    }
                }
            });
        }
        marginLayoutParams.leftMargin = width;
        marginLayoutParams.rightMargin = i5;
        g0Var.itemView.setLayoutParams(marginLayoutParams);
        return Unit.INSTANCE;
    }

    private final void setupTabsEnterAnimation() {
        forEachVisibleItem(this.linearLayoutManager, new Function2() { // from class: com.disney.wdpro.recommender.ui.tab.c
            public final Object invoke(Object obj, Object obj2) {
                return TabMenuView.setupTabsEnterAnimation$lambda$0(((Integer) obj).intValue(), (RecyclerView.g0) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupTabsEnterAnimation$lambda$0(int i, RecyclerView.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "viewHolder");
        TabsMenuViewAdapter.TabMenuViewHolder tabMenuViewHolder = g0Var instanceof TabsMenuViewAdapter.TabMenuViewHolder ? (TabsMenuViewAdapter.TabMenuViewHolder) g0Var : null;
        if (tabMenuViewHolder != null) {
            tabMenuViewHolder.playEnterAnim();
        }
        return Unit.INSTANCE;
    }

    private final void setupTabsExitAnimation() {
        forEachVisibleItem(this.linearLayoutManager, new Function2() { // from class: com.disney.wdpro.recommender.ui.tab.e
            public final Object invoke(Object obj, Object obj2) {
                return TabMenuView.setupTabsExitAnimation$lambda$0(((Integer) obj).intValue(), (RecyclerView.g0) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupTabsExitAnimation$lambda$0(int i, RecyclerView.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "viewHolder");
        TabsMenuViewAdapter.TabMenuViewHolder tabMenuViewHolder = g0Var instanceof TabsMenuViewAdapter.TabMenuViewHolder ? (TabsMenuViewAdapter.TabMenuViewHolder) g0Var : null;
        if (tabMenuViewHolder != null) {
            tabMenuViewHolder.playExitAnim();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void changeSelectedCategory(int currentCategoryTabPosition) throws NoWhenBranchMatchedException {
        if (currentCategoryTabPosition >= 0) {
            RecyclerView.h adapter = getAdapter();
            if (currentCategoryTabPosition < (adapter != null ? adapter.getItemCount() : 0)) {
                smoothScrollToPosition(currentCategoryTabPosition);
                selectCategoryByPosition(currentCategoryTabPosition);
            }
        }
    }

    @NotNull
    public final TabsMenuViewAdapter getTabsMenuViewAdapter() {
        return this.tabsMenuViewAdapter;
    }

    public final void hideTabs() {
        setupTabsExitAnimation();
        final int iFindLastVisibleItemPosition = this.linearLayoutManager.findLastVisibleItemPosition();
        forEachVisibleItem(this.linearLayoutManager, new Function2() { // from class: com.disney.wdpro.recommender.ui.tab.d
            public final Object invoke(Object obj, Object obj2) {
                return TabMenuView.hideTabs$lambda$0(this.a, iFindLastVisibleItemPosition, ((Integer) obj).intValue(), (RecyclerView.g0) obj2);
            }
        });
        this.crossfadeBackground.reverseTransition(ANIMATION_DURATION_EXIT_CROSSFADE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(@NotNull Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        super.onDraw(c);
        if (this.tabsMenuViewAdapter.getItemCount() <= 0 || getMeasuredHeight() != 0) {
            return;
        }
        this.tabsMenuViewAdapter.notifyDataSetChanged();
    }

    @Override // com.disney.wdpro.recommender.ui.interfaces.TabMenuClickListener
    public void onTabClicked(int categoryPosition, @NotNull String categoryName) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        TabsMenuListener tabsMenuListener = this.tabsMenuListener;
        if (tabsMenuListener != null) {
            tabsMenuListener.onTabClicked(categoryPosition, categoryName);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void revealTabs() {
        RecyclerView.h adapter = getAdapter();
        if (adapter == null || adapter.getItemCount() != 0) {
            ViewUtils.setAsVisible(this);
            scheduleLayoutAnimation();
            setupTabsEnterAnimation();
            this.crossfadeBackground.startTransition(300);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void selectCategoryByPosition(int currentCategoryPosition) throws NoWhenBranchMatchedException {
        List<TabMenuModel> items$recommender_lib_release = this.tabsMenuViewAdapter.getItems$recommender_lib_release();
        int i = 0;
        for (Object obj : items$recommender_lib_release) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TabMenuModel tabMenuModel = (TabMenuModel) obj;
            if (tabMenuModel.getState() == TabMenuState.SELECTED && i != currentCategoryPosition) {
                tabMenuModel.setState(TabMenuState.JUST_DESELECTED);
                invalidateItem(i);
            }
            i = i2;
        }
        if (currentCategoryPosition < 0 || currentCategoryPosition >= items$recommender_lib_release.size()) {
            return;
        }
        items$recommender_lib_release.get(currentCategoryPosition).setState(TabMenuState.JUST_SELECTED);
        invalidateItem(currentCategoryPosition);
    }

    public final void setItems(@NotNull List<TabMenuModel> tabs) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        TabsMenuViewAdapter tabsMenuViewAdapter = this.tabsMenuViewAdapter;
        tabsMenuViewAdapter.setItems(tabs);
        tabsMenuViewAdapter.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setTabGridWidth(int tabGridWidth) {
        ViewTreeObserver viewTreeObserver;
        if (tabGridWidth <= 0 && (viewTreeObserver = getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.recommender.ui.tab.TabMenuView.setTabGridWidth.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    TabMenuView.this.setTabGridWidth(TabMenuView.this.getWidth());
                    ViewTreeObserver viewTreeObserver2 = TabMenuView.this.getViewTreeObserver();
                    if (viewTreeObserver2 != null) {
                        viewTreeObserver2.removeOnGlobalLayoutListener(this);
                    }
                }
            });
        }
        if (tabGridWidth > 0) {
            View viewFindViewByPosition = this.linearLayoutManager.findViewByPosition(this.linearLayoutManager.findLastVisibleItemPosition());
            if (viewFindViewByPosition != null) {
                int x = (int) (viewFindViewByPosition.getX() + viewFindViewByPosition.getWidth());
                final int width = (getWidth() - tabGridWidth) / 2;
                int i = tabGridWidth - x;
                if (i > 0) {
                    final int itemCount = i / this.tabsMenuViewAdapter.getItemCount();
                    final int itemCount2 = x / this.tabsMenuViewAdapter.getItemCount();
                    forEachVisibleItem(this.linearLayoutManager, new Function2() { // from class: com.disney.wdpro.recommender.ui.tab.a
                        public final Object invoke(Object obj, Object obj2) {
                            return TabMenuView.setTabGridWidth$lambda$0$0(itemCount, itemCount2, width, this, ((Integer) obj).intValue(), (RecyclerView.g0) obj2);
                        }
                    });
                    requestLayout();
                }
            }
        }
    }

    public final void setTabs(@NotNull List<Preference> tabs) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        TabsMenuViewAdapter tabsMenuViewAdapter = this.tabsMenuViewAdapter;
        tabsMenuViewAdapter.setItems(convertPreferenceCategoryToTabMenuModels(tabs));
        tabsMenuViewAdapter.notifyDataSetChanged();
    }

    public final void setTabsMenuListener(@NotNull TabsMenuListener tabsMenuListener) {
        Intrinsics.checkNotNullParameter(tabsMenuListener, "tabsMenuListener");
        this.tabsMenuListener = tabsMenuListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TabMenuView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [com.disney.wdpro.recommender.ui.tab.TabMenuView$animationListenerToHideTabs$1] */
    @JvmOverloads
    public TabMenuView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TabsMenuViewAdapter tabsMenuViewAdapter = new TabsMenuViewAdapter(this);
        this.tabsMenuViewAdapter = tabsMenuViewAdapter;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
        this.linearLayoutManager = linearLayoutManager;
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{new ColorDrawable(0), androidx.core.content.a.getDrawable(context, R.drawable.tab_menu_background)});
        transitionDrawable.setCrossFadeEnabled(true);
        this.crossfadeBackground = transitionDrawable;
        setHasFixedSize(true);
        setLayoutManager(linearLayoutManager);
        setLayoutAnimation(AnimationUtils.loadLayoutAnimation(context, R.anim.tab_menu_animation_enter));
        setAdapter(tabsMenuViewAdapter);
        setBackground(transitionDrawable);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.recommender.ui.tab.TabMenuView$special$$inlined$afterMeasured$1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (this.getMeasuredWidth() > 0 && this.getMeasuredHeight() > 0) {
                    this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    ((TabMenuView) this).scheduleLayoutAnimation();
                } else {
                    if (ViewUtils.isVisible(this)) {
                        return;
                    }
                    this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            }
        });
        ViewUtils.setAsInvisible(this);
        setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.tab.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TabMenuView._init_$lambda$1(view);
            }
        });
        this.animationListenerToHideTabs = new Animation.AnimationListener() { // from class: com.disney.wdpro.recommender.ui.tab.TabMenuView$animationListenerToHideTabs$1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                ViewUtils.setAsGone(this.this$0);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        };
    }

    public /* synthetic */ TabMenuView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
