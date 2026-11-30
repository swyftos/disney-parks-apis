package j4;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.Gravity;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class c extends d {
    protected c(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
    }

    @Override // j4.d
    void c(int i6, int i7, int i8, Rect rect, Rect rect2) {
        Gravity.apply(i6, i7, i8, rect, rect2, 0);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        h();
        outline.setRoundRect(this.f18699h, b());
    }
}
