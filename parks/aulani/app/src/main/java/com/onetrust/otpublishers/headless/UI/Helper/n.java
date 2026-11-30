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
import android.widget.Toast;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.A;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.UI.fragment.ViewOnClickListenerC0211g;
import com.onetrust.otpublishers.headless.UI.fragment.ViewOnClickListenerC0212h;
import com.onetrust.otpublishers.headless.UI.fragment.ViewOnClickListenerC0213i;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.I;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.ViewOnFocusChangeListenerC0235l;
import java.util.Objects;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class n {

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

    public static int a(boolean z) {
        return z ? 0 : 8;
    }

    public static void b(Context context, TextView textView, String str) {
        if (str == null || com.onetrust.otpublishers.headless.Internal.d.d(str)) {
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
            spannableStringBuilder.setSpan(new m(context, uRLSpan), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
            spannableStringBuilder.removeSpan(uRLSpan);
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void a(Button button, com.onetrust.otpublishers.headless.UI.UIProperty.i iVar, OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        String str = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            button.setTypeface(otTypeFaceMap);
            return;
        }
        int style = iVar.c;
        if (style == -1 && (typeface = button.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
            button.setTypeface(Typeface.create(button.getTypeface(), style));
        } else {
            button.setTypeface(Typeface.create(iVar.a, style));
        }
    }

    public static void a(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.i iVar, OTConfiguration oTConfiguration) {
        Typeface otTypeFaceMap;
        String str = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar.c);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
            textView.setTypeface(Typeface.create(iVar.a, iA));
        } else {
            l.a(textView, iA);
        }
    }

    public static boolean b(JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject.has("IabIllustrations")) {
            try {
                jSONArray = jSONObject.getJSONArray("IabIllustrations");
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error on getting iab illustration array. Error = "), 6, "UIUtils");
                jSONArray = null;
            }
        } else {
            jSONArray = null;
        }
        return jSONArray != null && jSONArray.length() > 0;
    }

    public static void b(FragmentActivity fragmentActivity) {
        if (com.onetrust.otpublishers.headless.Internal.d.a(fragmentActivity, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            try {
                ViewOnClickListenerC0213i viewOnClickListenerC0213iFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
                if (viewOnClickListenerC0213iFindFragmentByTag != null) {
                    viewOnClickListenerC0213iFindFragmentByTag.a();
                } else {
                    OTLogger.a("UIUtils", 4, "OTPcFragment not attached to the activity, refreshUI call failed.");
                }
                ViewOnClickListenerC0212h viewOnClickListenerC0212hFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
                if (viewOnClickListenerC0212hFindFragmentByTag != null) {
                    viewOnClickListenerC0212hFindFragmentByTag.a();
                } else {
                    OTLogger.a("UIUtils", 4, "OTPCDetailsFragment not attached to the activity, refreshUI call failed.");
                }
            } catch (Exception e) {
                C0160j.a(e, new StringBuilder("Exception on refreshing the OT UI. Error: "), 6, "UIUtils");
            }
        }
    }

    public static void a(ImageView imageView, String str) {
        imageView.getDrawable().setTint(Color.parseColor(str));
    }

    public static JSONArray a(JSONArray jSONArray) {
        boolean z;
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                StringBuilder sbAppend = new StringBuilder().append("Individual Purpose List: ");
                Intrinsics.checkNotNullParameter("Type", "nonCMPKeyName");
                Intrinsics.checkNotNullParameter("type", "cmpKeyName");
                StringBuilder sbAppend2 = sbAppend.append(jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.g.a ? "type" : "Type")).append("  ");
                Intrinsics.checkNotNullParameter("GroupName", "nonCMPKeyName");
                Intrinsics.checkNotNullParameter("groupName", "cmpKeyName");
                OTLogger.a("UIUtils", 3, sbAppend2.append(jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.g.a ? "groupName" : "GroupName")).toString());
                Intrinsics.checkNotNullParameter("Type", "nonCMPKeyName");
                Intrinsics.checkNotNullParameter("type", "cmpKeyName");
                if (!jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.g.a ? "type" : "Type").contains("IAB2_STACK")) {
                    Intrinsics.checkNotNullParameter("Type", "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter("type", "cmpKeyName");
                    z = jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.g.a ? "type" : "Type").contains("IAB2V2_STACK");
                }
                a(jSONArray2, jSONObject, jSONObject2, z);
                a(jSONArray2, jSONObject2);
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("getPurposeList: "), 6, "UIUtils");
                return jSONArray2;
            }
        }
        return jSONArray2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    public static void a(JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter("SubGroups", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("children", "cmpKeyName");
        if (jSONObject.has(com.onetrust.otpublishers.headless.cmp.g.a ? "children" : "SubGroups")) {
            JSONArray jSONArray2 = new JSONArray();
            Intrinsics.checkNotNullParameter("SubGroups", "nonCMPKeyName");
            Intrinsics.checkNotNullParameter("children", "cmpKeyName");
            JSONArray jSONArray3 = jSONObject.getJSONArray(com.onetrust.otpublishers.headless.cmp.g.a ? "children" : "SubGroups");
            int i = 0;
            while (true) {
                if (i >= jSONArray3.length()) {
                    break;
                }
                JSONObject jSONObject2 = jSONArray3.getJSONObject(i);
                Intrinsics.checkNotNullParameter("Type", "nonCMPKeyName");
                Intrinsics.checkNotNullParameter("type", "cmpKeyName");
                if (!jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.g.a ? "type" : "Type").contains("COOKIE")) {
                    jSONArray2.put(jSONArray3.getJSONObject(i));
                }
                i++;
            }
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = jSONArray2.getJSONObject(i2);
                Intrinsics.checkNotNullParameter("Type", "nonCMPKeyName");
                Intrinsics.checkNotNullParameter("type", "cmpKeyName");
                if ("IAB2_STACK".equals(jSONObject4.getString(com.onetrust.otpublishers.headless.cmp.g.a ? "type" : "Type"))) {
                    z = true;
                } else {
                    Intrinsics.checkNotNullParameter("Type", "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter("type", "cmpKeyName");
                    if ("IAB2V2_STACK".equals(jSONObject4.getString(com.onetrust.otpublishers.headless.cmp.g.a ? "type" : "Type"))) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                a(jSONArray, jSONObject3, jSONObject4, z);
            }
        }
    }

    public static void a(JSONArray jSONArray, JSONObject jSONObject, JSONObject jSONObject2, boolean z) throws JSONException {
        if (z || jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.g.a.a("Type", "type")).contains("COOKIE") || jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.g.a.a("Type", "type")).contains("BRANCH")) {
            return;
        }
        jSONObject.put("CustomGroupId", jSONObject2.optString(com.onetrust.otpublishers.headless.cmp.g.a.a("CustomGroupId", "groupId"), ""));
        jSONObject.put("GroupName", jSONObject2.optString(com.onetrust.otpublishers.headless.cmp.g.a.a("GroupName", "groupName"), ""));
        jSONObject.put("Type", jSONObject2.optString(com.onetrust.otpublishers.headless.cmp.g.a.a("Type", "type"), ""));
        jSONArray.put(jSONObject);
    }

    public static View a(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        if (com.onetrust.otpublishers.headless.Internal.d.i(context)) {
            return layoutInflater.cloneInContext(new ContextThemeWrapper(context, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false);
        }
        return layoutInflater.inflate(i, viewGroup, false);
    }

    public static String a(long j, JSONObject jSONObject) {
        String str;
        String strOptString;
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
            str2 = 30 != i2 ? i2 + " " + jSONObject.optString("PCenterVendorListLifespanDays") : "";
            if (30 == i2) {
                int i3 = i + 1;
                if (i3 == 1) {
                    strOptString = jSONObject.optString("PCenterVendorListLifespanMonth");
                } else {
                    strOptString = jSONObject.optString("PCenterVendorListLifespanMonths");
                }
                str = i3 + " " + strOptString;
            }
        } else {
            str2 = i2 + " " + jSONObject.optString("PCenterVendorListLifespanDay");
        }
        return str + " " + str2;
    }

    public static void a(FragmentActivity fragmentActivity) {
        if (com.onetrust.otpublishers.headless.Internal.d.a(fragmentActivity, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG)) {
            Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
            if (fragmentFindFragmentByTag instanceof A) {
                ((A) fragmentFindFragmentByTag).dismiss();
            }
            if (fragmentFindFragmentByTag instanceof I) {
                ((I) fragmentFindFragmentByTag).dismiss();
            }
        }
        if (com.onetrust.otpublishers.headless.Internal.d.a(fragmentActivity, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG)) {
            Fragment fragmentFindFragmentByTag2 = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            if (fragmentFindFragmentByTag2 instanceof ViewOnClickListenerC0211g) {
                ((ViewOnClickListenerC0211g) fragmentFindFragmentByTag2).dismiss();
            }
            if (fragmentFindFragmentByTag2 instanceof ViewOnFocusChangeListenerC0235l) {
                ((ViewOnFocusChangeListenerC0235l) fragmentFindFragmentByTag2).dismiss();
            }
        }
    }

    public static void a(View view, Context context) {
        View decorView = ((Activity) Objects.requireNonNull(context)).getWindow().getDecorView();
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

    public static void a(Context context, Button button, C0202c c0202c, String str, String str2) {
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            OTLogger.a("UIUtils", 3, "Button set background color called with empty buttonBackGroundColor.");
            return;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.i(context)) {
            button.setBackgroundColor(Color.parseColor(str));
            return;
        }
        if (c0202c != null) {
            String str3 = c0202c.e;
            String str4 = c0202c.f;
            if (com.onetrust.otpublishers.headless.Internal.d.d(str3) && com.onetrust.otpublishers.headless.Internal.d.d(str4)) {
                if (button.getId() == R.id.cookies_setting_button) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setStroke(Integer.parseInt("3"), Color.parseColor(str2));
                    gradientDrawable.setColor(Color.parseColor(str));
                    gradientDrawable.setCornerRadius(Float.parseFloat(EndpointInfo.UNPERSONALIZED_ENDPOINT_ID));
                    button.setBackground(gradientDrawable);
                    return;
                }
                button.setBackgroundColor(Color.parseColor(str));
                return;
            }
            String str5 = c0202c.e;
            if (com.onetrust.otpublishers.headless.Internal.d.d(str5)) {
                str5 = "4";
            }
            if (com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
                str2 = str;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setStroke(Integer.parseInt(str5), Color.parseColor(str2));
            gradientDrawable2.setColor(Color.parseColor(str));
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.f)) {
                gradientDrawable2.setCornerRadius(TypedValue.applyDimension(1, Integer.parseInt(c0202c.f), context.getResources().getDisplayMetrics()));
            }
            button.setBackground(gradientDrawable2);
            return;
        }
        if (button.getId() == R.id.cookies_setting_button) {
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setShape(0);
            gradientDrawable3.setStroke(Integer.parseInt("3"), Color.parseColor(str2));
            gradientDrawable3.setColor(Color.parseColor(str));
            gradientDrawable3.setCornerRadius(Float.parseFloat(EndpointInfo.UNPERSONALIZED_ENDPOINT_ID));
            button.setBackground(gradientDrawable3);
            return;
        }
        button.setBackgroundColor(Color.parseColor(str));
    }

    public static String a(String str) {
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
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

    public static void a(JSONObject jSONObject, boolean z) {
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

    public static int a(Context context, boolean z) {
        WindowMetrics currentWindowMetrics = ((Activity) Objects.requireNonNull(context)).getWindowManager().getCurrentWindowMetrics();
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

    public static void a(FragmentActivity fragmentActivity, BottomSheetDialog bottomSheetDialog) {
        if (fragmentActivity != null && bottomSheetDialog == null) {
            OTLogger.a("UIUtils", 3, "setupFullHeight: null instance found, recreating bottomSheetDialog");
            SharedPreferences sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                str = string;
            }
            if (str.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                bottomSheetDialog = new BottomSheetDialog(fragmentActivity, R.style.OTSDKTheme);
            } else {
                bottomSheetDialog = new BottomSheetDialog(fragmentActivity);
            }
        }
        if (bottomSheetDialog.getWindow() != null) {
            bottomSheetDialog.getWindow().setDecorFitsSystemWindows(false);
        }
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(R.id.design_bottom_sheet);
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
        frameLayout.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.onetrust.otpublishers.headless.UI.Helper.n$$ExternalSyntheticLambda0
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return n.a(view, windowInsets);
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
        if (oTConfiguration == null || com.onetrust.otpublishers.headless.Internal.d.d(oTConfiguration.getDarkModeThemeValue())) {
            return 32 == (context.getResources().getConfiguration().uiMode & 48) ? 11 : 22;
        }
        return com.onetrust.otpublishers.headless.Internal.b.b(oTConfiguration.getDarkModeThemeValue()) ? 11 : 22;
    }

    public static String a(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter("GroupNameMobile", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("groupNameMobile", "cmpKeyName");
        String strOptString = jSONObject.optString(com.onetrust.otpublishers.headless.cmp.g.a ? "groupNameMobile" : "GroupNameMobile");
        if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
            return strOptString;
        }
        Intrinsics.checkNotNullParameter("GroupName", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("groupName", "cmpKeyName");
        return jSONObject.optString(com.onetrust.otpublishers.headless.cmp.g.a ? "groupName" : "GroupName");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:39:0x009f  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    public static String a(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str, boolean z) throws JSONException {
        String strOptString;
        String strOptString2;
        JSONObject legacyPreferenceCenterData = new OTPublishersHeadlessSDK(context).getLegacyPreferenceCenterData();
        if (com.onetrust.otpublishers.headless.Internal.d.e(str)) {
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
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                    strOptString2 = legacyPreferenceCenterData.optString("PCVendorsCountText");
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                    break;
                }
                String strA = a(strOptString, jSONObject);
                if (com.onetrust.otpublishers.headless.Internal.d.d(strA)) {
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
                    if (strOptString.startsWith("IFEV2") && !strOptString.startsWith("IFE2V2")) {
                        if (!strOptString.startsWith("ISFV2") && !strOptString.startsWith("ISF2V2")) {
                            strOptString2 = (strOptString.startsWith("ISPV2") || strOptString.startsWith("ISP2V2")) ? legacyPreferenceCenterData.optString("PCVendorsCountSpcPurposeText") : "";
                        } else {
                            strOptString2 = legacyPreferenceCenterData.optString("PCVendorsCountSpcFeatureText");
                        }
                    } else {
                        strOptString2 = legacyPreferenceCenterData.optString("PCVendorsCountFeatureText");
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                        strOptString2 = legacyPreferenceCenterData.optString("PCVendorsCountText");
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                        break;
                    }
                    String strA2 = a(strOptString, jSONObject);
                    return (!com.onetrust.otpublishers.headless.Internal.d.d(strA2) || Integer.parseInt(strA2) <= 0) ? "" : strOptString2.replace("[VENDOR_NUMBER]", strA2);
                }
            }
        }
        return "";
    }

    public static String a(String str, JSONObject jSONObject) {
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str) && jSONObject.has(str)) {
            try {
                return jSONObject.getString(str);
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error on getting vendor count for category : "), 6, "UIUtils");
                return "";
            }
        }
        return "";
    }

    public static void a(Context context, SwitchCompat switchCompat, String str, String str2) {
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(str));
        } else {
            switchCompat.getTrackDrawable().setTint(ContextCompat.getColor(context, R.color.light_greyOT));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(str2));
        } else {
            switchCompat.getThumbDrawable().setTint(ContextCompat.getColor(context, R.color.contentTextColorOT));
        }
    }

    public static void a(Context context, TextView textView, String str) {
        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("copiedText", textView.getText().toString()));
        Toast.makeText(context, str, 0).show();
    }

    public static void a(TextView textView, String str) {
        if (com.onetrust.otpublishers.headless.Internal.Helper.I.b(textView.getContext())) {
            textView.setTextAlignment(5);
            return;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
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
