package com.disney.wdpro.support.widget.tabs;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.content.res.ResourcesCompat;
import com.disney.wdpro.support.R;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HyperionTabLayout.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ?2\u00020\u0001:\u0002>?B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%J\u0016\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020%J\u0012\u0010*\u001a\u00020\t2\b\b\u0001\u0010+\u001a\u00020\tH\u0002J\u0018\u0010,\u001a\u00020#2\u0006\u0010'\u001a\u00020(2\u0006\u0010$\u001a\u00020%H\u0002J\u0012\u0010-\u001a\u00020\f2\b\b\u0001\u0010.\u001a\u00020\tH\u0002J\u0010\u0010/\u001a\u00020#2\u0006\u00100\u001a\u000201H\u0014J\u0018\u00102\u001a\u00020#2\u0006\u00103\u001a\u00020\t2\u0006\u00104\u001a\u00020\tH\u0014J\b\u00105\u001a\u00020#H\u0002J\b\u00106\u001a\u00020#H\u0002J\u0016\u00107\u001a\u00020#2\u0006\u0010'\u001a\u00020(2\u0006\u0010$\u001a\u00020%J\b\u00108\u001a\u000209H\u0002J\b\u0010\u0019\u001a\u00020:H\u0002J\b\u0010;\u001a\u00020#H\u0002J\b\u0010<\u001a\u00020#H\u0002J\b\u0010=\u001a\u00020#H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u000e\u0010\u0018\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0012\"\u0004\b\u001b\u0010\u0014R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/disney/wdpro/support/widget/tabs/HyperionTabLayout;", "Lcom/google/android/material/tabs/TabLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "avenirHeavyMeasuringPaint", "Landroid/graphics/Paint;", "avenirRomanMeasuringPaint", AppMeasurementSdk.ConditionalUserProperty.VALUE, "Lcom/disney/wdpro/support/widget/tabs/HyperionTabLayout$Color;", "tabBackgroundColor", "getTabBackgroundColor", "()Lcom/disney/wdpro/support/widget/tabs/HyperionTabLayout$Color;", "setTabBackgroundColor", "(Lcom/disney/wdpro/support/widget/tabs/HyperionTabLayout$Color;)V", "tabStripColor", "getTabStripColor", "setTabStripColor", "tabStripHeight", "tabTextColor", "getTabTextColor", "setTabTextColor", "tabTextHorizontalPadding", "", "tabsWrapper", "Landroid/view/ViewGroup;", "unselectedTabStripDrawable", "Landroid/graphics/drawable/GradientDrawable;", "addTab", "", "text", "", "changeTabTitle", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "newTitle", "colorFromResId", "colorResId", "initCustomView", "initFontLengthMeasuringPaint", "fontResId", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "preComputeLayoutItemWidths", "removeMarginsBetweenTabs", "setupTab", "tabBackgroundColorDrawable", "Landroid/graphics/drawable/StateListDrawable;", "Landroid/content/res/ColorStateList;", "updateBackgroundColor", "updateTabStripColor", "updateTextColor", "Color", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HyperionTabLayout extends TabLayout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache;
    private final Paint avenirHeavyMeasuringPaint;
    private final Paint avenirRomanMeasuringPaint;
    private Color tabBackgroundColor;
    private Color tabStripColor;
    private final int tabStripHeight;
    private Color tabTextColor;
    private final float tabTextHorizontalPadding;
    private final ViewGroup tabsWrapper;
    private GradientDrawable unselectedTabStripDrawable;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HyperionTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(INSTANCE.mergedContext(context, attributeSet), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        View childAt = getChildAt(0);
        this.tabsWrapper = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
        this.avenirHeavyMeasuringPaint = initFontLengthMeasuringPaint(R.font.avenir_heavy);
        this.avenirRomanMeasuringPaint = initFontLengthMeasuringPaint(R.font.avenir_black);
        this.tabTextHorizontalPadding = getResources().getDimension(R.dimen.hyperion_tab_item_min_horizontal_padding) * 2;
        this.tabStripHeight = getResources().getDimensionPixelSize(R.dimen.hyperion_tab_strip_height);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(getResources().getColor(R.color.hyperion_cool_gray_100, context.getTheme()));
        this.unselectedTabStripDrawable = gradientDrawable;
        this.tabTextColor = new Color(colorFromResId(R.color.hyperion_slate_900), colorFromResId(R.color.hyperion_blue_700));
        this.tabBackgroundColor = new Color(colorFromResId(R.color.white), colorFromResId(R.color.white));
        this.tabStripColor = new Color(colorFromResId(R.color.hyperion_blue_700), colorFromResId(R.color.hyperion_cool_gray_100));
        setTabRippleColor(null);
        setTabMode(0);
        setSelectedTabIndicatorColor(getResources().getColor(R.color.hyperion_blue_700, context.getTheme()));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HyperionTabLayout(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HyperionTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.tabStyle);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: compiled from: HyperionTabLayout.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/widget/tabs/HyperionTabLayout$Companion;", "", "()V", "mergedContext", "Landroid/content/Context;", "baseContext", "attrs", "Landroid/util/AttributeSet;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Context mergedContext(Context baseContext, AttributeSet attrs) {
            Intrinsics.checkNotNullParameter(baseContext, "baseContext");
            return (attrs == null || attrs.getStyleAttribute() != 0) ? baseContext : new ContextThemeWrapper(baseContext, R.style.HyperionTab);
        }
    }

    public final Color getTabTextColor() {
        return this.tabTextColor;
    }

    public final void setTabTextColor(Color color) {
        Intrinsics.checkNotNullParameter(color, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        this.tabTextColor = color;
        updateTextColor();
    }

    public final Color getTabBackgroundColor() {
        return this.tabBackgroundColor;
    }

    public final void setTabBackgroundColor(Color color) {
        Intrinsics.checkNotNullParameter(color, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        this.tabBackgroundColor = color;
        updateBackgroundColor();
    }

    public final Color getTabStripColor() {
        return this.tabStripColor;
    }

    public final void setTabStripColor(Color color) {
        Intrinsics.checkNotNullParameter(color, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        this.tabStripColor = color;
        updateTabStripColor();
    }

    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        removeMarginsBetweenTabs();
        preComputeLayoutItemWidths();
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    protected void onDraw(Canvas canvas) {
        Canvas canvas2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        ViewGroup viewGroup = this.tabsWrapper;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = viewGroup.getChildAt(i);
                TabLayout.Tab tabAt = getTabAt(i);
                View customView = tabAt != null ? tabAt.getCustomView() : null;
                HyperionTabLayoutItem hyperionTabLayoutItem = customView instanceof HyperionTabLayoutItem ? (HyperionTabLayoutItem) customView : null;
                if (hyperionTabLayoutItem != null) {
                    canvas2 = canvas;
                    hyperionTabLayoutItem.drawStrip$disney_support_lib_release(canvas2, this.unselectedTabStripDrawable, childAt.getLeft(), childAt.getBottom() - this.tabStripHeight, childAt.getRight(), childAt.getBottom());
                } else {
                    canvas2 = canvas;
                }
                i++;
                canvas = canvas2;
            }
        }
    }

    public final void changeTabTitle(TabLayout.Tab tab, String newTitle) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(newTitle, "newTitle");
        Object customView = tab.getCustomView();
        HyperionTabLayoutItem hyperionTabLayoutItem = customView instanceof HyperionTabLayoutItem ? (HyperionTabLayoutItem) customView : null;
        TextView textView = hyperionTabLayoutItem != null ? hyperionTabLayoutItem.getTextView() : null;
        if (textView == null) {
            return;
        }
        textView.setText(newTitle);
    }

    public final void addTab(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TabLayout.Tab tabNewTab = newTab();
        Intrinsics.checkNotNullExpressionValue(tabNewTab, "this");
        initCustomView(tabNewTab, text);
        Intrinsics.checkNotNullExpressionValue(tabNewTab, "newTab().apply {\n       …iew(this, text)\n        }");
        addTab(tabNewTab);
    }

    public final void setupTab(TabLayout.Tab tab, String text) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(text, "text");
        initCustomView(tab, text);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initCustomView(TabLayout.Tab tab, String text) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        HyperionTabLayoutItem hyperionTabLayoutItem = new HyperionTabLayoutItem(context);
        String str = text;
        hyperionTabLayoutItem.getTextView().setText(str);
        hyperionTabLayoutItem.getTextView().setTextColor(tabTextColor());
        hyperionTabLayoutItem.setBackground(tabBackgroundColorDrawable());
        hyperionTabLayoutItem.setContentDescription(str);
        tab.setCustomView((View) hyperionTabLayoutItem);
    }

    private final void removeMarginsBetweenTabs() {
        ViewGroup viewGroup = this.tabsWrapper;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != null) {
                    Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(i)");
                    childAt.setMinimumWidth(0);
                    childAt.setPadding(0, childAt.getPaddingTop(), 0, childAt.getPaddingBottom());
                }
            }
        }
    }

    private final void preComputeLayoutItemWidths() {
        HyperionTabLayoutItem pair;
        int iIntValue;
        Paint paint;
        ArrayList arrayList = new ArrayList();
        int tabCount = getTabCount();
        int i = 0;
        while (true) {
            pair = null;
            if (i >= tabCount) {
                break;
            }
            TabLayout.Tab tabAt = getTabAt(i);
            Pair customView = tabAt != null ? tabAt.getCustomView() : null;
            pair = customView instanceof HyperionTabLayoutItem ? (HyperionTabLayoutItem) customView : null;
            if (pair != null) {
                if (pair.isSelected()) {
                    paint = this.avenirHeavyMeasuringPaint;
                } else {
                    paint = this.avenirRomanMeasuringPaint;
                }
                arrayList.add(new Pair(pair, Integer.valueOf((int) Math.ceil(paint.measureText(pair.getTextView().getText().toString()) + this.tabTextHorizontalPadding))));
            }
            i++;
        }
        ArrayList arrayList2 = arrayList;
        Iterator it = arrayList2.iterator();
        int iIntValue2 = 0;
        while (it.hasNext()) {
            iIntValue2 += ((Number) ((Pair) it.next()).getSecond()).intValue();
        }
        int i2 = getContext().getResources().getDisplayMetrics().widthPixels;
        if (getTabCount() > 0 && iIntValue2 < i2) {
            int i3 = i2 - iIntValue2;
            pair = new Pair(Integer.valueOf(i3 / getTabCount()), Integer.valueOf(i3 % getTabCount()));
        }
        int i4 = 0;
        for (Object obj : arrayList2) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair2 = (Pair) obj;
            HyperionTabLayoutItem hyperionTabLayoutItem = (HyperionTabLayoutItem) pair2.getFirst();
            int iIntValue3 = ((Number) pair2.getSecond()).intValue();
            if (pair != null) {
                iIntValue = ((Number) pair.getFirst()).intValue() + (i4 == CollectionsKt.getLastIndex(arrayList) ? ((Number) pair.getSecond()).intValue() : 0);
            } else {
                iIntValue = 0;
            }
            hyperionTabLayoutItem.setItemWidth$disney_support_lib_release(iIntValue3 + iIntValue);
            i4 = i5;
        }
    }

    private final Paint initFontLengthMeasuringPaint(int fontResId) {
        Paint paint = new Paint(0);
        paint.setTypeface(ResourcesCompat.getFont(getContext(), fontResId));
        paint.setTextSize(getResources().getDimension(R.dimen.hyperion_tab_item_text_size));
        return paint;
    }

    private final void updateTextColor() {
        int tabCount = getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout.Tab tabAt = getTabAt(i);
            View customView = tabAt != null ? tabAt.getCustomView() : null;
            HyperionTabLayoutItem hyperionTabLayoutItem = customView instanceof HyperionTabLayoutItem ? (HyperionTabLayoutItem) customView : null;
            if (hyperionTabLayoutItem != null) {
                hyperionTabLayoutItem.getTextView().setTextColor(tabTextColor());
            }
        }
    }

    private final void updateBackgroundColor() {
        int tabCount = getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout.Tab tabAt = getTabAt(i);
            View customView = tabAt != null ? tabAt.getCustomView() : null;
            HyperionTabLayoutItem hyperionTabLayoutItem = customView instanceof HyperionTabLayoutItem ? (HyperionTabLayoutItem) customView : null;
            if (hyperionTabLayoutItem != null) {
                hyperionTabLayoutItem.setBackground(tabBackgroundColorDrawable());
            }
        }
    }

    private final void updateTabStripColor() {
        Color color = this.tabStripColor;
        setSelectedTabIndicatorColor(color.getSelectedColor());
        this.unselectedTabStripDrawable.setColor(color.getUnselectedColor());
    }

    private final ColorStateList tabTextColor() {
        int[][] iArr = {new int[]{android.R.attr.state_selected}, new int[]{-16842913}};
        Color color = this.tabTextColor;
        return new ColorStateList(iArr, new int[]{color.getSelectedColor(), color.getUnselectedColor()});
    }

    private final StateListDrawable tabBackgroundColorDrawable() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_selected}, new ColorDrawable(this.tabBackgroundColor.getSelectedColor()));
        stateListDrawable.addState(new int[0], new ColorDrawable(this.tabBackgroundColor.getUnselectedColor()));
        return stateListDrawable;
    }

    private final int colorFromResId(int colorResId) {
        return getResources().getColor(colorResId, getContext().getTheme());
    }

    /* JADX INFO: compiled from: HyperionTabLayout.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/support/widget/tabs/HyperionTabLayout$Color;", "", "selectedColor", "", "unselectedColor", "(II)V", "getSelectedColor", "()I", "getUnselectedColor", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Color {
        private final int selectedColor;
        private final int unselectedColor;

        public static /* synthetic */ Color copy$default(Color color, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = color.selectedColor;
            }
            if ((i3 & 2) != 0) {
                i2 = color.unselectedColor;
            }
            return color.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getSelectedColor() {
            return this.selectedColor;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getUnselectedColor() {
            return this.unselectedColor;
        }

        public final Color copy(int selectedColor, int unselectedColor) {
            return new Color(selectedColor, unselectedColor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Color)) {
                return false;
            }
            Color color = (Color) other;
            return this.selectedColor == color.selectedColor && this.unselectedColor == color.unselectedColor;
        }

        public int hashCode() {
            return (Integer.hashCode(this.selectedColor) * 31) + Integer.hashCode(this.unselectedColor);
        }

        public String toString() {
            return "Color(selectedColor=" + this.selectedColor + ", unselectedColor=" + this.unselectedColor + ')';
        }

        public Color(int i, int i2) {
            this.selectedColor = i;
            this.unselectedColor = i2;
        }

        public final int getSelectedColor() {
            return this.selectedColor;
        }

        public final int getUnselectedColor() {
            return this.unselectedColor;
        }
    }
}
