package com.onetrust.otpublishers.headless.cmp.ui.helper;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ImageViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.google.ar.core.ImageFormat;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.R$drawable;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.n;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class h {
    public static boolean a = false;
    public static final HashSet b = new HashSet(Arrays.asList(Integer.valueOf(R$id.tv_btn_confirm), Integer.valueOf(R$id.tv_btn_accept_pc), Integer.valueOf(R$id.tv_btn_reject_pc), Integer.valueOf(R$id.tv_btn_sdk_confirm), Integer.valueOf(R$id.tv_btn_sdk_accept), Integer.valueOf(R$id.tv_btn_sdk_reject), Integer.valueOf(R$id.tv_btn_vl_confirm), Integer.valueOf(R$id.tv_btn_vl_accept), Integer.valueOf(R$id.tv_btn_vl_reject), Integer.valueOf(R$id.btn_accept_TV), Integer.valueOf(R$id.btn_reject_TV), Integer.valueOf(R$id.btn_mp_TV), Integer.valueOf(R$id.btn_VL_link_TV)));

    public static void a(View view, Context context) {
        boolean zA = com.onetrust.otpublishers.headless.Internal.Helper.k.a(context);
        a = zA;
        if (zA) {
            ViewCompat.setLayoutDirection(view, 1);
        }
    }

    public static void b(boolean z, Button button, C0150c c0150c) {
        if (!z) {
            button.setElevation(0.0f);
            button.getBackground().setTint(b(c0150c.b));
            button.setTextColor(b(c0150c.c));
        } else if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.i) && !com.onetrust.otpublishers.headless.Internal.d.a(c0150c.j)) {
            button.getBackground().setTint(b(c0150c.i));
            button.setTextColor(b(c0150c.j));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.d)) {
            a(z, button, c0150c);
        }
        button.setMaxLines(3);
        button.setEllipsize(TextUtils.TruncateAt.END);
        double d = ((double) button.getContext().getResources().getDisplayMetrics().density) * 8.0d;
        int iRound = (int) Math.round(d);
        int iRound2 = (int) Math.round(d);
        button.setPadding(iRound, iRound2, iRound, iRound2);
    }

    public static void a(Window window) {
        window.setWindowAnimations(a ? R$style.OTLeftDialogAnimation : R$style.OTRightDialogAnimation);
    }

    public static int a(int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return 20;
        }
        if (i == 4) {
            return 23;
        }
        if (i != 61) {
            if (i == 66) {
                return 21;
            }
            switch (i) {
                case 19:
                    return 25;
                case 20:
                    return 26;
                case OTResponseCode.OFFLINE_DATA_IGNORED_EXISTING_DATA /* 21 */:
                    return !a ? 24 : 22;
                case ImageFormat.RGBA_FP16 /* 22 */:
                    break;
                case 23:
                    return 21;
                default:
                    return 20;
            }
        }
        return a ? 24 : 22;
    }

    public static void a(C0150c c0150c, Button button) {
        if (button != null) {
            button.setVisibility(c0150c.l);
            button.setText(c0150c.g);
            button.setMaxLines(3);
            button.setEllipsize(TextUtils.TruncateAt.END);
            b(c0150c, button);
            double d = ((double) button.getContext().getResources().getDisplayMetrics().density) * 8.0d;
            int iRound = (int) Math.round(d);
            int iRound2 = (int) Math.round(d);
            button.setPadding(iRound, iRound2, iRound, iRound2);
        }
    }

    public static int b(String str) {
        if (com.onetrust.otpublishers.headless.Internal.d.a(str)) {
            return 0;
        }
        return Color.parseColor(str);
    }

    public static void b(C0150c c0150c, Button button) {
        button.setElevation(0.0f);
        String str = c0150c.c;
        if (str != null) {
            button.setTextColor(b(str));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.d)) {
            a(false, button, c0150c);
        } else {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(Float.parseFloat("3"));
            gradientDrawable.setColor(b(c0150c.b));
            button.setBackground(gradientDrawable);
        }
        int iRound = (int) Math.round(((double) button.getContext().getResources().getDisplayMetrics().density) * 36.0d);
        button.setMinHeight(iRound);
        button.setMinimumHeight(iRound);
        button.setEllipsize(TextUtils.TruncateAt.END);
        button.setMaxLines(3);
        double d = ((double) button.getContext().getResources().getDisplayMetrics().density) * 8.0d;
        int iRound2 = (int) Math.round(d);
        int iRound3 = (int) Math.round(d);
        button.setPadding(iRound2, iRound3, iRound2, iRound3);
    }

    public static void a(boolean z, Button button, C0150c c0150c) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(Float.parseFloat("3"));
        if (z) {
            gradientDrawable.setStroke(Integer.parseInt("2"), b(c0150c.k));
            gradientDrawable.setColor(b(c0150c.i));
            button.setTextColor(b(c0150c.j));
        } else {
            gradientDrawable.setStroke(Integer.parseInt("2"), b(c0150c.d));
            gradientDrawable.setColor(b(c0150c.b));
            button.setTextColor(b(c0150c.c));
        }
        button.setBackground(gradientDrawable);
        boolean zContains = b.contains(Integer.valueOf(button.getId()));
        if (!zContains) {
            double d = ((double) 45) * ((double) button.getContext().getResources().getDisplayMetrics().density);
            button.setMinHeight((int) Math.round(d));
            button.setMaxHeight((int) Math.round(d));
            button.setMinimumHeight((int) Math.round(d));
        }
        ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            if (zContains) {
                button.setLayoutParams(layoutParams2);
            } else {
                layoutParams2.setMargins(3, 3, 3, 5);
                if (button.getId() == R$id.ot_tv_filter_apply) {
                    layoutParams2.setMargins(layoutParams2.leftMargin, 3, 8, 0);
                }
                button.setLayoutParams(layoutParams2);
            }
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams3.setMargins(3, 3, 3, 8);
            button.setLayoutParams(layoutParams3);
        }
        int iRound = (int) Math.round(((double) button.getContext().getResources().getDisplayMetrics().density) * 36.0d);
        button.setMinHeight(iRound);
        button.setMinimumHeight(iRound);
    }

    public static void a(boolean z, View view, boolean z2, C0150c c0150c, n nVar) {
        String str;
        String str2;
        String str3;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(Float.parseFloat("3"));
        if (z) {
            str2 = c0150c.k;
            str3 = c0150c.i;
            str = c0150c.j;
        } else if (z2) {
            String str4 = nVar.f;
            String str5 = nVar.e;
            view.setElevation(0.0f);
            str2 = str4;
            str3 = str5;
            str = str2;
        } else {
            String str6 = c0150c.d;
            String str7 = c0150c.b;
            str = c0150c.c;
            view.setElevation(0.0f);
            str2 = str6;
            str3 = str7;
        }
        gradientDrawable.setStroke(Integer.parseInt("2"), b(str2));
        gradientDrawable.setColor(b(str3));
        view.setBackground(gradientDrawable);
        view.setMinimumHeight(0);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new LinearLayout.LayoutParams(-2, -2);
        }
        double d = ((double) 36) * ((double) view.getContext().getResources().getDisplayMetrics().density);
        layoutParams.height = (int) Math.round(d);
        layoutParams.setMarginStart(0);
        layoutParams.setMarginEnd(5);
        layoutParams.topMargin = 20;
        layoutParams.bottomMargin = 20;
        if (view instanceof Button) {
            ((Button) view).setTextColor(b(str));
            view.setLayoutParams(layoutParams);
        } else if (view instanceof ImageButton) {
            ImageViewCompat.setImageTintList((ImageButton) view, ColorStateList.valueOf(b(str)));
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            }
            layoutParams2.height = (int) Math.round(d);
            layoutParams2.setMargins(0, 20, 0, 20);
            view.setLayoutParams(layoutParams2);
        }
    }

    public static void a(boolean z, C0150c c0150c, ImageView imageView, String str) {
        if (z) {
            imageView.getDrawable().setTint(b(c0150c.j));
            imageView.getBackground().setTint(b(c0150c.i));
            String str2 = c0150c.d;
            if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.j) && com.onetrust.otpublishers.headless.Internal.d.a(c0150c.d)) {
                str2 = c0150c.j;
            }
            if (com.onetrust.otpublishers.headless.Internal.d.a(str2)) {
                return;
            }
            String str3 = c0150c.k;
            String str4 = c0150c.i;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setCornerRadius(Float.parseFloat("3"));
            gradientDrawable.setStroke(Integer.parseInt("2"), b(str3));
            gradientDrawable.setColor(b(str4));
            imageView.setElevation(0.0f);
            imageView.setBackground(gradientDrawable);
            return;
        }
        imageView.setBackground(ResourcesCompat.getDrawable(imageView.getContext().getResources(), R$drawable.ot_tv_round_bg, (Resources.Theme) null));
        imageView.getBackground().setTint(b(str));
        imageView.getDrawable().setTint(b(str));
    }

    public static void a(FragmentActivity fragmentActivity, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, com.onetrust.otpublishers.headless.Internal.Event.a aVar, String str, com.onetrust.otpublishers.headless.cmp.ui.tv.datautils.a aVar2) {
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        if (!lowerCase.contains("close") && !lowerCase.contains("continue")) {
            oTPublishersHeadlessSDK.saveConsent(str);
        } else if (aVar2.a == 0) {
            OTLogger.a("TV Utils", 3, "Saving consent from banner dismiss");
            oTPublishersHeadlessSDK.saveConsent(str);
        }
        if (fragmentActivity != null) {
            oTPublishersHeadlessSDK.dismissUI(fragmentActivity);
        }
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar.d = str;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public static String a(String str) {
        String str2;
        try {
            str2 = (((double) Integer.valueOf(str.substring(5, 7), 16).intValue()) * 0.114d) + ((((double) Integer.valueOf(str.substring(3, 5), 16).intValue()) * 0.587d) + (((double) Integer.valueOf(str.substring(1, 3), 16).intValue()) * 0.299d)) <= 90.0d ? "40" : "F1";
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.e.a(e, new StringBuilder("error on computing dark colors "), 6, "TV Utils");
        }
        return str.substring(0, 1) + str2 + str.substring(1, str.length());
    }

    public static void a(TextView textView, String str) {
        for (Drawable drawable : textView.getCompoundDrawablesRelative()) {
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(b(str), PorterDuff.Mode.SRC_IN));
            }
        }
    }

    public static void a(Button button, String str, String str2) {
        if (str != null && !com.onetrust.otpublishers.headless.Internal.d.a(str)) {
            button.setTextColor(Color.parseColor(str));
        }
        button.setPaintFlags(button.getPaintFlags() | 8);
        button.getBackground().setTint(Color.parseColor(str2));
        button.setElevation(0.0f);
    }

    public static void a(Context context, TextView textView, String str, boolean z) {
        l.b(context, textView, str);
        if (z) {
            textView.setTextAlignment(5);
        }
    }
}
