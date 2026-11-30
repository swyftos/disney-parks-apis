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
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.UI.Helper.m;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class d {
    public boolean a;

    public static void b(CardView cardView, CardView cardView2, TextView textView, TextView textView2, Button button, ImageView imageView, ImageView imageView2, JSONObject jSONObject, OTConfiguration oTConfiguration) {
        int iA = m.a(textView.getContext(), oTConfiguration);
        String str = iA == 22 ? OTUXParamsKeys.OT_UX_TEXT_COLOR : "textColorDark";
        JSONObject jSONObjectA = com.onetrust.otpublishers.headless.Internal.a.a(OTUXParamsKeys.OT_UX_TITLE, jSONObject);
        if (jSONObjectA != null) {
            textView.setText(jSONObjectA.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT));
            String strOptString = jSONObjectA.optString(str);
            if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                textView.setTextColor(Color.parseColor(strOptString));
            }
        }
        JSONObject jSONObjectA2 = com.onetrust.otpublishers.headless.Internal.a.a("description", jSONObject);
        if (jSONObjectA2 != null) {
            textView2.setText(jSONObjectA2.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT));
            String strOptString2 = jSONObjectA2.optString(str);
            if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                textView2.setTextColor(Color.parseColor(strOptString2));
            }
        }
        JSONObject jSONObjectA3 = com.onetrust.otpublishers.headless.Internal.a.a(OTVendorListMode.GENERAL, jSONObject);
        String str2 = iA == 22 ? OTUXParamsKeys.OT_UX_BORDER_COLOR : "borderColorDark";
        if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectA3)) {
            Drawable drawable = imageView.getDrawable();
            String strOptString3 = jSONObjectA != null ? jSONObjectA.optString(str) : null;
            boolean zOptBoolean = jSONObjectA3.optBoolean("showClose");
            if (drawable != null && !com.onetrust.otpublishers.headless.Internal.d.v(strOptString3)) {
                drawable.setTint(Color.parseColor(strOptString3));
            }
            imageView.setVisibility(zOptBoolean ? 0 : 8);
            String str3 = iA == 22 ? "iconBackgroundColor" : "iconBackgroundColorDark";
            Drawable background = imageView2.getBackground();
            String strOptString4 = jSONObjectA3.optString(str3);
            boolean zOptBoolean2 = jSONObjectA3.optBoolean("showIcon");
            if (background != null && !com.onetrust.otpublishers.headless.Internal.d.v(strOptString4)) {
                background.setTint(Color.parseColor(strOptString4));
            }
            imageView2.setVisibility(zOptBoolean2 ? 0 : 8);
            String strOptString5 = jSONObjectA3.optString(iA == 22 ? OTUXParamsKeys.OT_UX_BACKGROUND_COLOR : "backgroundColorDark");
            String strOptString6 = jSONObjectA3.optString(str2);
            if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString5)) {
                cardView2.setBackgroundColor(Color.parseColor(strOptString5));
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString6)) {
                cardView.setBackgroundColor(Color.parseColor(strOptString6));
            }
        }
        JSONObject jSONObjectA4 = com.onetrust.otpublishers.headless.Internal.a.a("button", jSONObject);
        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectA4) || !jSONObjectA4.optBoolean("show")) {
            return;
        }
        button.setVisibility(0);
        button.setText(jSONObjectA4.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT));
        button.setTextColor(Color.parseColor(jSONObjectA4.optString(str)));
        if (jSONObjectA4.optBoolean("showAsLink")) {
            button.setBackgroundColor(Color.parseColor("#00000000"));
            button.setPaintFlags(button.getPaintFlags() | 8);
            return;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = new com.onetrust.otpublishers.headless.UI.UIProperty.h();
        String strOptString7 = jSONObjectA4.optString(str2);
        String strOptString8 = jSONObjectA4.optString(iA == 22 ? "color" : "colorDark");
        hVar.d = strOptString7;
        hVar.f = jSONObjectA4.optString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
        hVar.e = "2";
        m.k(button.getContext(), button, hVar, strOptString8, strOptString7);
    }

    public static /* synthetic */ void e(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, r rVar, OTConfiguration oTConfiguration, Snackbar snackbar, View view) {
        oTPublishersHeadlessSDK.showPreferenceCenterUI(rVar, oTConfiguration);
        snackbar.w();
    }

    public final Snackbar a(final r rVar, final OTConfiguration oTConfiguration, final OTPublishersHeadlessSDK oTPublishersHeadlessSDK, final k kVar) {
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
        final Snackbar snackbarJ0 = Snackbar.j0(viewFindViewById, "", 0);
        Snackbar.SnackbarLayout snackbarLayoutF = snackbarJ0.F();
        snackbarLayoutF.setBackgroundColor(Color.parseColor("#00000000"));
        ((TextView) snackbarLayoutF.findViewById(nh0.d.y5)).setVisibility(4);
        View viewInflate = rVar.getLayoutInflater().inflate(nh0.e.H, (ViewGroup) null);
        final ImageView imageView = (ImageView) viewInflate.findViewById(nh0.d.c3);
        final TextView textView = (TextView) viewInflate.findViewById(nh0.d.e3);
        final TextView textView2 = (TextView) viewInflate.findViewById(nh0.d.a3);
        final Button button = (Button) viewInflate.findViewById(nh0.d.Y2);
        final ImageView imageView2 = (ImageView) viewInflate.findViewById(nh0.d.Z2);
        final CardView cardViewFindViewById = viewInflate.findViewById(nh0.d.d3);
        final CardView cardViewFindViewById2 = viewInflate.findViewById(nh0.d.b3);
        b(cardViewFindViewById2, cardViewFindViewById, textView, textView2, button, imageView2, imageView, kVar.a, oTConfiguration);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.c(snackbarJ0, view);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.e(oTPublishersHeadlessSDK, rVar, oTConfiguration, snackbarJ0, view);
            }
        });
        snackbarLayoutF.setPadding(6, 6, 6, 6);
        snackbarLayoutF.addView(viewInflate, 0);
        snackbarJ0.R(kVar.d);
        viewInflate.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.d(kVar, snackbarJ0, cardViewFindViewById2, cardViewFindViewById, textView, textView2, button, imageView2, imageView, oTConfiguration);
            }
        }, 1500L);
        return snackbarJ0;
    }

    public final void c(Snackbar snackbar, View view) {
        snackbar.w();
        if (this.a) {
            return;
        }
        this.a = true;
    }

    public final void d(k kVar, Snackbar snackbar, CardView cardView, CardView cardView2, TextView textView, TextView textView2, Button button, ImageView imageView, ImageView imageView2, OTConfiguration oTConfiguration) {
        if (kVar.e < 12) {
            snackbar.w();
            return;
        }
        if (this.a) {
            snackbar.V();
        }
        b(cardView, cardView2, textView, textView2, button, imageView, imageView2, kVar.b, oTConfiguration);
        imageView2.setImageResource(nh0.c.c);
    }
}
