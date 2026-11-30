package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class Placeholder extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f6806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6807c;

    public void a(ConstraintLayout constraintLayout) {
        if (this.f6806b == null) {
            return;
        }
        ConstraintLayout.b bVar = (ConstraintLayout.b) getLayoutParams();
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) this.f6806b.getLayoutParams();
        bVar2.f6785v0.n1(0);
        a4.e.b bVarC = bVar.f6785v0.C();
        a4.e.b bVar3 = a4.e.b.FIXED;
        if (bVarC != bVar3) {
            bVar.f6785v0.o1(bVar2.f6785v0.Y());
        }
        if (bVar.f6785v0.V() != bVar3) {
            bVar.f6785v0.P0(bVar2.f6785v0.z());
        }
        bVar2.f6785v0.n1(8);
    }

    public void b(ConstraintLayout constraintLayout) {
        if (this.f6805a == -1 && !isInEditMode()) {
            setVisibility(this.f6807c);
        }
        View viewFindViewById = constraintLayout.findViewById(this.f6805a);
        this.f6806b = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.b) viewFindViewById.getLayoutParams()).f6761j0 = true;
            this.f6806b.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f6806b;
    }

    public int getEmptyVisibility() {
        return this.f6807c;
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

    public void setContentId(int i6) {
        View viewFindViewById;
        if (this.f6805a == i6) {
            return;
        }
        View view = this.f6806b;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.b) this.f6806b.getLayoutParams()).f6761j0 = false;
            this.f6806b = null;
        }
        this.f6805a = i6;
        if (i6 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i6)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i6) {
        this.f6807c = i6;
    }
}
