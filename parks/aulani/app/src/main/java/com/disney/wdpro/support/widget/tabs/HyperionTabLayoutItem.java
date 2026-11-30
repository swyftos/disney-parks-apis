package com.disney.wdpro.support.widget.tabs;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.widget.TextViewCompat;
import com.disney.wdpro.support.R;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HyperionTabLayoutItem.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0015\u001a\u00020\u0016H\u0002J=\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH\u0000¢\u0006\u0002\b J\u0018\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\tH\u0014J\u0010\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020&H\u0016R\u001a\u0010\u000b\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u0012X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006'"}, d2 = {"Lcom/disney/wdpro/support/widget/tabs/HyperionTabLayoutItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "itemWidth", "getItemWidth$disney_support_lib_release", "()I", "setItemWidth$disney_support_lib_release", "(I)V", "tabItemHeight", "textView", "Landroid/widget/TextView;", "getTextView$disney_support_lib_release", "()Landroid/widget/TextView;", "applyTextViewLayoutConstraints", "", "drawStrip", "canvas", "Landroid/graphics/Canvas;", "tabStripDrawable", "Landroid/graphics/drawable/Drawable;", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "drawStrip$disney_support_lib_release", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "setSelected", "selected", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HyperionTabLayoutItem extends ConstraintLayout {
    public Map<Integer, View> _$_findViewCache;
    private int itemWidth;
    private final int tabItemHeight;
    private final TextView textView;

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
    public HyperionTabLayoutItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.tabItemHeight = getResources().getDimensionPixelSize(R.dimen.hyperion_tab_item_height);
        TextView textView = new TextView(context);
        textView.setId(View.generateViewId());
        textView.setGravity(81);
        textView.setPadding(0, 0, 0, textView.getResources().getDimensionPixelSize(R.dimen.hyperion_tab_item_bottom_padding));
        TextViewCompat.setLineHeight(textView, context.getResources().getDimensionPixelSize(R.dimen.hyperion_tab_item_text_line_height));
        this.textView = textView;
        setWillNotDraw(false);
        addView(textView);
        applyTextViewLayoutConstraints();
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.hyperion_tab_strip_height);
        setLayoutParams(marginLayoutParams);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HyperionTabLayoutItem(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HyperionTabLayoutItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: renamed from: getTextView$disney_support_lib_release, reason: from getter */
    public final TextView getTextView() {
        return this.textView;
    }

    /* JADX INFO: renamed from: getItemWidth$disney_support_lib_release, reason: from getter */
    public final int getItemWidth() {
        return this.itemWidth;
    }

    public final void setItemWidth$disney_support_lib_release(int i) {
        this.itemWidth = i;
    }

    public void setSelected(boolean selected) {
        super.setSelected(selected);
        ColorStateList textColors = this.textView.getTextColors();
        this.textView.setTextAppearance(selected ? R.style.HyperionTabItem_Selected : R.style.HyperionTabItem_Unselected);
        this.textView.setTextColor(textColors);
    }

    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(this.itemWidth, this.tabItemHeight);
    }

    public final void drawStrip$disney_support_lib_release(Canvas canvas, Drawable tabStripDrawable, int left, int top, int right, int bottom) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(tabStripDrawable, "tabStripDrawable");
        tabStripDrawable.setBounds(left, top, right, bottom);
        tabStripDrawable.draw(canvas);
    }

    private final void applyTextViewLayoutConstraints() {
        ConstraintSet constraintSet = new ConstraintSet();
        HyperionTabLayoutItem hyperionTabLayoutItem = this;
        constraintSet.clone(hyperionTabLayoutItem);
        constraintSet.connect(this.textView.getId(), 3, 0, 3);
        constraintSet.connect(this.textView.getId(), 1, 0, 1);
        constraintSet.connect(this.textView.getId(), 2, 0, 2);
        constraintSet.constrainWidth(this.textView.getId(), 0);
        constraintSet.constrainHeight(this.textView.getId(), getResources().getDimensionPixelSize(R.dimen.hyperion_tab_item_height));
        constraintSet.applyTo(hyperionTabLayoutItem);
    }
}
