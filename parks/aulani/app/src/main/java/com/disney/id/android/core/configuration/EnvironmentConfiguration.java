package com.disney.id.android.core.configuration;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.id.android.Guest;
import com.disney.id.android.core.scalp.IdentitySiteConfigHolder;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.wdpro.analytics.AnalyticsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Environment.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \u00132\u00020\u0001:\u0004\u0010\u0011\u0012\u0013B1\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b\u0082\u0001\u0003\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/core/configuration/EnvironmentConfiguration;", "", "clientIDEnvKey", "", "baseIdentityProviderURL", "baseOrchestrationURL", "feetURL", "baseUIURL", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClientIDEnvKey", "()Ljava/lang/String;", "getBaseIdentityProviderURL", "getBaseOrchestrationURL", "getFeetURL", "getBaseUIURL", AnalyticsConstants.CONFIG_DEV, "QA", AnalyticsConstants.CONFIG_PROD, "Companion", "Lcom/disney/id/android/core/configuration/EnvironmentConfiguration$DEV;", "Lcom/disney/id/android/core/configuration/EnvironmentConfiguration$PROD;", "Lcom/disney/id/android/core/configuration/EnvironmentConfiguration$QA;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class EnvironmentConfiguration {
    public static final int $stable = 0;
    private static final String FEET_URL_DEV = "https://feet-qa.segds.engsvc.go.com/";
    private static final String FEET_URL_PROD = "https://log.go.com/";
    private static final String FEET_URL_QA = "https://feet-stg.segds.engsvc.go.com/";
    private static final String IDENTITY_BASE_URL_DEV = "https://login-qa.disney.com";
    private static final String IDENTITY_BASE_URL_PROD = "https://login.disney.com";
    private static final String IDENTITY_BASE_URL_QA = "https://login-qa.disney.com";
    private static final String ORCHESTRATION_BASE_URL_DEV = "https://login-qa.disney.com/orchestration-adapter/v1/client/";
    private static final String ORCHESTRATION_BASE_URL_PROD = "https://login.disney.com/orchestration-adapter/v1/client/";
    private static final String ORCHESTRATION_BASE_URL_QA = "https://login-qa.disney.com/orchestration-adapter/v1/client/";
    private static final String UI_BASE_URL_DEV = "https://login-dev.disneyaccount.com";
    private static final String UI_BASE_URL_PROD = "https://login.disney.com";
    private static final String UI_BASE_URL_QA = "https://login-qa.disney.com";
    private final String baseIdentityProviderURL;
    private final String baseOrchestrationURL;
    private final String baseUIURL;
    private final String clientIDEnvKey;
    private final String feetURL;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<Environment, EnvironmentConfiguration> data = MapsKt.mapOf(new Pair[]{TuplesKt.to(Environment.DEV.INSTANCE, DEV.INSTANCE), TuplesKt.to(Environment.QA.INSTANCE, QA.INSTANCE), TuplesKt.to(Environment.PROD.INSTANCE, PROD.INSTANCE)});

    public /* synthetic */ EnvironmentConfiguration(String str, String str2, String str3, String str4, String str5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5);
    }

    private EnvironmentConfiguration(String str, String str2, String str3, String str4, String str5) {
        this.clientIDEnvKey = str;
        this.baseIdentityProviderURL = str2;
        this.baseOrchestrationURL = str3;
        this.feetURL = str4;
        this.baseUIURL = str5;
    }

    public final String getClientIDEnvKey() {
        return this.clientIDEnvKey;
    }

    public final String getBaseIdentityProviderURL() {
        return this.baseIdentityProviderURL;
    }

    public final String getBaseOrchestrationURL() {
        return this.baseOrchestrationURL;
    }

    public final String getFeetURL() {
        return this.feetURL;
    }

    public final String getBaseUIURL() {
        return this.baseUIURL;
    }

    /* JADX INFO: compiled from: Environment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/configuration/EnvironmentConfiguration$DEV;", "Lcom/disney/id/android/core/configuration/EnvironmentConfiguration;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class DEV extends EnvironmentConfiguration {
        public static final int $stable = 0;
        public static final DEV INSTANCE = new DEV();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DEV)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 20419148;
        }

        public String toString() {
            return AnalyticsConstants.CONFIG_DEV;
        }

        private DEV() {
            super(Environment.DEV.INSTANCE.getEnv(), "https://login-qa.disney.com", "https://login-qa.disney.com/orchestration-adapter/v1/client/", EnvironmentConfiguration.FEET_URL_DEV, EnvironmentConfiguration.UI_BASE_URL_DEV, null);
        }
    }

    /* JADX INFO: compiled from: Environment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/configuration/EnvironmentConfiguration$QA;", "Lcom/disney/id/android/core/configuration/EnvironmentConfiguration;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class QA extends EnvironmentConfiguration {
        public static final int $stable = 0;
        public static final QA INSTANCE = new QA();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QA)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1523361575;
        }

        public String toString() {
            return "QA";
        }

        private QA() {
            super(Environment.QA.INSTANCE.getEnv(), "https://login-qa.disney.com", "https://login-qa.disney.com/orchestration-adapter/v1/client/", EnvironmentConfiguration.FEET_URL_QA, "https://login-qa.disney.com", null);
        }
    }

    /* JADX INFO: compiled from: Environment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/configuration/EnvironmentConfiguration$PROD;", "Lcom/disney/id/android/core/configuration/EnvironmentConfiguration;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class PROD extends EnvironmentConfiguration {
        public static final int $stable = 0;
        public static final PROD INSTANCE = new PROD();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PROD)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 633363424;
        }

        public String toString() {
            return AnalyticsConstants.CONFIG_PROD;
        }

        private PROD() {
            super(Environment.PROD.INSTANCE.getEnv(), "https://login.disney.com", EnvironmentConfiguration.ORCHESTRATION_BASE_URL_PROD, EnvironmentConfiguration.FEET_URL_PROD, "https://login.disney.com", null);
        }
    }

    /* JADX INFO: compiled from: Environment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0013H\u0002J\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0013J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0013J\u000e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0013J0\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/id/android/core/configuration/EnvironmentConfiguration$Companion;", "", "<init>", "()V", "IDENTITY_BASE_URL_DEV", "", "IDENTITY_BASE_URL_QA", "IDENTITY_BASE_URL_PROD", "ORCHESTRATION_BASE_URL_DEV", "ORCHESTRATION_BASE_URL_QA", "ORCHESTRATION_BASE_URL_PROD", "FEET_URL_DEV", "FEET_URL_QA", "FEET_URL_PROD", "UI_BASE_URL_DEV", "UI_BASE_URL_QA", "UI_BASE_URL_PROD", Guest.DATA, "", "Lcom/disney/id/android/core/configuration/Environment;", "Lcom/disney/id/android/core/configuration/EnvironmentConfiguration;", "configurationFor", AssuranceConstants.DataStoreKeys.ENVIRONMENT, "identityURL", "orchestrationURL", "feetURL", "uiURL", "language", IdentitySiteConfigHolder.COUNTRY, "clientId", LightboxActivity.UI_VERSION_EXTRA, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final EnvironmentConfiguration configurationFor(Environment environment) {
            EnvironmentConfiguration environmentConfiguration = (EnvironmentConfiguration) EnvironmentConfiguration.data.get(environment);
            return environmentConfiguration == null ? PROD.INSTANCE : environmentConfiguration;
        }

        public final String identityURL(Environment environment) {
            Intrinsics.checkNotNullParameter(environment, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
            return configurationFor(environment).getBaseIdentityProviderURL();
        }

        public final String orchestrationURL(Environment environment) {
            Intrinsics.checkNotNullParameter(environment, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
            return configurationFor(environment).getBaseOrchestrationURL();
        }

        public final String feetURL(Environment environment) {
            Intrinsics.checkNotNullParameter(environment, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
            return configurationFor(environment).getFeetURL();
        }

        public static /* synthetic */ String uiURL$default(Companion companion, Environment environment, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 16) != 0) {
                str4 = "v5";
            }
            return companion.uiURL(environment, str, str2, str3, str4);
        }

        public final String uiURL(Environment environment, String language, String country, String clientId, String uiVersion) {
            Intrinsics.checkNotNullParameter(environment, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
            Intrinsics.checkNotNullParameter(language, "language");
            Intrinsics.checkNotNullParameter(country, IdentitySiteConfigHolder.COUNTRY);
            Intrinsics.checkNotNullParameter(clientId, "clientId");
            Intrinsics.checkNotNullParameter(uiVersion, LightboxActivity.UI_VERSION_EXTRA);
            return configurationFor(environment).getBaseUIURL() + "/" + language + "/" + country + "/" + clientId + "/" + uiVersion + "/bridge";
        }
    }
}
