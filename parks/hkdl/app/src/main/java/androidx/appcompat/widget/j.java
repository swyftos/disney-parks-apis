package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class j extends PopupWindow {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f1835b = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f1836a;

    public j(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        a(context, attributeSet, i6, i7);
    }

    private void a(Context context, AttributeSet attributeSet, int i6, int i7) {
        h0 h0VarV = h0.v(context, attributeSet, i.j.Y1, i6, i7);
        if (h0VarV.s(i.j.f16904a2)) {
            b(h0VarV.a(i.j.f16904a2, false));
        }
        setBackgroundDrawable(h0VarV.g(i.j.Z1));
        h0VarV.x();
    }

    private void b(boolean z6) {
        if (f1835b) {
            this.f1836a = z6;
        } else {
            androidx.core.widget.h.a(this, z6);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i6, int i7) {
        if (f1835b && this.f1836a) {
            i7 -= view.getHeight();
        }
        super.showAsDropDown(view, i6, i7);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i6, int i7, int i8, int i9) {
        if (f1835b && this.f1836a) {
            i7 -= view.getHeight();
        }
        super.update(view, i6, i7, i8, i9);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i6, int i7, int i8) {
        if (f1835b && this.f1836a) {
            i7 -= view.getHeight();
        }
        super.showAsDropDown(view, i6, i7, i8);
    }
}
