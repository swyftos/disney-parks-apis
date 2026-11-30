package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.viewbinding.ViewBinding;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R$color;
import com.onetrust.otpublishers.headless.UI.DataModels.VendorItem;
import com.onetrust.otpublishers.headless.UI.DataModels.VendorItemConsentState;
import com.onetrust.otpublishers.headless.UI.Helper.FragmentViewBindingDelegate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public final class u {
    public static int a(JSONObject jSONObject, String str) {
        if (!jSONObject.has(str)) {
            return -1;
        }
        String strOptString = jSONObject.optJSONObject(str).optString("userConsentStatus");
        return ("ACTIVE".equalsIgnoreCase(strOptString) || "OPT_IN".equalsIgnoreCase(strOptString)) ? 1 : 0;
    }

    public static final <T extends ViewBinding> FragmentViewBindingDelegate<T> a(Fragment fragment, Function1<? super View, ? extends T> viewBindingFactory) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(viewBindingFactory, "viewBindingFactory");
        return new FragmentViewBindingDelegate<>(fragment, viewBindingFactory);
    }

    public static final <T> T a(LiveData<T> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        if (liveData.getValue() == null) {
            throw new IllegalStateException("LiveData does not have any value");
        }
        T value = liveData.getValue();
        Intrinsics.checkNotNull(value);
        return value;
    }

    public static String a(int i) {
        ArrayList arrayList = new ArrayList();
        if (i >= 1) {
            arrayList.add(1);
            int i2 = 2;
            if (i >= 2) {
                arrayList.add(2);
                while (true) {
                    int i3 = i2 - 1;
                    int i4 = i2 - 2;
                    if (i < ((Integer) arrayList.get(i3)).intValue() + ((Integer) arrayList.get(i4)).intValue()) {
                        break;
                    }
                    arrayList.add(Integer.valueOf(((Integer) arrayList.get(i3)).intValue() + ((Integer) arrayList.get(i4)).intValue()));
                    i2++;
                }
            }
        }
        StringBuilder sb = new StringBuilder("1");
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            int iIntValue = ((Integer) arrayList.get(size)).intValue();
            if (i >= iIntValue) {
                sb.insert(0, "1");
                i -= iIntValue;
            } else {
                sb.insert(0, "0");
            }
        }
        return sb.toString();
    }

    public static final String a(JSONObject jSONObject, String key, String defaultValue) {
        String string;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (jSONObject != null) {
            try {
                string = jSONObject.getString(key);
            } catch (Exception unused) {
                string = defaultValue;
            }
        } else {
            string = null;
        }
        return string == null ? defaultValue : string;
    }

    public static /* synthetic */ String a(JSONObject jSONObject, String str, String str2, int i) {
        return a(jSONObject, str, (i & 2) != 0 ? "" : null);
    }

    public static JSONArray a(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("Groups");
        return jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray : new JSONArray();
    }

    public static final JSONObject a(JSONObject jSONObject, String searchQuery, JSONObject vendorObject, boolean z) {
        JSONArray jSONArrayNames;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
        Intrinsics.checkNotNullParameter(vendorObject, "vendorObject");
        JSONObject jSONObject2 = new JSONObject();
        if (searchQuery.length() == 0 || (jSONArrayNames = vendorObject.names()) == null) {
            return vendorObject;
        }
        String str = z ? "Name" : "name";
        int length = jSONArrayNames.length();
        for (int i = 0; i < length; i++) {
            String string = jSONArrayNames.getString(i);
            JSONObject jSONObject3 = vendorObject.getJSONObject(string);
            String string2 = jSONObject3.getString(str);
            Intrinsics.checkNotNullExpressionValue(string2, "vendor.getString(nameKey)");
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            String lowerCase = string2.toLowerCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (StringsKt.contains((CharSequence) lowerCase, (CharSequence) searchQuery, true)) {
                jSONObject2.put(string, jSONObject3);
            }
        }
        return jSONObject2;
    }

    public static final void a(View view, String str) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (str == null || str.length() == 0) {
            return;
        }
        view.setBackgroundColor(Color.parseColor(str));
    }

    public static final void a(Button button, String str) {
        Intrinsics.checkNotNullParameter(button, "<this>");
        if (str == null || str.length() == 0) {
            return;
        }
        button.setTextColor(Color.parseColor(str));
    }

    public static final void a(ImageView imageView, String str) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (str == null || str.length() == 0) {
            return;
        }
        imageView.getDrawable().setTint(Color.parseColor(str));
    }

    public static final void a(SwitchCompat switchCompat, String str, String str2) {
        Intrinsics.checkNotNullParameter(switchCompat, "<this>");
        if (str == null || str.length() == 0) {
            switchCompat.getTrackDrawable().setTint(ContextCompat.getColor(switchCompat.getContext(), R$color.light_greyOT));
        } else {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(str));
        }
        if (str2 == null || str2.length() == 0) {
            switchCompat.getThumbDrawable().setTint(ContextCompat.getColor(switchCompat.getContext(), R$color.contentTextColorOT));
        } else {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(str2));
        }
    }

    public static void a(com.onetrust.otpublishers.headless.Internal.Preferences.d dVar, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        SharedPreferences.Editor editorEdit = dVar.a().edit();
        editorEdit.putString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", String.valueOf(jSONObject));
        editorEdit.putString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", String.valueOf(jSONObject2));
        editorEdit.putString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", String.valueOf(jSONObject3));
        editorEdit.apply();
    }

    public static boolean a(String str, boolean z) {
        return com.onetrust.otpublishers.headless.Internal.b.c(str) ? z : "true".equalsIgnoreCase(str);
    }

    public static final boolean a(JSONObject jSONObject, String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (jSONObject != null) {
            try {
                return jSONObject.getBoolean(key);
            } catch (Exception unused) {
            }
        }
        return z;
    }

    public static /* synthetic */ boolean a(JSONObject jSONObject, String str, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        return a(jSONObject, str, z);
    }

    public static final String b(JSONObject jSONObject, String key) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return jSONObject.getString(key);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void b(ImageView imageView, String str) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (str == null || str.length() == 0) {
            return;
        }
        imageView.setColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN);
    }

    public static String a(com.onetrust.otpublishers.headless.Internal.Preferences.d dVar) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4 = new JSONObject();
        try {
            String string = dVar.a().getString("OT_API_FETCH_STATUS_DATA", "");
            jSONObject = !com.onetrust.otpublishers.headless.Internal.b.c(string) ? new JSONObject(string) : new JSONObject();
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "error while getting status data json, err: " + e.getMessage());
        }
        String string2 = dVar.a().getString("OTT_DOMAIN_DATA", "");
        if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
            jSONObject2 = new JSONObject();
        } else {
            try {
                jSONObject2 = new JSONObject(string2);
            } catch (JSONException e2) {
                OTLogger.a(6, "OneTrust", "error while returning domain data, err: " + e2.getMessage());
                jSONObject2 = new JSONObject();
            }
        }
        try {
            String string3 = dVar.a().getString("OT_CULTURE_DATA", "");
            jSONObject3 = !com.onetrust.otpublishers.headless.Internal.b.c(string3) ? new JSONObject(string3) : new JSONObject();
        } catch (JSONException e3) {
            OTLogger.a(6, "OneTrust", "Error while getting culture data json on getCultureData, err: " + e3.getMessage());
        }
        a(jSONObject4, jSONObject, "status");
        a(jSONObject4, jSONObject2, "domain");
        a(jSONObject4, jSONObject3, "culture");
        return JSONObjectInstrumentation.toString(jSONObject4);
    }

    public static final boolean a(com.onetrust.otpublishers.headless.UI.UIProperty.b0 b0Var) {
        String str;
        Intrinsics.checkNotNullParameter(b0Var, "<this>");
        return (!b0Var.a() || (str = b0Var.e) == null || str.length() == 0) ? false : true;
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        try {
            jSONObject.put(str, jSONObject2);
        } catch (JSONException e) {
            OTLogger.a(3, "OTSharedPreferenceHelper", "Exception thrown while constructing ott data, err : " + e.getMessage());
        }
    }

    public static void a(JSONArray jSONArray, SharedPreferences sharedPreferences) {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObject = new JSONObject();
            for (int i = 0; i < jSONArray.length(); i++) {
                jSONObject.put(jSONArray.optJSONObject(i).optString("CustomGroupId"), jSONArray.optJSONObject(i).optString("Type"));
                if (jSONArray.optJSONObject(i).has("SubGroups") && (jSONArrayOptJSONArray = jSONArray.optJSONObject(i).optJSONArray("SubGroups")) != null) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        jSONObject.put(jSONArrayOptJSONArray.optJSONObject(i2).optString("CustomGroupId"), jSONArrayOptJSONArray.optJSONObject(i2).optString("Type"));
                    }
                }
            }
            OTLogger.a(3, "OTTemplateUtils", "Groups configured: " + jSONObject);
            sharedPreferences.edit().putString("OT_GROUP_ID_OBJECT", JSONObjectInstrumentation.toString(jSONObject)).apply();
        } catch (JSONException e) {
            OTLogger.a(6, "OTTemplateUtils", "Error while saving groups in template,err: " + e);
        }
    }

    public static final void a(Button button, com.onetrust.otpublishers.headless.UI.UIProperty.i titleFontProperty, OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        Intrinsics.checkNotNullParameter(button, "<this>");
        Intrinsics.checkNotNullParameter(titleFontProperty, "titleFontProperty");
        String str = titleFontProperty.d;
        if (str != null && str.length() != 0 && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            button.setTypeface(otTypeFaceMap);
            return;
        }
        int style = titleFontProperty.c;
        if (style == -1 && (typeface = button.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        String str2 = titleFontProperty.a;
        button.setTypeface((str2 == null || str2.length() == 0) ? Typeface.create(button.getTypeface(), style) : Typeface.create(titleFontProperty.a, style));
    }

    public static final void a(Button button, com.onetrust.otpublishers.headless.UI.UIProperty.c buttonProperty, String str, String str2, String str3, OTConfiguration oTConfiguration) {
        Intrinsics.checkNotNullParameter(button, "<this>");
        Intrinsics.checkNotNullParameter(buttonProperty, "buttonProperty");
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = buttonProperty.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "buttonProperty.fontProperty");
        a(button, iVar, oTConfiguration);
        String str4 = iVar.b;
        if (str4 != null && str4.length() != 0) {
            String str5 = iVar.b;
            Intrinsics.checkNotNull(str5);
            button.setTextSize(Float.parseFloat(str5));
        }
        a(button, str2);
        com.onetrust.otpublishers.headless.UI.Helper.f.a(button.getContext(), button, buttonProperty, str, str3);
    }

    public static final List<VendorItem> a(JSONObject jSONObject, boolean z) {
        JSONArray jSONArrayNames;
        VendorItem vendorItem;
        VendorItemConsentState vendorItemConsentState;
        VendorItemConsentState vendorItemConsentState2;
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null && (jSONArrayNames = jSONObject.names()) != null) {
            int length = jSONArrayNames.length();
            for (int i = 0; i < length; i++) {
                JSONObject itemJson = jSONObject.getJSONObject(jSONArrayNames.get(i).toString());
                int i2 = -1;
                if (z) {
                    Intrinsics.checkNotNullExpressionValue(itemJson, "itemJson");
                    String string = jSONArrayNames.get(i).toString();
                    String strA = a(itemJson, "Name", (String) null, 2);
                    Intrinsics.checkNotNullParameter(itemJson, "<this>");
                    Intrinsics.checkNotNullParameter(OTVendorUtils.CONSENT_TYPE, "key");
                    try {
                        i2 = itemJson.getInt(OTVendorUtils.CONSENT_TYPE);
                    } catch (Exception unused) {
                    }
                    if (i2 == 0) {
                        vendorItemConsentState2 = VendorItemConsentState.Deny;
                    } else if (i2 != 1) {
                        vendorItemConsentState2 = i2 != 2 ? VendorItemConsentState.NoToggle : VendorItemConsentState.AlwaysActive;
                    } else {
                        vendorItemConsentState2 = VendorItemConsentState.Grant;
                    }
                    vendorItem = new VendorItem(string, strA, vendorItemConsentState2);
                } else {
                    Intrinsics.checkNotNullExpressionValue(itemJson, "itemJson");
                    String strA2 = a(itemJson, "id", AnalyticsConstants.PAST_RESERVATION_ARRIVAL_WINDOW);
                    String strA3 = a(itemJson, "name", (String) null, 2);
                    Intrinsics.checkNotNullParameter(itemJson, "<this>");
                    Intrinsics.checkNotNullParameter(OTVendorUtils.CONSENT_TYPE, "key");
                    try {
                        i2 = itemJson.getInt(OTVendorUtils.CONSENT_TYPE);
                    } catch (Exception unused2) {
                    }
                    if (i2 == 0) {
                        vendorItemConsentState = VendorItemConsentState.Deny;
                    } else if (i2 != 1) {
                        vendorItemConsentState = i2 != 2 ? VendorItemConsentState.NoToggle : VendorItemConsentState.AlwaysActive;
                    } else {
                        vendorItemConsentState = VendorItemConsentState.Grant;
                    }
                    vendorItem = new VendorItem(strA2, strA3, vendorItemConsentState);
                }
                arrayList.add(vendorItem);
            }
        }
        return arrayList;
    }

    public static boolean a(boolean z, JSONObject jSONObject, String str, String str2, String str3, String str4) {
        if (!str3.equalsIgnoreCase(str4)) {
            OTLogger.a(5, "UCPurposesDataHandler", "Invalid ID passed to update UCP Consent values");
            return false;
        }
        if (!z) {
            str = str2;
        }
        jSONObject.put("userConsentStatus", str);
        return true;
    }

    public static boolean a(boolean z, JSONObject jSONObject, String str, String str2, JSONObject jSONObject2, String str3) {
        if (!jSONObject2.has(str3)) {
            OTLogger.a(5, "UCPurposesDataHandler", "Invalid ID passed to update UCP Consent values");
            return false;
        }
        if (!z) {
            str = str2;
        }
        jSONObject.put("userConsentStatus", str);
        return true;
    }
}
