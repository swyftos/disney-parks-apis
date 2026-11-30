package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class a {

    public interface b {
        void a(boolean z6);
    }

    @Deprecated
    public static abstract class c {
        public abstract CharSequence a();

        public abstract View b();

        public abstract Drawable c();

        public abstract CharSequence d();

        public abstract void e();
    }

    public boolean f() {
        return false;
    }

    public abstract boolean g();

    public abstract void h(boolean z6);

    public abstract int i();

    public abstract Context j();

    public abstract void k();

    public boolean l() {
        return false;
    }

    public void m(Configuration configuration) {
    }

    void n() {
    }

    public abstract boolean o(int i6, KeyEvent keyEvent);

    public boolean p(KeyEvent keyEvent) {
        return false;
    }

    public boolean q() {
        return false;
    }

    public abstract void r(boolean z6);

    public abstract void s(boolean z6);

    public abstract void t(boolean z6);

    public abstract void u(boolean z6);

    public abstract void v(boolean z6);

    public abstract void w(CharSequence charSequence);

    public abstract void x(CharSequence charSequence);

    public androidx.appcompat.view.b y(androidx.appcompat.view.b.a aVar) {
        return null;
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.a$a, reason: collision with other inner class name */
    public static class C0014a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1051a;

        public C0014a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1051a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.j.f16996t);
            this.f1051a = typedArrayObtainStyledAttributes.getInt(i.j.f17001u, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C0014a(int i6, int i7) {
            super(i6, i7);
            this.f1051a = 8388627;
        }

        public C0014a(C0014a c0014a) {
            super((ViewGroup.MarginLayoutParams) c0014a);
            this.f1051a = 0;
            this.f1051a = c0014a.f1051a;
        }

        public C0014a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1051a = 0;
        }
    }
}
