package co.ujet.android.ui.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextViewWithoutClipping.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0013B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0014J(\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0014R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lco/ujet/android/ui/util/TextViewWithoutClipping;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "rttCanvas", "Lco/ujet/android/ui/util/TextViewWithoutClipping$NonClippableCanvas;", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "onSizeChanged", "width", "", "height", "oldwidth", "oldheight", "NonClippableCanvas", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextViewWithoutClipping extends AppCompatTextView {
    private NonClippableCanvas rttCanvas;

    /* JADX INFO: compiled from: TextViewWithoutClipping.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J(\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lco/ujet/android/ui/util/TextViewWithoutClipping$NonClippableCanvas;", "Landroid/graphics/Canvas;", "bitmap", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "clipRect", "", "left", "", "top", "right", "bottom", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class NonClippableCanvas extends Canvas {
        private final Bitmap bitmap;

        @Override // android.graphics.Canvas
        public boolean clipRect(float left, float top, float right, float bottom) {
            return true;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NonClippableCanvas(Bitmap bitmap) {
            super(bitmap);
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.bitmap = bitmap;
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextViewWithoutClipping(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TextViewWithoutClipping(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onSizeChanged(int width, int height, int oldwidth, int oldheight) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if ((width != oldwidth || height != oldheight) && width > 0 && height > 0) {
            NonClippableCanvas nonClippableCanvas = this.rttCanvas;
            if (nonClippableCanvas != null && (bitmap2 = nonClippableCanvas.getBitmap()) != null) {
                bitmap2.recycle();
            }
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                if (bitmapCreateBitmap != null) {
                    this.rttCanvas = new NonClippableCanvas(bitmapCreateBitmap);
                }
            } catch (Throwable unused) {
                NonClippableCanvas nonClippableCanvas2 = this.rttCanvas;
                if (nonClippableCanvas2 != null && (bitmap = nonClippableCanvas2.getBitmap()) != null) {
                    bitmap.recycle();
                }
                this.rttCanvas = null;
            }
        }
        super/*android.view.View*/.onSizeChanged(width, height, oldwidth, oldheight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        NonClippableCanvas nonClippableCanvas = this.rttCanvas;
        Unit unit = null;
        if (nonClippableCanvas != null) {
            nonClippableCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            super/*android.view.View*/.onDraw(nonClippableCanvas);
            canvas.drawBitmap(nonClippableCanvas.getBitmap(), 0.0f, 0.0f, (Paint) null);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            super/*android.view.View*/.onDraw(canvas);
        }
    }
}
