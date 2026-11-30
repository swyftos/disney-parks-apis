package com.disney.wdpro.family_and_friends_ui.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.r0;
import com.disney.wdpro.family_and_friends_ui.R;
import java.util.Arrays;
import java.util.Collection;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0000\u0018\u0000 62\u00020\u0001:\u0003567B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0014J\u0016\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0017J\u000e\u0010#\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\tJ(\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010!\u001a\u00020\t2\u0006\u0010)\u001a\u00020*H\u0002J \u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,2\u0006\u0010!\u001a\u00020\t2\u0006\u0010.\u001a\u00020\tH\u0002J\u0010\u0010/\u001a\u00020*2\u0006\u00100\u001a\u00020,H\u0002J \u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\t2\u0006\u00104\u001a\u00020\u0017H\u0002R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/SlidingTabStrip;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "textViewId", "", "getTextViewId", "()I", "setTextViewId", "(I)V", "bottomBorderThickness", "bottomBorderPaint", "Landroid/graphics/Paint;", "selectedIndicatorThickness", "selectedIndicatorPaint", "selectedTabTextStyle", "unSelectedTabTextStyle", "selectedPosition", "selectionOffset", "", "customTabColorizer", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/SlidingTabLayout$TabColorizer;", "defaultTabColorizer", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/SlidingTabStrip$SimpleTabColorizer;", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "onViewPagerPageChanged", "position", "positionOffset", "onTabSelected", "updateTab", "tabView", "Landroid/view/View;", "tabTitle", "Landroid/widget/TextView;", "selected", "", "buildTabContentDescription", "", "tabName", "totalTabs", "isValidBottomBarFormat", "format", "blendColors", "color1", "color2", "ratio", "TabAccessibilityDelegate", "Companion", "SimpleTabColorizer", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlidingTabStrip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingTabStrip.kt\ncom/disney/wdpro/family_and_friends_ui/ui/view/SlidingTabStrip\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,270:1\n1#2:271\n1740#3,3:272\n*S KotlinDebug\n*F\n+ 1 SlidingTabStrip.kt\ncom/disney/wdpro/family_and_friends_ui/ui/view/SlidingTabStrip\n*L\n240#1:272,3\n*E\n"})
public final class SlidingTabStrip extends LinearLayout {

    @Deprecated
    @NotNull
    public static final String BOTTOM_BAR_FORMAT_KEY = "tabBar.accessibilityBottomBarFormat";

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private static final List<String> REQUIRED_FORMAT_PLACEHOLDERS = CollectionsKt.listOf(new String[]{"%1$s", "%2$s", "%3$d", "%4$s", "%5$d"});

    @NotNull
    private final Paint bottomBorderPaint;
    private int bottomBorderThickness;

    @Nullable
    private final SlidingTabLayout.TabColorizer customTabColorizer;

    @NotNull
    private final SimpleTabColorizer defaultTabColorizer;

