package com.disney.wdpro.eservices_ui.olci.ui;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.widget.EditText;
import com.disney.wdpro.eservices_ui.olci.ui.UIUtils;
import com.disney.wdpro.support.util.u;
import com.disney.wdpro.support.widget.ExpandableView;
import h70.l;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class UIUtils {
    private UIUtils() {
    }

    public static /* synthetic */ boolean a(Activity activity, View view, MotionEvent motionEvent) {
        hideKeyboard(activity);
        return false;
    }

    public static void clearFocusAndHideKeyboard(Activity activity) {
        if (activity != null) {
            View currentFocus = activity.getCurrentFocus();
            u.b(activity);
            if (currentFocus != null) {
                currentFocus.clearFocus();
            }
        }
    }

    private static void hideKeyboard(Activity activity) {
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus != null && (currentFocus instanceof EditText) && inputMethodManager.isAcceptingText()) {
            currentFocus.clearFocus();
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    public static void hideKeyboardOnViewsTap(final Activity activity, View view) {
        if (activity == null) {
            return;
        }
        if (!(view instanceof EditText) && !isClearButton(activity, view) && !(view instanceof CheckBox)) {
            view.setOnTouchListener(new View.OnTouchListener() { // from class: nn.a
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return UIUtils.a(activity, view2, motionEvent);
                }
            });
        }
        if (!(view instanceof ViewGroup) || (view instanceof ExpandableView)) {
            return;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return;
            }
            hideKeyboardOnViewsTap(activity, viewGroup.getChildAt(i));
            i++;
        }
    }

    private static boolean isClearButton(Activity activity, View view) {
        return activity.getString(l.accessibility_clear_button).equals(view.getContentDescription());
    }
}
