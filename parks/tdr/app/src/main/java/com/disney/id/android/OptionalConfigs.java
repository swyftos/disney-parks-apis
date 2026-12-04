package com.disney.id.android;

import V3.C0717d;
import androidx.annotation.Keep;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OptionalConfigs.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u0000 \u00142\u00020\u0001:\u0002\u001d8BE\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eB\u0011\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0016\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u00020\u001c8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R(\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010$\u001a\u0004\u0018\u00010\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0015R(\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010$\u001a\u0004\u0018\u00010\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R<\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R(\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010$\u001a\u0004\u0018\u00010\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010/\u001a\u0004\b\u001d\u00100R(\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010$\u001a\u0004\u0018\u00010\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u00101\u001a\u0004\b2\u00103R(\u00104\u001a\u0004\u0018\u00010\u00052\b\u0010$\u001a\u0004\u0018\u00010\u00058F@BX\u0086\u000e¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b(\u00106R(\u00107\u001a\u0004\u0018\u00010\u00052\b\u0010$\u001a\u0004\u0018\u00010\u00058F@BX\u0086\u000e¢\u0006\f\n\u0004\b7\u00105\u001a\u0004\b%\u00106¨\u00069"}, d2 = {"Lcom/disney/id/android/OptionalConfigs;", "", "Lorg/json/JSONObject;", "providedProfile", "", "", "reportingValues", "", "allowSkip", "", "overrideActivityFlagValue", "Lcom/disney/id/android/OptionalConfigs$DisplayOptions;", "displayOptions", "<init>", "(Lorg/json/JSONObject;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/disney/id/android/OptionalConfigs$DisplayOptions;)V", "json", "(Lorg/json/JSONObject;)V", "overlayOptions", "f", "(Lcom/disney/id/android/OptionalConfigs;)Lcom/disney/id/android/OptionalConfigs;", "g", "()Lorg/json/JSONObject;", "e", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "LY3/a;", "a", "LY3/a;", "getLogger$OneID_release", "()LY3/a;", "setLogger$OneID_release", "(LY3/a;)V", "logger", "<set-?>", "b", "Lorg/json/JSONObject;", "getProvidedProfile", "c", "Ljava/lang/Boolean;", "getAllowSkip", "()Ljava/lang/Boolean;", "d", "Ljava/util/Map;", "()Ljava/util/Map;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Lcom/disney/id/android/OptionalConfigs$DisplayOptions;", "getDisplayOptions", "()Lcom/disney/id/android/OptionalConfigs$DisplayOptions;", "reportingSource", "Ljava/lang/String;", "()Ljava/lang/String;", "reportingContext", "DisplayOptions", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class OptionalConfigs {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y3.a logger;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private JSONObject providedProfile;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Boolean allowSkip;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Map<String, String> reportingValues;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Integer overrideActivityFlagValue;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private DisplayOptions displayOptions;

    /* JADX INFO: compiled from: OptionalConfigs.kt */
    @Keep
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/disney/id/android/OptionalConfigs$DisplayOptions;", "", "darkMode", "", "cssContext", "", "(ZLjava/lang/String;)V", "getCssContext", "()Ljava/lang/String;", "getDarkMode", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final /* data */ class DisplayOptions {
        private final String cssContext;
        private final boolean darkMode;

        public DisplayOptions(boolean z4, String str) {
            this.darkMode = z4;
            this.cssContext = str;
        }

        public static /* synthetic */ DisplayOptions copy$default(DisplayOptions displayOptions, boolean z4, String str, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                z4 = displayOptions.darkMode;
            }
            if ((i5 & 2) != 0) {
                str = displayOptions.cssContext;
            }
            return displayOptions.copy(z4, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getDarkMode() {
            return this.darkMode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCssContext() {
            return this.cssContext;
        }

        public final DisplayOptions copy(boolean darkMode, String cssContext) {
            return new DisplayOptions(darkMode, cssContext);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayOptions)) {
                return false;
            }
            DisplayOptions displayOptions = (DisplayOptions) other;
            return this.darkMode == displayOptions.darkMode && kotlin.jvm.internal.t.a(this.cssContext, displayOptions.cssContext);
        }

        public final String getCssContext() {
            return this.cssContext;
        }

        public final boolean getDarkMode() {
            return this.darkMode;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean z4 = this.darkMode;
            ?? r5 = z4;
            if (z4) {
                r5 = 1;
            }
            int i5 = r5 * 31;
            String str = this.cssContext;
            return i5 + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "DisplayOptions(darkMode=" + this.darkMode + ", cssContext=" + this.cssContext + ")";
        }
    }

    public OptionalConfigs(JSONObject jSONObject, Map<String, String> map, Boolean bool, Integer num, DisplayOptions displayOptions) {
        kotlin.jvm.internal.t.f(map, "reportingValues");
        C0717d.a().t(this);
        this.providedProfile = jSONObject;
        this.reportingValues = map;
        this.allowSkip = bool;
        this.overrideActivityFlagValue = num;
        this.displayOptions = displayOptions;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getOverrideActivityFlagValue() {
        return this.overrideActivityFlagValue;
    }

    public final String b() {
        return this.reportingValues.get("context");
    }

    public final String c() {
        return this.reportingValues.get("source");
    }

    public final Map<String, String> d() {
        return this.reportingValues;
    }

    public final JSONObject e() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!this.reportingValues.isEmpty()) {
            for (Map.Entry<String, String> entry : this.reportingValues.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        return jSONObject;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!kotlin.jvm.internal.t.a(OptionalConfigs.class, other != null ? other.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.t.d(other, "null cannot be cast to non-null type com.disney.id.android.OptionalConfigs");
        OptionalConfigs optionalConfigs = (OptionalConfigs) other;
        return kotlin.jvm.internal.t.a(this.providedProfile, optionalConfigs.providedProfile) && kotlin.jvm.internal.t.a(this.allowSkip, optionalConfigs.allowSkip) && kotlin.jvm.internal.t.a(this.reportingValues, optionalConfigs.reportingValues) && kotlin.jvm.internal.t.a(this.overrideActivityFlagValue, optionalConfigs.overrideActivityFlagValue) && kotlin.jvm.internal.t.a(this.displayOptions, optionalConfigs.displayOptions);
    }

    public final OptionalConfigs f(OptionalConfigs overlayOptions) {
        if (overlayOptions == null) {
            return this;
        }
        JSONObject jSONObject = overlayOptions.providedProfile;
        if (jSONObject == null) {
            jSONObject = this.providedProfile;
        }
        Map<String, String> map = !overlayOptions.reportingValues.isEmpty() ? overlayOptions.reportingValues : this.reportingValues;
        Boolean bool = overlayOptions.allowSkip;
        if (bool == null) {
            bool = this.allowSkip;
        }
        Integer num = overlayOptions.overrideActivityFlagValue;
        if (num == null) {
            num = this.overrideActivityFlagValue;
        }
        DisplayOptions displayOptions = overlayOptions.displayOptions;
        if (displayOptions == null) {
            displayOptions = this.displayOptions;
        }
        return new OptionalConfigs(jSONObject, map, bool, num, displayOptions);
    }

    public final JSONObject g() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = this.providedProfile;
        if (jSONObject2 != null) {
            jSONObject.put("providedProfile", jSONObject2);
        }
        JSONObject jSONObject3 = new JSONObject();
        for (Map.Entry<String, String> entry : this.reportingValues.entrySet()) {
            jSONObject3.put(entry.getKey(), entry.getValue());
        }
        if (jSONObject3.length() > 0) {
            jSONObject.put("reporting", jSONObject3);
        }
        Boolean bool = this.allowSkip;
        if (bool != null) {
            jSONObject.put("allowSkip", bool.booleanValue());
        }
        Integer num = this.overrideActivityFlagValue;
        if (num != null) {
            jSONObject.put("overrideActivityFlagValue", num.intValue());
        }
        if (this.displayOptions != null) {
            JSONObject jSONObject4 = new JSONObject();
            DisplayOptions displayOptions = this.displayOptions;
            jSONObject4.put("darkMode", displayOptions != null ? Boolean.valueOf(displayOptions.getDarkMode()) : null);
            DisplayOptions displayOptions2 = this.displayOptions;
            jSONObject4.put("cssContext", displayOptions2 != null ? displayOptions2.getCssContext() : null);
            jSONObject.put("displayOptions", jSONObject4);
        }
        return jSONObject;
    }

    public int hashCode() {
        JSONObject jSONObject = this.providedProfile;
        int iHashCode = (jSONObject != null ? jSONObject.hashCode() : 0) * 31;
        Boolean bool = this.allowSkip;
        int iHashCode2 = (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31;
        Integer num = this.overrideActivityFlagValue;
        int iHashCode3 = (((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + this.reportingValues.hashCode()) * 31;
        DisplayOptions displayOptions = this.displayOptions;
        return iHashCode3 + (displayOptions != null ? displayOptions.hashCode() : 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OptionalConfigs(JSONObject jSONObject) throws JSONException {
        this(null, new HashMap(), null, null, null);
        kotlin.jvm.internal.t.f(jSONObject, "json");
        this.providedProfile = jSONObject.optJSONObject("providedProfile");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("reporting");
        if (jSONObjectOptJSONObject != null) {
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            kotlin.jvm.internal.t.e(itKeys, "reportingJSON.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                kotlin.jvm.internal.t.e(next, "key");
                String string = jSONObjectOptJSONObject.getString(next);
                kotlin.jvm.internal.t.e(string, "reportingJSON.getString(key)");
                map.put(next, string);
            }
            this.reportingValues = map;
        }
        this.allowSkip = com.disney.id.android.extensions.a.a(jSONObject, "allowSkip");
        this.overrideActivityFlagValue = com.disney.id.android.extensions.a.b(jSONObject, "overrideActivityFlagValue");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("displayOptions");
        if (jSONObjectOptJSONObject2 != null) {
            this.displayOptions = new DisplayOptions(jSONObjectOptJSONObject2.getBoolean("darkMode"), com.disney.id.android.extensions.a.c(jSONObjectOptJSONObject2, "cssContext"));
        }
    }
}