    @NotNull
    private final Paint selectedIndicatorPaint;
    private int selectedIndicatorThickness;
    private int selectedPosition;
    private int selectedTabTextStyle;
    private float selectionOffset;
    private int textViewId;
    private int unSelectedTabTextStyle;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/SlidingTabStrip$Companion;", "", "<init>", "()V", "BOTTOM_BAR_FORMAT_KEY", "", "REQUIRED_FORMAT_PLACEHOLDERS", "", "getREQUIRED_FORMAT_PLACEHOLDERS", "()Ljava/util/List;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<String> getREQUIRED_FORMAT_PLACEHOLDERS() {
            return SlidingTabStrip.REQUIRED_FORMAT_PLACEHOLDERS;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0012\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00020\u0005\"\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/SlidingTabStrip$SimpleTabColorizer;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/SlidingTabLayout$TabColorizer;", "<init>", "()V", "indicatorColors", "", "getIndicatorColor", "", "position", "setIndicatorColors", "", "colors", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class SimpleTabColorizer implements SlidingTabLayout.TabColorizer {
        private int[] indicatorColors;

        @Override // com.disney.wdpro.family_and_friends_ui.ui.view.SlidingTabLayout.TabColorizer
        public int getIndicatorColor(int position) {
            int[] iArr = this.indicatorColors;
            int[] iArr2 = null;
            if (iArr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicatorColors");
                iArr = null;
            }
            int[] iArr3 = this.indicatorColors;
            if (iArr3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicatorColors");
            } else {
                iArr2 = iArr3;
            }
            return iArr[position % iArr2.length];
        }

        public final void setIndicatorColors(@NotNull int... colors) {
            Intrinsics.checkNotNullParameter(colors, "colors");
            this.indicatorColors = colors;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/SlidingTabStrip$TabAccessibilityDelegate;", "Landroidx/core/view/a;", "<init>", "()V", "", "position", "", "selected", "", "update", "(IZ)V", "Landroid/view/View;", "host", "Ly4/j;", "info", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Ly4/j;)V", "I", "Z", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class TabAccessibilityDelegate extends androidx.core.view.a {
        private int position;
        private boolean selected;

        public void onInitializeAccessibilityNodeInfo(@NotNull View host, @NotNull y4.j info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.V0(this.selected);
            info.t0(y4.j.h.a(0, 1, this.position, 1, false, this.selected));
        }

        public final void update(int position, boolean selected) {
            this.position = position;
            this.selected = selected;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidingTabStrip(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.bottomBorderPaint = paint;
        this.selectedIndicatorPaint = new Paint();
        SimpleTabColorizer simpleTabColorizer = new SimpleTabColorizer();
        this.defaultTabColorizer = simpleTabColorizer;
        setWillNotDraw(false);
        simpleTabColorizer.setIndicatorColors(getResources().getColor(R.color.disney_blue, null));
        r0.n0(this, new androidx.core.view.a() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.SlidingTabStrip.1
            public void onInitializeAccessibilityNodeInfo(View host, y4.j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.s0(y4.j.g.d(1, SlidingTabStrip.this.getChildCount(), false));
            }
        });
        if (attributeSet == null) {
            this.bottomBorderThickness = getResources().getDimensionPixelSize(R.dimen.margin_xsmall);
            paint.setColor(getResources().getColor(R.color.panel_gray, null));
            this.selectedIndicatorThickness = getResources().getDimensionPixelSize(R.dimen.margin_xsmall);
            this.selectedTabTextStyle = R.style.TWDCFont_Heavy_B1_D_Bold;
            this.unSelectedTabTextStyle = R.style.TWDCFont_Heavy_B1_B;
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, h80.n.Loader, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.bottomBorderThickness = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SlidingTabStrip_bottom_border_thickness, getResources().getDimensionPixelSize(R.dimen.margin_xsmall));
        paint.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.SlidingTabStrip_bottom_border_thickness, getResources().getColor(R.color.panel_gray, null)));
        this.selectedIndicatorThickness = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SlidingTabStrip_selected_indicator_thickness, getResources().getDimensionPixelSize(R.dimen.margin_xsmall));
        this.selectedTabTextStyle = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SlidingTabStrip_selected_indicator_thickness, R.style.TWDCFont_Heavy_B1_D_Bold);
        this.unSelectedTabTextStyle = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SlidingTabStrip_selected_indicator_thickness, R.style.TWDCFont_Light_B2_B);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final int blendColors(int color1, int color2, float ratio) {
        float f = 1.0f - ratio;
        return Color.rgb((int) ((Color.red(color1) * ratio) + (Color.red(color2) * f)), (int) ((Color.green(color1) * ratio) + (Color.green(color2) * f)), (int) ((Color.blue(color1) * ratio) + (Color.blue(color2) * f)));
    }

