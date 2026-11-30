package com.disney.wdpro.family_and_friends_ui.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.family_and_friends_ui.R;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0003\u001e\u001f B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007J\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u0019\u001a\u00020\u0015H\u0014J\b\u0010\u001a\u001a\u00020\u0015H\u0002J\u0018\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0002R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/SlidingTabLayout;", "Landroid/widget/HorizontalScrollView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "titleOffset", "tabViewLayoutId", "tabViewTextViewId", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "contentDescriptions", "Landroid/util/SparseArray;", "", "tabStrip", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/SlidingTabStrip;", "setCustomTabView", "", "layoutResId", "textViewId", "setViewPager", "onAttachedToWindow", "populateTabStrip", "scrollToTab", "tabIndex", "positionOffset", "InternalViewPagerListener", "TabClickListener", "TabColorizer", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SlidingTabLayout extends HorizontalScrollView {

    @NotNull
    private final SparseArray<String> contentDescriptions;

    @NotNull
    private final SlidingTabStrip tabStrip;
    private int tabViewLayoutId;
    private int tabViewTextViewId;
    private int titleOffset;
    private ViewPager viewPager;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/SlidingTabLayout$InternalViewPagerListener;", "Landroidx/viewpager/widget/ViewPager$j;", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/ui/view/SlidingTabLayout;)V", "", "position", "", "positionOffset", "positionOffsetPixels", "", "onPageScrolled", "(IFI)V", "state", "onPageScrollStateChanged", "(I)V", "onPageSelected", "scrollState", "I", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class InternalViewPagerListener implements ViewPager.j {
        private int scrollState;

        public InternalViewPagerListener() {
        }

        public void onPageScrollStateChanged(int state) {
            this.scrollState = state;
        }

        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            if (SlidingTabLayout.this.tabStrip.getChildCount() <= 0 || position < 0 || position >= SlidingTabLayout.this.tabStrip.getChildCount()) {
                return;
            }
            SlidingTabLayout.this.tabStrip.onViewPagerPageChanged(position, positionOffset);
            View childAt = SlidingTabLayout.this.tabStrip.getChildAt(position);
            SlidingTabLayout.this.scrollToTab(position, childAt != null ? (int) (positionOffset * childAt.getWidth()) : 0);
        }

        public void onPageSelected(int position) {
            if (this.scrollState == 0) {
                SlidingTabLayout.this.tabStrip.onViewPagerPageChanged(position, 0.0f);
                SlidingTabLayout.this.scrollToTab(position, 0);
            }
            SlidingTabLayout.this.tabStrip.onTabSelected(position);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/SlidingTabLayout$TabClickListener;", "Landroid/view/View$OnClickListener;", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/ui/view/SlidingTabLayout;)V", "onClick", "", "v", "Landroid/view/View;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class TabClickListener implements View.OnClickListener {
        public TabClickListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@NotNull View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            int childCount = SlidingTabLayout.this.tabStrip.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (v == SlidingTabLayout.this.tabStrip.getChildAt(i)) {
                    ViewPager viewPager = SlidingTabLayout.this.viewPager;
                    if (viewPager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                        viewPager = null;
                    }
                    viewPager.setCurrentItem(i);
                    return;
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/SlidingTabLayout$TabColorizer;", "", "getIndicatorColor", "", "position", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface TabColorizer {
        int getIndicatorColor(int position);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SlidingTabLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void populateTabStrip() {
        ViewPager viewPager = this.viewPager;
        ViewPager viewPager2 = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        androidx.viewpager.widget.a adapter = viewPager.getAdapter();
        TabClickListener tabClickListener = new TabClickListener();
        Intrinsics.checkNotNull(adapter);
        int count = adapter.getCount();
        for (int i = 0; i < count; i++) {
            SlidingTabStrip slidingTabStrip = this.tabStrip;
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.tabViewLayoutId, (ViewGroup) this.tabStrip, false);
            viewInflate.setOnClickListener(tabClickListener);
            ((TextView) viewInflate.findViewById(this.tabViewTextViewId)).setText(adapter.getPageTitle(i));
            String str = this.contentDescriptions.get(i, null);
            if (str != null) {
                viewInflate.setContentDescription(str);
            }
            slidingTabStrip.addView(viewInflate);
        }
        SlidingTabStrip slidingTabStrip2 = this.tabStrip;
        ViewPager viewPager3 = this.viewPager;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            viewPager2 = viewPager3;
        }
        slidingTabStrip2.onTabSelected(viewPager2.getCurrentItem());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scrollToTab(int tabIndex, int positionOffset) {
        View childAt;
        if (this.tabStrip.getChildCount() <= 0 || tabIndex < 0 || tabIndex >= this.tabStrip.getChildCount() || (childAt = this.tabStrip.getChildAt(tabIndex)) == null) {
            return;
        }
        int left = childAt.getLeft() + positionOffset;
        if (tabIndex > 0 || positionOffset > 0) {
            left -= this.titleOffset;
        }
        scrollTo(left, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewPager viewPager = this.viewPager;
        if (viewPager != null) {
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager = null;
            }
            scrollToTab(viewPager.getCurrentItem(), 0);
        }
    }

    public final void setCustomTabView(int layoutResId, int textViewId) {
        this.tabViewLayoutId = layoutResId;
        this.tabViewTextViewId = textViewId;
        this.tabStrip.setTextViewId(textViewId);
    }

    public final void setViewPager(@NotNull ViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.tabStrip.removeAllViews();
        this.viewPager = viewPager;
        viewPager.addOnPageChangeListener(new InternalViewPagerListener());
        populateTabStrip();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SlidingTabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SlidingTabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.contentDescriptions = new SparseArray<>();
        SlidingTabStrip slidingTabStrip = new SlidingTabStrip(context, attributeSet);
        this.tabStrip = slidingTabStrip;
        setHorizontalScrollBarEnabled(false);
        setFillViewport(true);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, h70.n.Loader, 0, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.titleOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SlidingTabLayout_title_offset_x, getResources().getDimensionPixelSize(R.dimen.margin_xlarge));
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.titleOffset = getResources().getDimensionPixelSize(R.dimen.margin_xlarge);
        }
        addView(slidingTabStrip, -1, -2);
        setCustomTabView(R.layout.default_tab_content_for_view_pager, R.id.tab_title);
    }

    public /* synthetic */ SlidingTabLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
