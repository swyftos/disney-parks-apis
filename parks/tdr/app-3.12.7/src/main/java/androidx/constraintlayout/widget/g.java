package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;

/* JADX INFO: compiled from: Placeholder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f17648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17649c;

    public void a(ConstraintLayout constraintLayout) {
        if (this.f17648b == null) {
            return;
        }
        ConstraintLayout.b bVar = (ConstraintLayout.b) getLayoutParams();
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) this.f17648b.getLayoutParams();
        bVar2.f17441v0.g1(0);
        X.e.b bVarY = bVar.f17441v0.y();
        X.e.b bVar3 = X.e.b.FIXED;
        if (bVarY != bVar3) {
            bVar.f17441v0.h1(bVar2.f17441v0.U());
        }
        if (bVar.f17441v0.R() != bVar3) {
            bVar.f17441v0.I0(bVar2.f17441v0.v());
        }
        bVar2.f17441v0.g1(8);
    }

    public void b(ConstraintLayout constraintLayout) {
        if (this.f17647a == -1 && !isInEditMode()) {
            setVisibility(this.f17649c);
        }
        View viewFindViewById = constraintLayout.findViewById(this.f17647a);
        this.f17648b = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.b) viewFindViewById.getLayoutParams()).f17417j0 = true;
            this.f17648b.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f17648b;
    }

    public int getEmptyVisibility() {
        return this.f17649c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i10) {
        View viewFindViewById;
        if (this.f17647a == i10) {
            return;
        }
        View view = this.f17648b;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.b) this.f17648b.getLayoutParams()).f17417j0 = false;
            this.f17648b = null;
        }
        this.f17647a = i10;
        if (i10 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i10)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i10) {
        this.f17649c = i10;
    }
}
