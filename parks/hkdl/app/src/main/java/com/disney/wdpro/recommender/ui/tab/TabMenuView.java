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
import com.disney.wdpro.recommender.ui.tab.TabMenuView;
import i50.Preference;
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
import l60.TabMenuModel;
import s9.n;
import u50.f;
import u50.g;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006*\u0001=\b\u0007\u0018\u0000 @2\u00020\u00012\u00020\u0002:\u0001AB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001c\u001a\u00020\u000b*\u00020\u00182\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b0\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u001b\u0010#\u001a\u00020\u000b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b#\u0010$J\u001b\u0010%\u001a\u00020\u000b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012¢\u0006\u0004\b%\u0010$J\u0015\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u0007¢\u0006\u0004\b'\u0010\u0011J\r\u0010(\u001a\u00020\u000b¢\u0006\u0004\b(\u0010\rJ\u0017\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u000b¢\u0006\u0004\b-\u0010\rJ\u0015\u0010/\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u0007¢\u0006\u0004\b/\u0010\u0011J\u0015\u00101\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u0007¢\u0006\u0004\b1\u0010\u0011R\u0017\u00103\u001a\u0002028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00107R\u0014\u00108\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006B"}, d2 = {"Lcom/disney/wdpro/recommender/ui/tab/TabMenuView;", "Landroidx/recyclerview/widget/RecyclerView;", "Lu50/f;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "s2", "()V", "u2", "index", "o2", "(I)V", "", "Li50/w;", "items", "Ll60/a;", "k2", "(Ljava/util/List;)Ljava/util/List;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Lkotlin/Function2;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "action", "l2", "(Landroidx/recyclerview/widget/LinearLayoutManager;Lkotlin/jvm/functions/Function2;)V", "Lu50/g;", "tabsMenuListener", "setTabsMenuListener", "(Lu50/g;)V", "tabs", "setTabs", "(Ljava/util/List;)V", "setItems", "tabGridWidth", "setTabGridWidth", "p2", "Landroid/graphics/Canvas;", "c", "onDraw", "(Landroid/graphics/Canvas;)V", "m2", "currentCategoryTabPosition", "j2", "currentCategoryPosition", "q2", "Lcom/disney/wdpro/recommender/ui/tab/a;", "tabsMenuViewAdapter", "Lcom/disney/wdpro/recommender/ui/tab/a;", "getTabsMenuViewAdapter", "()Lcom/disney/wdpro/recommender/ui/tab/a;", "Lu50/g;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/graphics/drawable/TransitionDrawable;", "crossfadeBackground", "Landroid/graphics/drawable/TransitionDrawable;", "com/disney/wdpro/recommender/ui/tab/TabMenuView$b", "animationListenerToHideTabs", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuView$b;", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTabMenuView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabMenuView.kt\ncom/disney/wdpro/recommender/ui/tab/TabMenuView\n+ 2 ViewExtension.kt\ncom/disney/wdpro/recommender/core/utils/ViewUtils\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,261:1\n60#2,11:262\n1878#3,3:273\n1878#3,3:276\n*S KotlinDebug\n*F\n+ 1 TabMenuView.kt\ncom/disney/wdpro/recommender/ui/tab/TabMenuView\n*L\n45#1:262,11\n210#1:273,3\n237#1:276,3\n*E\n"})
public final class TabMenuView extends RecyclerView implements f {
    private final b animationListenerToHideTabs;
    private final TransitionDrawable crossfadeBackground;
    private final LinearLayoutManager linearLayoutManager;
    private g tabsMenuListener;
    private final a tabsMenuViewAdapter;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"com/disney/wdpro/recommender/ui/tab/TabMenuView$b", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", "", "onAnimationStart", "(Landroid/view/animation/Animation;)V", "onAnimationEnd", "onAnimationRepeat", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Animation.AnimationListener {
        b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            n.g(TabMenuView.this);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/recommender/ui/tab/TabMenuView$c", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "", "onGlobalLayout", "()V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements ViewTreeObserver.OnGlobalLayoutListener {
        c() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            TabMenuView.this.setTabGridWidth(TabMenuView.this.getWidth());
            ViewTreeObserver viewTreeObserver = TabMenuView.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/recommender/ui/tab/TabMenuView$d", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "", "onGlobalLayout", "()V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ int $i;
        final /* synthetic */ RecyclerView.f0 $vh;

        d(int i, RecyclerView.f0 f0Var) {
            this.$i = i;
            this.$vh = f0Var;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (TabMenuView.this.getTabsMenuViewAdapter().I(this.$i).getWidth() <= 0) {
                TabMenuView.this.getTabsMenuViewAdapter().I(this.$i).j(this.$vh.itemView.getWidth());
            }
            ViewTreeObserver viewTreeObserver = this.$vh.itemView.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/recommender/ui/tab/TabMenuView$e", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "", "onGlobalLayout", "()V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExtension.kt\ncom/disney/wdpro/recommender/core/utils/ViewUtils$afterMeasured$1\n+ 2 TabMenuView.kt\ncom/disney/wdpro/recommender/ui/tab/TabMenuView\n*L\n1#1,116:1\n46#2,2:117\n*E\n"})
    public static final class e implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ View $this_afterMeasured;

        public e(View view) {
            this.$this_afterMeasured = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.$this_afterMeasured.getMeasuredWidth() > 0 && this.$this_afterMeasured.getMeasuredHeight() > 0) {
                this.$this_afterMeasured.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                ((TabMenuView) this.$this_afterMeasured).scheduleLayoutAnimation();
            } else {
                if (n.d(this.$this_afterMeasured)) {
                    return;
                }
                this.$this_afterMeasured.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TabMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i2(View view) {
    }

    private final List<TabMenuModel> k2(List<Preference> items) {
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

    private final void l2(LinearLayoutManager linearLayoutManager, Function2<? super Integer, ? super RecyclerView.f0, Unit> function2) {
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            RecyclerView.f0 f0VarP0 = p0(iFindFirstVisibleItemPosition);
            if (f0VarP0 != null) {
                function2.invoke(Integer.valueOf(iFindFirstVisibleItemPosition), f0VarP0);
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
    public static final Unit n2(TabMenuView tabMenuView, int i, int i2, RecyclerView.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "vh");
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(tabMenuView.getContext(), b40.a.tab_menu_item_exit_animation);
        animationLoadAnimation.setStartOffset(((long) i2) * 30);
        animationLoadAnimation.setFillAfter(true);
        f0Var.itemView.startAnimation(animationLoadAnimation);
        if (i2 == i) {
            animationLoadAnimation.setAnimationListener(tabMenuView.animationListenerToHideTabs);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void o2(int index) throws NoWhenBranchMatchedException {
        List<TabMenuModel> listJ = this.tabsMenuViewAdapter.J();
        RecyclerView.f0 f0VarP0 = p0(index);
        a.b bVar = f0VarP0 instanceof a.b ? (a.b) f0VarP0 : null;
        if (bVar != null) {
            bVar.u(index, listJ.get(index));
        } else {
            this.tabsMenuViewAdapter.notifyItemChanged(index);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x002f  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit r2(int i, int i2, int i3, TabMenuView tabMenuView, int i4, RecyclerView.f0 f0Var) {
        int i5;
        Intrinsics.checkNotNullParameter(f0Var, "vh");
        int width = (i + (i2 - f0Var.itemView.getWidth())) / 2;
        ViewGroup.LayoutParams layoutParams = f0Var.itemView.getLayoutParams();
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
        tabMenuView.tabsMenuViewAdapter.I(i4).g(width);
        tabMenuView.tabsMenuViewAdapter.I(i4).h(i5);
        ViewTreeObserver viewTreeObserver = f0Var.itemView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(tabMenuView.new d(i4, f0Var));
        }
        marginLayoutParams.leftMargin = width;
        marginLayoutParams.rightMargin = i5;
        f0Var.itemView.setLayoutParams(marginLayoutParams);
        return Unit.INSTANCE;
    }

    private final void s2() {
        l2(this.linearLayoutManager, new Function2() { // from class: l60.e
            public final Object invoke(Object obj, Object obj2) {
                return TabMenuView.t2(((Integer) obj).intValue(), (RecyclerView.f0) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t2(int i, RecyclerView.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "viewHolder");
        a.b bVar = f0Var instanceof a.b ? (a.b) f0Var : null;
        if (bVar != null) {
            bVar.l();
        }
        return Unit.INSTANCE;
    }

    private final void u2() {
        l2(this.linearLayoutManager, new Function2() { // from class: l60.g
            public final Object invoke(Object obj, Object obj2) {
                return TabMenuView.v2(((Integer) obj).intValue(), (RecyclerView.f0) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v2(int i, RecyclerView.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "viewHolder");
        a.b bVar = f0Var instanceof a.b ? (a.b) f0Var : null;
        if (bVar != null) {
            bVar.m();
        }
        return Unit.INSTANCE;
    }

    public final a getTabsMenuViewAdapter() {
        return this.tabsMenuViewAdapter;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void j2(int currentCategoryTabPosition) throws NoWhenBranchMatchedException {
        if (currentCategoryTabPosition >= 0) {
            RecyclerView.h adapter = getAdapter();
            if (currentCategoryTabPosition < (adapter != null ? adapter.getItemCount() : 0)) {
                T1(currentCategoryTabPosition);
                q2(currentCategoryTabPosition);
            }
        }
    }

    public final void m2() {
        u2();
        final int iFindLastVisibleItemPosition = this.linearLayoutManager.findLastVisibleItemPosition();
        l2(this.linearLayoutManager, new Function2() { // from class: l60.f
            public final Object invoke(Object obj, Object obj2) {
                return TabMenuView.n2(this.a, iFindLastVisibleItemPosition, ((Integer) obj).intValue(), (RecyclerView.f0) obj2);
            }
        });
        this.crossfadeBackground.reverseTransition(500);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(Canvas c2) {
        Intrinsics.checkNotNullParameter(c2, "c");
        super.onDraw(c2);
        if (this.tabsMenuViewAdapter.getItemCount() <= 0 || getMeasuredHeight() != 0) {
            return;
        }
        this.tabsMenuViewAdapter.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p2() {
        RecyclerView.h adapter = getAdapter();
        if (adapter == null || adapter.getItemCount() != 0) {
            n.i(this);
            scheduleLayoutAnimation();
            s2();
            this.crossfadeBackground.startTransition(300);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void q2(int currentCategoryPosition) throws NoWhenBranchMatchedException {
        List<TabMenuModel> listJ = this.tabsMenuViewAdapter.J();
        int i = 0;
        for (Object obj : listJ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TabMenuModel tabMenuModel = (TabMenuModel) obj;
            if (tabMenuModel.getState() == l60.b.SELECTED && i != currentCategoryPosition) {
                tabMenuModel.i(l60.b.JUST_DESELECTED);
                o2(i);
            }
            i = i2;
        }
        if (currentCategoryPosition < 0 || currentCategoryPosition >= listJ.size()) {
            return;
        }
        listJ.get(currentCategoryPosition).i(l60.b.JUST_SELECTED);
        o2(currentCategoryPosition);
    }

    public final void setItems(List<TabMenuModel> tabs) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        a aVar = this.tabsMenuViewAdapter;
        aVar.N(tabs);
        aVar.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setTabGridWidth(int tabGridWidth) {
        ViewTreeObserver viewTreeObserver;
        if (tabGridWidth <= 0 && (viewTreeObserver = getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new c());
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
                    l2(this.linearLayoutManager, new Function2() { // from class: l60.c
                        public final Object invoke(Object obj, Object obj2) {
                            return TabMenuView.r2(itemCount, itemCount2, width, this, ((Integer) obj).intValue(), (RecyclerView.f0) obj2);
                        }
                    });
                    requestLayout();
                }
            }
        }
    }

    public final void setTabs(List<Preference> tabs) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        a aVar = this.tabsMenuViewAdapter;
        aVar.N(k2(tabs));
        aVar.notifyDataSetChanged();
    }

    public final void setTabsMenuListener(g tabsMenuListener) {
        Intrinsics.checkNotNullParameter(tabsMenuListener, "tabsMenuListener");
        this.tabsMenuListener = tabsMenuListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public TabMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        a aVar = new a(this);
        this.tabsMenuViewAdapter = aVar;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
        this.linearLayoutManager = linearLayoutManager;
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{new ColorDrawable(0), androidx.core.content.a.getDrawable(context, b40.d.tab_menu_background)});
        transitionDrawable.setCrossFadeEnabled(true);
        this.crossfadeBackground = transitionDrawable;
        setHasFixedSize(true);
        setLayoutManager(linearLayoutManager);
        setLayoutAnimation(AnimationUtils.loadLayoutAnimation(context, b40.a.tab_menu_animation_enter));
        setAdapter(aVar);
        setBackground(transitionDrawable);
        getViewTreeObserver().addOnGlobalLayoutListener(new e(this));
        n.h(this);
        setOnClickListener(new View.OnClickListener() { // from class: l60.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TabMenuView.i2(view);
            }
        });
        this.animationListenerToHideTabs = new b();
    }

    public /* synthetic */ TabMenuView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
