package com.onetrust.otpublishers.headless.Internal.syncnotif;

import android.R;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.r;
import com.google.android.material.snackbar.Snackbar;
import com.onetrust.otpublishers.headless.Internal.Helper.x;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.UI.Helper.m;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class j {
    public boolean a;

    public static void b(Button button, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar, k kVar, View view, boolean z) {
        if (!z) {
            x.a("focus: ", z, 3, "SyncNotification");
            c(button, kVar.b, OTUXParamsKeys.OT_UX_TEXT_COLOR, OTUXParamsKeys.OT_UX_BORDER_COLOR);
            return;
        }
        OTLogger.a("SyncNotification", 3, "focus: " + z);
        button.getBackground().setTint(Color.parseColor(hVar.i));
        button.setTextColor(Color.parseColor(hVar.j));
    }

    public static void c(Button button, JSONObject jSONObject, String str, String str2) {
        JSONObject jSONObjectA = com.onetrust.otpublishers.headless.Internal.a.a("button", jSONObject);
        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectA) || !jSONObjectA.optBoolean("show")) {
            return;
        }
        button.setVisibility(0);
        button.setText(jSONObjectA.optString("text"));
        button.setTextColor(Color.parseColor(jSONObjectA.optString(str)));
        if (jSONObjectA.optBoolean("showAsLink")) {
            button.setBackgroundColor(Color.parseColor("#00000000"));
            button.setPaintFlags(button.getPaintFlags() | 8);
            return;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = new com.onetrust.otpublishers.headless.UI.UIProperty.h();
        String strOptString = jSONObjectA.optString(str2);
        String strOptString2 = jSONObjectA.optString("color");
        hVar.d = strOptString;
        hVar.f = jSONObjectA.optString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
        hVar.e = "2";
        m.k(button.getContext(), button, hVar, strOptString2, strOptString);
    }

    public static void d(ImageView imageView, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar, k kVar, View view, boolean z) {
        if (!z) {
            g(kVar, imageView);
        } else {
            imageView.getBackground().setTint(Color.parseColor(hVar.i));
            imageView.getDrawable().setTint(Color.parseColor(hVar.j));
        }
    }

    public static void e(CardView cardView, CardView cardView2, TextView textView, TextView textView2, Button button, ImageView imageView, ImageView imageView2, JSONObject jSONObject) {
        JSONObject jSONObjectA = com.onetrust.otpublishers.headless.Internal.a.a(OTUXParamsKeys.OT_UX_TITLE, jSONObject);
        if (jSONObjectA != null) {
            textView.setText(jSONObjectA.optString("text"));
            String strOptString = jSONObjectA.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                textView.setTextColor(Color.parseColor(strOptString));
            }
        }
        JSONObject jSONObjectA2 = com.onetrust.otpublishers.headless.Internal.a.a(OTUXParamsKeys.OT_UX_DESCRIPTION, jSONObject);
        if (jSONObjectA2 != null) {
            textView2.setText(jSONObjectA2.optString("text"));
            String strOptString2 = jSONObjectA2.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                textView2.setTextColor(Color.parseColor(strOptString2));
            }
        }
        JSONObject jSONObjectA3 = com.onetrust.otpublishers.headless.Internal.a.a(OTVendorListMode.GENERAL, jSONObject);
        if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectA3)) {
            Drawable drawable = imageView.getDrawable();
            String strOptString3 = jSONObjectA != null ? jSONObjectA.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR) : null;
            boolean zOptBoolean = jSONObjectA3.optBoolean("showClose");
            if (drawable != null && !com.onetrust.otpublishers.headless.Internal.d.v(strOptString3)) {
                drawable.setTint(Color.parseColor(strOptString3));
            }
            imageView.setVisibility(zOptBoolean ? 0 : 8);
            Drawable background = imageView2.getBackground();
            String strOptString4 = jSONObjectA3.optString("iconBackgroundColor");
            boolean zOptBoolean2 = jSONObjectA3.optBoolean("showIcon");
            if (background != null && !com.onetrust.otpublishers.headless.Internal.d.v(strOptString4)) {
                background.setTint(Color.parseColor(strOptString4));
            }
            imageView2.setVisibility(zOptBoolean2 ? 0 : 8);
            String strOptString5 = jSONObjectA3.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            String strOptString6 = jSONObjectA3.optString(OTUXParamsKeys.OT_UX_BORDER_COLOR);
            if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString5)) {
                cardView2.setBackgroundColor(Color.parseColor(strOptString5));
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString6)) {
                cardView.setBackgroundColor(Color.parseColor(strOptString6));
            }
        }
        c(button, jSONObject, OTUXParamsKeys.OT_UX_TEXT_COLOR, OTUXParamsKeys.OT_UX_BORDER_COLOR);
    }

    public static void g(k kVar, ImageView imageView) {
        JSONObject jSONObjectA = com.onetrust.otpublishers.headless.Internal.a.a("button", kVar.b);
        if (jSONObjectA != null) {
            String strOptString = jSONObjectA.optString("color");
            String strOptString2 = jSONObjectA.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            imageView.getBackground().setTint(Color.parseColor(strOptString));
            imageView.getDrawable().setTint(Color.parseColor(strOptString2));
        }
    }

    public static /* synthetic */ void i(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, r rVar, OTConfiguration oTConfiguration, Snackbar snackbar, View view) {
        oTPublishersHeadlessSDK.showPreferenceCenterUI(rVar, oTConfiguration);
        snackbar.dismiss();
    }

    public final Snackbar a(final r rVar, final OTConfiguration oTConfiguration, final OTPublishersHeadlessSDK oTPublishersHeadlessSDK, final k kVar) {
        try {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e().b(rVar);
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.a aVarG = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.g();
            aVarG.b(rVar);
            View viewFindViewById = rVar.findViewById(R.id.content);
            if (viewFindViewById == null) {
                OTLogger.a("SyncNotification", 5, "could not find view from activity");
                if (oTConfiguration != null && oTConfiguration.getView() != null) {
                    OTLogger.a("SyncNotification", 4, "checking for view passed by app");
                    viewFindViewById = oTConfiguration.getView();
                }
            }
            if (viewFindViewById == null) {
                OTLogger.a("SyncNotification", 6, "expected valid view but found null, not showing sync notification");
                return null;
            }
            final Snackbar snackbarG = Snackbar.g(viewFindViewById, "", 0);
            Snackbar.SnackbarLayout view = snackbarG.getView();
            view.setBackgroundColor(Color.parseColor("#00000000"));
            ((TextView) view.findViewById(mi0.d.snackbar_text)).setVisibility(4);
            View viewInflate = rVar.getLayoutInflater().inflate(mi0.e.ot_tv_sync_notification, (ViewGroup) null);
            final ImageView imageView = (ImageView) viewInflate.findViewById(mi0.d.ot_notif_progress_image);
            final TextView textView = (TextView) viewInflate.findViewById(mi0.d.ot_notif_title);
            final TextView textView2 = (TextView) viewInflate.findViewById(mi0.d.ot_notif_desc);
            final Button button = (Button) viewInflate.findViewById(mi0.d.ot_notif_button);
            final ImageView imageView2 = (ImageView) viewInflate.findViewById(mi0.d.ot_tv_notif_close);
            final CardView cardViewFindViewById = viewInflate.findViewById(mi0.d.ot_notif_secondary_layout);
            final CardView cardViewFindViewById2 = viewInflate.findViewById(mi0.d.ot_notif_main_layout);
            e(cardViewFindViewById2, cardViewFindViewById, textView, textView2, button, imageView2, imageView, kVar.a);
            g(kVar, imageView2);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.a.f(snackbarG, view2);
                }
            });
            try {
                button.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        j.i(oTPublishersHeadlessSDK, rVar, oTConfiguration, snackbarG, view2);
                    }
                });
                final com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = aVarG.f.i;
                button.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.g
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view2, boolean z) {
                        j.b(button, hVar, kVar, view2, z);
                    }
                });
                imageView2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.h
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view2, boolean z) {
                        j.d(imageView2, hVar, kVar, view2, z);
                    }
                });
                view.setPadding(6, 6, 6, 6);
                view.addView(viewInflate, 0);
                snackbarG.setDuration(kVar.d);
                viewInflate.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.h(kVar, snackbarG, cardViewFindViewById2, cardViewFindViewById, textView, textView2, button, imageView2, imageView);
                    }
                }, 1500L);
                return snackbarG;
            } catch (Exception e) {
                e = e;
                OTLogger.a("SyncNotification", 6, e.toString());
                return 0;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final void f(Snackbar snackbar, View view) {
        snackbar.dismiss();
        if (this.a) {
            return;
        }
        this.a = true;
    }

    public final void h(k kVar, Snackbar snackbar, CardView cardView, CardView cardView2, TextView textView, TextView textView2, Button button, ImageView imageView, ImageView imageView2) {
        if (kVar.e < 12) {
            snackbar.dismiss();
            return;
        }
        if (this.a) {
            snackbar.show();
        }
        e(cardView, cardView2, textView, textView2, button, imageView, imageView2, kVar.b);
        imageView2.setImageResource(mi0.c.ot_notif_tick);
        g(kVar, imageView);
    }
}
