package com.disney.wdpro.facilityui.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.databinding.FinderDetailSubtitleLayoutBinding;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0016\u001a\u00020\u00112\b\b\u0001\u0010\u0017\u001a\u00020\nJ\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/facilityui/views/FinderDetailSubTitleView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lcom/disney/wdpro/facilityui/databinding/FinderDetailSubtitleLayoutBinding;", "getViewBinding", "()Lcom/disney/wdpro/facilityui/databinding/FinderDetailSubtitleLayoutBinding;", "initView", "", "setTitleText", "title", "", "setRightText", "setRightImageResource", "resId", "getRightTextView", "Landroid/widget/TextView;", "getTitleTextView", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderDetailSubTitleView extends FrameLayout {
    private final FinderDetailSubtitleLayoutBinding viewBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderDetailSubTitleView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderDetailSubTitleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderDetailSubTitleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        FinderDetailSubtitleLayoutBinding finderDetailSubtitleLayoutBindingInflate = FinderDetailSubtitleLayoutBinding.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(finderDetailSubtitleLayoutBindingInflate, "inflate(...)");
        this.viewBinding = finderDetailSubtitleLayoutBindingInflate;
        addView(finderDetailSubtitleLayoutBindingInflate.getRoot());
        initView(attributeSet);
    }

    private final void initView(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.FinderDetailSubTitleView);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.FinderDetailSubTitleView_sub_bar_title);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.FinderDetailSubTitleView_sub_bar_right_text);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.FinderDetailSubTitleView_sub_bar_right_icon, -1);
        this.viewBinding.titleTextView.setText(string);
        this.viewBinding.rightTextView.setText(string2);
        if (resourceId != -1) {
            this.viewBinding.rightImageView.setImageResource(resourceId);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final TextView getRightTextView() {
        MaterialTextView rightTextView = this.viewBinding.rightTextView;
        Intrinsics.checkNotNullExpressionValue(rightTextView, "rightTextView");
        return rightTextView;
    }

    public final TextView getTitleTextView() {
        MaterialTextView titleTextView = this.viewBinding.titleTextView;
        Intrinsics.checkNotNullExpressionValue(titleTextView, "titleTextView");
        return titleTextView;
    }

    public final FinderDetailSubtitleLayoutBinding getViewBinding() {
        return this.viewBinding;
    }

    public final void setRightImageResource(int resId) {
        this.viewBinding.rightImageView.setImageResource(resId);
    }

    public final void setRightText(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.viewBinding.rightTextView.setText(title);
    }

    public final void setTitleText(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.viewBinding.titleTextView.setText(title);
    }
}
