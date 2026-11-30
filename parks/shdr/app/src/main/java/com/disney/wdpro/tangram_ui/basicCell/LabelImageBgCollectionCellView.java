package com.disney.wdpro.tangram_ui.basicCell;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.disney.wdpro.tangram_ui.databinding.ViewLabelImageBgCollectionCellBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/tangram_ui/basicCell/LabelImageBgCollectionCellView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lcom/disney/wdpro/tangram_ui/databinding/ViewLabelImageBgCollectionCellBinding;", "getViewBinding", "()Lcom/disney/wdpro/tangram_ui/databinding/ViewLabelImageBgCollectionCellBinding;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LabelImageBgCollectionCellView extends FrameLayout {
    private final ViewLabelImageBgCollectionCellBinding viewBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LabelImageBgCollectionCellView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LabelImageBgCollectionCellView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LabelImageBgCollectionCellView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewLabelImageBgCollectionCellBinding viewLabelImageBgCollectionCellBindingInflate = ViewLabelImageBgCollectionCellBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(viewLabelImageBgCollectionCellBindingInflate, "inflate(...)");
        this.viewBinding = viewLabelImageBgCollectionCellBindingInflate;
        addView(viewLabelImageBgCollectionCellBindingInflate.getRoot());
    }

    public /* synthetic */ LabelImageBgCollectionCellView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final ViewLabelImageBgCollectionCellBinding getViewBinding() {
        return this.viewBinding;
    }
}
