package com.go.disney.disneycruise.athome.utils;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.anim.AnimationListenerAdapter;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.manager.AlertDialogListener;
import com.google.common.base.Strings;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class Utils {
    private Utils() {
    }

    public static Calendar getBirthdateDefaultValue() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(1, -13);
        return calendar;
    }

    public static int pxToDp(int px) {
        return (int) (px / Resources.getSystem().getDisplayMetrics().density);
    }

    public static int dpToPx(int dp) {
        if (Resources.getSystem() != null) {
            return (int) (dp * Resources.getSystem().getDisplayMetrics().density);
        }
        return 200;
    }

    public static void hideSoftKeyboard(Activity activity) {
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        if (activity.getCurrentFocus() == null || inputMethodManager == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(activity.getCurrentFocus().getWindowToken(), 0);
    }

    public static Animator objectAnimator(View view, String property, float distance, boolean isStart) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, property, 0.0f, distance);
        objectAnimatorOfFloat.setDuration(900L);
        return objectAnimatorOfFloat;
    }

    public static int getDeviceHeight() {
        return Resources.getSystem().getDisplayMetrics().heightPixels;
    }

    public static int getDeviceWidth() {
        if (Resources.getSystem() != null) {
            return Resources.getSystem().getDisplayMetrics().widthPixels;
        }
        return 720;
    }

    public static AlphaAnimation avatarFadeInOut(View avatarView, float fadeFrom, float fadeTo, int duration, final boolean isFillAfter) {
        final AlphaAnimation alphaAnimation = new AlphaAnimation(fadeFrom, fadeTo);
        alphaAnimation.setDuration(duration);
        alphaAnimation.setFillAfter(true);
        avatarView.startAnimation(alphaAnimation);
        alphaAnimation.setAnimationListener(new AnimationListenerAdapter() { // from class: com.go.disney.disneycruise.athome.utils.Utils.1
            @Override // com.disney.wdpro.support.anim.AnimationListenerAdapter, android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                super.onAnimationEnd(animation);
                if (isFillAfter) {
                    alphaAnimation.setFillAfter(false);
                }
            }
        });
        return alphaAnimation;
    }

    public static int dpToPx(Resources resources, int id) {
        return resources.getDimensionPixelOffset(id);
    }

    public static AlertDialog getAlertDialog(Context context, int message, int[] actions, final AlertDialogListener listener) {
        return new AlertDialog.Builder(context).setMessage(message).setPositiveButton(actions[0], new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.athome.utils.Utils.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                AlertDialogListener alertDialogListener = listener;
                if (alertDialogListener != null) {
                    alertDialogListener.onPositiveButtonClick();
                }
            }
        }).setNegativeButton(actions[1], new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.athome.utils.Utils.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                AlertDialogListener alertDialogListener = listener;
                if (alertDialogListener != null) {
                    alertDialogListener.onNegativeButtonClick();
                }
                dialogInterface.dismiss();
            }
        }).create();
    }

    public static void scrollEnableDisable(RecyclerView mRecyclerView, final boolean isEnabled) {
        mRecyclerView.setOnTouchListener(new View.OnTouchListener() { // from class: com.go.disney.disneycruise.athome.utils.Utils.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                return isEnabled;
            }
        });
    }

    public static String getFullName(String firstName, String middleName, String lastName) {
        StringBuilder sb = new StringBuilder();
        if (!Strings.isNullOrEmpty(firstName)) {
            sb.append(firstName);
            sb.append(" ");
        }
        if (!Strings.isNullOrEmpty(middleName)) {
            sb.append(middleName);
            sb.append(" ");
        }
        if (!Strings.isNullOrEmpty(lastName)) {
            sb.append(lastName);
        }
        return sb.toString().trim();
    }

    public static int getActivityType(String actionItemTitle) {
        if ("ONBOARD FUN".equalsIgnoreCase(actionItemTitle) || "Onboard Activities".equalsIgnoreCase(actionItemTitle)) {
            actionItemTitle = "onBoard Fun";
        }
        if (actionItemTitle != null) {
            String upperCase = actionItemTitle.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            switch (upperCase) {
                case "ONBOARD FUN":
                    return R$string.activity_type_onboard_fun;
                case "NURSERY":
                    return R$string.nursery;
                case "SPA & FITNESS":
                    return R$string.activity_type_spa_fitness;
                case "PREMIUM DINING":
                    return R$string.activity_type_dine;
                case "PORT ADVENTURES":
                    return R$string.activity_type_port_adventures;
            }
        }
        return 0;
    }

    public static void openInBrowserDialog(final String url, final Context context) {
        getAlertDialog(context, R$string.open_in_browser, new int[]{R$string.dialog_button_ok, R$string.dcl_dialog_cancel}, new AlertDialogListener() { // from class: com.go.disney.disneycruise.athome.utils.Utils$$ExternalSyntheticLambda0
            @Override // com.go.disney.disneycruise.athome.manager.AlertDialogListener
            public final void onPositiveButtonClick() {
                Utils.m4263$r8$lambda$OFi6F_bHPXlNccWRUqieew6ut4(context, url);
            }
        }).show();
    }

    /* JADX INFO: renamed from: $r8$lambda$OFi6F_bHPXl-NccWRUqieew6ut4, reason: not valid java name */
    public static /* synthetic */ void m4263$r8$lambda$OFi6F_bHPXlNccWRUqieew6ut4(Context context, String str) {
        if (context != null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
            }
        }
    }

    public static void openInBrowser(String url, Context context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
        }
    }
}
