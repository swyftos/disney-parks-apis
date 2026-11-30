package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.a1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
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

    void l(boolean z6);

    void m();

    int n();

    void o();

    Menu p();

    a1 q(int i6, long j6);

    ViewGroup r();

    void s(boolean z6);

    void setIcon(int i6);

    void setIcon(Drawable drawable);

    void setTitle(CharSequence charSequence);

    void setVisibility(int i6);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);

    void t(ScrollingTabContainerView scrollingTabContainerView);

    void u(int i6);

    void v(androidx.appcompat.view.menu.k.a aVar, androidx.appcompat.view.menu.f.a aVar2);
}
