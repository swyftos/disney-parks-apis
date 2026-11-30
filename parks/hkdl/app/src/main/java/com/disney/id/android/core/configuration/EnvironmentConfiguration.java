package com.disney.id.android.core.configuration;

import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.ui.BiometricActivity;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \u00132\u00020\u0001:\u0004\u0010\u0011\u0012\u0013B1\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b\u0082\u0001\u0003\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/core/configuration/EnvironmentConfiguration;", "", "baseIdentityProviderURL", "", "baseOrchestrationURL", "feetURL", "baseUIURL", "dslURL", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBaseIdentityProviderURL", "()Ljava/lang/String;", "getBaseOrchestrationURL", "getFeetURL", "getBaseUIURL", "getDslURL", "DEV", "QA", "PROD", "Companion", "Lcom/disney/id/android/core/configuration/EnvironmentConfiguration$DEV;", "Lcom/disney/id/android/core/configuration/EnvironmentConfiguration$PROD;", "Lcom/disney/id/android/core/configuration/EnvironmentConfiguration$QA;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class EnvironmentConfiguration {
    public static final int $stable = 0;
    private static final String DSL_URL_DEV = "https://qa-disney.api.edge.bamgrid.com";
    private static final String DSL_URL_PROD = "https://disney.api.edge.bamgrid.com";
    private static final String DSL_URL_QA = "https://qa-disney.api.edge.bamgrid.com";
    private static final String FEET_URL_DEV = "https://feet-qa.segds.engsvc.go.com/";
    private static final String FEET_URL_PROD = "https://log.go.com/";
    private static final String FEET_URL_QA = "https://feet-stg.segds.engsvc.go.com/";
    private static final String IDENTITY_BASE_URL_DEV = "https://login-qa.disney.com";
    private static final String IDENTITY_BASE_URL_PROD = "https://login.disney.com";
    private static final String IDENTITY_BASE_URL_QA = "https://login-qa.disney.com";
    private static final String ORCHESTRATION_BASE_URL_DEV = "https://login-qa.disney.com";
    private static final String ORCHESTRATION_BASE_URL_PROD = "https://login.disney.com";
    private static final String ORCHESTRATION_BASE_URL_QA = "https://login-qa.disney.com";
    private static final String UI_BASE_URL_DEV = "https://login-dev.disneyaccount.com";
    private static final String UI_BASE_URL_PROD = "https://login.disney.com";
    private static final String UI_BASE_URL_QA = "https://login-qa.disney.com";

    @SerializedName("baseIdentityProviderURL")
    private final String baseIdentityProviderURL;

    @SerializedName("baseOrchestrationURL")
    private final String baseOrchestrationURL;

    @SerializedName("baseUIURL")
    private final String baseUIURL;

    @SerializedName("dslURL")
    private final String dslURL;

    @SerializedName("feetURL")
    private final String feetURL;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<Environment, EnvironmentConfiguration> data = MapsKt.mapOf(new Pair[]{TuplesKt.to(Environment.DEV.INSTANCE, DEV.INSTANCE), TuplesKt.to(Environment.QA.INSTANCE, QA.INSTANCE), TuplesKt.to(Environment.PROD.INSTANCE, PROD.INSTANCE)});

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0016H\u0002J\u000e\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0016J\u000e\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0016J\u000e\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0016J0\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\u0005J\u000e\u0010\"\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/id/android/core/configuration/EnvironmentConfiguration$Companion;", "", "<init>", "()V", "IDENTITY_BASE_URL_DEV", "", "IDENTITY_BASE_URL_QA", "IDENTITY_BASE_URL_PROD", "ORCHESTRATION_BASE_URL_DEV", "ORCHESTRATION_BASE_URL_QA", "ORCHESTRATION_BASE_URL_PROD", "FEET_URL_DEV", "FEET_URL_QA", "FEET_URL_PROD", "UI_BASE_URL_DEV", "UI_BASE_URL_QA", "UI_BASE_URL_PROD", "DSL_URL_DEV", "DSL_URL_QA", "DSL_URL_PROD", "data", "", "Lcom/disney/id/android/core/configuration/Environment;", "Lcom/disney/id/android/core/configuration/EnvironmentConfiguration;", "configurationFor", "environment", "identityURL", "orchestrationURL", "feetURL", "uiURL", BiometricActivity.EXTRA_LANGUAGE, "country", "clientId", LightboxActivity.UI_VERSION_EXTRA, "dslURL", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final EnvironmentConfiguration configurationFor(Environment environment) {
            EnvironmentConfiguration environmentConfiguration = (EnvironmentConfiguration) EnvironmentConfiguration.data.get(environment);
            return environmentConfiguration == null ? PROD.INSTANCE : environmentConfiguration;
        }

        public static /* synthetic */ String uiURL$default(Companion companion, Environment environment, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 16) != 0) {
                str4 = "v5";
            }
            return companion.uiURL(environment, str, str2, str3, str4);
        }

        public final String dslURL(Environment environment) {
            Intrinsics.checkNotNullParameter(environment, "environment");
            return configurationFor(environment).getDslURL();
        }

        public final String feetURL(Environment environment) {
            Intrinsics.checkNotNullParameter(environment, "environment");
            return configurationFor(environment).getFeetURL();
        }

        public final String identityURL(Environment environment) {
            Intrinsics.checkNotNullParameter(environment, "environment");
            return configurationFor(environment).getBaseIdentityProviderURL();
        }

        public final String orchestrationURL(Environment environment) {
            Intrinsics.checkNotNullParameter(environment, "environment");
            return configurationFor(environment).getBaseOrchestrationURL();
        }

        public final String uiURL(Environment environment, String language, String country, String clientId, String uiVersion) {
            Intrinsics.checkNotNullParameter(environment, "environment");
            Intrinsics.checkNotNullParameter(language, BiometricActivity.EXTRA_LANGUAGE);
            Intrinsics.checkNotNullParameter(country, "country");
            Intrinsics.checkNotNullParameter(clientId, "clientId");
            Intrinsics.checkNotNullParameter(uiVersion, LightboxActivity.UI_VERSION_EXTRA);
            return configurationFor(environment).getBaseUIURL() + "/" + language + "/" + country + "/" + clientId + "/" + uiVersion + "/bridge";
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/configuration/EnvironmentConfiguration$DEV;", "Lcom/disney/id/android/core/configuration/EnvironmentConfiguration;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DEV extends EnvironmentConfiguration {
        public static final int $stable = 0;
        public static final DEV INSTANCE = new DEV();

        private DEV() {
            super("https://login-qa.disney.com", "https://login-qa.disney.com", EnvironmentConfiguration.FEET_URL_DEV, EnvironmentConfiguration.UI_BASE_URL_DEV, "https://qa-disney.api.edge.bamgrid.com", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DEV);
        }

        public int hashCode() {
            return 20419148;
        }

        public String toString() {
            return "DEV";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/configuration/EnvironmentConfiguration$PROD;", "Lcom/disney/id/android/core/configuration/EnvironmentConfiguration;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PROD extends EnvironmentConfiguration {
        public static final int $stable = 0;
        public static final PROD INSTANCE = new PROD();

        private PROD() {
            super("https://login.disney.com", "https://login.disney.com", EnvironmentConfiguration.FEET_URL_PROD, "https://login.disney.com", EnvironmentConfiguration.DSL_URL_PROD, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROD);
        }

        public int hashCode() {
            return 633363424;
        }

        public String toString() {
            return "PROD";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/configuration/EnvironmentConfiguration$QA;", "Lcom/disney/id/android/core/configuration/EnvironmentConfiguration;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class QA extends EnvironmentConfiguration {
        public static final int $stable = 0;
        public static final QA INSTANCE = new QA();

        private QA() {
            super("https://login-qa.disney.com", "https://login-qa.disney.com", EnvironmentConfiguration.FEET_URL_QA, "https://login-qa.disney.com", "https://qa-disney.api.edge.bamgrid.com", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof QA);
        }

        public int hashCode() {
            return -1523361575;
        }

        public String toString() {
            return "QA";
        }
    }

    public /* synthetic */ EnvironmentConfiguration(String str, String str2, String str3, String str4, String str5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5);
    }

    public final String getBaseIdentityProviderURL() {
        return this.baseIdentityProviderURL;
    }

    public final String getBaseOrchestrationURL() {
        return this.baseOrchestrationURL;
    }

    public final String getBaseUIURL() {
        return this.baseUIURL;
    }

    public final String getDslURL() {
        return this.dslURL;
    }

    public final String getFeetURL() {
        return this.feetURL;
    }

    private EnvironmentConfiguration(String str, String str2, String str3, String str4, String str5) {
        this.baseIdentityProviderURL = str;
        this.baseOrchestrationURL = str2;
        this.feetURL = str3;
        this.baseUIURL = str4;
        this.dslURL = str5;
    }
}
