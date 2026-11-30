package com.onetrust.otpublishers.headless.UI.Helper;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.util.DisplayMetrics;
import android.util.Size;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowMetrics;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Helper.c0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.s;
import com.onetrust.otpublishers.headless.UI.UIProperty.n;
import com.onetrust.otpublishers.headless.UI.fragment.b1;
import com.onetrust.otpublishers.headless.UI.fragment.e1;
import com.onetrust.otpublishers.headless.UI.fragment.s0;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.t;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.y2;
import java.util.Objects;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class m {

    public static class a implements Html.TagHandler {
        public String b;
        public boolean a = true;
        public int c = 1;

        @Override // android.text.Html.TagHandler
        public final void handleTag(boolean z, String str, Editable editable, XMLReader xMLReader) {
            if ("ul".equals(str)) {
                this.b = "UL";
            } else if ("ol".equals(str)) {
                this.b = "OL";
            }
            if ("li".equals(str)) {
                if ("UL".equals(this.b)) {
                    if (!this.a) {
                        this.a = true;
                        return;
                    } else {
                        editable.append("\n\t•");
                        this.a = false;
                        return;
                    }
                }
                if (!this.a) {
                    this.a = true;
                    return;
                }
                editable.append("\n\t").append((CharSequence) String.valueOf(this.c)).append(". ");
                this.a = false;
                this.c++;
            }
        }
    }

    public static void A(r rVar) {
        if (com.onetrust.otpublishers.headless.Internal.d.l(rVar, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            try {
                e1 e1VarO0 = rVar.getSupportFragmentManager().o0(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
                if (e1VarO0 != null) {
                    e1VarO0.a();
                } else {
                    OTLogger.a("UIUtils", 4, "OTPcFragment not attached to the activity, refreshUI call failed.");
                }
                b1 b1VarO0 = rVar.getSupportFragmentManager().o0(OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
                if (b1VarO0 != null) {
                    b1VarO0.a();
                } else {
                    OTLogger.a("UIUtils", 4, "OTPCDetailsFragment not attached to the activity, refreshUI call failed.");
                }
            } catch (Exception e) {
                c0.a(e, new StringBuilder("Exception on refreshing the OT UI. Error: "), 6, "UIUtils");
            }
        }
    }

    public static boolean B(JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject.has("IabIllustrations")) {
            try {
                jSONArray = jSONObject.getJSONArray("IabIllustrations");
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("Error on getting iab illustration array. Error = "), 6, "UIUtils");
                jSONArray = null;
            }
        } else {
            jSONArray = null;
        }
        return jSONArray != null && jSONArray.length() > 0;
    }

    public static int a(Context context, OTConfiguration oTConfiguration) {
        if (oTConfiguration == null || com.onetrust.otpublishers.headless.Internal.d.v(oTConfiguration.getDarkModeThemeValue())) {
            return 32 == (context.getResources().getConfiguration().uiMode & 48) ? 11 : 22;
        }
        return com.onetrust.otpublishers.headless.Internal.b.b(oTConfiguration.getDarkModeThemeValue()) ? 11 : 22;
    }

    public static int b(Context context, boolean z) {
        if (Build.VERSION.SDK_INT < 30) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Objects.requireNonNull(context);
            ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            return z ? displayMetrics.heightPixels : displayMetrics.widthPixels;
        }
        Objects.requireNonNull(context);
        WindowMetrics currentWindowMetrics = ((Activity) context).getWindowManager().getCurrentWindowMetrics();
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
        int i = insetsIgnoringVisibility.right + insetsIgnoringVisibility.left;
        int i2 = insetsIgnoringVisibility.top + insetsIgnoringVisibility.bottom;
        Rect bounds = currentWindowMetrics.getBounds();
        Size size = new Size(bounds.width() - i, bounds.height() - i2);
        return z ? size.getHeight() : size.getWidth();
    }

    public static int c(boolean z) {
        return z ? 0 : 8;
    }

    public static View d(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        return com.onetrust.otpublishers.headless.Internal.d.E(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, nh0.g.d)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
    }

    public static String e(long j, JSONObject jSONObject) {
        String str;
        if (j <= 0) {
            return "0 " + jSONObject.optString("PCenterVendorListLifespanDays");
        }
        int i = (int) (j / 2629746);
        int i2 = ((int) (j % 2629746)) / 86400;
        String str2 = "";
        if (i == 0) {
            str = "";
        } else if (i != 1) {
            str = i + " " + jSONObject.optString("PCenterVendorListLifespanMonths");
        } else {
            str = i + " " + jSONObject.optString("PCenterVendorListLifespanMonth");
        }
        if (i2 == 0) {
            boolean z = i == 0;
            String str3 = "0 " + jSONObject.optString("PCenterVendorListLifespanDays");
            if (z) {
                str2 = str3;
            }
        } else if (i2 != 1) {
            if (30 != i2) {
                str2 = i2 + " " + jSONObject.optString("PCenterVendorListLifespanDays");
            }
            if (30 == i2) {
                int i3 = i + 1;
                str = i3 + " " + (i3 == 1 ? jSONObject.optString("PCenterVendorListLifespanMonth") : jSONObject.optString("PCenterVendorListLifespanMonths"));
            }
        } else {
            str2 = i2 + " " + jSONObject.optString("PCenterVendorListLifespanDay");
        }
        return str + " " + str2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:39:0x009f  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    public static String f(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str, boolean z) throws JSONException {
        String strOptString;
        String strOptString2;
        JSONObject legacyPreferenceCenterData = new OTPublishersHeadlessSDK(context).getLegacyPreferenceCenterData();
        if (com.onetrust.otpublishers.headless.Internal.d.x(str)) {
            if (z && jSONObject2.optString("Type").contains("IAB")) {
                if (legacyPreferenceCenterData != null) {
                    break;
                }
                strOptString = jSONObject2.optString("CustomGroupId");
                if (strOptString.startsWith("IFEV2")) {
                    strOptString2 = legacyPreferenceCenterData.optString("PCVendorsCountFeatureText");
                } else {
                    strOptString2 = legacyPreferenceCenterData.optString("PCVendorsCountFeatureText");
                }
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                    strOptString2 = legacyPreferenceCenterData.optString("PCVendorsCountText");
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                    break;
                }
                String strH = h(strOptString, jSONObject);
                if (com.onetrust.otpublishers.headless.Internal.d.v(strH)) {
                }
            }
            JSONArray jSONArray = new JSONArray();
            if (jSONObject2.has("SubGroups")) {
                jSONArray = jSONObject2.getJSONArray("SubGroups");
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.getJSONObject(i).optString("Type").contains("IAB")) {
                    if (legacyPreferenceCenterData != null) {
                        break;
                    }
                    strOptString = jSONObject2.optString("CustomGroupId");
                    if (strOptString.startsWith("IFEV2") || strOptString.startsWith("IFE2V2")) {
                        strOptString2 = legacyPreferenceCenterData.optString("PCVendorsCountFeatureText");
                    } else if (strOptString.startsWith("ISFV2") || strOptString.startsWith("ISF2V2")) {
                        strOptString2 = legacyPreferenceCenterData.optString("PCVendorsCountSpcFeatureText");
                    } else {
                        strOptString2 = (strOptString.startsWith("ISPV2") || strOptString.startsWith("ISP2V2")) ? legacyPreferenceCenterData.optString("PCVendorsCountSpcPurposeText") : "";
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                        strOptString2 = legacyPreferenceCenterData.optString("PCVendorsCountText");
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                        break;
                    }
                    String strH2 = h(strOptString, jSONObject);
                    return (!com.onetrust.otpublishers.headless.Internal.d.v(strH2) || Integer.parseInt(strH2) <= 0) ? "" : strOptString2.replace("[VENDOR_NUMBER]", strH2);
                }
            }
        }
        return "";
    }

    public static String g(String str) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            return "";
        }
        if (ComposeSessionReplayConstants.CSS.CENTER.equalsIgnoreCase(str)) {
            return String.valueOf(4);
        }
        if ("left".equalsIgnoreCase(str)) {
            return String.valueOf(2);
        }
        return ComposeSessionReplayConstants.CSS.RIGHT.equalsIgnoreCase(str) ? String.valueOf(3) : "";
    }

    public static String h(String str, JSONObject jSONObject) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(str) || !jSONObject.has(str)) {
            return "";
        }
        try {
            return jSONObject.getString(str);
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error on getting vendor count for category : "), 6, "UIUtils");
            return "";
        }
    }

    public static String i(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter("GroupNameMobile", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("groupNameMobile", "cmpKeyName");
        String strOptString = jSONObject.optString(com.onetrust.otpublishers.headless.cmp.h.a ? "groupNameMobile" : "GroupNameMobile");
        if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
            return strOptString;
        }
        Intrinsics.checkNotNullParameter("GroupName", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("groupName", "cmpKeyName");
        return jSONObject.optString(com.onetrust.otpublishers.headless.cmp.h.a ? "groupName" : "GroupName");
    }

    public static JSONArray j(JSONArray jSONArray) {
        boolean z;
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                StringBuilder sb = new StringBuilder();
                sb.append("Individual Purpose List: ");
                Intrinsics.checkNotNullParameter("Type", "nonCMPKeyName");
                Intrinsics.checkNotNullParameter(AnalyticsAttribute.TYPE_ATTRIBUTE, "cmpKeyName");
                sb.append(jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.h.a ? AnalyticsAttribute.TYPE_ATTRIBUTE : "Type"));
                sb.append("  ");
                Intrinsics.checkNotNullParameter("GroupName", "nonCMPKeyName");
                Intrinsics.checkNotNullParameter("groupName", "cmpKeyName");
                sb.append(jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.h.a ? "groupName" : "GroupName"));
                OTLogger.a("UIUtils", 3, sb.toString());
                Intrinsics.checkNotNullParameter("Type", "nonCMPKeyName");
                Intrinsics.checkNotNullParameter(AnalyticsAttribute.TYPE_ATTRIBUTE, "cmpKeyName");
                if (!jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.h.a ? AnalyticsAttribute.TYPE_ATTRIBUTE : "Type").contains("IAB2_STACK")) {
                    Intrinsics.checkNotNullParameter("Type", "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter(AnalyticsAttribute.TYPE_ATTRIBUTE, "cmpKeyName");
                    z = jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.h.a ? AnalyticsAttribute.TYPE_ATTRIBUTE : "Type").contains("IAB2V2_STACK");
                }
                x(jSONArray2, jSONObject, jSONObject2, z);
                w(jSONArray2, jSONObject2);
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("getPurposeList: "), 6, "UIUtils");
                return jSONArray2;
            }
        }
        return jSONArray2;
    }

    public static void k(Context context, Button button, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar, String str, String str2) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            OTLogger.a("UIUtils", 3, "Button set background color called with empty buttonBackGroundColor.");
            return;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.E(context)) {
            button.setBackgroundColor(Color.parseColor(str));
            return;
        }
        if (hVar == null) {
            if (button.getId() != nh0.d.g1) {
                button.setBackgroundColor(Color.parseColor(str));
                return;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setStroke(Integer.parseInt("3"), Color.parseColor(str2));
            gradientDrawable.setColor(Color.parseColor(str));
            gradientDrawable.setCornerRadius(Float.parseFloat("0"));
            button.setBackground(gradientDrawable);
            return;
        }
        String str3 = hVar.e;
        String str4 = hVar.f;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str3) && com.onetrust.otpublishers.headless.Internal.d.v(str4)) {
            if (button.getId() != nh0.d.g1) {
                button.setBackgroundColor(Color.parseColor(str));
                return;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setStroke(Integer.parseInt("3"), Color.parseColor(str2));
            gradientDrawable2.setColor(Color.parseColor(str));
            gradientDrawable2.setCornerRadius(Float.parseFloat("0"));
            button.setBackground(gradientDrawable2);
            return;
        }
        String str5 = hVar.e;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str5)) {
            str5 = "4";
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
            str2 = str;
        }
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(0);
        gradientDrawable3.setStroke(Integer.parseInt(str5), Color.parseColor(str2));
        gradientDrawable3.setColor(Color.parseColor(str));
        if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.f)) {
            gradientDrawable3.setCornerRadius(TypedValue.applyDimension(1, Integer.parseInt(hVar.f), context.getResources().getDisplayMetrics()));
        }
        button.setBackground(gradientDrawable3);
    }

    public static void l(Context context, TextView textView, String str) {
        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("copiedText", textView.getText().toString()));
        Toast.makeText(context, str, 0).show();
    }

    public static void m(Context context, SwitchCompat switchCompat, String str, String str2) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            switchCompat.getTrackDrawable().setTint(androidx.core.content.a.getColor(context, nh0.a.e));
        } else {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(str));
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
            switchCompat.getThumbDrawable().setTint(androidx.core.content.a.getColor(context, nh0.a.c));
        } else {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(str2));
        }
    }

    public static void n(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = 10;
        }
        view.setLayoutParams(layoutParams);
    }

    public static void o(View view, Context context) {
        Objects.requireNonNull(context);
        View decorView = ((Activity) context).getWindow().getDecorView();
        if ((decorView.getRootWindowInsets() != null ? decorView.getRootWindowInsets().getDisplayCutout() : null) != null) {
            OTLogger.a("UIUtils", 5, "Device is notch enabled");
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            layoutParams.setMargins(0, 0, 0, 50);
            view.setLayoutParams(layoutParams);
            return;
        }
        OTLogger.a("UIUtils", 5, "Device is not notch enabled");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams2.setMargins(0, 0, 0, 70);
        view.setLayoutParams(layoutParams2);
    }

    public static void p(Button button, n nVar, OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        String str = nVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            button.setTypeface(otTypeFaceMap);
            return;
        }
        int style = nVar.c;
        if (style == -1 && (typeface = button.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
            button.setTypeface(Typeface.create(button.getTypeface(), style));
        } else {
            button.setTypeface(Typeface.create(nVar.a, style));
        }
    }

    public static void q(ImageView imageView, String str) {
        imageView.getDrawable().setTint(Color.parseColor(str));
    }

    public static void r(TextView textView, n nVar, OTConfiguration oTConfiguration) {
        Typeface otTypeFaceMap;
        String str = nVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = n.a(textView, nVar.c);
        if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
            k.a(textView, iA);
        } else {
            textView.setTypeface(Typeface.create(nVar.a, iA));
        }
    }

    public static void s(TextView textView, String str) {
        if (com.onetrust.otpublishers.headless.Internal.Helper.j.e(textView.getContext())) {
            textView.setTextAlignment(5);
            return;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            return;
        }
        int i = Integer.parseInt(str);
        int i2 = 8388613;
        int i3 = 8388611;
        if (textView.getContext().getResources().getConfiguration().getLayoutDirection() != 1) {
            i3 = 8388613;
            i2 = 8388611;
        }
        if (i == 2) {
            textView.setGravity(3);
            return;
        }
        if (i == 3) {
            textView.setGravity(5);
            return;
        }
        if (i == 4) {
            textView.setGravity(1);
        } else if (i == 5) {
            textView.setGravity(i2);
        } else {
            if (i != 6) {
                return;
            }
            textView.setGravity(i3);
        }
    }

    public static void t(r rVar) {
        if (com.onetrust.otpublishers.headless.Internal.d.l(rVar, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG)) {
            Fragment fragmentO0 = rVar.getSupportFragmentManager().o0(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
            if (fragmentO0 instanceof s) {
                ((s) fragmentO0).dismiss();
            }
            if (fragmentO0 instanceof t) {
                ((t) fragmentO0).dismiss();
            }
        }
        if (com.onetrust.otpublishers.headless.Internal.d.l(rVar, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG)) {
            Fragment fragmentO1 = rVar.getSupportFragmentManager().o0(OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            if (fragmentO1 instanceof s0) {
                ((s0) fragmentO1).dismiss();
            }
            if (fragmentO1 instanceof y2) {
                ((y2) fragmentO1).dismiss();
            }
        }
    }

    public static void u(r rVar, com.google.android.material.bottomsheet.a aVar) {
        if (rVar != null && aVar == null) {
            OTLogger.a("UIUtils", 3, "setupFullHeight: null instance found, recreating bottomSheetDialog");
            SharedPreferences sharedPreferences = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                str = string;
            }
            aVar = str.equals(OTThemeConstants.OT_SDK_UI_THEME) ? new com.google.android.material.bottomsheet.a(rVar, nh0.g.c) : new com.google.android.material.bottomsheet.a(rVar);
        }
        FrameLayout frameLayout = (FrameLayout) aVar.findViewById(nh0.d.i1);
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorQ0 = BottomSheetBehavior.q0(frameLayout);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            int iB = b(rVar, true);
            if (layoutParams != null) {
                layoutParams.height = iB;
            }
            frameLayout.setLayoutParams(layoutParams);
            bottomSheetBehaviorQ0.Z0(3);
            bottomSheetBehaviorQ0.U0(b(rVar, true));
        }
    }

    public static void v(com.onetrust.otpublishers.headless.Internal.Event.b bVar, com.onetrust.otpublishers.headless.Internal.Event.a aVar) {
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
    public static void w(JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter("SubGroups", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("children", "cmpKeyName");
        if (jSONObject.has(com.onetrust.otpublishers.headless.cmp.h.a ? "children" : "SubGroups")) {
            JSONArray jSONArray2 = new JSONArray();
            Intrinsics.checkNotNullParameter("SubGroups", "nonCMPKeyName");
            Intrinsics.checkNotNullParameter("children", "cmpKeyName");
            JSONArray jSONArray3 = jSONObject.getJSONArray(com.onetrust.otpublishers.headless.cmp.h.a ? "children" : "SubGroups");
            int i = 0;
            while (true) {
                int length = jSONArray3.length();
                String str = AnalyticsAttribute.TYPE_ATTRIBUTE;
                if (i >= length) {
                    break;
                }
                JSONObject jSONObject2 = jSONArray3.getJSONObject(i);
                Intrinsics.checkNotNullParameter("Type", "nonCMPKeyName");
                Intrinsics.checkNotNullParameter(AnalyticsAttribute.TYPE_ATTRIBUTE, "cmpKeyName");
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    str = "Type";
                }
                if (!jSONObject2.getString(str).contains("COOKIE")) {
                    jSONArray2.put(jSONArray3.getJSONObject(i));
                }
                i++;
            }
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = jSONArray2.getJSONObject(i2);
                Intrinsics.checkNotNullParameter("Type", "nonCMPKeyName");
                Intrinsics.checkNotNullParameter(AnalyticsAttribute.TYPE_ATTRIBUTE, "cmpKeyName");
                if ("IAB2_STACK".equals(jSONObject4.getString(com.onetrust.otpublishers.headless.cmp.h.a ? AnalyticsAttribute.TYPE_ATTRIBUTE : "Type"))) {
                    z = true;
                } else {
                    Intrinsics.checkNotNullParameter("Type", "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter(AnalyticsAttribute.TYPE_ATTRIBUTE, "cmpKeyName");
                    if ("IAB2V2_STACK".equals(jSONObject4.getString(com.onetrust.otpublishers.headless.cmp.h.a ? AnalyticsAttribute.TYPE_ATTRIBUTE : "Type"))) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                x(jSONArray, jSONObject3, jSONObject4, z);
            }
        }
    }

    public static void x(JSONArray jSONArray, JSONObject jSONObject, JSONObject jSONObject2, boolean z) throws JSONException {
        if (z || jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.h.a.b("Type", AnalyticsAttribute.TYPE_ATTRIBUTE)).contains("COOKIE") || jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.h.a.b("Type", AnalyticsAttribute.TYPE_ATTRIBUTE)).contains("BRANCH")) {
            return;
        }
        jSONObject.put("CustomGroupId", jSONObject2.optString(com.onetrust.otpublishers.headless.cmp.h.a.b("CustomGroupId", "groupId"), ""));
        jSONObject.put("GroupName", jSONObject2.optString(com.onetrust.otpublishers.headless.cmp.h.a.b("GroupName", "groupName"), ""));
        jSONObject.put("Type", jSONObject2.optString(com.onetrust.otpublishers.headless.cmp.h.a.b("Type", AnalyticsAttribute.TYPE_ATTRIBUTE), ""));
        jSONArray.put(jSONObject);
    }

    public static void y(JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return;
        }
        if (z) {
            if (jSONObject.has("BannerMPButtonColor")) {
                return;
            }
            OTLogger.a("OneTrust", 6, "Downloaded data does not contain the required fields to render the UI. \nPlease publish the application to a version that matches the SDK version from the admin UI.");
        } else {
            if (jSONObject.has("IsIabEnabled") && jSONObject.has("PCGrpDescType") && jSONObject.has("BConsentText")) {
                return;
            }
            OTLogger.a("OneTrust", 6, "Downloaded data does not contain the required fields to render the UI. \nPlease publish the application to a version that matches the SDK version from the admin UI.");
        }
    }

    public static void z(Context context, TextView textView, String str) {
        if (str == null || com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            OTLogger.a("UIUtils", 3, "renderHtmlText called with 'null' text content.");
            return;
        }
        if (!Pattern.compile(".*\\<[^>]+>.*", 32).matcher(str).matches()) {
            textView.setText(str);
            return;
        }
        OTLogger.a("UIUtils", 3, "Rendering html content");
        Spanned spannedFromHtml = Html.fromHtml(str, 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
        for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannedFromHtml.length(), URLSpan.class)) {
            spannableStringBuilder.setSpan(new l(context, uRLSpan), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
            spannableStringBuilder.removeSpan(uRLSpan);
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
