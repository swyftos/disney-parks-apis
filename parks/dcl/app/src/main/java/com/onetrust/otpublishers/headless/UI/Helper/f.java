package com.onetrust.otpublishers.headless.UI.Helper;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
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
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.ContextCompat;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.R$color;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.UI.UIProperty.b0;
import com.onetrust.otpublishers.headless.UI.UIProperty.i;
import java.util.Objects;
import java.util.regex.Pattern;
import org.jivesoftware.smackx.xhtmlim.XHTMLText;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: classes6.dex */
public class f {

    public static class a implements Html.TagHandler {
        public String b;
        public boolean a = true;
        public int c = 1;

        @Override // android.text.Html.TagHandler
        public void handleTag(boolean z, String str, Editable editable, XMLReader xMLReader) {
            if (XHTMLText.UL.equals(str)) {
                this.b = "UL";
            } else if (XHTMLText.OL.equals(str)) {
                this.b = "OL";
            }
            if ("li".equals(str)) {
                if ("UL".equals(this.b)) {
                    if (this.a) {
                        editable.append("\n\t•");
                        this.a = false;
                        return;
                    }
                } else if (this.a) {
                    editable.append("\n\t").append((CharSequence) String.valueOf(this.c)).append(". ");
                    this.a = false;
                    this.c++;
                    return;
                }
                this.a = true;
            }
        }
    }

