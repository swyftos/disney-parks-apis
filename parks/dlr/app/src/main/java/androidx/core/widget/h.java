package androidx.core.widget;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class h {
    public static void a(PopupWindow popupWindow, boolean z5) {
        popupWindow.setOverlapAnchor(z5);
    }

    public static void b(PopupWindow popupWindow, int i6) {
        popupWindow.setWindowLayoutType(i6);
    }

    @Deprecated
    public static void c(PopupWindow popupWindow, View view, int i6, int i7, int i8) {
        popupWindow.showAsDropDown(view, i6, i7, i8);
    }
}
