package com.onetrust.otpublishers.headless.cmp.ui.helper;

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
import android.widget.Toast;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.R$color;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.B;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.ViewOnFocusChangeListenerC0134l;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import java.util.Objects;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class l {
    public static int a(boolean z) {
        return z ? 0 : 8;
    }

    public static void b(Context context, TextView textView, String str) {
        if (str == null || com.onetrust.otpublishers.headless.Internal.d.a(str)) {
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
            spannableStringBuilder.setSpan(new k(context, uRLSpan), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
            spannableStringBuilder.removeSpan(uRLSpan);
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void a(Button button, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar, OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        String str = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            button.setTypeface(otTypeFaceMap);
            return;
        }
        int style = iVar.c;
        if (style == -1 && (typeface = button.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        if (com.onetrust.otpublishers.headless.Internal.d.a(iVar.a)) {
            button.setTypeface(Typeface.create(button.getTypeface(), style));
        } else {
            button.setTypeface(Typeface.create(iVar.a, style));
        }
    }

    public static void a(TextView textView, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar, OTConfiguration oTConfiguration) {
        Typeface otTypeFaceMap;
        String str = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i.a(textView, iVar.c);
        if (!com.onetrust.otpublishers.headless.Internal.d.a(iVar.a)) {
            textView.setTypeface(Typeface.create(iVar.a, iA));
        } else {
            textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
        }
    }

    public static void b(FragmentActivity fragmentActivity) {
        if (com.onetrust.otpublishers.headless.Internal.d.a(fragmentActivity, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            try {
                if (fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG) == null) {
                    OTLogger.a("UIUtils", 4, "OTPcFragment not attached to the activity, refreshUI call failed.");
                }
                if (fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG) != null) {
                    return;
                }
                OTLogger.a("UIUtils", 4, "OTPCDetailsFragment not attached to the activity, refreshUI call failed.");
            } catch (Exception e) {
                com.onetrust.otpublishers.headless.Internal.Helper.e.a(e, new StringBuilder("Exception on refreshing the OT UI. Error: "), 6, "UIUtils");
            }
        }
    }

    public static void a(ImageView imageView, String str) {
        imageView.getDrawable().setTint(Color.parseColor(str));
    }

    public static JSONArray a(JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                OTLogger.a("UIUtils", 3, "Individual Purpose List: " + jSONObject2.getString(AnalyticsAttribute.TYPE_ATTRIBUTE) + "  " + jSONObject2.getString("groupName"));
                a(jSONArray2, jSONObject, jSONObject2, jSONObject2.getString(AnalyticsAttribute.TYPE_ATTRIBUTE).contains("IAB2_STACK") || jSONObject2.getString(AnalyticsAttribute.TYPE_ATTRIBUTE).contains("IAB2V2_STACK"));
                a(jSONArray2, jSONObject2);
            } catch (JSONException e) {
                com.onetrust.otpublishers.headless.Internal.Helper.f.a(e, new StringBuilder("getPurposeList: "), 6, "UIUtils");
                return jSONArray2;
            }
        }
        return jSONArray2;
    }

    public static void a(JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("children")) {
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArray3 = jSONObject.getJSONArray("children");
            for (int i = 0; i < jSONArray3.length(); i++) {
                if (!jSONArray3.getJSONObject(i).getString(AnalyticsAttribute.TYPE_ATTRIBUTE).contains("COOKIE")) {
                    jSONArray2.put(jSONArray3.getJSONObject(i));
                }
            }
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = jSONArray2.getJSONObject(i2);
                a(jSONArray, jSONObject2, jSONObject3, "IAB2_STACK".equals(jSONObject3.getString(AnalyticsAttribute.TYPE_ATTRIBUTE)) || "IAB2V2_STACK".equals(jSONObject3.getString(AnalyticsAttribute.TYPE_ATTRIBUTE)));
            }
        }
    }

    public static void a(JSONArray jSONArray, JSONObject jSONObject, JSONObject jSONObject2, boolean z) throws JSONException {
        if (z || jSONObject2.getString(AnalyticsAttribute.TYPE_ATTRIBUTE).contains("COOKIE") || jSONObject2.getString(AnalyticsAttribute.TYPE_ATTRIBUTE).contains("BRANCH")) {
            return;
        }
        jSONObject.put("CustomGroupId", jSONObject2.optString("groupId", ""));
        jSONObject.put("GroupName", jSONObject2.optString("groupName", ""));
        jSONObject.put("Type", jSONObject2.optString(AnalyticsAttribute.TYPE_ATTRIBUTE, ""));
        jSONArray.put(jSONObject);
    }

    public static View a(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        if (com.onetrust.otpublishers.headless.Internal.d.c(context)) {
            return layoutInflater.cloneInContext(new ContextThemeWrapper(context, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false);
        }
        return layoutInflater.inflate(i, viewGroup, false);
    }

    public static void a(FragmentActivity fragmentActivity) {
        if (com.onetrust.otpublishers.headless.Internal.d.a(fragmentActivity, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG)) {
            B bFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
            if (bFindFragmentByTag instanceof B) {
                bFindFragmentByTag.dismiss();
            }
        }
        if (com.onetrust.otpublishers.headless.Internal.d.a(fragmentActivity, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG)) {
            ViewOnFocusChangeListenerC0134l viewOnFocusChangeListenerC0134lFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            if (viewOnFocusChangeListenerC0134lFindFragmentByTag instanceof ViewOnFocusChangeListenerC0134l) {
                viewOnFocusChangeListenerC0134lFindFragmentByTag.dismiss();
            }
        }
    }

    public static void a(View view, Context context) {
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

    public static void a(Context context, Button button, C0150c c0150c, String str, String str2) {
        if (com.onetrust.otpublishers.headless.Internal.d.a(str)) {
            OTLogger.a("UIUtils", 3, "Button set background color called with empty buttonBackGroundColor.");
            return;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.c(context)) {
            button.setBackgroundColor(Color.parseColor(str));
            return;
        }
        if (c0150c != null) {
            String str3 = c0150c.e;
            String str4 = c0150c.f;
            if (com.onetrust.otpublishers.headless.Internal.d.a(str3) && com.onetrust.otpublishers.headless.Internal.d.a(str4)) {
                if (button.getId() == R$id.cookies_setting_button) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setStroke(Integer.parseInt("3"), Color.parseColor(str2));
                    gradientDrawable.setColor(Color.parseColor(str));
                    gradientDrawable.setCornerRadius(Float.parseFloat("0"));
                    button.setBackground(gradientDrawable);
                    return;
                }
                button.setBackgroundColor(Color.parseColor(str));
                return;
            }
            String str5 = c0150c.e;
            if (com.onetrust.otpublishers.headless.Internal.d.a(str5)) {
                str5 = "4";
            }
            if (com.onetrust.otpublishers.headless.Internal.d.a(str2)) {
                str2 = str;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setStroke(Integer.parseInt(str5), Color.parseColor(str2));
            gradientDrawable2.setColor(Color.parseColor(str));
            if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.f)) {
                gradientDrawable2.setCornerRadius(TypedValue.applyDimension(1, Integer.parseInt(c0150c.f), context.getResources().getDisplayMetrics()));
            }
            button.setBackground(gradientDrawable2);
            return;
        }
        if (button.getId() == R$id.cookies_setting_button) {
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setShape(0);
            gradientDrawable3.setStroke(Integer.parseInt("3"), Color.parseColor(str2));
            gradientDrawable3.setColor(Color.parseColor(str));
            gradientDrawable3.setCornerRadius(Float.parseFloat("0"));
            button.setBackground(gradientDrawable3);
            return;
        }
        button.setBackgroundColor(Color.parseColor(str));
    }

    public static String a(String str) {
        if (com.onetrust.otpublishers.headless.Internal.d.a(str)) {
            return "";
        }
        if ("center".equalsIgnoreCase(str)) {
            return String.valueOf(4);
        }
        if ("left".equalsIgnoreCase(str)) {
            return String.valueOf(2);
        }
        return "right".equalsIgnoreCase(str) ? String.valueOf(3) : "";
    }

    public static void a(com.onetrust.otpublishers.headless.Internal.Event.b bVar, com.onetrust.otpublishers.headless.Internal.Event.a aVar) {
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public static int a(Context context, boolean z) {
        Objects.requireNonNull(context);
        WindowMetrics currentWindowMetrics = ((Activity) context).getWindowManager().getCurrentWindowMetrics();
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout() | WindowInsets.Type.statusBars());
        int i = insetsIgnoringVisibility.right + insetsIgnoringVisibility.left;
        int i2 = insetsIgnoringVisibility.top + insetsIgnoringVisibility.bottom;
        Rect bounds = currentWindowMetrics.getBounds();
        Size size = new Size(bounds.width() - i, bounds.height() - i2);
        if (z) {
            return size.getHeight();
        }
        return size.getWidth();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.app.Dialog] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    public static void a(FragmentActivity fragmentActivity, BottomSheetDialog bottomSheetDialog) {
        ?? bottomSheetDialog2 = bottomSheetDialog;
        bottomSheetDialog2 = bottomSheetDialog;
        if (fragmentActivity != null && bottomSheetDialog == null) {
            OTLogger.a("UIUtils", 3, "setupFullHeight: null instance found, recreating bottomSheetDialog");
            SharedPreferences sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (!com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                str = string;
            }
            if (str.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                bottomSheetDialog2 = new BottomSheetDialog(fragmentActivity, R$style.OTSDKTheme);
            } else {
                bottomSheetDialog2 = new BottomSheetDialog(fragmentActivity);
            }
        }
        if (bottomSheetDialog2.getWindow() != null) {
            bottomSheetDialog2.getWindow().setDecorFitsSystemWindows(false);
        }
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog2.findViewById(R$id.design_bottom_sheet);
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            int iA = a((Context) fragmentActivity, true);
            if (layoutParams != null) {
                layoutParams.height = iA;
            }
            frameLayout.setLayoutParams(layoutParams);
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setPeekHeight(a((Context) fragmentActivity, true));
            a(frameLayout);
        }
    }

    public static void a(FrameLayout frameLayout) {
        frameLayout.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.helper.l$$ExternalSyntheticLambda0
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return l.a(view, windowInsets);
            }
        });
        frameLayout.requestApplyInsets();
    }

    public static /* synthetic */ WindowInsets a(View view, WindowInsets windowInsets) {
        Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
        view.setPadding(insets.left, insets.top, insets.right, 0);
        return windowInsets;
    }

    public static int a(Context context, OTConfiguration oTConfiguration) {
        if (oTConfiguration == null || com.onetrust.otpublishers.headless.Internal.d.a(oTConfiguration.getDarkModeThemeValue())) {
            return 32 == (context.getResources().getConfiguration().uiMode & 48) ? 11 : 22;
        }
        return com.onetrust.otpublishers.headless.Internal.b.b(oTConfiguration.getDarkModeThemeValue()) ? 11 : 22;
    }

    public static void a(Context context, SwitchCompat switchCompat, String str, String str2) {
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str)) {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(str));
        } else {
            switchCompat.getTrackDrawable().setTint(ContextCompat.getColor(context, R$color.light_greyOT));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str2)) {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(str2));
        } else {
            switchCompat.getThumbDrawable().setTint(ContextCompat.getColor(context, R$color.contentTextColorOT));
        }
    }

    public static void a(Context context, TextView textView, String str) {
        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("copiedText", textView.getText().toString()));
        Toast.makeText(context, str, 0).show();
    }

    public static void a(TextView textView, String str) {
        if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(textView.getContext())) {
            textView.setTextAlignment(5);
            return;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.a(str)) {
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

    public static void a(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = 10;
        }
        view.setLayoutParams(layoutParams);
    }
}
