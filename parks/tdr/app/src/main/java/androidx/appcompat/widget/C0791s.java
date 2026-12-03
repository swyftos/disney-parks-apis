package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.R$styleable;

/* JADX INFO: renamed from: androidx.appcompat.widget.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatPopupWindow.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C0791s extends PopupWindow {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f7126b = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f7127a;

    public C0791s(Context context, AttributeSet attributeSet, int i5, int i6) {
        super(context, attributeSet, i5, i6);
        a(context, attributeSet, i5, i6);
    }

    private void a(Context context, AttributeSet attributeSet, int i5, int i6) {
        Y yV = Y.v(context, attributeSet, R$styleable.PopupWindow, i5, i6);
        if (yV.s(R$styleable.PopupWindow_overlapAnchor)) {
            b(yV.a(R$styleable.PopupWindow_overlapAnchor, false));
        }
        setBackgroundDrawable(yV.g(R$styleable.PopupWindow_android_popupBackground));
        yV.w();
    }

    private void b(boolean z4) {
        if (f7126b) {
            this.f7127a = z4;
        } else {
            androidx.core.widget.h.a(this, z4);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i5, int i6) {
        if (f7126b && this.f7127a) {
            i6 -= view.getHeight();
        }
        super.showAsDropDown(view, i5, i6);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i5, int i6, int i7, int i8) {
        if (f7126b && this.f7127a) {
            i6 -= view.getHeight();
        }
        super.update(view, i5, i6, i7, i8);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i5, int i6, int i7) {
        if (f7126b && this.f7127a) {
            i6 -= view.getHeight();
        }
        super.showAsDropDown(view, i5, i6, i7);
    }
}
