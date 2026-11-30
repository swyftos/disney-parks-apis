package com.onetrust.otpublishers.headless.UI.Helper;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.r;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.onetrust.otpublishers.headless.Internal.Helper.c0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.UIProperty.s;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class j {
    public static int a(int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return 20;
        }
        if (i == 4) {
            return 23;
        }
        if (i == 61) {
            return 22;
        }
        if (i == 66) {
            return 21;
        }
        switch (i) {
            case 19:
                return 25;
            case 20:
                return 26;
            case 21:
                return 24;
            case 22:
                return 22;
            case 23:
                return 21;
            default:
                return 20;
        }
    }

    public static String b(String str) {
        if (str.isEmpty()) {
            return "";
        }
        if (!Pattern.compile(".*\\<[^>]+>.*", 32).matcher(str).matches()) {
            return str.replace(EADetailsManagerImpl.OPENING_TOKEN, "").replace(EADetailsManagerImpl.CLOSING_TOKEN, "").replace("\"", "").replace("\\", "");
        }
        String strReplace = str.replace("\\/", "/");
        if (strReplace.startsWith(EADetailsManagerImpl.OPENING_TOKEN) || strReplace.endsWith(EADetailsManagerImpl.CLOSING_TOKEN)) {
            strReplace = strReplace.replace(EADetailsManagerImpl.OPENING_TOKEN, "").replace(EADetailsManagerImpl.CLOSING_TOKEN, "").replace("\"", "").replace("\\", "");
        }
        return new SpannableStringBuilder(Html.fromHtml(strReplace, null, new m.a())).toString();
    }

    public static void c(Button button, String str, String str2) {
        if (str != null && !com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            button.setTextColor(Color.parseColor(str));
        }
        button.setPaintFlags(button.getPaintFlags() | 8);
        button.getBackground().setTint(Color.parseColor(str2));
        button.setElevation(0.0f);
    }

    public static void d(TextView textView, String str) {
        for (Drawable drawable : textView.getCompoundDrawablesRelative()) {
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(o(str), PorterDuff.Mode.SRC_IN));
            }
        }
    }

    public static void e(r rVar, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, com.onetrust.otpublishers.headless.Internal.Event.a aVar, String str, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar) {
        if (cVar.s == 0) {
            OTLogger.a("TV Utils", 3, "Saving consent from banner dismiss");
            oTPublishersHeadlessSDK.saveConsent(str);
        }
        if (rVar != null) {
            oTPublishersHeadlessSDK.dismissUI(rVar);
        }
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar.d = str;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public static void f(com.onetrust.otpublishers.headless.UI.UIProperty.h hVar, Button button) {
        if (button != null) {
            button.setVisibility(hVar.g());
            button.setText(hVar.e());
            m(hVar, button);
        }
    }

    public static void g(boolean z, View view, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar, boolean z2) {
        z zVar = cVar.j;
        h(z, view, z2, zVar.N, zVar.Q);
    }

    public static void h(boolean z, View view, boolean z2, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar, s sVar) {
        String strF;
        String str;
        String str2;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(Float.parseFloat("3"));
        if (z) {
            str = hVar.k;
            str2 = hVar.i;
            strF = hVar.j;
        } else if (z2) {
            String str3 = sVar.f;
            String str4 = sVar.e;
            view.setElevation(0.0f);
            str = str3;
            str2 = str4;
            strF = str;
        } else {
            String str5 = hVar.d;
            String str6 = hVar.b;
            strF = hVar.f();
            view.setElevation(0.0f);
            str = str5;
            str2 = str6;
        }
        gradientDrawable.setStroke(Integer.parseInt("2"), o(str));
        gradientDrawable.setColor(o(str2));
        view.setBackground(gradientDrawable);
        view.setMinimumHeight(0);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new LinearLayout.LayoutParams(-2, -2);
        }
        double d = ((double) 36) * ((double) view.getContext().getResources().getDisplayMetrics().density);
        layoutParams.height = (int) Math.round(d);
        layoutParams.setMargins(0, 20, 5, 20);
        if (view instanceof Button) {
            ((Button) view).setTextColor(o(strF));
            view.setLayoutParams(layoutParams);
        } else if (view instanceof ImageButton) {
            androidx.core.widget.e.c((ImageButton) view, ColorStateList.valueOf(o(strF)));
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            }
            layoutParams2.height = (int) Math.round(d);
            layoutParams2.setMargins(0, 20, 0, 20);
            view.setLayoutParams(layoutParams2);
        }
    }

    public static void i(boolean z, Button button, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(Float.parseFloat("3"));
        if (z) {
            gradientDrawable.setStroke(Integer.parseInt("2"), o(hVar.k));
            gradientDrawable.setColor(o(hVar.i));
            button.setTextColor(o(hVar.j));
            button.setElevation(2.0f);
        } else {
            gradientDrawable.setStroke(Integer.parseInt("2"), o(hVar.d));
            gradientDrawable.setColor(o(hVar.b));
            button.setTextColor(o(hVar.f()));
            button.setElevation(2.0f);
        }
        button.setBackground(gradientDrawable);
        double d = ((double) 45) * ((double) button.getContext().getResources().getDisplayMetrics().density);
        button.setMinHeight((int) Math.round(d));
        button.setMaxHeight((int) Math.round(d));
        button.setMinimumHeight((int) Math.round(d));
        button.setPadding(3, 3, 3, 3);
        ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.setMargins(3, 3, 3, 5);
            if (button.getId() == tg0.d.W5) {
                layoutParams2.setMargins(layoutParams2.leftMargin, 8, layoutParams2.rightMargin, 0);
            }
            if (button.getId() == tg0.d.K3) {
                layoutParams2.setMargins(layoutParams2.leftMargin, 3, 8, 0);
            }
            button.setLayoutParams(layoutParams2);
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams3.setMargins(3, 3, 3, 8);
            button.setLayoutParams(layoutParams3);
        }
    }

    public static void j(boolean z, Button button, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar, String str, String str2) {
        if (!z) {
            c(button, str, str2);
        } else {
            n(true, button, hVar);
            button.setPaintFlags(button.getPaintFlags() | 8);
        }
    }

    public static void k(boolean z, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar, ImageView imageView, String str) {
        if (!z) {
            imageView.setBackground(l4.h.f(imageView.getContext().getResources(), tg0.c.f, (Resources.Theme) null));
            imageView.getBackground().setTint(o(str));
            imageView.getDrawable().setTint(o(str));
            return;
        }
        imageView.getDrawable().setTint(o(hVar.j));
        imageView.getBackground().setTint(o(hVar.i));
        String str2 = hVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.j) && com.onetrust.otpublishers.headless.Internal.d.v(hVar.d)) {
            str2 = hVar.j;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
            return;
        }
        String str3 = hVar.k;
        String str4 = hVar.i;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setCornerRadius(Float.parseFloat("3"));
        gradientDrawable.setStroke(Integer.parseInt("2"), o(str3));
        gradientDrawable.setColor(o(str4));
        imageView.setElevation(1.0f);
        imageView.setBackground(gradientDrawable);
    }

    public static String l(String str) {
        String str2;
        try {
            str2 = (((double) Integer.valueOf(str.substring(5, 7), 16).intValue()) * 0.114d) + ((((double) Integer.valueOf(str.substring(3, 5), 16).intValue()) * 0.587d) + (((double) Integer.valueOf(str.substring(1, 3), 16).intValue()) * 0.299d)) <= 90.0d ? "40" : "F1";
        } catch (Exception e) {
            c0.a(e, new StringBuilder("error on computing dark colors "), 6, "TV Utils");
        }
        return str.substring(0, 1) + str2 + str.substring(1, str.length());
    }

    public static void m(com.onetrust.otpublishers.headless.UI.UIProperty.h hVar, Button button) {
        button.setElevation(0.0f);
        if (hVar.f() != null) {
            button.setTextColor(o(hVar.f()));
        }
        button.getBackground().setTint(o(hVar.b));
        if (com.onetrust.otpublishers.headless.Internal.d.v(hVar.d)) {
            return;
        }
        i(false, button, hVar);
    }

    public static void n(boolean z, Button button, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar) {
        if (!z) {
            button.setElevation(0.0f);
            button.getBackground().setTint(o(hVar.b));
            button.setTextColor(o(hVar.f()));
        } else if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.i) && !com.onetrust.otpublishers.headless.Internal.d.v(hVar.j)) {
            button.getBackground().setTint(o(hVar.i));
            button.setTextColor(o(hVar.j));
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(hVar.d)) {
            return;
        }
        i(z, button, hVar);
    }

    public static int o(String str) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            return 0;
        }
        return Color.parseColor(str);
    }
}
