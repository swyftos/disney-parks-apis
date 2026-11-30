package com.onetrust.otpublishers.headless.UI.Helper;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.R$dimen;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.UI.UIProperty.m;
import com.onetrust.otpublishers.headless.UI.UIProperty.t;
import com.onetrust.otpublishers.headless.qrcode.OTQRCodeUtils;

/* JADX INFO: loaded from: classes6.dex */
public class d {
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

    public static GradientDrawable a(boolean z, String str, String str2, String str3, String str4, ImageView imageView) {
        float f;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setCornerRadius(Float.parseFloat("3"));
        if (z) {
            gradientDrawable.setStroke(Integer.parseInt("2"), b(str));
            gradientDrawable.setColor(b(str2));
            f = 6.0f;
        } else {
            gradientDrawable.setStroke(Integer.parseInt("2"), b(str3));
            gradientDrawable.setColor(b(str4));
            f = 0.0f;
        }
        imageView.setElevation(f);
        return gradientDrawable;
    }

    public static void a(TextView textView, String str) {
        for (Drawable drawable : textView.getCompoundDrawables()) {
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(b(str), PorterDuff.Mode.SRC_IN));
            }
        }
    }

    public static void a(com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, Button button) {
        button.setVisibility(cVar.c());
        button.setText(cVar.a());
        a(false, cVar, button);
    }

    public static int b(String str) {
        if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            return 0;
        }
        return Color.parseColor(str);
    }

    public static void b(boolean z, Button button, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        if (z) {
            button.setElevation(6.0f);
            if (!com.onetrust.otpublishers.headless.Internal.b.c(cVar.i) && !com.onetrust.otpublishers.headless.Internal.b.c(cVar.j)) {
                button.getBackground().setTint(b(cVar.i));
                button.setTextColor(b(cVar.j));
            }
        } else {
            button.setElevation(0.0f);
            button.getBackground().setTint(b(cVar.b));
            button.setTextColor(b(cVar.b()));
        }
        if (com.onetrust.otpublishers.headless.Internal.b.c(cVar.d)) {
            return;
        }
        a(z, button, cVar);
    }

    public void a(Activity activity, String str, String str2, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        if (activity == null || !com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(activity, "TV Utils")) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        View viewInflate = activity.getLayoutInflater().inflate(R$layout.ot_tv_vendor_qrcode, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R$id.vendor_qrcode_tv_layout);
        TextView textView = (TextView) viewInflate.findViewById(R$id.ot_tv_qr_code_vendor_title);
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.ot_tv_qr_code_vendor);
        textView.setText(str2);
        String str3 = cVar.i;
        String str4 = cVar.j;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(str3)) {
            linearLayout.setBackgroundColor(b(str3));
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(str4)) {
            textView.setTextColor(b(str4));
        }
        OTQRCodeUtils.a(str, activity, "#00000000", str4, imageView, true);
        builder.setView(viewInflate);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(true);
        alertDialogCreate.show();
        int dimensionPixelSize = activity.getResources().getDimensionPixelSize(R$dimen.ot_tv_margin_medium);
        int dimensionPixelSize2 = activity.getResources().getDimensionPixelSize(R$dimen.ot_tv_qr_vendor_vertical_margin);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(alertDialogCreate.getWindow().getAttributes());
        layoutParams.gravity = 49;
        layoutParams.x = dimensionPixelSize;
        layoutParams.y = dimensionPixelSize2;
        alertDialogCreate.getWindow().setAttributes(layoutParams);
        alertDialogCreate.getWindow().setLayout(activity.getResources().getDimensionPixelSize(R$dimen.ot_tv_qr_code_view_width), activity.getResources().getDimensionPixelSize(R$dimen.ot_tv_qr_code_view_height));
        Drawable background = alertDialogCreate.getWindow().getDecorView().getBackground();
        if (background != null) {
            background.setTint(b(str3));
        }
    }

    public String a(String str) {
        String str2;
        try {
            str2 = ((((double) Integer.valueOf(str.substring(1, 3), 16).intValue()) * 0.299d) + (((double) Integer.valueOf(str.substring(3, 5), 16).intValue()) * 0.587d)) + (((double) Integer.valueOf(str.substring(5, 7), 16).intValue()) * 0.114d) <= 90.0d ? "bb" : "F1";
        } catch (Exception e) {
            OTLogger.a(6, "TV Utils", "error on computing dark colors " + e.getMessage());
        }
        return str.substring(0, 1) + str2 + str.substring(1, str.length());
    }

    public static void a(boolean z, Button button, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(Float.parseFloat("3"));
        if (z) {
            gradientDrawable.setStroke(Integer.parseInt("2"), b(cVar.k));
            gradientDrawable.setColor(b(cVar.i));
            button.setTextColor(b(cVar.j));
            button.setElevation(6.0f);
        } else {
            gradientDrawable.setStroke(Integer.parseInt("2"), b(cVar.d));
            gradientDrawable.setColor(b(cVar.b));
            button.setTextColor(b(cVar.b()));
            button.setElevation(0.0f);
        }
        button.setBackground(gradientDrawable);
        button.setMinHeight(5);
        button.setMinimumHeight(5);
    }

    public static void a(boolean z, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, ImageView imageView) {
        Drawable background;
        String str;
        if (z) {
            imageView.getDrawable().setTint(b(cVar.j));
            if (!com.onetrust.otpublishers.headless.Internal.b.c(cVar.d)) {
                imageView.setBackground(a(true, cVar.k, cVar.i, cVar.d, cVar.b, imageView));
                return;
            } else {
                background = imageView.getBackground();
                str = cVar.i;
            }
        } else {
            imageView.getDrawable().setTint(b(cVar.b()));
            if (!com.onetrust.otpublishers.headless.Internal.b.c(cVar.d)) {
                imageView.setBackground(a(false, cVar.k, cVar.i, cVar.d, cVar.b, imageView));
                return;
            } else {
                background = imageView.getBackground();
                str = cVar.b;
            }
        }
        background.setTint(b(str));
    }

    public static void a(boolean z, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, Button button) {
        button.setElevation(0.0f);
        if (cVar.b() != null) {
            button.setTextColor(b(cVar.b()));
        }
        button.getBackground().setTint(b(cVar.b));
        if (com.onetrust.otpublishers.headless.Internal.b.c(cVar.d)) {
            return;
        }
        a(z, button, cVar);
    }

    public static void a(boolean z, Button button, com.onetrust.otpublishers.headless.UI.b.b.c cVar, String str, int i, boolean z2) {
        String str2;
        String str3;
        String str4;
        t tVar = cVar.k;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = tVar.y;
        m mVar = tVar.B;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(i);
        gradientDrawable.setCornerRadius(Float.parseFloat(str));
        if (z) {
            str2 = cVar2.k;
            str3 = cVar2.i;
            str4 = cVar2.j;
            button.setElevation(6.0f);
        } else if (z2) {
            str4 = mVar.f;
            str3 = mVar.e;
            button.setElevation(0.0f);
            str2 = str4;
        } else {
            String str5 = cVar2.d;
            String str6 = cVar2.b;
            String strB = cVar2.b();
            button.setElevation(0.0f);
            str2 = str5;
            str3 = str6;
            str4 = strB;
        }
        gradientDrawable.setStroke(Integer.parseInt("2"), b(str2));
        gradientDrawable.setColor(b(str3));
        button.setTextColor(b(str4));
        button.setElevation(6.0f);
        button.setBackground(gradientDrawable);
        button.setMinHeight(0);
        button.setMinimumHeight(0);
    }
}
