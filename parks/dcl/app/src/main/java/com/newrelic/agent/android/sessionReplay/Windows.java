package com.newrelic.agent.android.sessionReplay;

import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.twilio.voice.Constants;
import curtains.internal.WindowSpy;

/* JADX INFO: loaded from: classes6.dex */
public class Windows {

    enum WindowType {
        PHONE_WINDOW,
        POPUP_WINDOW,
        TOOLTIP,
        TOAST,
        UNKNOWN
    }

    public static Window getPhoneWindowForView(View view) {
        return WindowSpy.INSTANCE.pullWindow(view);
    }

    public static WindowType getWindowType(View view) {
        View rootView = view.getRootView();
        if (rootView.getClass().getName().equals("androidx.compose.ui.window.PopupLayout")) {
            return WindowType.POPUP_WINDOW;
        }
        if (WindowSpy.INSTANCE.attachedToPhoneWindow(rootView)) {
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
        if (title.equals(getTooltipString())) {
            return WindowType.TOOLTIP;
        }
        if (title.equals("TooltipPopup")) {
            return WindowType.TOOLTIP;
        }
        if (title.toString().startsWith("PopupWindow")) {
            return WindowType.POPUP_WINDOW;
        }
        return WindowType.UNKNOWN;
    }

    private static String getTooltipString() {
        try {
            return Resources.getSystem().getString(Resources.getSystem().getIdentifier("tooltip_popup_title", "string", Constants.PLATFORM_ANDROID));
        } catch (Exception unused) {
            return "Tooltip";
        }
    }
}
