package androidx.core.widget;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class h {
    public static void a(PopupWindow popupWindow, boolean z6) {
        popupWindow.setOverlapAnchor(z6);
    }

    public static void b(PopupWindow popupWindow, int i6) {
        popupWindow.setWindowLayoutType(i6);
    }

    @Deprecated
    public static void c(PopupWindow popupWindow, View view, int i6, int i7, int i8) {
        popupWindow.showAsDropDown(view, i6, i7, i8);
    }
}
