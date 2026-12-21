package io.card.payment.ui;

import android.R;
import android.annotation.TargetApi;
import android.app.ActionBar;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.braze.models.FeatureFlag;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ActivityHelper {
    private static boolean actionBarSupported() {
        return true;
    }

    public static boolean holoSupported() {
        return true;
    }

    @TargetApi(11)
    public static void addActionBarIfSupported(Activity activity) {
        if (actionBarSupported()) {
            activity.requestWindowFeature(8);
        }
    }

    public static void setupActionBarIfSupported(Activity activity, TextView textView, String str, String str2, Drawable drawable) {
        if (str2 == null) {
            str2 = "";
        }
        activity.setTitle(str2 + str);
        if (!actionBarSupported() || !actionBarNonNull(activity)) {
            if (textView != null) {
                textView.setText(str);
            }
        } else {
            setupActionBar(activity, str, drawable);
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
    }

    @TargetApi(11)
    private static boolean actionBarNonNull(Activity activity) {
        return activity.getActionBar() != null;
    }

    @TargetApi(11)
    private static void setupActionBar(Activity activity, String str, Drawable drawable) {
        ActionBar actionBar = activity.getActionBar();
        actionBar.setBackgroundDrawable(Appearance.ACTIONBAR_BACKGROUND);
        actionBar.setTitle(str);
        TextView textView = (TextView) activity.findViewById(Resources.getSystem().getIdentifier("action_bar_title", FeatureFlag.ID, "android"));
        if (textView != null) {
            textView.setTextColor(-1);
        }
        actionBar.setDisplayHomeAsUpEnabled(false);
        if (drawable != null) {
            setActionBarHomeIcon(actionBar, drawable);
        } else {
            actionBar.setDisplayShowHomeEnabled(false);
        }
    }

    @TargetApi(14)
    private static void setActionBarHomeIcon(ActionBar actionBar, Drawable drawable) {
        actionBar.setIcon(drawable);
    }

    @TargetApi(11)
    public static void setActivityTheme(Activity activity, boolean z) {
        if (z && activity.getApplicationInfo().theme != 0) {
            activity.setTheme(activity.getApplicationInfo().theme);
        } else if (holoSupported()) {
            activity.setTheme(R.style.Theme.Holo.Light);
        } else {
            activity.setTheme(R.style.Theme.Light);
        }
    }

    @TargetApi(11)
    public static void setFlagSecure(Activity activity) {
        activity.getWindow().addFlags(8192);
    }
}
