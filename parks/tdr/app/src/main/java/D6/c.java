package D6;

import android.content.Context;
import android.graphics.Canvas;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: compiled from: SquareTextView.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class c extends AppCompatTextView {
    private int h;
    private int i;

    public c(Context context) {
        super(context);
        this.h = 0;
        this.i = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void draw(Canvas canvas) {
        canvas.translate(this.i / 2, this.h / 2);
        super/*android.view.View*/.draw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int iMax = Math.max(measuredWidth, measuredHeight);
        if (measuredWidth > measuredHeight) {
            this.h = measuredWidth - measuredHeight;
            this.i = 0;
        } else {
            this.h = 0;
            this.i = measuredHeight - measuredWidth;
        }
        setMeasuredDimension(iMax, iMax);
    }
}
