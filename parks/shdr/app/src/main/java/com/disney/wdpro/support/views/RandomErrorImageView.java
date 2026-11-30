package com.disney.wdpro.support.views;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.support.R;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0014J\u0006\u0010\u0013\u001a\u00020\u0010R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/views/RandomErrorImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "arrayImage", "", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "refreshErrorImageView", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RandomErrorImageView extends AppCompatImageView {
    private final int[] arrayImage;
    private int index;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RandomErrorImageView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.index = new Random().nextInt(5);
        this.arrayImage = new int[]{R.drawable.error_yoyo_1, R.drawable.error_yoyo_2, R.drawable.error_yoyo_3, R.drawable.error_yoyo_4, R.drawable.error_yoyo_5};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RandomErrorImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.index = new Random().nextInt(5);
        this.arrayImage = new int[]{R.drawable.error_yoyo_1, R.drawable.error_yoyo_2, R.drawable.error_yoyo_3, R.drawable.error_yoyo_4, R.drawable.error_yoyo_5};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RandomErrorImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.index = new Random().nextInt(5);
        this.arrayImage = new int[]{R.drawable.error_yoyo_1, R.drawable.error_yoyo_2, R.drawable.error_yoyo_3, R.drawable.error_yoyo_4, R.drawable.error_yoyo_5};
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        setImageResource(this.arrayImage[this.index]);
    }

    public final void refreshErrorImageView() {
        int iNextInt = new Random().nextInt(5);
        this.index = iNextInt;
        setImageResource(this.arrayImage[iNextInt]);
    }
}
