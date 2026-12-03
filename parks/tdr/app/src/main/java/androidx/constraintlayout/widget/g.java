package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;

/* JADX INFO: compiled from: Placeholder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f8296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8297c;

    public void a(ConstraintLayout constraintLayout) {
        if (this.f8296b == null) {
            return;
        }
        ConstraintLayout.b bVar = (ConstraintLayout.b) getLayoutParams();
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) this.f8296b.getLayoutParams();
        bVar2.f8089v0.g1(0);
        X.e.b bVarY = bVar.f8089v0.y();
        X.e.b bVar3 = X.e.b.FIXED;
        if (bVarY != bVar3) {
            bVar.f8089v0.h1(bVar2.f8089v0.U());
        }
        if (bVar.f8089v0.R() != bVar3) {
            bVar.f8089v0.I0(bVar2.f8089v0.v());
        }
        bVar2.f8089v0.g1(8);
    }

    public void b(ConstraintLayout constraintLayout) {
        if (this.f8295a == -1 && !isInEditMode()) {
            setVisibility(this.f8297c);
        }
        View viewFindViewById = constraintLayout.findViewById(this.f8295a);
        this.f8296b = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.b) viewFindViewById.getLayoutParams()).f8065j0 = true;
            this.f8296b.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f8296b;
    }

    public int getEmptyVisibility() {
        return this.f8297c;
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

    public void setContentId(int i5) {
        View viewFindViewById;
        if (this.f8295a == i5) {
            return;
        }
        View view = this.f8296b;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.b) this.f8296b.getLayoutParams()).f8065j0 = false;
            this.f8296b = null;
        }
        this.f8295a = i5;
        if (i5 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i5)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i5) {
        this.f8297c = i5;
    }
}
