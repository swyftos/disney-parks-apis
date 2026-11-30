package com.newrelic.agent.android.sessionReplay;

import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class Windows {

    enum WindowType {
        PHONE_WINDOW,
        POPUP_WINDOW,
        TOOLTIP,
        TOAST,
        UNKNOWN
    }

    public static Window getPhoneWindowForView(View view) {
        return al0.f.c.e(view);
    }

    private static String getTooltipString() {
        try {
            return Resources.getSystem().getString(Resources.getSystem().getIdentifier("tooltip_popup_title", "string", "android"));
        } catch (Exception unused) {
            return "Tooltip";
        }
    }

    public static WindowType getWindowType(View view) {
        View rootView = view.getRootView();
        if (rootView.getClass().getName().equals("androidx.compose.ui.window.PopupLayout")) {
            return WindowType.POPUP_WINDOW;
        }
        if (al0.f.c.b(rootView)) {
            return WindowType.PHONE_WINDOW;
        }
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) rootView.getLayoutParams();
        if (layoutParams == null) {
            return WindowType.UNKNOWN;
        }
        CharSequence title = layoutParams.getTitle();
        if (title.equals("Toast")) {
            return WindowType.TOAST;
        }
        if (!title.equals(getTooltipString()) && !title.equals("TooltipPopup")) {
            return title.toString().startsWith("PopupWindow") ? WindowType.POPUP_WINDOW : WindowType.UNKNOWN;
        }
        return WindowType.TOOLTIP;
    }
}
