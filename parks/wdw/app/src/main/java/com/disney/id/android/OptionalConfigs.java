package com.disney.id.android;

import androidx.annotation.Keep;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.extensions.JSONExtensionsKt;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b \u0018\u0000 42\u00020\u0001:\u0003456B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004BC\b\u0000\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\u0013\u0010*\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\r\u0010,\u001a\u00020\u0003H\u0000¢\u0006\u0002\b-J\b\u0010.\u001a\u00020\fH\u0016J\u0017\u0010/\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0002\b1J\r\u00102\u001a\u00020\u0003H\u0000¢\u0006\u0002\b3R$\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\f@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R$\u0010!\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\b8F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R$\u0010$\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\b8F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R6\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R$\u0010(\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b)\u0010\u0012¨\u00067"}, d2 = {"Lcom/disney/id/android/OptionalConfigs;", C4Constants.LogDomain.DEFAULT, "json", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", OptionalConfigs.PROVIDED_PROFILE_JSON_KEY, "reportingValues", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, OptionalConfigs.SKIP_JSON_KEY, C4Constants.LogDomain.DEFAULT, OptionalConfigs.OVERRIDE_ACTIVITY_FLAG_VALUE, C4Constants.LogDomain.DEFAULT, OptionalConfigs.DISPLAY_OPTIONS_JSON_KEY, "Lcom/disney/id/android/OptionalConfigs$DisplayOptions;", "(Lorg/json/JSONObject;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/disney/id/android/OptionalConfigs$DisplayOptions;)V", "<set-?>", "getAllowSkip", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDisplayOptions", "()Lcom/disney/id/android/OptionalConfigs$DisplayOptions;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "getOverrideActivityFlagValue", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getProvidedProfile", "()Lorg/json/JSONObject;", "reportingContext", "getReportingContext", "()Ljava/lang/String;", "reportingSource", "getReportingSource", "getReportingValues", "()Ljava/util/Map;", "suppressCreateAccount", "getSuppressCreateAccount", "equals", "other", "getReportingValuesJson", "getReportingValuesJson$OneID_release", "hashCode", "merge", "overlayOptions", "merge$OneID_release", "toJSON", "toJSON$OneID_release", "Companion", "DisplayOptions", "OptionalConfigsBuilder", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nOptionalConfigs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionalConfigs.kt\ncom/disney/id/android/OptionalConfigs\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,353:1\n1#2:354\n*E\n"})
public final class OptionalConfigs {

    @NotNull
    private static final String CSS_CONTEXT_JSON_KEY = "cssContext";

    @NotNull
    private static final String DARK_MODE_JSON_KEY = "darkMode";

    @NotNull
    private static final String DISPLAY_OPTIONS_JSON_KEY = "displayOptions";

    @NotNull
    private static final String OVERRIDE_ACTIVITY_FLAG_VALUE = "overrideActivityFlagValue";

    @NotNull
    private static final String PROVIDED_PROFILE_JSON_KEY = "providedProfile";

    @NotNull
    private static final String REPORTING_JSON_KEY = "reporting";
    private static final int REPORTING_KEY_SIZE_LIMIT = 30;
    private static final int REPORTING_SIZE_LIMIT = 10;
    private static final int REPORTING_VALUE_SIZE_LIMIT = 100;

    @NotNull
    private static final String SKIP_JSON_KEY = "allowSkip";

    @NotNull
    private static final String SUPPRESS_CREATE_ACCOUNT_JSON_KEY = "suppressCreateAccountOpt";

    @Nullable
    private Boolean allowSkip;

    @Nullable
    private DisplayOptions displayOptions;

    @Inject
    public Logger logger;

    @Nullable
    private Integer overrideActivityFlagValue;

    @Nullable
    private JSONObject providedProfile;

    @Nullable
    private String reportingContext;

    @Nullable
    private String reportingSource;

    @NotNull
    private Map<String, String> reportingValues;

    @Nullable
    private Boolean suppressCreateAccount;

    @Keep
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ0\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/id/android/OptionalConfigs$DisplayOptions;", C4Constants.LogDomain.DEFAULT, OptionalConfigs.DARK_MODE_JSON_KEY, C4Constants.LogDomain.DEFAULT, OptionalConfigs.CSS_CONTEXT_JSON_KEY, C4Constants.LogDomain.DEFAULT, "suppressCreateAccount", "(ZLjava/lang/String;Ljava/lang/Boolean;)V", "getCssContext", "()Ljava/lang/String;", "getDarkMode", "()Z", "getSuppressCreateAccount", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(ZLjava/lang/String;Ljava/lang/Boolean;)Lcom/disney/id/android/OptionalConfigs$DisplayOptions;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class DisplayOptions {

