package androidx.core.widget;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: compiled from: PopupWindowCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h {

    /* JADX INFO: compiled from: PopupWindowCompat.java */
    static class a {
        static void a(PopupWindow popupWindow, boolean z4) {
            popupWindow.setOverlapAnchor(z4);
        }

        static void b(PopupWindow popupWindow, int i5) {
            popupWindow.setWindowLayoutType(i5);
        }
    }

    public static void a(PopupWindow popupWindow, boolean z4) {
        a.a(popupWindow, z4);
    }

    public static void b(PopupWindow popupWindow, int i5) {
        a.b(popupWindow, i5);
    }

    @Deprecated
    public static void c(PopupWindow popupWindow, View view, int i5, int i6, int i7) {
        popupWindow.showAsDropDown(view, i5, i6, i7);
    }
}