    private final String buildTabContentDescription(String tabName, int position, int totalTabs) {
        int i = position + 1;
        String strA = com.disney.wdpro.commons.utils.m.a(getContext().getString(h80.l.accessibility_bottombar_format));
        if (!isValidBottomBarFormat(strA)) {
            String string = getContext().getString(R.string.accessibility_tab, tabName, Integer.valueOf(i), Integer.valueOf(totalTabs));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String strA2 = com.disney.wdpro.commons.utils.m.a(getContext().getString(h80.l.cb_accessibility_tab_suffix));
        String strA3 = com.disney.wdpro.commons.utils.m.a(getContext().getString(h80.l.cb_accessibility_of_suffix));
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(strA, Arrays.copyOf(new Object[]{tabName, strA2, Integer.valueOf(i), strA3, Integer.valueOf(totalTabs)}, 5));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (IllegalFormatException unused) {
            String string2 = getContext().getString(R.string.accessibility_tab, tabName, Integer.valueOf(i), Integer.valueOf(totalTabs));
            Intrinsics.checkNotNull(string2);
            return string2;
        }
    }

    private final boolean isValidBottomBarFormat(String format) {
        if (!StringsKt.isBlank(format) && !Intrinsics.areEqual(format, BOTTOM_BAR_FORMAT_KEY)) {
            List<String> list = REQUIRED_FORMAT_PLACEHOLDERS;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!StringsKt.contains$default((CharSequence) format, (CharSequence) it.next(), false, 2, (Object) null)) {
                }
            }
            return true;
        }
        return false;
    }

    private final void updateTab(View tabView, TextView tabTitle, int position, boolean selected) {
        tabTitle.setTextAppearance(selected ? this.selectedTabTextStyle : this.unSelectedTabTextStyle);
        tabView.setContentDescription(buildTabContentDescription(tabTitle.getText().toString(), position, getChildCount()));
        androidx.core.view.a aVarL = r0.l(tabView);
        TabAccessibilityDelegate tabAccessibilityDelegate = aVarL instanceof TabAccessibilityDelegate ? (TabAccessibilityDelegate) aVarL : null;
        if (tabAccessibilityDelegate == null) {
            tabAccessibilityDelegate = new TabAccessibilityDelegate();
            r0.n0(tabView, tabAccessibilityDelegate);
        }
        tabAccessibilityDelegate.update(position, selected);
    }

    public final int getTextViewId() {
        return this.textViewId;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int height = getHeight();
        int childCount = getChildCount();
        SlidingTabLayout.TabColorizer tabColorizer = this.customTabColorizer;
        if (tabColorizer == null) {
            tabColorizer = this.defaultTabColorizer;
        }
        float f = height;
        canvas.drawRect(0.0f, height - this.bottomBorderThickness, getWidth(), f, this.bottomBorderPaint);
        if (childCount > 0) {
            View childAt = getChildAt(this.selectedPosition);
            int left = childAt.getLeft();
            int right = childAt.getRight();
            int indicatorColor = tabColorizer.getIndicatorColor(this.selectedPosition);
            if (this.selectionOffset > 0.0f && this.selectedPosition < getChildCount() - 1) {
                int indicatorColor2 = tabColorizer.getIndicatorColor(this.selectedPosition + 1);
                if (indicatorColor != indicatorColor2) {
                    indicatorColor = blendColors(indicatorColor2, indicatorColor, this.selectionOffset);
                }
                View childAt2 = getChildAt(this.selectedPosition + 1);
                float left2 = this.selectionOffset * childAt2.getLeft();
                float f2 = this.selectionOffset;
                left = (int) (left2 + ((1.0f - f2) * left));
                right = (int) ((f2 * childAt2.getRight()) + ((1.0f - this.selectionOffset) * right));
            }
            this.selectedIndicatorPaint.setColor(indicatorColor);
            canvas.drawRect(left, height - this.selectedIndicatorThickness, right, f, this.selectedIndicatorPaint);
        }
    }

    public final void onTabSelected(int position) {
        TextView textView;
        int childCount = getChildCount();
        int i = 0;
        while (i < childCount) {
            View childAt = getChildAt(i);
            if (childAt != null && (textView = (TextView) childAt.findViewById(this.textViewId)) != null) {
                updateTab(childAt, textView, i, position == i);
            }
            i++;
        }
    }

    public final void onViewPagerPageChanged(int position, float positionOffset) {
        this.selectedPosition = position;
        this.selectionOffset = positionOffset;
        invalidate();
    }

    public final void setTextViewId(int i) {
        this.textViewId = i;
    }
}
