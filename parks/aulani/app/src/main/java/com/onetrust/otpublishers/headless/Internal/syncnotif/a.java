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
import androidx.fragment.app.FragmentActivity;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.disney.wdpr_digital_key_plugin.utils.FooterTypeAttributes;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.google.android.material.snackbar.Snackbar;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.d;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class a {
    public boolean a;

    public final Snackbar a(final FragmentActivity fragmentActivity, final OTConfiguration oTConfiguration, final OTPublishersHeadlessSDK oTPublishersHeadlessSDK, final c cVar) {
        View viewFindViewById = fragmentActivity.findViewById(R.id.content);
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
        final Snackbar snackbarMake = Snackbar.make(viewFindViewById, "", 0);
        Snackbar.SnackbarLayout view = snackbarMake.getView();
        view.setBackgroundColor(Color.parseColor("#00000000"));
        ((TextView) view.findViewById(com.onetrust.otpublishers.headless.R.id.snackbar_text)).setVisibility(4);
        View viewInflate = fragmentActivity.getLayoutInflater().inflate(com.onetrust.otpublishers.headless.R.layout.ot_sync_notification, (ViewGroup) null);
        final ImageView imageView = (ImageView) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.ot_notif_progress_image);
        final TextView textView = (TextView) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.ot_notif_title);
        final TextView textView2 = (TextView) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.ot_notif_desc);
        final Button button = (Button) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.ot_notif_button);
        final ImageView imageView2 = (ImageView) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.ot_notif_close);
        final CardView cardViewFindViewById = viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.ot_notif_secondary_layout);
        final CardView cardViewFindViewById2 = viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.ot_notif_main_layout);
        a(cardViewFindViewById2, cardViewFindViewById, textView, textView2, button, imageView2, imageView, cVar.a, oTConfiguration);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.a$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.a(snackbarMake, view2);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.a$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                a.a(oTPublishersHeadlessSDK, fragmentActivity, oTConfiguration, snackbarMake, view2);
            }
        });
        view.setPadding(6, 6, 6, 6);
        view.addView(viewInflate, 0);
        snackbarMake.setDuration(cVar.d);
        viewInflate.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.a$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(cVar, snackbarMake, cardViewFindViewById2, cardViewFindViewById, textView, textView2, button, imageView2, imageView, oTConfiguration);
            }
        }, 1500L);
        return snackbarMake;
    }

    public final void a(Snackbar snackbar, View view) {
        snackbar.dismiss();
        if (this.a) {
            return;
        }
        this.a = true;
    }

    public static /* synthetic */ void a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, FragmentActivity fragmentActivity, OTConfiguration oTConfiguration, Snackbar snackbar, View view) {
        oTPublishersHeadlessSDK.showPreferenceCenterUI(fragmentActivity, oTConfiguration);
        snackbar.dismiss();
    }

    public final void a(c cVar, Snackbar snackbar, CardView cardView, CardView cardView2, TextView textView, TextView textView2, Button button, ImageView imageView, ImageView imageView2, OTConfiguration oTConfiguration) {
        if (cVar.e < 12) {
            snackbar.dismiss();
            return;
        }
        if (this.a) {
            snackbar.show();
        }
        a(cardView, cardView2, textView, textView2, button, imageView, imageView2, cVar.b, oTConfiguration);
        imageView2.setImageResource(com.onetrust.otpublishers.headless.R.drawable.ot_notif_tick);
    }

    public static void a(CardView cardView, CardView cardView2, TextView textView, TextView textView2, Button button, ImageView imageView, ImageView imageView2, JSONObject jSONObject, OTConfiguration oTConfiguration) {
        int iA = n.a(textView.getContext(), oTConfiguration);
        String str = iA == 22 ? OTUXParamsKeys.OT_UX_TEXT_COLOR : "textColorDark";
        JSONObject jSONObjectA = com.onetrust.otpublishers.headless.Internal.a.a("title", jSONObject);
        if (jSONObjectA != null) {
            textView.setText(jSONObjectA.optString(MessagingConstants.ContentCard.UIKeys.TEXT));
            String strOptString = jSONObjectA.optString(str);
            if (!d.d(strOptString)) {
                textView.setTextColor(Color.parseColor(strOptString));
            }
        }
        JSONObject jSONObjectA2 = com.onetrust.otpublishers.headless.Internal.a.a("description", jSONObject);
        if (jSONObjectA2 != null) {
            textView2.setText(jSONObjectA2.optString(MessagingConstants.ContentCard.UIKeys.TEXT));
            String strOptString2 = jSONObjectA2.optString(str);
            if (!d.d(strOptString2)) {
                textView2.setTextColor(Color.parseColor(strOptString2));
            }
        }
        JSONObject jSONObjectA3 = com.onetrust.otpublishers.headless.Internal.a.a(OTVendorListMode.GENERAL, jSONObject);
        String str2 = iA == 22 ? OTUXParamsKeys.OT_UX_BORDER_COLOR : "borderColorDark";
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectA3)) {
            Drawable drawable = imageView.getDrawable();
            String strOptString3 = jSONObjectA != null ? jSONObjectA.optString(str) : null;
            boolean zOptBoolean = jSONObjectA3.optBoolean("showClose");
            if (drawable != null && !d.d(strOptString3)) {
                drawable.setTint(Color.parseColor(strOptString3));
            }
            imageView.setVisibility(zOptBoolean ? 0 : 8);
            String str3 = iA == 22 ? "iconBackgroundColor" : "iconBackgroundColorDark";
            Drawable background = imageView2.getBackground();
            String strOptString4 = jSONObjectA3.optString(str3);
            boolean zOptBoolean2 = jSONObjectA3.optBoolean("showIcon");
            if (background != null && !d.d(strOptString4)) {
                background.setTint(Color.parseColor(strOptString4));
            }
            imageView2.setVisibility(zOptBoolean2 ? 0 : 8);
            String strOptString5 = jSONObjectA3.optString(iA == 22 ? OTUXParamsKeys.OT_UX_BACKGROUND_COLOR : "backgroundColorDark");
            String strOptString6 = jSONObjectA3.optString(str2);
            if (!d.d(strOptString5)) {
                cardView2.setBackgroundColor(Color.parseColor(strOptString5));
            }
            if (!d.d(strOptString6)) {
                cardView.setBackgroundColor(Color.parseColor(strOptString6));
            }
        }
        JSONObject jSONObjectA4 = com.onetrust.otpublishers.headless.Internal.a.a(FooterTypeAttributes.BUTTON, jSONObject);
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectA4) || !jSONObjectA4.optBoolean("show")) {
            return;
        }
        button.setVisibility(0);
        button.setText(jSONObjectA4.optString(MessagingConstants.ContentCard.UIKeys.TEXT));
        button.setTextColor(Color.parseColor(jSONObjectA4.optString(str)));
        if (jSONObjectA4.optBoolean("showAsLink")) {
            button.setBackgroundColor(Color.parseColor("#00000000"));
            button.setPaintFlags(button.getPaintFlags() | 8);
            return;
        }
        C0202c c0202c = new C0202c();
        String strOptString7 = jSONObjectA4.optString(str2);
        String strOptString8 = jSONObjectA4.optString(iA == 22 ? "color" : "colorDark");
        c0202c.d = strOptString7;
        c0202c.f = jSONObjectA4.optString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
        c0202c.e = AdobeNotificationTrackingHelper.ACTION_CLICKED;
        n.a(button.getContext(), button, c0202c, strOptString8, strOptString7);
    }
}
