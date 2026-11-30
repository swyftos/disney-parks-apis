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
import androidx.constraintlayout.widget.c;
import androidx.core.widget.i;
import h70.d;
import h70.m;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J?\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010$\u001a\u00020#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\"\u0010(\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010\"\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/support/widget/tabs/HyperionTabLayoutItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "c", "()V", "", "selected", "setSelected", "(Z)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/drawable/Drawable;", "tabStripDrawable", "left", "top", "right", "bottom", "d", "(Landroid/graphics/Canvas;Landroid/graphics/drawable/Drawable;IIII)V", "tabItemHeight", "I", "Landroid/widget/TextView;", "textView", "Landroid/widget/TextView;", "getTextView$disney_support_lib_release", "()Landroid/widget/TextView;", "itemWidth", "getItemWidth$disney_support_lib_release", "()I", "setItemWidth$disney_support_lib_release", "(I)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HyperionTabLayoutItem extends ConstraintLayout {
    public static final int $stable = 8;
    private int itemWidth;
    private final int tabItemHeight;

    @NotNull
    private final TextView textView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HyperionTabLayoutItem(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.tabItemHeight = getResources().getDimensionPixelSize(d.hyperion_tab_item_height);
        TextView textView = new TextView(context);
        textView.setId(View.generateViewId());
        textView.setGravity(81);
        textView.setPadding(0, 0, 0, textView.getResources().getDimensionPixelSize(d.hyperion_tab_item_bottom_padding));
        i.k(textView, context.getResources().getDimensionPixelSize(d.hyperion_tab_item_text_line_height));
        this.textView = textView;
        setWillNotDraw(false);
        addView(textView);
        c();
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.bottomMargin = getResources().getDimensionPixelSize(d.hyperion_tab_strip_height);
        setLayoutParams(marginLayoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c() {
        c cVar = new c();
        cVar.p(this);
        cVar.s(this.textView.getId(), 3, 0, 3);
        cVar.s(this.textView.getId(), 1, 0, 1);
        cVar.s(this.textView.getId(), 2, 0, 2);
        cVar.w(this.textView.getId(), 0);
        cVar.v(this.textView.getId(), getResources().getDimensionPixelSize(d.hyperion_tab_item_height));
        cVar.i(this);
    }

    public final void d(@NotNull Canvas canvas, @NotNull Drawable tabStripDrawable, int left, int top, int right, int bottom) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(tabStripDrawable, "tabStripDrawable");
        tabStripDrawable.setBounds(left, top, right, bottom);
        tabStripDrawable.draw(canvas);
    }

    /* JADX INFO: renamed from: getItemWidth$disney_support_lib_release, reason: from getter */
    public final int getItemWidth() {
        return this.itemWidth;
    }

    @NotNull
    /* JADX INFO: renamed from: getTextView$disney_support_lib_release, reason: from getter */
    public final TextView getTextView() {
        return this.textView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(this.itemWidth, this.tabItemHeight);
    }

    public final void setItemWidth$disney_support_lib_release(int i) {
        this.itemWidth = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSelected(boolean selected) {
        super/*android.view.View*/.setSelected(selected);
        ColorStateList textColors = this.textView.getTextColors();
        this.textView.setTextAppearance(selected ? m.HyperionTabItem_Selected : m.HyperionTabItem_Unselected);
        this.textView.setTextColor(textColors);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HyperionTabLayoutItem(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HyperionTabLayoutItem(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
