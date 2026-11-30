package com.disney.wdpro.ma.support.images.views.scaling;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.images.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0018B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0014R\u001a\u0010\n\u001a\u00020\u000bX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/support/images/views/scaling/MAProportionalScalingImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttrs", MMEConstants.EMPTY, "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "imageSizeScalingStrategy", "Lcom/disney/wdpro/ma/support/images/views/scaling/MAProportionalImageSizeScalingStrategy;", "getImageSizeScalingStrategy$ma_images_release", "()Lcom/disney/wdpro/ma/support/images/views/scaling/MAProportionalImageSizeScalingStrategy;", "setImageSizeScalingStrategy$ma_images_release", "(Lcom/disney/wdpro/ma/support/images/views/scaling/MAProportionalImageSizeScalingStrategy;)V", "imageScalingStrategy", "Lcom/disney/wdpro/ma/support/images/views/scaling/MAProportionalScalingImageView$ImageScalingStrategy;", "calculatedImageSize", "Lcom/disney/wdpro/ma/support/images/views/scaling/MAProportionalImageSizeScalingStrategy$MASize;", "onMeasure", MMEConstants.EMPTY, "widthMeasureSpec", "heightMeasureSpec", "ImageScalingStrategy", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nMAProportionalScalingImageView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAProportionalScalingImageView.kt\ncom/disney/wdpro/ma/support/images/views/scaling/MAProportionalScalingImageView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
public final class MAProportionalScalingImageView extends AppCompatImageView {
    private final MAProportionalImageSizeScalingStrategy.MASize calculatedImageSize;
    private final ImageScalingStrategy imageScalingStrategy;
    public MAProportionalImageSizeScalingStrategy imageSizeScalingStrategy;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/support/images/views/scaling/MAProportionalScalingImageView$ImageScalingStrategy;", MMEConstants.EMPTY, "<init>", "(Ljava/lang/String;I)V", "SCALE_HEIGHT", "SCALE_WIDTH", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public enum ImageScalingStrategy {
        SCALE_HEIGHT,
        SCALE_WIDTH;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ImageScalingStrategy> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAProportionalScalingImageView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final MAProportionalImageSizeScalingStrategy getImageSizeScalingStrategy$ma_images_release() {
        MAProportionalImageSizeScalingStrategy mAProportionalImageSizeScalingStrategy = this.imageSizeScalingStrategy;
        if (mAProportionalImageSizeScalingStrategy != null) {
            return mAProportionalImageSizeScalingStrategy;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageSizeScalingStrategy");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            super/*android.view.View*/.onMeasure(widthMeasureSpec, heightMeasureSpec);
            return;
        }
        getImageSizeScalingStrategy$ma_images_release().calculateSize(drawable, View.MeasureSpec.getSize(widthMeasureSpec), View.MeasureSpec.getSize(heightMeasureSpec), this.calculatedImageSize);
        setMeasuredDimension(View.resolveSize(this.calculatedImageSize.getWidth(), widthMeasureSpec), View.resolveSize(this.calculatedImageSize.getHeight(), heightMeasureSpec));
    }

    public final void setImageSizeScalingStrategy$ma_images_release(MAProportionalImageSizeScalingStrategy mAProportionalImageSizeScalingStrategy) {
        Intrinsics.checkNotNullParameter(mAProportionalImageSizeScalingStrategy, "<set-?>");
        this.imageSizeScalingStrategy = mAProportionalImageSizeScalingStrategy;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAProportionalScalingImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAProportionalScalingImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.calculatedImageSize = new MAProportionalImageSizeScalingStrategy.MASize(0, 0, 3, null);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MAProportionalScalingImageView, 0, 0);
        try {
            ImageScalingStrategy imageScalingStrategy = ImageScalingStrategy.values()[typedArrayObtainStyledAttributes.getInteger(R.styleable.MAProportionalScalingImageView_scaleStrategy, 0)];
            this.imageScalingStrategy = imageScalingStrategy;
            new MAProportionalScalingImageViewDependencyProvider(imageScalingStrategy).inject(this);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public /* synthetic */ MAProportionalScalingImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
