package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class Placeholder extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f6911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6912c;

    public void a(ConstraintLayout constraintLayout) {
        if (this.f6911b == null) {
            return;
        }
        ConstraintLayout.b bVar = (ConstraintLayout.b) getLayoutParams();
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) this.f6911b.getLayoutParams();
        bVar2.f6890v0.n1(0);
        e4.e.b bVarC = bVar.f6890v0.C();
        e4.e.b bVar3 = e4.e.b.FIXED;
        if (bVarC != bVar3) {
            bVar.f6890v0.o1(bVar2.f6890v0.Y());
        }
        if (bVar.f6890v0.V() != bVar3) {
            bVar.f6890v0.P0(bVar2.f6890v0.z());
        }
        bVar2.f6890v0.n1(8);
    }

    public void b(ConstraintLayout constraintLayout) {
        if (this.f6910a == -1 && !isInEditMode()) {
            setVisibility(this.f6912c);
        }
        View viewFindViewById = constraintLayout.findViewById(this.f6910a);
        this.f6911b = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.b) viewFindViewById.getLayoutParams()).f6866j0 = true;
            this.f6911b.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f6911b;
    }

    public int getEmptyVisibility() {
        return this.f6912c;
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
        if (this.f6910a == i6) {
            return;
        }
        View view = this.f6911b;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.b) this.f6911b.getLayoutParams()).f6866j0 = false;
            this.f6911b = null;
        }
        this.f6910a = i6;
        if (i6 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i6)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i6) {
        this.f6912c = i6;
    }
}
