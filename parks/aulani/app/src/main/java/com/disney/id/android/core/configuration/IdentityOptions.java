package com.disney.id.android.core.configuration;

import android.util.Base64;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.utilities.GsonUtils;
import com.disney.id.android.core.utilities.MapExtensionsKt;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: IdentityOptions.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u0000 $2\u00020\u0001:\u0003$%&B3\b\u0000\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u001b\u001a\u00020\u0004J\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004J\u0017\u0010\u001d\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0002\b\u001fJ\u0013\u0010 \u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\"\u001a\u00020\u0006H\u0016J\b\u0010#\u001a\u00020\u0004H\u0016R$\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/disney/id/android/core/configuration/IdentityOptions;", "", "reportingValues", "", "", IdentityOptions.OVERRIDE_ACTIVITY_FLAG_VALUE, "", IdentityOptions.DISPLAY_OPTIONS_JSON_KEY, "Lcom/disney/id/android/core/configuration/IdentityOptions$DisplayOptions;", "<init>", "(Ljava/util/Map;Ljava/lang/Integer;Lcom/disney/id/android/core/configuration/IdentityOptions$DisplayOptions;)V", "getReportingValues", "()Ljava/util/Map;", "getOverrideActivityFlagValue", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDisplayOptions", "()Lcom/disney/id/android/core/configuration/IdentityOptions$DisplayOptions;", "reportingSource", "getReportingSource", "()Ljava/lang/String;", "reportingContext", "getReportingContext", "suppressCreateAccount", "", "getSuppressCreateAccount", "()Ljava/lang/Boolean;", "generateReportingValueString", "generateReportingValueBase64String", "merge", "overlayOptions", "merge$IdentitySDK_release", "equals", "other", "hashCode", "toString", "Companion", "IdentityOptionsBuilder", "DisplayOptions", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class IdentityOptions {
    private static final String CONTEXT = "context";
    private static final String DARK_THEME_JSON_KEY = "darkTheme";
    private static final String DISPLAY_OPTIONS_JSON_KEY = "displayOptions";
    private static final String OVERRIDE_ACTIVITY_FLAG_VALUE = "overrideActivityFlagValue";
    private static final String REPORTING_JSON_KEY = "reporting";
    private static final int REPORTING_KEY_SIZE_LIMIT = 30;
    private static final int REPORTING_SIZE_LIMIT = 10;
    private static final int REPORTING_VALUE_SIZE_LIMIT = 100;
    private static final String SOURCE = "source";
    private static final String SUPPRESS_CREATE_ACCOUNT_JSON_KEY = "suppressCreateAccountOpt";

    @SerializedName(DISPLAY_OPTIONS_JSON_KEY)
    private final DisplayOptions displayOptions;

    @SerializedName(OVERRIDE_ACTIVITY_FLAG_VALUE)
    private final Integer overrideActivityFlagValue;

    @SerializedName("reporting")
    private final Map<String, String> reportingValues;
    public static final int $stable = 8;

    public IdentityOptions(Map<String, String> map, Integer num, DisplayOptions displayOptions) {
        this.reportingValues = map;
        this.overrideActivityFlagValue = num;
        this.displayOptions = displayOptions;
    }

    public final Map<String, String> getReportingValues() {
        return this.reportingValues;
    }

    public final Integer getOverrideActivityFlagValue() {
        return this.overrideActivityFlagValue;
    }

    public final DisplayOptions getDisplayOptions() {
        return this.displayOptions;
    }

    public final String getReportingSource() {
        Map<String, String> map = this.reportingValues;
        if (map != null) {
            return (String) MapsKt.getValue(map, "source");
        }
        return null;
    }

    public final String getReportingContext() {
        Map<String, String> map = this.reportingValues;
        if (map != null) {
            return (String) MapsKt.getValue(map, "context");
        }
        return null;
    }

    public final Boolean getSuppressCreateAccount() {
        DisplayOptions displayOptions = this.displayOptions;
        if (displayOptions != null) {
            return displayOptions.getSuppressCreateAccount();
        }
        return null;
    }

    public final String generateReportingValueString() {
        StringBuilder sb = new StringBuilder();
        Map<String, String> map = this.reportingValues;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (!Intrinsics.areEqual(key, "source") && !Intrinsics.areEqual(key, "context")) {
                    sb.append(entry.getKey()).append("(").append(entry.getValue()).append("),");
                }
            }
        }
        return StringsKt.removeSuffix(sb, ",").toString();
    }

    public final String generateReportingValueBase64String() {
        String json;
        try {
            Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            Map<String, String> map = this.reportingValues;
            if (gsonCreateStandardGson$default instanceof Gson) {
                Gson gson = gsonCreateStandardGson$default;
                json = GsonInstrumentation.toJson(gsonCreateStandardGson$default, map);
            } else {
                json = gsonCreateStandardGson$default.toJson(map);
            }
            Intrinsics.checkNotNull(json);
            byte[] bytes = json.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return Base64.encodeToString(bytes, 2);
        } catch (Exception unused) {
            return null;
        }
    }

    public final IdentityOptions merge$IdentitySDK_release(IdentityOptions overlayOptions) {
        if (overlayOptions == null) {
            return this;
        }
        Map<String, String> map = overlayOptions.reportingValues;
        Map<String, String> map2 = (map == null || !(map.isEmpty() ^ true)) ? this.reportingValues : overlayOptions.reportingValues;
        Integer num = overlayOptions.overrideActivityFlagValue;
        if (num == null) {
            num = this.overrideActivityFlagValue;
        }
        DisplayOptions displayOptions = overlayOptions.displayOptions;
        if (displayOptions == null) {
            displayOptions = this.displayOptions;
        }
        return new IdentityOptions(map2, num, displayOptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.id.android.core.configuration.IdentityOptions");
        IdentityOptions identityOptions = (IdentityOptions) other;
        return MapExtensionsKt.isEqualTo(this.reportingValues, identityOptions.reportingValues) && Intrinsics.areEqual(this.overrideActivityFlagValue, identityOptions.overrideActivityFlagValue) && Intrinsics.areEqual(this.displayOptions, identityOptions.displayOptions);
    }

    public int hashCode() {
        Integer num = this.overrideActivityFlagValue;
        int iHashCode = (num != null ? num.hashCode() : 0) * 31;
        Map<String, String> map = this.reportingValues;
        int hashCode = (iHashCode + (map != null ? MapExtensionsKt.toHashCode(map) : 0)) * 31;
        DisplayOptions displayOptions = this.displayOptions;
        return hashCode + (displayOptions != null ? displayOptions.hashCode() : 0);
    }

    public String toString() {
        return "IdentityOptions(reportingValues=" + this.reportingValues + ", overrideActivityFlagValue=" + this.overrideActivityFlagValue + ", displayOptions=" + this.displayOptions + ")";
    }

    /* JADX INFO: compiled from: IdentityOptions.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\fJ\u001a\u0010\n\u001a\u00020\u00002\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u001cJ#\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010 J\u0018\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000fH\u0002J\u0018\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\fH\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u0015*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/id/android/core/configuration/IdentityOptions$IdentityOptionsBuilder;", "", "<init>", "()V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "reportingValues", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", IdentityOptions.OVERRIDE_ACTIVITY_FLAG_VALUE, "", "Ljava/lang/Integer;", IdentityOptions.DISPLAY_OPTIONS_JSON_KEY, "Lcom/disney/id/android/core/configuration/IdentityOptions$DisplayOptions;", "pattern", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "build", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "overrideActivityFlag", "reportingValue", "name", "value", "", IdentityOptions.DARK_THEME_JSON_KEY, "", "suppressCreateAccount", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/id/android/core/configuration/IdentityOptions$IdentityOptionsBuilder;", "isReportingSizeInLimit", "existingSize", "additionalSize", "isReportingValueValid", "key", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class IdentityOptionsBuilder {
        private static final String TAG = "IdentityOptions";
        private DisplayOptions displayOptions;
        private Integer overrideActivityFlagValue;
        private final Pattern pattern;
        private final HashMap<String, String> reportingValues;

        @Inject
        public Stumper stumper;
        public static final int $stable = 8;

        public IdentityOptionsBuilder() {
            DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
            this.reportingValues = new HashMap<>();
            this.pattern = Pattern.compile("[A-Za-z0-9_]+");
        }

        public final Stumper getStumper$IdentitySDK_release() {
            Stumper stumper = this.stumper;
            if (stumper != null) {
                return stumper;
            }
            Intrinsics.throwUninitializedPropertyAccessException("stumper");
            return null;
        }

        public final void setStumper$IdentitySDK_release(Stumper stumper) {
            Intrinsics.checkNotNullParameter(stumper, "<set-?>");
            this.stumper = stumper;
        }

        public final IdentityOptions build() {
            if (this.reportingValues.isEmpty()) {
                return new IdentityOptions(null, this.overrideActivityFlagValue, this.displayOptions);
            }
            return new IdentityOptions(this.reportingValues, this.overrideActivityFlagValue, this.displayOptions);
        }

        public final IdentityOptionsBuilder overrideActivityFlag(int overrideActivityFlagValue) {
            this.overrideActivityFlagValue = Integer.valueOf(overrideActivityFlagValue);
            return this;
        }

        public final IdentityOptionsBuilder reportingValue(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            if (isReportingSizeInLimit(this.reportingValues.size(), 1) && isReportingValueValid(name, value)) {
                this.reportingValues.put(name, value);
            }
            return this;
        }

        public final IdentityOptionsBuilder reportingValues(Map<String, String> reportingValues) {
            Intrinsics.checkNotNullParameter(reportingValues, "reportingValues");
            if (isReportingSizeInLimit(this.reportingValues.size(), reportingValues.size())) {
                for (Map.Entry<String, String> entry : reportingValues.entrySet()) {
                    if (!isReportingValueValid(entry.getKey(), entry.getValue())) {
                        return this;
                    }
                }
                this.reportingValues.putAll(reportingValues);
            }
            return this;
        }

        public static /* synthetic */ IdentityOptionsBuilder displayOptions$default(IdentityOptionsBuilder identityOptionsBuilder, Boolean bool, Boolean bool2, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = null;
            }
            if ((i & 2) != 0) {
                bool2 = null;
            }
            return identityOptionsBuilder.displayOptions(bool, bool2);
        }

        public final IdentityOptionsBuilder displayOptions(Boolean darkTheme, Boolean suppressCreateAccount) {
            this.displayOptions = new DisplayOptions(darkTheme, suppressCreateAccount);
            return this;
        }

        private final boolean isReportingSizeInLimit(int existingSize, int additionalSize) {
            if (existingSize + additionalSize <= 10) {
                return true;
            }
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "There cannot be more than 10 reporting values.", null, null, 12, null);
            return false;
        }

        private final boolean isReportingValueValid(String key, String value) {
            if (key.length() <= 30) {
                String str = key;
                if (str.length() != 0) {
                    if (value.length() > 100) {
                        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "A reporting value must be less than 100 characters.", null, null, 12, null);
                        return false;
                    }
                    boolean zMatches = this.pattern.matcher(str).matches();
                    if (!zMatches) {
                        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "A reporting key can only contain alphanumerics and underscores", null, null, 12, null);
                    }
                    return zMatches;
                }
            }
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "A reporting key must not be empty and must be less than 30 characters.", null, null, 12, null);
            return false;
        }
    }

    /* JADX INFO: compiled from: IdentityOptions.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/core/configuration/IdentityOptions$DisplayOptions;", "", IdentityOptions.DARK_THEME_JSON_KEY, "", "suppressCreateAccount", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getDarkTheme", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSuppressCreateAccount", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/id/android/core/configuration/IdentityOptions$DisplayOptions;", "equals", "other", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class DisplayOptions {
        public static final int $stable = 0;

        @SerializedName(IdentityOptions.DARK_THEME_JSON_KEY)
        private final Boolean darkTheme;

        @SerializedName(IdentityOptions.SUPPRESS_CREATE_ACCOUNT_JSON_KEY)
        private final Boolean suppressCreateAccount;

        public static /* synthetic */ DisplayOptions copy$default(DisplayOptions displayOptions, Boolean bool, Boolean bool2, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = displayOptions.darkTheme;
            }
            if ((i & 2) != 0) {
                bool2 = displayOptions.suppressCreateAccount;
            }
            return displayOptions.copy(bool, bool2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getDarkTheme() {
            return this.darkTheme;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Boolean getSuppressCreateAccount() {
            return this.suppressCreateAccount;
        }

        public final DisplayOptions copy(Boolean darkTheme, Boolean suppressCreateAccount) {
            return new DisplayOptions(darkTheme, suppressCreateAccount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayOptions)) {
                return false;
            }
            DisplayOptions displayOptions = (DisplayOptions) other;
            return Intrinsics.areEqual(this.darkTheme, displayOptions.darkTheme) && Intrinsics.areEqual(this.suppressCreateAccount, displayOptions.suppressCreateAccount);
        }

        public int hashCode() {
            Boolean bool = this.darkTheme;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.suppressCreateAccount;
            return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
        }

        public String toString() {
            return "DisplayOptions(darkTheme=" + this.darkTheme + ", suppressCreateAccount=" + this.suppressCreateAccount + ")";
        }

        public DisplayOptions(Boolean bool, Boolean bool2) {
            this.darkTheme = bool;
            this.suppressCreateAccount = bool2;
        }

        public final Boolean getDarkTheme() {
            return this.darkTheme;
        }

        public final Boolean getSuppressCreateAccount() {
            return this.suppressCreateAccount;
        }
    }
}
