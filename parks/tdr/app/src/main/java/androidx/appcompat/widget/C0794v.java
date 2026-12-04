package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import androidx.appcompat.R$attr;

/* JADX INFO: renamed from: androidx.appcompat.widget.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatRatingBar.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0794v extends RatingBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0792t f7135a;

    public C0794v(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.ratingBarStyle);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i5, int i6) {
        super.onMeasure(i5, i6);
        Bitmap bitmapB = this.f7135a.b();
        if (bitmapB != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmapB.getWidth() * getNumStars(), i5, 0), getMeasuredHeight());
        }
    }

    public C0794v(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        T.a(this, getContext());
        C0792t c0792t = new C0792t(this);
        this.f7135a = c0792t;
        c0792t.c(attributeSet, i5);
    }
}
