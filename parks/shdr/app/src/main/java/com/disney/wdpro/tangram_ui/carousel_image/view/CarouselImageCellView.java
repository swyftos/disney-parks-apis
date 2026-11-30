package com.disney.wdpro.tangram_ui.carousel_image.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.disney.wdpro.tangram_ui.carousel_image.banner.CarouselImageBanner;
import com.disney.wdpro.tangram_ui.databinding.ViewCarouselImageBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/tangram_ui/carousel_image/view/CarouselImageCellView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lcom/disney/wdpro/tangram_ui/databinding/ViewCarouselImageBinding;", "getBanner", "Lcom/disney/wdpro/tangram_ui/carousel_image/banner/CarouselImageBanner;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CarouselImageCellView extends FrameLayout {
    private final ViewCarouselImageBinding viewBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CarouselImageCellView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CarouselImageCellView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselImageCellView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewCarouselImageBinding viewCarouselImageBindingInflate = ViewCarouselImageBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(viewCarouselImageBindingInflate, "inflate(...)");
        this.viewBinding = viewCarouselImageBindingInflate;
        addView(viewCarouselImageBindingInflate.getRoot());
    }

    public /* synthetic */ CarouselImageCellView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? -1 : i);
    }

    public final CarouselImageBanner getBanner() {
        CarouselImageBanner headerBanner = this.viewBinding.headerBanner;
        Intrinsics.checkNotNullExpressionValue(headerBanner, "headerBanner");
        return headerBanner;
    }
}
