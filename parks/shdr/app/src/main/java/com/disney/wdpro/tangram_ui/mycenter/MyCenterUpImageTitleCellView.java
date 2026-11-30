package com.disney.wdpro.tangram_ui.mycenter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.disney.wdpro.tangram_ui.basicCell.BaseItemView;
import com.disney.wdpro.tangram_ui.databinding.ViewMycenterUpImageSubtitleCellBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterUpImageTitleCellView;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseItemView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lcom/disney/wdpro/tangram_ui/databinding/ViewMycenterUpImageSubtitleCellBinding;", "initView", "", "getImageView", "Landroid/widget/ImageView;", "getSubTitleTextView", "Landroid/widget/TextView;", "getTitleTextView", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyCenterUpImageTitleCellView extends BaseItemView {
    private final ViewMycenterUpImageSubtitleCellBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyCenterUpImageTitleCellView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewMycenterUpImageSubtitleCellBinding viewMycenterUpImageSubtitleCellBindingInflate = ViewMycenterUpImageSubtitleCellBinding.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(viewMycenterUpImageSubtitleCellBindingInflate, "inflate(...)");
        this.viewBinding = viewMycenterUpImageSubtitleCellBindingInflate;
        addView(viewMycenterUpImageSubtitleCellBindingInflate.getRoot());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyCenterUpImageTitleCellView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewMycenterUpImageSubtitleCellBinding viewMycenterUpImageSubtitleCellBindingInflate = ViewMycenterUpImageSubtitleCellBinding.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(viewMycenterUpImageSubtitleCellBindingInflate, "inflate(...)");
        this.viewBinding = viewMycenterUpImageSubtitleCellBindingInflate;
        addView(viewMycenterUpImageSubtitleCellBindingInflate.getRoot());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyCenterUpImageTitleCellView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewMycenterUpImageSubtitleCellBinding viewMycenterUpImageSubtitleCellBindingInflate = ViewMycenterUpImageSubtitleCellBinding.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(viewMycenterUpImageSubtitleCellBindingInflate, "inflate(...)");
        this.viewBinding = viewMycenterUpImageSubtitleCellBindingInflate;
        addView(viewMycenterUpImageSubtitleCellBindingInflate.getRoot());
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseItemView
    public ImageView getImageView() {
        AppCompatImageView imageView = this.viewBinding.imageView;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        return imageView;
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseItemView
    public TextView getSubTitleTextView() {
        return new TextView(getContext());
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseItemView
    public TextView getTitleTextView() {
        AppCompatTextView titleTextView = this.viewBinding.titleTextView;
        Intrinsics.checkNotNullExpressionValue(titleTextView, "titleTextView");
        return titleTextView;
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseItemView
    public void initView() {
    }
}
