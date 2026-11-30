package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.b1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public interface r {
    boolean a();

    boolean b();

    boolean c();

    void collapseActionView();

    boolean d();

    void e(Menu menu, androidx.appcompat.view.menu.k.a aVar);

    void f();

    boolean g();

    Context getContext();

    CharSequence getTitle();

    boolean h();

    void i(int i6);

    int j();

    void k();

    void l(boolean z5);

    void m();

    int n();

    void o();

    Menu p();

    b1 q(int i6, long j6);

    ViewGroup r();

    void s(boolean z5);

    void setIcon(int i6);

    void setIcon(Drawable drawable);

    void setVisibility(int i6);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);

    void t(ScrollingTabContainerView scrollingTabContainerView);

    void u(int i6);

    void v(androidx.appcompat.view.menu.k.a aVar, androidx.appcompat.view.menu.f.a aVar2);
}
