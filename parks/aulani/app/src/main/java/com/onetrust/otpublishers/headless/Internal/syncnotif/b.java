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
import com.onetrust.otpublishers.headless.Internal.Helper.C0155e;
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
public final class b {
    public boolean a;

    public final Snackbar a(final FragmentActivity fragmentActivity, final OTConfiguration oTConfiguration, final OTPublishersHeadlessSDK oTPublishersHeadlessSDK, final c cVar) {
        try {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b().a(fragmentActivity);
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.a aVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.b();
            aVarB.a(fragmentActivity);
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
            View viewInflate = fragmentActivity.getLayoutInflater().inflate(com.onetrust.otpublishers.headless.R.layout.ot_tv_sync_notification, (ViewGroup) null);
            final ImageView imageView = (ImageView) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.ot_notif_progress_image);
            final TextView textView = (TextView) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.ot_notif_title);
            final TextView textView2 = (TextView) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.ot_notif_desc);
            final Button button = (Button) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.ot_notif_button);
            final ImageView imageView2 = (ImageView) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.ot_tv_notif_close);
            final CardView cardViewFindViewById = viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.ot_notif_secondary_layout);
            final CardView cardViewFindViewById2 = viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.ot_notif_main_layout);
            a(cardViewFindViewById2, cardViewFindViewById, textView, textView2, button, imageView2, imageView, cVar.a);
            a(cVar, imageView2);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.b$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f$0.a(snackbarMake, view2);
                }
            });
            try {
                button.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.b$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        b.a(oTPublishersHeadlessSDK, fragmentActivity, oTConfiguration, snackbarMake, view2);
                    }
                });
                final C0202c c0202c = aVarB.f.i;
                button.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.b$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view2, boolean z) {
                        b.a(button, c0202c, cVar, view2, z);
                    }
                });
                imageView2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.b$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view2, boolean z) {
                        b.a(imageView2, c0202c, cVar, view2, z);
                    }
                });
                view.setPadding(6, 6, 6, 6);
                view.addView(viewInflate, 0);
                snackbarMake.setDuration(cVar.d);
                viewInflate.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.b$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a(cVar, snackbarMake, cardViewFindViewById2, cardViewFindViewById, textView, textView2, button, imageView2, imageView);
                    }
                }, 1500L);
                return snackbarMake;
            } catch (Exception e) {
                e = e;
                OTLogger.a("SyncNotification", 6, e.toString());
                return 0;
            }
        } catch (Exception e2) {
            e = e2;
        }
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

    public static void a(Button button, C0202c c0202c, c cVar, View view, boolean z) {
        if (z) {
            OTLogger.a("SyncNotification", 3, "focus: " + z);
            button.getBackground().setTint(Color.parseColor(c0202c.i));
            button.setTextColor(Color.parseColor(c0202c.j));
        } else {
            C0155e.a("focus: ", z, 3, "SyncNotification");
            a(button, cVar.b, OTUXParamsKeys.OT_UX_TEXT_COLOR, OTUXParamsKeys.OT_UX_BORDER_COLOR);
        }
    }

    public static void a(ImageView imageView, C0202c c0202c, c cVar, View view, boolean z) {
        if (z) {
            imageView.getBackground().setTint(Color.parseColor(c0202c.i));
            imageView.getDrawable().setTint(Color.parseColor(c0202c.j));
        } else {
            a(cVar, imageView);
        }
    }

    public final void a(c cVar, Snackbar snackbar, CardView cardView, CardView cardView2, TextView textView, TextView textView2, Button button, ImageView imageView, ImageView imageView2) {
        if (cVar.e < 12) {
            snackbar.dismiss();
            return;
        }
        if (this.a) {
            snackbar.show();
        }
        a(cardView, cardView2, textView, textView2, button, imageView, imageView2, cVar.b);
        imageView2.setImageResource(com.onetrust.otpublishers.headless.R.drawable.ot_notif_tick);
        a(cVar, imageView);
    }

    public static void a(c cVar, ImageView imageView) {
        JSONObject jSONObjectA = com.onetrust.otpublishers.headless.Internal.a.a(FooterTypeAttributes.BUTTON, cVar.b);
        if (jSONObjectA != null) {
            String strOptString = jSONObjectA.optString("color");
            String strOptString2 = jSONObjectA.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            imageView.getBackground().setTint(Color.parseColor(strOptString));
            imageView.getDrawable().setTint(Color.parseColor(strOptString2));
        }
    }

    public static void a(CardView cardView, CardView cardView2, TextView textView, TextView textView2, Button button, ImageView imageView, ImageView imageView2, JSONObject jSONObject) {
        JSONObject jSONObjectA = com.onetrust.otpublishers.headless.Internal.a.a("title", jSONObject);
        if (jSONObjectA != null) {
            textView.setText(jSONObjectA.optString(MessagingConstants.ContentCard.UIKeys.TEXT));
            String strOptString = jSONObjectA.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            if (!d.d(strOptString)) {
                textView.setTextColor(Color.parseColor(strOptString));
            }
        }
        JSONObject jSONObjectA2 = com.onetrust.otpublishers.headless.Internal.a.a("description", jSONObject);
        if (jSONObjectA2 != null) {
            textView2.setText(jSONObjectA2.optString(MessagingConstants.ContentCard.UIKeys.TEXT));
            String strOptString2 = jSONObjectA2.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            if (!d.d(strOptString2)) {
                textView2.setTextColor(Color.parseColor(strOptString2));
            }
        }
        JSONObject jSONObjectA3 = com.onetrust.otpublishers.headless.Internal.a.a(OTVendorListMode.GENERAL, jSONObject);
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectA3)) {
            Drawable drawable = imageView.getDrawable();
            String strOptString3 = jSONObjectA != null ? jSONObjectA.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR) : null;
            boolean zOptBoolean = jSONObjectA3.optBoolean("showClose");
            if (drawable != null && !d.d(strOptString3)) {
                drawable.setTint(Color.parseColor(strOptString3));
            }
            imageView.setVisibility(zOptBoolean ? 0 : 8);
            Drawable background = imageView2.getBackground();
            String strOptString4 = jSONObjectA3.optString("iconBackgroundColor");
            boolean zOptBoolean2 = jSONObjectA3.optBoolean("showIcon");
            if (background != null && !d.d(strOptString4)) {
                background.setTint(Color.parseColor(strOptString4));
            }
            imageView2.setVisibility(zOptBoolean2 ? 0 : 8);
            String strOptString5 = jSONObjectA3.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            String strOptString6 = jSONObjectA3.optString(OTUXParamsKeys.OT_UX_BORDER_COLOR);
            if (!d.d(strOptString5)) {
                cardView2.setBackgroundColor(Color.parseColor(strOptString5));
            }
            if (!d.d(strOptString6)) {
                cardView.setBackgroundColor(Color.parseColor(strOptString6));
            }
        }
        a(button, jSONObject, OTUXParamsKeys.OT_UX_TEXT_COLOR, OTUXParamsKeys.OT_UX_BORDER_COLOR);
    }

    public static void a(Button button, JSONObject jSONObject, String str, String str2) {
        JSONObject jSONObjectA = com.onetrust.otpublishers.headless.Internal.a.a(FooterTypeAttributes.BUTTON, jSONObject);
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectA) || !jSONObjectA.optBoolean("show")) {
            return;
        }
        button.setVisibility(0);
        button.setText(jSONObjectA.optString(MessagingConstants.ContentCard.UIKeys.TEXT));
        button.setTextColor(Color.parseColor(jSONObjectA.optString(str)));
        if (jSONObjectA.optBoolean("showAsLink")) {
            button.setBackgroundColor(Color.parseColor("#00000000"));
            button.setPaintFlags(button.getPaintFlags() | 8);
            return;
        }
        C0202c c0202c = new C0202c();
        String strOptString = jSONObjectA.optString(str2);
        String strOptString2 = jSONObjectA.optString("color");
        c0202c.d = strOptString;
        c0202c.f = jSONObjectA.optString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
        c0202c.e = AdobeNotificationTrackingHelper.ACTION_CLICKED;
        n.a(button.getContext(), button, c0202c, strOptString2, strOptString);
    }
}
