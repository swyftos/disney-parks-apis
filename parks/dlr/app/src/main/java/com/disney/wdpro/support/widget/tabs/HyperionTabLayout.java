package com.disney.wdpro.support.widget.tabs;

import android.R;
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
import androidx.appcompat.view.d;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.service.utils.Constants;
import com.disney.wdpro.support.widget.tabs.HyperionTabLayout;
import com.google.android.material.tabs.TabLayout;
import h70.b;
import h70.c;
import h70.f;
import h70.m;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l4.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 N2\u00020\u0001:\u0002/OB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00172\b\b\u0001\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0014J\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u0014J\u000f\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u0014J\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020\u00062\b\b\u0001\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006H\u0014¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00102\u0006\u0010+\u001a\u00020*H\u0014¢\u0006\u0004\b,\u0010-J)\u0010/\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b/\u0010\u0012J)\u00101\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b1\u0010\u0012R\u0016\u00103\u001a\u0004\u0018\u0001028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00105\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00107\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00106R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010;\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R*\u0010B\u001a\u00020@2\u0006\u0010A\u001a\u00020@8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR*\u0010H\u001a\u00020@2\u0006\u0010A\u001a\u00020@8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010C\u001a\u0004\bI\u0010E\"\u0004\bJ\u0010GR*\u0010K\u001a\u00020@2\u0006\u0010A\u001a\u00020@8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010C\u001a\u0004\bL\u0010E\"\u0004\bM\u0010G¨\u0006P"}, d2 = {"Lcom/disney/wdpro/support/widget/tabs/HyperionTabLayout;", "Lcom/google/android/material/tabs/TabLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/google/android/material/tabs/TabLayout$f;", "tab", "", "text", "contentDescriptionText", "", "d", "(Lcom/google/android/material/tabs/TabLayout$f;Ljava/lang/String;Ljava/lang/String;)V", "h", "()V", "g", "fontResId", "Landroid/graphics/Paint;", "e", "(I)Landroid/graphics/Paint;", "o", "m", "n", "Landroid/content/res/ColorStateList;", "l", "()Landroid/content/res/ColorStateList;", "Landroid/graphics/drawable/StateListDrawable;", "k", "()Landroid/graphics/drawable/StateListDrawable;", "colorResId", "c", "(I)I", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "newTitle", "b", "contentDescription", "i", "Landroid/view/ViewGroup;", "tabsWrapper", "Landroid/view/ViewGroup;", "twdcfontHeavyMeasuringPaint", "Landroid/graphics/Paint;", "twdcfontRomanMeasuringPaint", "", "tabTextHorizontalPadding", "F", "tabStripHeight", "I", "Landroid/graphics/drawable/GradientDrawable;", "unselectedTabStripDrawable", "Landroid/graphics/drawable/GradientDrawable;", "Lcom/disney/wdpro/support/widget/tabs/HyperionTabLayout$a;", Constants.VALUE, "tabTextColor", "Lcom/disney/wdpro/support/widget/tabs/HyperionTabLayout$a;", "getTabTextColor", "()Lcom/disney/wdpro/support/widget/tabs/HyperionTabLayout$a;", "setTabTextColor", "(Lcom/disney/wdpro/support/widget/tabs/HyperionTabLayout$a;)V", "tabBackgroundColor", "getTabBackgroundColor", "setTabBackgroundColor", "tabStripColor", "getTabStripColor", "setTabStripColor", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHyperionTabLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HyperionTabLayout.kt\ncom/disney/wdpro/support/widget/tabs/HyperionTabLayout\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,256:1\n1803#2,3:257\n1878#2,3:260\n*S KotlinDebug\n*F\n+ 1 HyperionTabLayout.kt\ncom/disney/wdpro/support/widget/tabs/HyperionTabLayout\n*L\n183#1:257,3\n195#1:260,3\n*E\n"})
public final class HyperionTabLayout extends TabLayout {

    @NotNull
    private Color tabBackgroundColor;

    @NotNull
    private Color tabStripColor;
    private final int tabStripHeight;

    @NotNull
    private Color tabTextColor;
    private final float tabTextHorizontalPadding;

    @Nullable
    private final ViewGroup tabsWrapper;

    @NotNull
    private final Paint twdcfontHeavyMeasuringPaint;

    @NotNull
    private final Paint twdcfontRomanMeasuringPaint;

    @NotNull
    private GradientDrawable unselectedTabStripDrawable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.support.widget.tabs.HyperionTabLayout$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/support/widget/tabs/HyperionTabLayout$a;", "", "", "selectedColor", "unselectedColor", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "a", "b", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Color {
        public static final int $stable = 0;
        private final int selectedColor;
        private final int unselectedColor;

        public Color(int i, int i2) {
            this.selectedColor = i;
            this.unselectedColor = i2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getSelectedColor() {
            return this.selectedColor;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getUnselectedColor() {
            return this.unselectedColor;
        }

        public boolean equals(@Nullable Object other) {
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

        @NotNull
        public String toString() {
            return "Color(selectedColor=" + this.selectedColor + ", unselectedColor=" + this.unselectedColor + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.widget.tabs.HyperionTabLayout$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/widget/tabs/HyperionTabLayout$b;", "", "<init>", "()V", "Landroid/content/Context;", "baseContext", "Landroid/util/AttributeSet;", "attrs", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/content/Context;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Context a(@NotNull Context baseContext, @Nullable AttributeSet attrs) {
            Intrinsics.checkNotNullParameter(baseContext, "baseContext");
            return (attrs == null || attrs.getStyleAttribute() != 0) ? baseContext : new d(baseContext, m.HyperionTab);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HyperionTabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(INSTANCE.a(context, attributeSet), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View childAt = getChildAt(0);
        this.tabsWrapper = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
        this.twdcfontHeavyMeasuringPaint = e(f.twdc_font_heavy);
        this.twdcfontRomanMeasuringPaint = e(f.twdc_font_roman);
        this.tabTextHorizontalPadding = getResources().getDimension(h70.d.hyperion_tab_item_min_horizontal_padding) * 2;
        this.tabStripHeight = getResources().getDimensionPixelSize(h70.d.hyperion_tab_strip_height);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(getResources().getColor(c.hyperion_cool_gray_100, context.getTheme()));
        this.unselectedTabStripDrawable = gradientDrawable;
        this.tabTextColor = new Color(c(c.hyperion_slate_900), c(c.hyperion_blue_700));
        this.tabBackgroundColor = new Color(c(c.white), c(c.white));
        this.tabStripColor = new Color(c(c.hyperion_blue_700), c(c.hyperion_cool_gray_100));
        setTabRippleColor((ColorStateList) null);
        setTabMode(0);
        setSelectedTabIndicatorColor(getResources().getColor(c.hyperion_blue_700, context.getTheme()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int c(int colorResId) {
        return getResources().getColor(colorResId, getContext().getTheme());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.disney.wdpro.support.widget.tabs.HyperionTabLayoutItem] */
    private final void d(TabLayout.f tab, String text, String contentDescriptionText) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ?? hyperionTabLayoutItem = new HyperionTabLayoutItem(context);
        hyperionTabLayoutItem.getTextView().setText(text);
        hyperionTabLayoutItem.getTextView().setTextColor(l());
        hyperionTabLayoutItem.setBackground(k());
        hyperionTabLayoutItem.setContentDescription(contentDescriptionText);
        tab.p((View) hyperionTabLayoutItem);
        tab.n(contentDescriptionText);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Paint e(int fontResId) {
        Paint paint = new Paint(0);
        paint.setTypeface(h.h(getContext(), fontResId));
        paint.setTextSize(getResources().getDimension(h70.d.hyperion_tab_item_text_size));
        return paint;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(HyperionTabLayout hyperionTabLayout) {
        hyperionTabLayout.h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void g() {
        Pair pair;
        ArrayList arrayList = new ArrayList();
        int tabCount = getTabCount();
        int i = 0;
        while (true) {
            pair = null;
            if (i >= tabCount) {
                break;
            }
            TabLayout.f tabAt = getTabAt(i);
            Pair pairE = tabAt != null ? tabAt.e() : null;
            pair = pairE instanceof HyperionTabLayoutItem ? (HyperionTabLayoutItem) pairE : null;
            if (pair != null) {
                arrayList.add(new Pair(pair, Integer.valueOf((int) Math.ceil((pair.isSelected() ? this.twdcfontHeavyMeasuringPaint : this.twdcfontRomanMeasuringPaint).measureText(pair.getTextView().getText().toString()) + this.tabTextHorizontalPadding))));
            }
            i++;
        }
        Iterator it = arrayList.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Number) ((Pair) it.next()).getSecond()).intValue();
        }
        int i2 = getContext().getResources().getDisplayMetrics().widthPixels;
        if (getTabCount() > 0 && iIntValue < i2) {
            int i3 = i2 - iIntValue;
            pair = new Pair(Integer.valueOf(i3 / getTabCount()), Integer.valueOf(i3 % getTabCount()));
        }
        int i4 = 0;
        for (Object obj : arrayList) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair2 = (Pair) obj;
            ((HyperionTabLayoutItem) pair2.getFirst()).setItemWidth$disney_support_lib_release(((Number) pair2.getSecond()).intValue() + (pair != null ? ((Number) pair.getFirst()).intValue() + (i4 == CollectionsKt.getLastIndex(arrayList) ? ((Number) pair.getSecond()).intValue() : 0) : 0));
            i4 = i5;
        }
    }

    private final void h() {
        ViewGroup viewGroup = this.tabsWrapper;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != null) {
                    childAt.setMinimumWidth(0);
                    childAt.setPadding(0, childAt.getPaddingTop(), 0, childAt.getPaddingBottom());
                }
            }
        }
    }

    public static /* synthetic */ void j(HyperionTabLayout hyperionTabLayout, TabLayout.f fVar, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        hyperionTabLayout.i(fVar, str, str2);
    }

    private final StateListDrawable k() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_selected}, new ColorDrawable(this.tabBackgroundColor.getSelectedColor()));
        stateListDrawable.addState(new int[0], new ColorDrawable(this.tabBackgroundColor.getUnselectedColor()));
        return stateListDrawable;
    }

    private final ColorStateList l() {
        int[][] iArr = {new int[]{R.attr.state_selected}, new int[]{-16842913}};
        Color color = this.tabTextColor;
        return new ColorStateList(iArr, new int[]{color.getSelectedColor(), color.getUnselectedColor()});
    }

    private final void m() {
        int tabCount = getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout.f tabAt = getTabAt(i);
            ConstraintLayout constraintLayoutE = tabAt != null ? tabAt.e() : null;
            ConstraintLayout constraintLayout = constraintLayoutE instanceof HyperionTabLayoutItem ? (HyperionTabLayoutItem) constraintLayoutE : null;
            if (constraintLayout != null) {
                constraintLayout.setBackground(k());
            }
        }
    }

    private final void n() {
        Color color = this.tabStripColor;
        setSelectedTabIndicatorColor(color.getSelectedColor());
        this.unselectedTabStripDrawable.setColor(color.getUnselectedColor());
    }

    private final void o() {
        int tabCount = getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout.f tabAt = getTabAt(i);
            View viewE = tabAt != null ? tabAt.e() : null;
            HyperionTabLayoutItem hyperionTabLayoutItem = viewE instanceof HyperionTabLayoutItem ? (HyperionTabLayoutItem) viewE : null;
            if (hyperionTabLayoutItem != null) {
                hyperionTabLayoutItem.getTextView().setTextColor(l());
            }
        }
    }

    public final void b(@NotNull TabLayout.f tab, @NotNull String newTitle, @Nullable String contentDescriptionText) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(newTitle, "newTitle");
        Object objE = tab.e();
        HyperionTabLayoutItem hyperionTabLayoutItem = objE instanceof HyperionTabLayoutItem ? (HyperionTabLayoutItem) objE : null;
        if (hyperionTabLayoutItem != null) {
            hyperionTabLayoutItem.getTextView().setText(newTitle);
        }
        if (contentDescriptionText != null) {
            newTitle = contentDescriptionText;
        }
        tab.n(newTitle);
    }

    @NotNull
    public final Color getTabBackgroundColor() {
        return this.tabBackgroundColor;
    }

    @NotNull
    public final Color getTabStripColor() {
        return this.tabStripColor;
    }

    @NotNull
    public final Color getTabTextColor() {
        return this.tabTextColor;
    }

    public final void i(@NotNull TabLayout.f tab, @NotNull String text, @Nullable String contentDescription) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(text, "text");
        if (contentDescription == null) {
            contentDescription = text;
        }
        d(tab, text, contentDescription);
    }

    protected void onDraw(@NotNull Canvas canvas) {
        Canvas canvas2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        ViewGroup viewGroup = this.tabsWrapper;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = viewGroup.getChildAt(i);
                TabLayout.f tabAt = getTabAt(i);
                View viewE = tabAt != null ? tabAt.e() : null;
                HyperionTabLayoutItem hyperionTabLayoutItem = viewE instanceof HyperionTabLayoutItem ? (HyperionTabLayoutItem) viewE : null;
                if (hyperionTabLayoutItem != null) {
                    canvas2 = canvas;
                    hyperionTabLayoutItem.d(canvas2, this.unselectedTabStripDrawable, childAt.getLeft(), childAt.getBottom() - this.tabStripHeight, childAt.getRight(), childAt.getBottom());
                } else {
                    canvas2 = canvas;
                }
                i++;
                canvas = canvas2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        post(new Runnable() { // from class: f80.d
            @Override // java.lang.Runnable
            public final void run() {
                HyperionTabLayout.f(this.a);
            }
        });
        g();
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    public final void setTabBackgroundColor(@NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, Constants.VALUE);
        this.tabBackgroundColor = color;
        m();
    }

    public final void setTabStripColor(@NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, Constants.VALUE);
        this.tabStripColor = color;
        n();
    }

    public final void setTabTextColor(@NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, Constants.VALUE);
        this.tabTextColor = color;
        o();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HyperionTabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, b.tabStyle);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