        @Nullable
        private final String cssContext;
        private final boolean darkMode;

        @Nullable
        private final Boolean suppressCreateAccount;

        public DisplayOptions(boolean z, @Nullable String str, @Nullable Boolean bool) {
            this.darkMode = z;
            this.cssContext = str;
            this.suppressCreateAccount = bool;
        }

        public static /* synthetic */ DisplayOptions copy$default(DisplayOptions displayOptions, boolean z, String str, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                z = displayOptions.darkMode;
            }
            if ((i & 2) != 0) {
                str = displayOptions.cssContext;
            }
            if ((i & 4) != 0) {
                bool = displayOptions.suppressCreateAccount;
            }
            return displayOptions.copy(z, str, bool);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getDarkMode() {
            return this.darkMode;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCssContext() {
            return this.cssContext;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getSuppressCreateAccount() {
            return this.suppressCreateAccount;
        }

        @NotNull
        public final DisplayOptions copy(boolean darkMode, @Nullable String cssContext, @Nullable Boolean suppressCreateAccount) {
            return new DisplayOptions(darkMode, cssContext, suppressCreateAccount);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayOptions)) {
                return false;
            }
            DisplayOptions displayOptions = (DisplayOptions) other;
            return this.darkMode == displayOptions.darkMode && Intrinsics.areEqual(this.cssContext, displayOptions.cssContext) && Intrinsics.areEqual(this.suppressCreateAccount, displayOptions.suppressCreateAccount);
        }

        @Nullable
        public final String getCssContext() {
            return this.cssContext;
        }

        public final boolean getDarkMode() {
            return this.darkMode;
        }

