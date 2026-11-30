package com.disney.wdpro.tangram_ui.basicCell;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.tangram_ui.basicCell.widget.RoundedConnerConstraintLayout;
import com.disney.wdpro.tangram_ui.databinding.ViewUpImageSubtitleBlurBgCellBinding;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016R\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/tangram_ui/basicCell/UpImageSubTitleBlurBgCellView;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseItemView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "roundedConstraintLayout", "Lcom/disney/wdpro/tangram_ui/basicCell/widget/RoundedConnerConstraintLayout;", "getRoundedConstraintLayout", "()Lcom/disney/wdpro/tangram_ui/basicCell/widget/RoundedConnerConstraintLayout;", "setRoundedConstraintLayout", "(Lcom/disney/wdpro/tangram_ui/basicCell/widget/RoundedConnerConstraintLayout;)V", "viewBinding", "Lcom/disney/wdpro/tangram_ui/databinding/ViewUpImageSubtitleBlurBgCellBinding;", "getViewBinding", "()Lcom/disney/wdpro/tangram_ui/databinding/ViewUpImageSubtitleBlurBgCellBinding;", "initView", "", "getImageView", "Landroid/widget/ImageView;", "getTitleTextView", "Landroid/widget/TextView;", "getSubTitleTextView", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UpImageSubTitleBlurBgCellView extends BaseItemView {
    public RoundedConnerConstraintLayout roundedConstraintLayout;
    private final ViewUpImageSubtitleBlurBgCellBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpImageSubTitleBlurBgCellView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewUpImageSubtitleBlurBgCellBinding viewUpImageSubtitleBlurBgCellBindingInflate = ViewUpImageSubtitleBlurBgCellBinding.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(viewUpImageSubtitleBlurBgCellBindingInflate, "inflate(...)");
        this.viewBinding = viewUpImageSubtitleBlurBgCellBindingInflate;
        addView(viewUpImageSubtitleBlurBgCellBindingInflate.getRoot());
        setRoundedConstraintLayout(viewUpImageSubtitleBlurBgCellBindingInflate.roundedConstraintLayout);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpImageSubTitleBlurBgCellView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewUpImageSubtitleBlurBgCellBinding viewUpImageSubtitleBlurBgCellBindingInflate = ViewUpImageSubtitleBlurBgCellBinding.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(viewUpImageSubtitleBlurBgCellBindingInflate, "inflate(...)");
        this.viewBinding = viewUpImageSubtitleBlurBgCellBindingInflate;
        addView(viewUpImageSubtitleBlurBgCellBindingInflate.getRoot());
        setRoundedConstraintLayout(viewUpImageSubtitleBlurBgCellBindingInflate.roundedConstraintLayout);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpImageSubTitleBlurBgCellView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewUpImageSubtitleBlurBgCellBinding viewUpImageSubtitleBlurBgCellBindingInflate = ViewUpImageSubtitleBlurBgCellBinding.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(viewUpImageSubtitleBlurBgCellBindingInflate, "inflate(...)");
        this.viewBinding = viewUpImageSubtitleBlurBgCellBindingInflate;
        addView(viewUpImageSubtitleBlurBgCellBindingInflate.getRoot());
        setRoundedConstraintLayout(viewUpImageSubtitleBlurBgCellBindingInflate.roundedConstraintLayout);
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseItemView
    public ImageView getImageView() {
        AppCompatImageView imageView = this.viewBinding.imageView;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        return imageView;
    }

    public final RoundedConnerConstraintLayout getRoundedConstraintLayout() {
        RoundedConnerConstraintLayout roundedConnerConstraintLayout = this.roundedConstraintLayout;
        if (roundedConnerConstraintLayout != null) {
            return roundedConnerConstraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("roundedConstraintLayout");
        return null;
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseItemView
    public TextView getSubTitleTextView() {
        MaterialTextView subTitleTextView = this.viewBinding.subTitleTextView;
        Intrinsics.checkNotNullExpressionValue(subTitleTextView, "subTitleTextView");
        return subTitleTextView;
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseItemView
    public TextView getTitleTextView() {
        MaterialTextView titleTextView = this.viewBinding.titleTextView;
        Intrinsics.checkNotNullExpressionValue(titleTextView, "titleTextView");
        return titleTextView;
    }

    public final ViewUpImageSubtitleBlurBgCellBinding getViewBinding() {
        return this.viewBinding;
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseItemView
    public void initView() {
    }

    public final void setRoundedConstraintLayout(RoundedConnerConstraintLayout roundedConnerConstraintLayout) {
        Intrinsics.checkNotNullParameter(roundedConnerConstraintLayout, "<set-?>");
        this.roundedConstraintLayout = roundedConnerConstraintLayout;
    }
}
