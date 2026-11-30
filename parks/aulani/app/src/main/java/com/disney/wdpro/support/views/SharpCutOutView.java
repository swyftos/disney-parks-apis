package com.disney.wdpro.support.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.support.R;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharpCutOutView.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J(\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010H\u0014J\u000e\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0010R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/support/views/SharpCutOutView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "cutOutBgPath", "Landroid/graphics/Path;", "cutOutPaint", "Landroid/graphics/Paint;", "whiteSectionPaint", "whiteSectionPath", "applyScaleMatrix", "", "viewWidth", "", "viewHeight", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onSizeChanged", "w", CmcdHeadersFactory.STREAMING_FORMAT_HLS, "oldw", "oldh", "setCutOutColor", "cutOutColor", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SharpCutOutView extends View {
    private static final float PATH_CONTAINER_HEIGHT = 875.0f;
    private static final float PATH_CONTAINER_WIDTH = 140.0f;
    public Map<Integer, View> _$_findViewCache;
    private final Path cutOutBgPath;
    private final Paint cutOutPaint;
    private final Paint whiteSectionPaint;
    private final Path whiteSectionPath;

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
    public SharpCutOutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this._$_findViewCache = new LinkedHashMap();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        this.whiteSectionPaint = paint;
        Path path = new Path();
        path.moveTo(0.0f, 685.0f);
        path.lineTo(0.0f, 165.0f);
        path.lineTo(100.9962f, 259.8282f);
        path.lineTo(100.9962f, 590.3934f);
        path.close();
        this.whiteSectionPath = path;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(ContextCompat.getColor(context, R.color.avengers_campus_red));
        this.cutOutPaint = paint2;
        Path path2 = new Path();
        path2.moveTo(0.0f, 685.0f);
        path2.lineTo(100.9962f, 590.3934f);
        path2.lineTo(100.9962f, 259.8282f);
        path2.lineTo(0.0f, 165.0f);
        path2.lineTo(0.0f, 0.0f);
        path2.lineTo(40.0f, 0.0f);
        path2.lineTo(40.0f, 139.9237f);
        path2.cubicTo(118.69f, 215.817f, 129.4334f, 225.3161f, PATH_CONTAINER_WIDTH, 235.0f);
        path2.lineTo(PATH_CONTAINER_WIDTH, 615.0f);
        path2.lineTo(40.0f, 711.2113f);
        path2.lineTo(40.0f, PATH_CONTAINER_HEIGHT);
        path2.lineTo(0.0f, PATH_CONTAINER_HEIGHT);
        path2.close();
        this.cutOutBgPath = path2;
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (w == oldw && h == oldh) {
            return;
        }
        applyScaleMatrix(w, h);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawPath(this.whiteSectionPath, this.whiteSectionPaint);
        canvas.drawPath(this.cutOutBgPath, this.cutOutPaint);
    }

    public final void setCutOutColor(int cutOutColor) {
        this.cutOutPaint.setColor(cutOutColor);
        invalidate();
    }

    private final void applyScaleMatrix(int viewWidth, int viewHeight) {
        Matrix matrix = new Matrix();
        matrix.postScale(viewWidth / PATH_CONTAINER_WIDTH, viewHeight / PATH_CONTAINER_HEIGHT);
        this.whiteSectionPath.transform(matrix);
        this.cutOutBgPath.transform(matrix);
    }
}
