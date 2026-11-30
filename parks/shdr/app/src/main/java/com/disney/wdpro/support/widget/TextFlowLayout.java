package com.disney.wdpro.support.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.ColorUtil;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u0002FGB'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\nB\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\u000bJ\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007H\u0014J0\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0007H\u0014J\b\u0010&\u001a\u00020\u0007H\u0002J\u001c\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070(2\u0006\u0010)\u001a\u00020\u0007H\u0002J\u0018\u0010*\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u0013H\u0002J\u001a\u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u000fH\u0002J\u000e\u00100\u001a\u00020\u001c2\u0006\u00101\u001a\u00020\u000fJ\u0019\u00100\u001a\u00020\u001c2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f03¢\u0006\u0002\u00104J\u0016\u00100\u001a\u00020\u001c2\u000e\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f06J\u0010\u00107\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u000e\u00108\u001a\u00020\u001c2\u0006\u00109\u001a\u00020\u0007J\u000e\u0010:\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010;\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020\u0007J\u000e\u0010=\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020\u0007J\u000e\u0010?\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020\u000fJ\u000e\u0010=\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020\u000fJ\u000e\u0010A\u001a\u00020\u001c2\u0006\u0010B\u001a\u00020\u0013J\u0010\u0010C\u001a\u00020\u001c2\b\b\u0001\u0010\u0017\u001a\u00020\u0007J\u000e\u0010D\u001a\u00020\u001c2\u0006\u0010E\u001a\u00020\rR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/disney/wdpro/support/widget/TextFlowLayout;", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "viewBeanMarginParams", "Lcom/disney/wdpro/support/widget/TextFlowLayout$ViewBeanMarginParams;", "allChildWidthKey", "", "allChildHeightKey", "subViewMaxRows", "viewSpacing", "", "subTextSize", "backgroundColorStr", "subTextColorStr", "backgroundRes", "subTextColor", "onTabClickListener", "Lcom/disney/wdpro/support/widget/TextFlowLayout$OnTabClickListener;", "onMeasure", "", "widthMeasureSpec", "heightMeasureSpec", "onLayout", "changed", "", CmcdData.Factory.STREAM_TYPE_LIVE, "t", UIProperty.r, "b", "getLineHeight", "computeSubView", "", "flowWidth", "dp2px", "dpVal", "setTagItemViewBackground", "textView", "Landroid/widget/TextView;", "backgroundColor", "initData", "string", "strings", "", "([Ljava/lang/String;)V", FinderAnalyticsConstants.MAIN_MAP_LIST_SCREEN_TYPE, "", "setOnTabClickListener", "setSubViewMaxRows", "rows", "setViewSpacing", "setSubViewBackgroundResource", "drawable", "setSubTextColor", "textColor", "setSubViewBackground", "color", "setSubTextSize", "textSize", "setSubTextBackgroundRe", "setViewBeanMarginParams", "marginParams", "OnTabClickListener", "ViewBeanMarginParams", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TextFlowLayout extends ViewGroup {
    private final String allChildHeightKey;
    private final String allChildWidthKey;
    private String backgroundColorStr;
    private int backgroundRes;
    private OnTabClickListener onTabClickListener;
    private int subTextColor;
    private String subTextColorStr;
    private float subTextSize;
    private int subViewMaxRows;
    private ViewBeanMarginParams viewBeanMarginParams;
    private float viewSpacing;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/widget/TextFlowLayout$OnTabClickListener;", "", "onTabClick", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "textView", "Landroid/widget/TextView;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnTabClickListener {
        void onTabClick(int position, TextView textView);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0014\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/widget/TextFlowLayout$ViewBeanMarginParams;", "", "left", "", UIProperty.top, "right", UIProperty.bottom, "<init>", "(FFFF)V", "marginLeft", "getMarginLeft", "()F", "setMarginLeft", "(F)V", "marginTop", "getMarginTop", "setMarginTop", "marginRight", "getMarginRight", "setMarginRight", "marginBottom", "getMarginBottom", "setMarginBottom", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ViewBeanMarginParams {
        private float marginBottom;
        private float marginLeft;
        private float marginRight;
        private float marginTop;

        public ViewBeanMarginParams(float f, float f2, float f3, float f4) {
            this.marginLeft = f;
            this.marginTop = f2;
            this.marginRight = f3;
            this.marginBottom = f4;
        }

        public final float getMarginBottom() {
            return this.marginBottom;
        }

        public final float getMarginLeft() {
            return this.marginLeft;
        }

        public final float getMarginRight() {
            return this.marginRight;
        }

        public final float getMarginTop() {
            return this.marginTop;
        }

        public final void setMarginBottom(float f) {
            this.marginBottom = f;
        }

        public final void setMarginLeft(float f) {
            this.marginLeft = f;
        }

        public final void setMarginRight(float f) {
            this.marginRight = f;
        }

        public final void setMarginTop(float f) {
            this.marginTop = f;
        }
    }

    public TextFlowLayout(Context context) {
        this(context, null, 0);
    }

    public TextFlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TextFlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.allChildWidthKey = "allChildWidth";
        this.allChildHeightKey = "allChildHeight";
        this.viewSpacing = 8.0f;
        this.subTextSize = 14.0f;
        this.backgroundRes = R.drawable.text_flow_layout_tag_drawable;
        this.subTextColor = R.color.shdr_mulan_gray_sixty;
    }

    public /* synthetic */ TextFlowLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final Map<String, Integer> computeSubView(int flowWidth) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        boolean z = true;
        int iMax = 0;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i2 = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + measuredWidth;
            int i3 = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + measuredHeight;
            iMax = Math.max(iMax, i3);
            if (paddingLeft + i2 > flowWidth) {
                paddingLeft = getPaddingLeft() + getPaddingRight();
                paddingTop += iMax;
                z = false;
                iMax = i3;
            }
            paddingLeft += i2;
            childAt.setTag(new Rect((paddingLeft - i2) + marginLayoutParams.leftMargin, marginLayoutParams.topMargin + paddingTop, paddingLeft - marginLayoutParams.rightMargin, (i3 + paddingTop) - marginLayoutParams.bottomMargin));
        }
        HashMap map = new HashMap();
        map.put(this.allChildWidthKey, z ? Integer.valueOf(paddingLeft) : Integer.valueOf(flowWidth));
        map.put(this.allChildHeightKey, Integer.valueOf(paddingTop + iMax + getPaddingBottom()));
        return map;
    }

    private final int dp2px(Context context, float dpVal) {
        return (int) TypedValue.applyDimension(1, dpVal, context.getResources().getDisplayMetrics());
    }

    private final int getLineHeight() {
        if (getChildCount() == 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int i = measuredHeight + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        return i + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initData$lambda$0(TextFlowLayout textFlowLayout, int i, TextView textView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnTabClickListener onTabClickListener = textFlowLayout.onTabClickListener;
        if (onTabClickListener != null) {
            onTabClickListener.onTabClick(i, textView);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void setTagItemViewBackground(TextView textView, String backgroundColor) {
        if (backgroundColor == null || backgroundColor.length() == 0 || !ColorUtil.INSTANCE.isValidColorFormat(backgroundColor)) {
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor(backgroundColor));
        gradientDrawable.setCornerRadius(getContext().getResources().getDimension(R.dimen.margin_xsmall));
        gradientDrawable.setPadding(getContext().getResources().getDimensionPixelSize(R.dimen.margin_6), getContext().getResources().getDimensionPixelSize(R.dimen.divider_padding), getContext().getResources().getDimensionPixelSize(R.dimen.margin_6), getContext().getResources().getDimensionPixelSize(R.dimen.divider_padding));
        textView.setBackground(gradientDrawable);
    }

    public final void initData(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        arrayList.add(string);
        initData(arrayList);
    }

    public final void initData(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        removeAllViews();
        ViewGroup.LayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        int size = list.size();
        for (final int i = 0; i < size; i++) {
            final TextView textView = new TextView(getContext());
            textView.setSingleLine();
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setTextSize(this.subTextSize);
            String str = this.subTextColorStr;
            if (str == null || str.length() == 0 || !ColorUtil.INSTANCE.isValidColorFormat(this.subTextColorStr)) {
                textView.setTextColor(getContext().getColor(this.subTextColor));
            } else {
                textView.setTextColor(Color.parseColor(this.subTextColorStr));
            }
            textView.setText(list.get(i));
            textView.setTag(list.get(i));
            textView.setGravity(17);
            addView(textView, marginLayoutParams);
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            if (this.viewBeanMarginParams == null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                marginLayoutParams2.rightMargin = dp2px(context, this.viewSpacing);
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                marginLayoutParams2.topMargin = dp2px(context2, this.viewSpacing);
            } else {
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                ViewBeanMarginParams viewBeanMarginParams = this.viewBeanMarginParams;
                Intrinsics.checkNotNull(viewBeanMarginParams);
                marginLayoutParams2.leftMargin = dp2px(context3, viewBeanMarginParams.getMarginLeft());
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                ViewBeanMarginParams viewBeanMarginParams2 = this.viewBeanMarginParams;
                Intrinsics.checkNotNull(viewBeanMarginParams2);
                marginLayoutParams2.topMargin = dp2px(context4, viewBeanMarginParams2.getMarginTop());
                Context context5 = getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                ViewBeanMarginParams viewBeanMarginParams3 = this.viewBeanMarginParams;
                Intrinsics.checkNotNull(viewBeanMarginParams3);
                marginLayoutParams2.rightMargin = dp2px(context5, viewBeanMarginParams3.getMarginRight());
                Context context6 = getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                ViewBeanMarginParams viewBeanMarginParams4 = this.viewBeanMarginParams;
                Intrinsics.checkNotNull(viewBeanMarginParams4);
                marginLayoutParams2.bottomMargin = dp2px(context6, viewBeanMarginParams4.getMarginBottom());
            }
            String str2 = this.backgroundColorStr;
            if (str2 == null || str2.length() == 0 || !ColorUtil.INSTANCE.isValidColorFormat(this.backgroundColorStr)) {
                textView.setBackgroundResource(this.backgroundRes);
            } else {
                setTagItemViewBackground(textView, this.backgroundColorStr);
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.widget.TextFlowLayout$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TextFlowLayout.initData$lambda$0(this.f$0, i, textView, view);
                }
            });
        }
    }

    public final void initData(String[] strings) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        if (strings.length == 0) {
            return;
        }
        initData(ArraysKt.toList(strings));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            Object tag = getChildAt(i).getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type android.graphics.Rect");
            Rect rect = (Rect) tag;
            childAt.layout(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        measureChildren(widthMeasureSpec, heightMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        Map<String, Integer> mapComputeSubView = computeSubView(size - getPaddingRight());
        if (mode == Integer.MIN_VALUE) {
            Integer num = mapComputeSubView.get(this.allChildWidthKey);
            Intrinsics.checkNotNull(num);
            size = num.intValue();
        } else if (mode != 1073741824) {
            size = 0;
        }
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 0) {
                Integer num2 = mapComputeSubView.get(this.allChildHeightKey);
                Intrinsics.checkNotNull(num2);
                size2 = num2.intValue();
            } else if (mode2 != 1073741824) {
                size2 = 0;
            }
        } else if (this.subViewMaxRows <= 0) {
            Integer num3 = mapComputeSubView.get(this.allChildHeightKey);
            Intrinsics.checkNotNull(num3);
            size2 = num3.intValue();
        } else {
            Integer num4 = mapComputeSubView.get(this.allChildHeightKey);
            Intrinsics.checkNotNull(num4);
            int iIntValue = num4.intValue();
            if (iIntValue > this.subViewMaxRows * getLineHeight()) {
                iIntValue = (this.subViewMaxRows * getLineHeight()) + getPaddingTop() + getPaddingBottom();
            }
            size2 = iIntValue;
        }
        setMeasuredDimension(size, size2);
    }

    public final void setOnTabClickListener(OnTabClickListener onTabClickListener) {
        this.onTabClickListener = onTabClickListener;
    }

    public final void setSubTextBackgroundRe(int backgroundRes) {
        this.backgroundRes = backgroundRes;
    }

    public final void setSubTextColor(int textColor) {
        this.subTextColor = textColor;
    }

    public final void setSubTextColor(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.subTextColorStr = color;
    }

    public final void setSubTextSize(float textSize) {
        this.subTextSize = textSize;
    }

    public final void setSubViewBackground(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.backgroundColorStr = color;
    }

    public final void setSubViewBackgroundResource(int drawable) {
        this.backgroundRes = drawable;
    }

    public final void setSubViewMaxRows(int rows) {
        this.subViewMaxRows = rows;
    }

    public final void setViewBeanMarginParams(ViewBeanMarginParams marginParams) {
        Intrinsics.checkNotNullParameter(marginParams, "marginParams");
        this.viewBeanMarginParams = marginParams;
    }

    public final void setViewSpacing(float viewSpacing) {
        this.viewSpacing = viewSpacing;
    }
}