        @Nullable
        public final Boolean getSuppressCreateAccount() {
            return this.suppressCreateAccount;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.darkMode) * 31;
            String str = this.cssContext;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool = this.suppressCreateAccount;
            return iHashCode2 + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DisplayOptions(darkMode=" + this.darkMode + ", cssContext=" + this.cssContext + ", suppressCreateAccount=" + this.suppressCreateAccount + ")";
        }
    }

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\b\u0002\u0018\u0000 *2\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u001a\u001a\u00020\u001bJ+\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u001fJ\u0018\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000fH\u0002J\u0018\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u0018H\u0002J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u0018J\u001a\u0010\u0016\u001a\u00020\u00002\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180)R\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\t8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u0016\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u0017j\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/disney/id/android/OptionalConfigs$OptionalConfigsBuilder;", C4Constants.LogDomain.DEFAULT, "()V", OptionalConfigs.SKIP_JSON_KEY, C4Constants.LogDomain.DEFAULT, "Ljava/lang/Boolean;", OptionalConfigs.DISPLAY_OPTIONS_JSON_KEY, "Lcom/disney/id/android/OptionalConfigs$DisplayOptions;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", OptionalConfigs.OVERRIDE_ACTIVITY_FLAG_VALUE, C4Constants.LogDomain.DEFAULT, "Ljava/lang/Integer;", "pattern", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", OptionalConfigs.PROVIDED_PROFILE_JSON_KEY, "Lorg/json/JSONObject;", "reportingValues", "Ljava/util/HashMap;", C4Constants.LogDomain.DEFAULT, "Lkotlin/collections/HashMap;", "build", "Lcom/disney/id/android/OptionalConfigs;", OptionalConfigs.DARK_MODE_JSON_KEY, OptionalConfigs.CSS_CONTEXT_JSON_KEY, "suppressCreateAccount", "(ZLjava/lang/String;Ljava/lang/Boolean;)Lcom/disney/id/android/OptionalConfigs$OptionalConfigsBuilder;", "isReportingSizeInLimit", "existingSize", "additionalSize", "isReportingValueValid", "key", "value", "overrideActivityFlag", "reportingValue", "name", C4Constants.LogDomain.DEFAULT, "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nOptionalConfigs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionalConfigs.kt\ncom/disney/id/android/OptionalConfigs$OptionalConfigsBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,353:1\n1#2:354\n*E\n"})
    public static final class OptionalConfigsBuilder {
        private static final String TAG = OptionalConfigs.class.getSimpleName();

        @Nullable
        private Boolean allowSkip;

        @Nullable
        private DisplayOptions displayOptions;

        @Inject
        public Logger logger;

        @Nullable
        private Integer overrideActivityFlagValue;

        @Nullable
        private JSONObject providedProfile;

        @NotNull
        private final HashMap<String, String> reportingValues = new HashMap<>();
        private final Pattern pattern = Pattern.compile("[A-Za-z0-9_]+");

        public OptionalConfigsBuilder() {
            OneIDDagger.getComponent().inject(this);
        }

        public static /* synthetic */ OptionalConfigsBuilder displayOptions$default(OptionalConfigsBuilder optionalConfigsBuilder, boolean z, String str, Boolean bool, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                bool = null;
            }
            return optionalConfigsBuilder.displayOptions(z, str, bool);
        }

        private final boolean isReportingSizeInLimit(int existingSize, int additionalSize) {
            if (existingSize + additionalSize <= 10) {
                return true;
            }
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            Logger.DefaultImpls.e$default(logger$OneID_release, str, "There cannot be more than 10 reporting values.", null, 4, null);
            return false;
        }

        private final boolean isReportingValueValid(String key, String value) {
            if (key.length() > 30 || key.length() == 0) {
                Logger logger$OneID_release = getLogger$OneID_release();
                String str = TAG;
                Intrinsics.checkNotNullExpressionValue(str, "TAG");
                Logger.DefaultImpls.e$default(logger$OneID_release, str, "A reporting key must not be empty and must be less than 30 characters.", null, 4, null);
                return false;
            }
            if (value.length() > 100) {
                Logger logger$OneID_release2 = getLogger$OneID_release();
                String str2 = TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                Logger.DefaultImpls.e$default(logger$OneID_release2, str2, "A reporting value must be less than 100 characters.", null, 4, null);
                return false;
            }
            boolean zMatches = this.pattern.matcher(key).matches();
            if (!zMatches) {
                Logger logger$OneID_release3 = getLogger$OneID_release();
                String str3 = TAG;
                Intrinsics.checkNotNullExpressionValue(str3, "TAG");
                Logger.DefaultImpls.e$default(logger$OneID_release3, str3, "A reporting key can only contain alphanumerics and underscores", null, 4, null);
            }
            return zMatches;
        }

        @NotNull
        public final OptionalConfigsBuilder allowSkip(boolean allowSkip) {
            this.allowSkip = Boolean.valueOf(allowSkip);
            return this;
        }

        @NotNull
        public final OptionalConfigs build() {
            return new OptionalConfigs(this.providedProfile, this.reportingValues, this.allowSkip, this.overrideActivityFlagValue, this.displayOptions);
        }

        @NotNull
        public final OptionalConfigsBuilder displayOptions(boolean darkMode, @Nullable String cssContext, @Nullable Boolean suppressCreateAccount) {
            this.displayOptions = new DisplayOptions(darkMode, cssContext, suppressCreateAccount);
            return this;
        }

        @NotNull
        public final Logger getLogger$OneID_release() {
            Logger logger = this.logger;
            if (logger != null) {
                return logger;
            }
            Intrinsics.throwUninitializedPropertyAccessException("logger");
            return null;
        }

        @NotNull
        public final OptionalConfigsBuilder overrideActivityFlag(int overrideActivityFlagValue) {
            this.overrideActivityFlagValue = Integer.valueOf(overrideActivityFlagValue);
            return this;
        }

        @NotNull
        public final OptionalConfigsBuilder providedProfile(@NotNull JSONObject providedProfile) {
            Intrinsics.checkNotNullParameter(providedProfile, OptionalConfigs.PROVIDED_PROFILE_JSON_KEY);
            this.providedProfile = providedProfile;
            return this;
        }

        @NotNull
        public final OptionalConfigsBuilder reportingValue(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            if (isReportingSizeInLimit(this.reportingValues.size(), 1) && isReportingValueValid(name, value)) {
                this.reportingValues.put(name, value);
            }
            return this;
        }

        @NotNull
        public final OptionalConfigsBuilder reportingValues(@NotNull Map<String, String> reportingValues) {
            Intrinsics.checkNotNullParameter(reportingValues, "reportingValues");
            if (isReportingSizeInLimit(this.reportingValues.size(), reportingValues.size())) {
                for (Map.Entry<String, String> entry : reportingValues.entrySet()) {
                    if (!isReportingValueValid(entry.getKey(), entry.getValue())) {
                    }
                }
                this.reportingValues.putAll(reportingValues);
            }
            return this;
        }

        public final void setLogger$OneID_release(@NotNull Logger logger) {
            Intrinsics.checkNotNullParameter(logger, "<set-?>");
            this.logger = logger;
        }
    }

    public OptionalConfigs(@Nullable JSONObject jSONObject, @NotNull Map<String, String> map, @Nullable Boolean bool, @Nullable Integer num, @Nullable DisplayOptions displayOptions) {
        Intrinsics.checkNotNullParameter(map, "reportingValues");
        OneIDDagger.getComponent().inject(this);
        this.providedProfile = jSONObject;
        this.reportingValues = map;
        this.allowSkip = bool;
        this.overrideActivityFlagValue = num;
        this.displayOptions = displayOptions;
        this.suppressCreateAccount = displayOptions != null ? displayOptions.getSuppressCreateAccount() : null;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(OptionalConfigs.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.id.android.OptionalConfigs");
        OptionalConfigs optionalConfigs = (OptionalConfigs) other;
        return Intrinsics.areEqual(this.providedProfile, optionalConfigs.providedProfile) && Intrinsics.areEqual(this.allowSkip, optionalConfigs.allowSkip) && Intrinsics.areEqual(this.reportingValues, optionalConfigs.reportingValues) && Intrinsics.areEqual(this.overrideActivityFlagValue, optionalConfigs.overrideActivityFlagValue) && Intrinsics.areEqual(this.displayOptions, optionalConfigs.displayOptions);
    }

    @Nullable
    public final Boolean getAllowSkip() {
        return this.allowSkip;
    }

    @Nullable
    public final DisplayOptions getDisplayOptions() {
        return this.displayOptions;
    }

    @NotNull
    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    @Nullable
    public final Integer getOverrideActivityFlagValue() {
        return this.overrideActivityFlagValue;
    }

    @Nullable
    public final JSONObject getProvidedProfile() {
        return this.providedProfile;
    }

    @Nullable
    public final String getReportingContext() {
        return this.reportingValues.get(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    @Nullable
    public final String getReportingSource() {
        return this.reportingValues.get(OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
    }

    @NotNull
    public final Map<String, String> getReportingValues() {
        return this.reportingValues;
    }

    @NotNull
    public final JSONObject getReportingValuesJson$OneID_release() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!this.reportingValues.isEmpty()) {
            for (Map.Entry<String, String> entry : this.reportingValues.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        return jSONObject;
    }

    @Nullable
    public final Boolean getSuppressCreateAccount() {
        return this.suppressCreateAccount;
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

    @NotNull
    public final OptionalConfigs merge$OneID_release(@Nullable OptionalConfigs overlayOptions) {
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

    public final void setLogger$OneID_release(@NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "<set-?>");
        this.logger = logger;
    }

    @NotNull
    public final JSONObject toJSON$OneID_release() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = this.providedProfile;
        if (jSONObject2 != null) {
            jSONObject.put(PROVIDED_PROFILE_JSON_KEY, jSONObject2);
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
            jSONObject.put(SKIP_JSON_KEY, bool.booleanValue());
        }
        Integer num = this.overrideActivityFlagValue;
        if (num != null) {
            jSONObject.put(OVERRIDE_ACTIVITY_FLAG_VALUE, num.intValue());
        }
        if (this.displayOptions != null) {
            JSONObject jSONObject4 = new JSONObject();
            DisplayOptions displayOptions = this.displayOptions;
            jSONObject4.put(DARK_MODE_JSON_KEY, displayOptions != null ? Boolean.valueOf(displayOptions.getDarkMode()) : null);
            DisplayOptions displayOptions2 = this.displayOptions;
            jSONObject4.put(CSS_CONTEXT_JSON_KEY, displayOptions2 != null ? displayOptions2.getCssContext() : null);
            DisplayOptions displayOptions3 = this.displayOptions;
            jSONObject4.put(SUPPRESS_CREATE_ACCOUNT_JSON_KEY, displayOptions3 != null ? displayOptions3.getSuppressCreateAccount() : null);
            jSONObject.put(DISPLAY_OPTIONS_JSON_KEY, jSONObject4);
        }
        return jSONObject;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OptionalConfigs(@NotNull JSONObject jSONObject) throws JSONException {
        this(null, new HashMap(), null, null, null);
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        this.providedProfile = jSONObject.optJSONObject(PROVIDED_PROFILE_JSON_KEY);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("reporting");
        if (jSONObjectOptJSONObject != null) {
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                String string = jSONObjectOptJSONObject.getString(next);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                map.put(next, string);
            }
            this.reportingValues = map;
        }
        this.allowSkip = JSONExtensionsKt.getBooleanSafely(jSONObject, SKIP_JSON_KEY);
        this.overrideActivityFlagValue = JSONExtensionsKt.getIntSafely(jSONObject, OVERRIDE_ACTIVITY_FLAG_VALUE);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(DISPLAY_OPTIONS_JSON_KEY);
        if (jSONObjectOptJSONObject2 != null) {
            this.suppressCreateAccount = JSONExtensionsKt.getBooleanSafely(jSONObjectOptJSONObject2, SUPPRESS_CREATE_ACCOUNT_JSON_KEY);
            this.displayOptions = new DisplayOptions(jSONObjectOptJSONObject2.getBoolean(DARK_MODE_JSON_KEY), JSONExtensionsKt.getStringSafely(jSONObjectOptJSONObject2, CSS_CONTEXT_JSON_KEY), this.suppressCreateAccount);
        }
    }
}
