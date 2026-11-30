package androidx.core.view.insets;

import android.graphics.drawable.ColorDrawable;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class ColorProtection extends Protection {
    private int mColor;
    private final ColorDrawable mDrawable;
    private boolean mHasColor;

    @Override // androidx.core.view.insets.Protection
    boolean occupiesCorners() {
        return true;
    }

    public ColorProtection(int r1) {
        super(r1);
        this.mDrawable = new ColorDrawable();
        this.mColor = 0;
    }

    public ColorProtection(int r1, int r2) {
        this(r1);
        setColor(r2);
    }

    @Override // androidx.core.view.insets.Protection
    void dispatchColorHint(int r2) {
        if (this.mHasColor == true) goto L6;
        setColorInner(r2);
        return;
    }

    private void setColorInner(int r2) {
        if (this.mColor == r2) goto L6;
        this.mColor = r2;
        this.mDrawable.setColor(r2);
        setDrawable(this.mDrawable);
        return;
    }

    public void setColor(int r2) {
        this.mHasColor = true;
        setColorInner(r2);
    }

    public int getColor() {
        return this.mColor;
    }
}
