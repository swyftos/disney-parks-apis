package com.disney.id.android.core.configuration;

import android.util.Base64;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.biometrics.IdentityBiometricSupport;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.utilities.GsonUtils;
import com.disney.id.android.core.utilities.MapExtensionsKt;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 /2\u00020\u0001:\u0003/01BI\b\u0000\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\r\u0010$\u001a\u00020\u0004H\u0000¢\u0006\u0002\b%J\u000f\u0010&\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0002\b'J\u0017\u0010(\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0002\b*J\u0013\u0010+\u001a\u00020\n2\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010-\u001a\u00020\u0006H\u0016J\b\u0010.\u001a\u00020\u0004H\u0016R$\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u0004\u0018\u00010!8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u00062"}, d2 = {"Lcom/disney/id/android/core/configuration/IdentityOptions;", C4Constants.LogDomain.DEFAULT, "reportingValues", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "overrideActivityFlagValue", C4Constants.LogDomain.DEFAULT, "displayOptions", "Lcom/disney/id/android/core/configuration/IdentityOptions$DisplayOptions;", "passwordlessSupported", C4Constants.LogDomain.DEFAULT, IdentityBiometricSupport.LOGIN_VALUE, "<init>", "(Ljava/util/Map;Ljava/lang/Integer;Lcom/disney/id/android/core/configuration/IdentityOptions$DisplayOptions;ZLjava/lang/String;)V", "getReportingValues", "()Ljava/util/Map;", "getOverrideActivityFlagValue", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDisplayOptions", "()Lcom/disney/id/android/core/configuration/IdentityOptions$DisplayOptions;", "getPasswordlessSupported", "()Z", "getLoginValue", "()Ljava/lang/String;", "reportingSource", "getReportingSource$IdentitySDK_release", "reportingContext", "getReportingContext$IdentitySDK_release", "suppressCreateAccount", "getSuppressCreateAccount$IdentitySDK_release", "()Ljava/lang/Boolean;", "platform", "Lcom/disney/id/android/core/configuration/PlatformExperience;", "getPlatform$IdentitySDK_release", "()Lcom/disney/id/android/core/configuration/PlatformExperience;", "generateReportingValueString", "generateReportingValueString$IdentitySDK_release", "generateReportingValueBase64String", "generateReportingValueBase64String$IdentitySDK_release", "merge", "overlayOptions", "merge$IdentitySDK_release", "equals", "other", "hashCode", "toString", "Companion", "IdentityOptionsBuilder", "DisplayOptions", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nIdentityOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityOptions.kt\ncom/disney/id/android/core/configuration/IdentityOptions\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,352:1\n216#2,2:353\n*S KotlinDebug\n*F\n+ 1 IdentityOptions.kt\ncom/disney/id/android/core/configuration/IdentityOptions\n*L\n55#1:353,2\n*E\n"})
public final class IdentityOptions {

    @NotNull
    private static final String CONTEXT = "context";
    private static final int REPORTING_KEY_SIZE_LIMIT = 30;
    private static final int REPORTING_SIZE_LIMIT = 10;
    private static final int REPORTING_VALUE_SIZE_LIMIT = 100;

    @NotNull
    private static final String SOURCE = "source";

    @SerializedName("displayOptions")
    @Nullable
    private final DisplayOptions displayOptions;

    @SerializedName(IdentityBiometricSupport.LOGIN_VALUE)
    @Nullable
    private final String loginValue;

    @SerializedName("overrideActivityFlagValue")
    @Nullable
    private final Integer overrideActivityFlagValue;