    public static String a(String str) {
        int i;
        if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            return "";
        }
        if ("center".equalsIgnoreCase(str)) {
            i = 4;
        } else if ("left".equalsIgnoreCase(str)) {
            i = 2;
        } else {
            if (!"right".equalsIgnoreCase(str)) {
                return "";
            }
            i = 3;
        }
        return String.valueOf(i);
    }

    public static String a(JSONObject jSONObject, String str) {
        if (com.onetrust.otpublishers.headless.Internal.b.c(str) || !jSONObject.has(str)) {
            return "";
        }
        try {
            return jSONObject.getString(str);
        } catch (JSONException e) {
            OTLogger.a(6, "UIUtils", "Error on getting vendor count for category : " + e.getMessage());
            return "";
        }
    }

    public static void a(View view, int i) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i;
        }
        view.setLayoutParams(layoutParams);
    }

    public static void a(Button button, String str, String str2, int i) {
        if (button.getId() != i) {
            button.setBackgroundColor(Color.parseColor(str));
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(Integer.parseInt("3"), Color.parseColor(str2));
        gradientDrawable.setColor(Color.parseColor(str));
        gradientDrawable.setCornerRadius(Float.parseFloat("0"));
        button.setBackground(gradientDrawable);
    }

    public static void a(ImageView imageView, String str) {
        imageView.getDrawable().setTint(Color.parseColor(str));
    }

    public static void a(JSONArray jSONArray, JSONObject jSONObject) {
        if (jSONObject.has("SubGroups")) {
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArray3 = jSONObject.getJSONArray("SubGroups");
            for (int i = 0; i < jSONArray3.length(); i++) {
                if (!jSONArray3.getJSONObject(i).getString("Type").contains("COOKIE")) {
                    jSONArray2.put(jSONArray3.getJSONObject(i));
                }
            }
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = jSONArray2.getJSONObject(i2);
                a(jSONArray, jSONObject2, jSONObject3, "IAB2_STACK".equals(jSONObject3.getString("Type")) || "IAB2V2_STACK".equals(jSONObject3.getString("Type")));
            }
        }
    }

    public static void a(JSONArray jSONArray, JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        if (z || jSONObject2.getString("Type").contains("COOKIE") || jSONObject2.getString("Type").contains("BRANCH")) {
            return;
        }
        jSONObject.put("CustomGroupId", jSONObject2.optString("CustomGroupId", ""));
        jSONObject.put("GroupName", jSONObject2.optString("GroupName", ""));
        jSONObject.put("Type", jSONObject2.optString("Type", ""));
        jSONArray.put(jSONObject);
    }

    public static boolean b(JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject.has("IabIllustrations")) {
            try {
                jSONArray = jSONObject.getJSONArray("IabIllustrations");
            } catch (JSONException e) {
                OTLogger.a(6, "UIUtils", "Error on getting iab illustration array. Error = " + e.getMessage());
                jSONArray = null;
            }
        } else {
            jSONArray = null;
        }
        return jSONArray != null && jSONArray.length() > 0;
    }

    public int a(Context context) {
        Objects.requireNonNull(context);
        WindowMetrics currentWindowMetrics = ((Activity) context).getWindowManager().getCurrentWindowMetrics();
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
        int i = insetsIgnoringVisibility.right + insetsIgnoringVisibility.left;
        int i2 = insetsIgnoringVisibility.top + insetsIgnoringVisibility.bottom;
        Rect bounds = currentWindowMetrics.getBounds();
        return new Size(bounds.width() - i, bounds.height() - i2).getHeight();
    }

    public View a(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        return new com.onetrust.otpublishers.headless.Internal.b().h(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
    }

    public String a(String str, JSONObject jSONObject, JSONObject jSONObject2, String str2, boolean z) {
        if (!com.onetrust.otpublishers.headless.Internal.b.d(str2) || str == null || com.onetrust.otpublishers.headless.Internal.b.c(str) || !a(jSONObject2, z)) {
            return "";
        }
        String strA = a(jSONObject, jSONObject2.optString("CustomGroupId"));
        return (com.onetrust.otpublishers.headless.Internal.b.c(strA) || Integer.parseInt(strA) <= 0) ? "" : str.replace("[VENDOR_NUMBER]", strA);
    }

    public String a(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("GroupNameMobile");
        return com.onetrust.otpublishers.headless.Internal.b.c(strOptString) ? jSONObject.optString("GroupName") : strOptString;
    }

    public void a(Context context, SwitchCompat switchCompat, String str, String str2) {
        Drawable trackDrawable;
        int color;
        Drawable thumbDrawable;
        int color2;
        if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            trackDrawable = switchCompat.getTrackDrawable();
            color = ContextCompat.getColor(context, R$color.light_greyOT);
        } else {
            trackDrawable = switchCompat.getTrackDrawable();
            color = Color.parseColor(str);
        }
        trackDrawable.setTint(color);
        if (com.onetrust.otpublishers.headless.Internal.b.c(str2)) {
            thumbDrawable = switchCompat.getThumbDrawable();
            color2 = ContextCompat.getColor(context, R$color.contentTextColorOT);
        } else {
            thumbDrawable = switchCompat.getThumbDrawable();
            color2 = Color.parseColor(str2);
        }
        thumbDrawable.setTint(color2);
    }

    public String a(b0 b0Var, String str) {
        return !com.onetrust.otpublishers.headless.Internal.b.c(b0Var.c) ? b0Var.c : str;
    }

    public static boolean b(JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return false;
        }
        if (z) {
            if (!jSONObject.has("BannerMPButtonColor")) {
                OTLogger.a(6, "OneTrust", "Downloaded data does not contain the required fields to render the UI. \nPlease publish the application to a version that matches the SDK version from the admin UI.");
                return true;
            }
        } else if (!jSONObject.has("IsIabEnabled") || !jSONObject.has("PCGrpDescType") || !jSONObject.has("BConsentText")) {
            OTLogger.a(6, "OneTrust", "Downloaded data does not contain the required fields to render the UI. \nPlease publish the application to a version that matches the SDK version from the admin UI.");
            return true;
        }
        return false;
    }

    public JSONArray a(JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                OTLogger.a(3, "UIUtils", "Individual Purpose List: " + jSONObject2.getString("Type") + "  " + jSONObject2.getString("GroupName"));
                a(jSONArray2, jSONObject, jSONObject2, jSONObject2.getString("Type").contains("IAB2_STACK") || jSONObject2.getString("Type").contains("IAB2V2_STACK"));
                a(jSONArray2, jSONObject2);
            } catch (JSONException e) {
                OTLogger.a(6, "UIUtils", "getPurposeList: " + e.getMessage());
                return jSONArray2;
            }
        }
        return jSONArray2;
    }

    public String a(long j, JSONObject jSONObject) {
        String string;
        StringBuilder sb;
        String strOptString;
        if (j <= 0) {
            return "0 " + jSONObject.optString("PCenterVendorListLifespanDays");
        }
        int i = (int) (j / 2629746);
        int i2 = ((int) (j % 2629746)) / 86400;
        String str = "";
        if (i != 0) {
            if (i != 1) {
                sb = new StringBuilder();
                sb.append(i);
                sb.append(" ");
                strOptString = jSONObject.optString("PCenterVendorListLifespanMonths");
            } else {
                sb = new StringBuilder();
                sb.append(i);
                sb.append(" ");
                strOptString = jSONObject.optString("PCenterVendorListLifespanMonth");
            }
            sb.append(strOptString);
            string = sb.toString();
        } else {
            string = "";
        }
        if (i2 == 0) {
            boolean z = i == 0;
            String str2 = "0 " + jSONObject.optString("PCenterVendorListLifespanDays");
            if (z) {
                str = str2;
            }
        } else if (i2 != 1) {
            if (30 != i2) {
                str = i2 + " " + jSONObject.optString("PCenterVendorListLifespanDays");
            }
            if (30 == i2) {
                int i3 = i + 1;
                string = i3 + " " + (i3 == 1 ? jSONObject.optString("PCenterVendorListLifespanMonth") : jSONObject.optString("PCenterVendorListLifespanMonths"));
            }
        } else {
            str = i2 + " " + jSONObject.optString("PCenterVendorListLifespanDay");
        }
        return string + " " + str;
    }

    public static int a(Context context, OTConfiguration oTConfiguration) {
        if (oTConfiguration == null || com.onetrust.otpublishers.headless.Internal.b.c(oTConfiguration.getDarkModeThemeValue())) {
            return 32 == (context.getResources().getConfiguration().uiMode & 48) ? 11 : 22;
        }
        return u.a(oTConfiguration.getDarkModeThemeValue(), false) ? 11 : 22;
    }

    public void a(View view, Context context) {
        Objects.requireNonNull(context);
        View decorView = ((Activity) context).getWindow().getDecorView();
        if ((decorView.getRootWindowInsets() != null ? decorView.getRootWindowInsets().getDisplayCutout() : null) != null) {
            OTLogger.a(5, "UIUtils", "Device is notch enabled");
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            layoutParams.setMargins(0, 0, 0, 50);
            view.setLayoutParams(layoutParams);
            return;
        }
        OTLogger.a(5, "UIUtils", "Device is not notch enabled");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams2.setMargins(0, 0, 0, 70);
        view.setLayoutParams(layoutParams2);
    }

    public final boolean a(JSONObject jSONObject, boolean z) {
        if (z && jSONObject.optString("Type").contains("IAB")) {
            return true;
        }
        JSONArray jSONArray = new JSONArray();
        if (jSONObject.has("SubGroups")) {
            jSONArray = jSONObject.getJSONArray("SubGroups");
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            if (jSONArray.getJSONObject(i).optString("Type").contains("IAB")) {
                return true;
            }
        }
        return false;
    }

    public void a(Context context, TextView textView, String str) {
        if (str != null && !com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            if (!Pattern.compile(".*\\<[^>]+>.*", 32).matcher(str).matches()) {
                textView.setText(str);
                return;
            }
            OTLogger.a(3, "UIUtils", "Rendering html content");
            Spanned spannedFromHtml = Html.fromHtml(str, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
            for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannedFromHtml.length(), URLSpan.class)) {
                spannableStringBuilder.setSpan(new e(this, context, uRLSpan), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
                spannableStringBuilder.removeSpan(uRLSpan);
            }
            textView.setText(spannableStringBuilder);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            return;
        }
        OTLogger.a(3, "UIUtils", "renderHtmlText called with 'null' text content.");
    }

    public static void a(Context context, Button button, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, String str, String str2) {
        if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            OTLogger.a(3, "UIUtils", "Button set background color called with empty buttonBackGroundColor.");
            return;
        }
        if (new com.onetrust.otpublishers.headless.Internal.b().h(context)) {
            button.setBackgroundColor(Color.parseColor(str));
            return;
        }
        if (cVar != null) {
            String str3 = cVar.e;
            String str4 = cVar.f;
            if (!com.onetrust.otpublishers.headless.Internal.b.c(str3) || !com.onetrust.otpublishers.headless.Internal.b.c(str4)) {
                String str5 = cVar.e;
                if (com.onetrust.otpublishers.headless.Internal.b.c(str5)) {
                    str5 = "4";
                }
                if (com.onetrust.otpublishers.headless.Internal.b.c(str2)) {
                    str2 = str;
                }
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setStroke(Integer.parseInt(str5), Color.parseColor(str2));
                gradientDrawable.setColor(Color.parseColor(str));
                if (!com.onetrust.otpublishers.headless.Internal.b.c(cVar.f)) {
                    gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, Integer.parseInt(cVar.f), context.getResources().getDisplayMetrics()));
                }
                button.setBackground(gradientDrawable);
                return;
            }
        }
        a(button, str, str2, R$id.cookies_setting_button);
    }

    public void a(Button button, i iVar, OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        String str = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            button.setTypeface(otTypeFaceMap);
            return;
        }
        int style = iVar.c;
        if (style == -1 && (typeface = button.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        button.setTypeface(!com.onetrust.otpublishers.headless.Internal.b.c(iVar.a) ? Typeface.create(iVar.a, style) : Typeface.create(button.getTypeface(), style));
    }

    public void a(TextView textView, i iVar, OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        String str = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int style = iVar.c;
        if (style == -1 && (typeface = textView.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        textView.setTypeface(!com.onetrust.otpublishers.headless.Internal.b.c(iVar.a) ? Typeface.create(iVar.a, style) : Typeface.create(textView.getTypeface(), style));
    }

    public static void a(TextView textView, int i) {
        if ((textView.getContext().getApplicationInfo().flags & 4194304) == 0) {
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
                return;
            } else if (i == 5) {
                textView.setGravity(i2);
                return;
            } else {
                if (i != 6) {
                    return;
                }
                textView.setGravity(i3);
                return;
            }
        }
        textView.setTextAlignment(i);
    }

    public void a(Context context, BottomSheetDialog bottomSheetDialog) {
        if (context != null && bottomSheetDialog == null) {
            OTLogger.a(3, "UIUtils", "setupFullHeight: null instance found, recreating bottomSheetDialog");
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                str = string;
            }
            bottomSheetDialog = str.equals(OTThemeConstants.OT_SDK_UI_THEME) ? new BottomSheetDialog(context, R$style.OTSDKTheme) : new BottomSheetDialog(context);
        }
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(R$id.design_bottom_sheet);
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            int iA = a(context);
            if (layoutParams != null) {
                layoutParams.height = iA;
            }
            frameLayout.setLayoutParams(layoutParams);
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setPeekHeight(a(context));
        }
    }

    public void a(com.onetrust.otpublishers.headless.Internal.Event.b bVar, com.onetrust.otpublishers.headless.Internal.Event.a aVar) {
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }
}
