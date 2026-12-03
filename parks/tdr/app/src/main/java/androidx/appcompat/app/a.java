package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R$styleable;

/* JADX INFO: compiled from: ActionBar.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class a {

    /* JADX INFO: compiled from: ActionBar.java */
    public interface b {
        void a(boolean z4);
    }

    /* JADX INFO: compiled from: ActionBar.java */
    @Deprecated
    public static abstract class c {
        public abstract CharSequence a();

        public abstract View b();

        public abstract Drawable c();

        public abstract CharSequence d();

        public abstract void e();
    }

    public boolean g() {
        return false;
    }

    public abstract boolean h();

    public abstract void i(boolean z4);

    public abstract int j();

    public abstract Context k();

    public boolean l() {
        return false;
    }

    public abstract boolean o(int i5, KeyEvent keyEvent);

    public boolean p(KeyEvent keyEvent) {
        return false;
    }

    public boolean q() {
        return false;
    }

    public abstract void r(boolean z4);

    public abstract void s(boolean z4);

    public abstract void t(boolean z4);

    public abstract void u(boolean z4);

    public abstract void v(CharSequence charSequence);

    public abstract void w(CharSequence charSequence);

    public androidx.appcompat.view.b x(androidx.appcompat.view.b.a aVar) {
        return null;
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActionBar.java */
    public static class C0070a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5984a;

        public C0070a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5984a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ActionBarLayout);
            this.f5984a = typedArrayObtainStyledAttributes.getInt(R$styleable.ActionBarLayout_android_layout_gravity, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C0070a(int i5, int i6) {
            super(i5, i6);
            this.f5984a = 8388627;
        }

        public C0070a(C0070a c0070a) {
            super((ViewGroup.MarginLayoutParams) c0070a);
            this.f5984a = 0;
            this.f5984a = c0070a.f5984a;
        }

        public C0070a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5984a = 0;
        }
    }

    void n() {
    }

    public void m(Configuration configuration) {
    }
}