    @SerializedName("passwordlessSupported")
    private final boolean passwordlessSupported;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_REPORTING)
    @Nullable
    private final Map<String, String> reportingValues;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/id/android/core/configuration/IdentityOptions$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "REPORTING_SIZE_LIMIT", C4Constants.LogDomain.DEFAULT, "REPORTING_VALUE_SIZE_LIMIT", "REPORTING_KEY_SIZE_LIMIT", "SOURCE", C4Constants.LogDomain.DEFAULT, "CONTEXT", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0010HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/core/configuration/IdentityOptions$DisplayOptions;", C4Constants.LogDomain.DEFAULT, "darkTheme", C4Constants.LogDomain.DEFAULT, "suppressCreateAccount", "platform", "Lcom/disney/id/android/core/configuration/PlatformExperience;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/id/android/core/configuration/PlatformExperience;)V", "getDarkTheme", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSuppressCreateAccount", "getPlatform", "()Lcom/disney/id/android/core/configuration/PlatformExperience;", "clientCapabilitiesBase64", C4Constants.LogDomain.DEFAULT, "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/id/android/core/configuration/PlatformExperience;)Lcom/disney/id/android/core/configuration/IdentityOptions$DisplayOptions;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @Instrumented
    public static final /* data */ class DisplayOptions {
        public static final int $stable = 0;

        @NotNull
        private static final String CAN_REGISTER_ACCOUNT_KEY = "canRegAcc";

        @NotNull
        private static final String PLATFORM_EXPERIENCE_KEY = "exp";

        @NotNull
        private static final String SUPPORTS_FINISH_AUTHORIZE_KEY = "supportsFinishAuthorize";

        @NotNull
        private static final String SUPPORTS_RECAPTCHA_ACTION_KEY = "supportsRecaptchaAction";

        @NotNull
        private static final String VERSION_KEY = "v";

        @NotNull
        private static final String VERSION_VALUE = "1.0.0";

        @SerializedName("darkTheme")
        @Nullable
        private final Boolean darkTheme;

        @SerializedName("platform")
        @Nullable
        private final PlatformExperience platform;

        @SerializedName("suppressCreateAccountOpt")
        @Nullable
        private final Boolean suppressCreateAccount;

        public DisplayOptions(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable PlatformExperience platformExperience) {
            this.darkTheme = bool;
            this.suppressCreateAccount = bool2;
            this.platform = platformExperience;
        }

        public static /* synthetic */ DisplayOptions copy$default(DisplayOptions displayOptions, Boolean bool, Boolean bool2, PlatformExperience platformExperience, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = displayOptions.darkTheme;
            }
            if ((i & 2) != 0) {
                bool2 = displayOptions.suppressCreateAccount;
            }
            if ((i & 4) != 0) {
                platformExperience = displayOptions.platform;
            }
            return displayOptions.copy(bool, bool2, platformExperience);
        }

        @Nullable
        public final String clientCapabilitiesBase64() {
            PlatformExperience platformExperience = this.platform;
            if (platformExperience == null) {
                return null;
            }
            Boolean bool = this.suppressCreateAccount;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            Pair pair = TuplesKt.to("v", "1.0.0");
            Pair pair2 = TuplesKt.to("exp", platformExperience.getValue());
            Pair pair3 = TuplesKt.to("canRegAcc", Boolean.valueOf(!zBooleanValue));
            Boolean bool2 = Boolean.TRUE;
            Map mapMapOf = MapsKt.mapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to(SUPPORTS_FINISH_AUTHORIZE_KEY, bool2), TuplesKt.to(SUPPORTS_RECAPTCHA_ACTION_KEY, bool2)});
            try {
                Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
                String json = gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(mapMapOf) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, mapMapOf);
                Intrinsics.checkNotNull(json);
                byte[] bytes = json.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                return Base64.encodeToString(bytes, 2);
            } catch (Exception unused) {
                return null;
            }
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getDarkTheme() {
            return this.darkTheme;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Boolean getSuppressCreateAccount() {
            return this.suppressCreateAccount;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final PlatformExperience getPlatform() {
            return this.platform;
        }

        @NotNull
        public final DisplayOptions copy(@Nullable Boolean darkTheme, @Nullable Boolean suppressCreateAccount, @Nullable PlatformExperience platform) {
            return new DisplayOptions(darkTheme, suppressCreateAccount, platform);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayOptions)) {
                return false;
            }
            DisplayOptions displayOptions = (DisplayOptions) other;
            return Intrinsics.areEqual(this.darkTheme, displayOptions.darkTheme) && Intrinsics.areEqual(this.suppressCreateAccount, displayOptions.suppressCreateAccount) && this.platform == displayOptions.platform;
        }

        @Nullable
        public final Boolean getDarkTheme() {
            return this.darkTheme;
        }

        @Nullable
        public final PlatformExperience getPlatform() {
            return this.platform;
        }

        @Nullable
        public final Boolean getSuppressCreateAccount() {
            return this.suppressCreateAccount;
        }

        public int hashCode() {
            Boolean bool = this.darkTheme;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.suppressCreateAccount;
            int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            PlatformExperience platformExperience = this.platform;
            return iHashCode2 + (platformExperience != null ? platformExperience.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DisplayOptions(darkTheme=" + this.darkTheme + ", suppressCreateAccount=" + this.suppressCreateAccount + ", platform=" + this.platform + ")";
        }
    }

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\fJ\u001a\u0010\n\u001a\u00020\u00002\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u001fJ/\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\u0002\u0010$J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\fJ\u0018\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000fH\u0002J\u0018\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\fH\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u0018*\u0004\u0018\u00010\u00170\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/disney/id/android/core/configuration/IdentityOptions$IdentityOptionsBuilder;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "reportingValues", "Ljava/util/HashMap;", C4Constants.LogDomain.DEFAULT, "Lkotlin/collections/HashMap;", "overrideActivityFlagValue", C4Constants.LogDomain.DEFAULT, "Ljava/lang/Integer;", "displayOptions", "Lcom/disney/id/android/core/configuration/IdentityOptions$DisplayOptions;", "passwordlessSupported", C4Constants.LogDomain.DEFAULT, IdentityBiometricSupport.LOGIN_VALUE, "pattern", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "build", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "overrideActivityFlag", "reportingValue", "name", "value", C4Constants.LogDomain.DEFAULT, "darkTheme", "suppressCreateAccount", "platform", "Lcom/disney/id/android/core/configuration/PlatformExperience;", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/id/android/core/configuration/PlatformExperience;)Lcom/disney/id/android/core/configuration/IdentityOptions$IdentityOptionsBuilder;", "enabled", "isReportingSizeInLimit", "existingSize", "additionalSize", "isReportingValueValid", "key", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nIdentityOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityOptions.kt\ncom/disney/id/android/core/configuration/IdentityOptions$IdentityOptionsBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,352:1\n1#2:353\n*E\n"})
    public static final class IdentityOptionsBuilder {

        @NotNull
        private static final String TAG = "IdentityOptions";

        @Nullable
        private DisplayOptions displayOptions;

        @Nullable
        private String loginValue;

        @Nullable
        private Integer overrideActivityFlagValue;
        private boolean passwordlessSupported;
        private final Pattern pattern;

        @NotNull
        private final HashMap<String, String> reportingValues;

        @Inject
        public Stumper stumper;

        @NotNull
        private static final Companion Companion = new Companion(null);
        public static final int $stable = 8;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/id/android/core/configuration/IdentityOptions$IdentityOptionsBuilder$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "TAG", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        private static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        public IdentityOptionsBuilder() {
            DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
            this.reportingValues = new HashMap<>();
            this.pattern = Pattern.compile("[A-Za-z0-9_]+");
        }

        public static /* synthetic */ IdentityOptionsBuilder displayOptions$default(IdentityOptionsBuilder identityOptionsBuilder, Boolean bool, Boolean bool2, PlatformExperience platformExperience, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = null;
            }
            if ((i & 2) != 0) {
                bool2 = null;
            }
            if ((i & 4) != 0) {
                platformExperience = null;
            }
            return identityOptionsBuilder.displayOptions(bool, bool2, platformExperience);
        }

        private final boolean isReportingSizeInLimit(int existingSize, int additionalSize) {
            if (existingSize + additionalSize <= 10) {
                return true;
            }
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "There cannot be more than 10 reporting values.", null, null, 12, null);
            return false;
        }

        private final boolean isReportingValueValid(String key, String value) {
            if (key.length() > 30 || key.length() == 0) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "A reporting key must not be empty and must be less than 30 characters.", null, null, 12, null);
                return false;
            }
            if (value.length() > 100) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "A reporting value must be less than 100 characters.", null, null, 12, null);
                return false;
            }
            boolean zMatches = this.pattern.matcher(key).matches();
            if (!zMatches) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "A reporting key can only contain alphanumerics and underscores", null, null, 12, null);
            }
            return zMatches;
        }

        @NotNull
        public final IdentityOptions build() {
            return this.reportingValues.isEmpty() ? new IdentityOptions(null, this.overrideActivityFlagValue, this.displayOptions, this.passwordlessSupported, this.loginValue) : new IdentityOptions(this.reportingValues, this.overrideActivityFlagValue, this.displayOptions, this.passwordlessSupported, this.loginValue);
        }

        @NotNull
        public final IdentityOptionsBuilder displayOptions(@Nullable Boolean darkTheme, @Nullable Boolean suppressCreateAccount, @Nullable PlatformExperience platform) {
            this.displayOptions = new DisplayOptions(darkTheme, suppressCreateAccount, platform);
            return this;
        }

        @NotNull
        public final Stumper getStumper$IdentitySDK_release() {
            Stumper stumper = this.stumper;
            if (stumper != null) {
                return stumper;
            }
            Intrinsics.throwUninitializedPropertyAccessException("stumper");
            return null;
        }

        @NotNull
        public final IdentityOptionsBuilder loginValue(@NotNull String loginValue) {
            Intrinsics.checkNotNullParameter(loginValue, IdentityBiometricSupport.LOGIN_VALUE);
            String string = StringsKt.trim(loginValue).toString();
            if (string.length() == 0) {
                string = null;
            }
            this.loginValue = string;
            return this;
        }

        @NotNull
        public final IdentityOptionsBuilder overrideActivityFlag(int overrideActivityFlagValue) {
            this.overrideActivityFlagValue = Integer.valueOf(overrideActivityFlagValue);
            return this;
        }

        @NotNull
        public final IdentityOptionsBuilder passwordlessSupported(boolean enabled) {
            this.passwordlessSupported = enabled;
            return this;
        }

        @NotNull
        public final IdentityOptionsBuilder reportingValue(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            if (isReportingSizeInLimit(this.reportingValues.size(), 1) && isReportingValueValid(name, value)) {
                this.reportingValues.put(name, value);
            }
            return this;
        }

        @NotNull
        public final IdentityOptionsBuilder reportingValues(@NotNull Map<String, String> reportingValues) {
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

        public final void setStumper$IdentitySDK_release(@NotNull Stumper stumper) {
            Intrinsics.checkNotNullParameter(stumper, "<set-?>");
            this.stumper = stumper;
        }
    }

    public IdentityOptions(@Nullable Map<String, String> map, @Nullable Integer num, @Nullable DisplayOptions displayOptions, boolean z, @Nullable String str) {
        this.reportingValues = map;
        this.overrideActivityFlagValue = num;
        this.displayOptions = displayOptions;
        this.passwordlessSupported = z;
        this.loginValue = str;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(IdentityOptions.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.id.android.core.configuration.IdentityOptions");
        IdentityOptions identityOptions = (IdentityOptions) other;
        return MapExtensionsKt.isEqualTo(this.reportingValues, identityOptions.reportingValues) && Intrinsics.areEqual(this.overrideActivityFlagValue, identityOptions.overrideActivityFlagValue) && Intrinsics.areEqual(this.displayOptions, identityOptions.displayOptions) && this.passwordlessSupported == identityOptions.passwordlessSupported && Intrinsics.areEqual(this.loginValue, identityOptions.loginValue);
    }

    @Nullable
    public final String generateReportingValueBase64String$IdentitySDK_release() {
        try {
            Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            Map<String, String> map = this.reportingValues;
            String json = gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(map) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, map);
            Intrinsics.checkNotNull(json);
            byte[] bytes = json.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return Base64.encodeToString(bytes, 2);
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    public final String generateReportingValueString$IdentitySDK_release() {
        StringBuilder sb = new StringBuilder();
        Map<String, String> map = this.reportingValues;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (!Intrinsics.areEqual(key, "source") && !Intrinsics.areEqual(key, "context")) {
                    sb.append(entry.getKey());
                    sb.append("(");
                    sb.append(entry.getValue());
                    sb.append("),");
                }
            }
        }
        return StringsKt.removeSuffix(sb, ",").toString();
    }

    @Nullable
    public final DisplayOptions getDisplayOptions() {
        return this.displayOptions;
    }

    @Nullable
    public final String getLoginValue() {
        return this.loginValue;
    }

    @Nullable
    public final Integer getOverrideActivityFlagValue() {
        return this.overrideActivityFlagValue;
    }

    public final boolean getPasswordlessSupported() {
        return this.passwordlessSupported;
    }

    @Nullable
    public final PlatformExperience getPlatform$IdentitySDK_release() {
        DisplayOptions displayOptions = this.displayOptions;
        if (displayOptions != null) {
            return displayOptions.getPlatform();
        }
        return null;
    }

    @Nullable
    public final String getReportingContext$IdentitySDK_release() {
        Map<String, String> map = this.reportingValues;
        if (map != null) {
            return (String) MapsKt.getValue(map, "context");
        }
        return null;
    }

    @Nullable
    public final String getReportingSource$IdentitySDK_release() {
        Map<String, String> map = this.reportingValues;
        if (map != null) {
            return (String) MapsKt.getValue(map, "source");
        }
        return null;
    }

    @Nullable
    public final Map<String, String> getReportingValues() {
        return this.reportingValues;
    }

    @Nullable
    public final Boolean getSuppressCreateAccount$IdentitySDK_release() {
        DisplayOptions displayOptions = this.displayOptions;
        if (displayOptions != null) {
            return displayOptions.getSuppressCreateAccount();
        }
        return null;
    }

    public int hashCode() {
        Integer num = this.overrideActivityFlagValue;
        int iHashCode = (num != null ? num.hashCode() : 0) * 31;
        Map<String, String> map = this.reportingValues;
        int hashCode = (iHashCode + (map != null ? MapExtensionsKt.toHashCode(map) : 0)) * 31;
        DisplayOptions displayOptions = this.displayOptions;
        int iHashCode2 = (((hashCode + (displayOptions != null ? displayOptions.hashCode() : 0)) * 31) + Boolean.hashCode(this.passwordlessSupported)) * 31;
        String str = this.loginValue;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final IdentityOptions merge$IdentitySDK_release(@Nullable IdentityOptions overlayOptions) {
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
        boolean z = overlayOptions.passwordlessSupported;
        String str = overlayOptions.loginValue;
        if (str == null) {
            str = this.loginValue;
        }
        return new IdentityOptions(map2, num, displayOptions, z, str);
    }

    @NotNull
    public String toString() {
        String str;
        String str2 = this.loginValue;
        if (str2 != null) {
            str = StringsKt.take(str2, 3) + "*****";
        } else {
            str = "null";
        }
        return "IdentityOptions(reportingValues=" + this.reportingValues + ", overrideActivityFlagValue=" + this.overrideActivityFlagValue + ", displayOptions=" + this.displayOptions + ", passwordlessSupported=" + this.passwordlessSupported + ", loginValue=" + str + ")";
    }

    public /* synthetic */ IdentityOptions(Map map, Integer num, DisplayOptions displayOptions, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, num, displayOptions, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : str);
    }
}
