package com.disney.wdpro.support.views;

import android.content.Context;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TopCenteredImageView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ4\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J(\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/views/TopCenteredImageView;", "Landroid/widget/ImageView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getUsedScaleFactor", "Lkotlin/Pair;", "", "frameWidth", "originalImageWidth", "frameHeight", "originalImageHeight", "setFrame", "", "frameLeft", "frameTop", "frameRight", "frameBottom", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class TopCenteredImageView extends ImageView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TopCenteredImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TopCenteredImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TopCenteredImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int frameLeft, int frameTop, int frameRight, int frameBottom) {
        if (getDrawable() == null) {
            return super.setFrame(frameLeft, frameTop, frameRight, frameBottom);
        }
        Pair<Float, Float> usedScaleFactor = getUsedScaleFactor(frameRight - frameLeft, getDrawable().getIntrinsicWidth(), frameBottom - frameTop, getDrawable().getIntrinsicHeight());
        Matrix imageMatrix = getImageMatrix();
        Intrinsics.checkNotNullExpressionValue(imageMatrix, "imageMatrix");
        imageMatrix.setScale(usedScaleFactor.getFirst().floatValue(), usedScaleFactor.getFirst().floatValue(), 0.0f, 0.0f);
        imageMatrix.postTranslate(usedScaleFactor.getSecond().floatValue(), 0.0f);
        setImageMatrix(imageMatrix);
        return super.setFrame(frameLeft, frameTop, frameRight, frameBottom);
    }

    private final Pair<Float, Float> getUsedScaleFactor(float frameWidth, float originalImageWidth, float frameHeight, float originalImageHeight) {
        Float fValueOf = Float.valueOf(0.0f);
        if (frameWidth == originalImageWidth && frameHeight == originalImageHeight) {
            return new Pair<>(Float.valueOf(1.0f), fValueOf);
        }
        float f = frameWidth / originalImageWidth;
        float f2 = frameHeight / originalImageHeight;
        if (f2 > f) {
            return new Pair<>(Float.valueOf(f2), Float.valueOf((frameWidth - (originalImageWidth * f2)) / 2));
        }
        return new Pair<>(Float.valueOf(f), fValueOf);
    }
}
