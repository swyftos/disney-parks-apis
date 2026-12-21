package p333z6;

import android.content.Context;
import android.graphics.Canvas;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: compiled from: SquareTextView.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class c extends AppCompatTextView {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f61333h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f61334i;

    public c(Context context) {
        super(context);
        this.f61333h = 0;
        this.f61334i = 0;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.translate(this.f61334i / 2, this.f61333h / 2);
        super.draw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int iMax = Math.max(measuredWidth, measuredHeight);
        if (measuredWidth > measuredHeight) {
            this.f61333h = measuredWidth - measuredHeight;
            this.f61334i = 0;
        } else {
            this.f61333h = 0;
            this.f61334i = measuredHeight - measuredWidth;
        }
        setMeasuredDimension(iMax, iMax);
    }
}
