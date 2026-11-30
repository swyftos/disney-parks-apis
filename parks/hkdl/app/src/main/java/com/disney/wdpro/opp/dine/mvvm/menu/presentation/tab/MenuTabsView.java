package com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationUtils;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u00.g;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0007*\u0001*\b\u0007\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0002./B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0017\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001c\u001a\u00020\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView;", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/a$b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView$b;", "menuTabsListener", "", "setMenuTabsListener", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView$b;)V", "categoryPosition", "", "categoryName", "c", "(ILjava/lang/String;)V", "url", "categoryId", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "Lsz/b;", "tabs", "setTabs", "(Ljava/util/List;)V", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/a;", "menuTabsAdapter", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/a;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/graphics/drawable/TransitionDrawable;", "crossfadeBackground", "Landroid/graphics/drawable/TransitionDrawable;", "com/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView$d", "tabsGoneAnimator", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView$d;", "Companion", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenuTabsView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuTabsView.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView\n+ 2 ViewExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewExtensionKt\n*L\n1#1,174:1\n54#2,11:175\n*S KotlinDebug\n*F\n+ 1 MenuTabsView.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView\n*L\n61#1:175,11\n*E\n"})
public final class MenuTabsView extends RecyclerView implements a.b {
    private final TransitionDrawable crossfadeBackground;
    private final LinearLayoutManager linearLayoutManager;
    private final a menuTabsAdapter;
    private final d tabsGoneAnimator;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView$b;", "", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b {
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView$c", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "", "onGlobalLayout", "()V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewExtensionKt$afterMeasured$1\n+ 2 MenuTabsView.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView\n*L\n1#1,133:1\n63#2,2:134\n*E\n"})
    public static final class c implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ View $this_afterMeasured;

        public c(View view) {
            this.$this_afterMeasured = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.$this_afterMeasured.getMeasuredWidth() > 0 && this.$this_afterMeasured.getMeasuredHeight() > 0) {
                this.$this_afterMeasured.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                ((MenuTabsView) this.$this_afterMeasured).scheduleLayoutAnimation();
            } else {
                if (g.c(this.$this_afterMeasured)) {
                    return;
                }
                this.$this_afterMeasured.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView$d", "Lms/a;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class d extends ms.a {
        d() {
        }

        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            g.f(MenuTabsView.this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MenuTabsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.a.b
    public void c(int categoryPosition, String categoryName) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.a.b
    public void h(String url, String categoryName, String categoryId) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(Canvas c2) {
        Intrinsics.checkNotNullParameter(c2, "c");
        super.onDraw(c2);
        if (this.menuTabsAdapter.getItemCount() <= 0 || getMeasuredHeight() != 0) {
            return;
        }
        this.menuTabsAdapter.notifyDataSetChanged();
    }

    public final void setMenuTabsListener(b menuTabsListener) {
        Intrinsics.checkNotNullParameter(menuTabsListener, "menuTabsListener");
    }

    public final void setTabs(List<sz.b> tabs) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        a aVar = this.menuTabsAdapter;
        aVar.L(tabs);
        aVar.notifyDataSetChanged();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MenuTabsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        a aVar = new a(this);
        this.menuTabsAdapter = aVar;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
        this.linearLayoutManager = linearLayoutManager;
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{new ColorDrawable(0), androidx.core.content.a.getDrawable(context, rx.d.menu_tabs_background)});
        transitionDrawable.setCrossFadeEnabled(true);
        this.crossfadeBackground = transitionDrawable;
        this.tabsGoneAnimator = new d();
        setHasFixedSize(true);
        setLayoutManager(linearLayoutManager);
        setLayoutAnimation(AnimationUtils.loadLayoutAnimation(context, rx.a.menu_tab_layout_animation_enter));
        setAdapter(aVar);
        setBackground(transitionDrawable);
        getViewTreeObserver().addOnGlobalLayoutListener(new c(this));
        g.g(this);
    }

    public /* synthetic */ MenuTabsView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
