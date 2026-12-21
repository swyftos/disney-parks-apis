package com.disney.id.android;

import androidx.annotation.Keep;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnvironmentConfiguration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0081\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/disney/id/android/EnvironmentConfiguration;", "", "clientIDEnvKey", "", "logGoURL", "guestControllerURL", "bundlerURL", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBundlerURL", "()Ljava/lang/String;", "getClientIDEnvKey", "getGuestControllerURL", "getLogGoURL", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class EnvironmentConfiguration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final EnvironmentConfiguration PROD;
    private static final EnvironmentConfiguration QA;
    private static final EnvironmentConfiguration STG;
    private static final EnvironmentConfiguration VAL;
    private static final Map<OneID.Environment, EnvironmentConfiguration> data;
    private final String bundlerURL;
    private final String clientIDEnvKey;
    private final String guestControllerURL;
    private final String logGoURL;

    public static /* synthetic */ EnvironmentConfiguration copy$default(EnvironmentConfiguration environmentConfiguration, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = environmentConfiguration.clientIDEnvKey;
        }
        if ((i & 2) != 0) {
            str2 = environmentConfiguration.logGoURL;
        }
        if ((i & 4) != 0) {
            str3 = environmentConfiguration.guestControllerURL;
        }
        if ((i & 8) != 0) {
            str4 = environmentConfiguration.bundlerURL;
        }
        return environmentConfiguration.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientIDEnvKey() {
        return this.clientIDEnvKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLogGoURL() {
        return this.logGoURL;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGuestControllerURL() {
        return this.guestControllerURL;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBundlerURL() {
        return this.bundlerURL;
    }

    public final EnvironmentConfiguration copy(String clientIDEnvKey, String logGoURL, String guestControllerURL, String bundlerURL) {
        Intrinsics.checkNotNullParameter(clientIDEnvKey, "clientIDEnvKey");
        Intrinsics.checkNotNullParameter(logGoURL, "logGoURL");
        Intrinsics.checkNotNullParameter(guestControllerURL, "guestControllerURL");
        Intrinsics.checkNotNullParameter(bundlerURL, "bundlerURL");
        return new EnvironmentConfiguration(clientIDEnvKey, logGoURL, guestControllerURL, bundlerURL);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnvironmentConfiguration)) {
            return false;
        }
        EnvironmentConfiguration environmentConfiguration = (EnvironmentConfiguration) other;
        return Intrinsics.areEqual(this.clientIDEnvKey, environmentConfiguration.clientIDEnvKey) && Intrinsics.areEqual(this.logGoURL, environmentConfiguration.logGoURL) && Intrinsics.areEqual(this.guestControllerURL, environmentConfiguration.guestControllerURL) && Intrinsics.areEqual(this.bundlerURL, environmentConfiguration.bundlerURL);
    }

    public int hashCode() {
        return (((((this.clientIDEnvKey.hashCode() * 31) + this.logGoURL.hashCode()) * 31) + this.guestControllerURL.hashCode()) * 31) + this.bundlerURL.hashCode();
    }

    public String toString() {
        return "EnvironmentConfiguration(clientIDEnvKey=" + this.clientIDEnvKey + ", logGoURL=" + this.logGoURL + ", guestControllerURL=" + this.guestControllerURL + ", bundlerURL=" + this.bundlerURL + ")";
    }

    public EnvironmentConfiguration(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "clientIDEnvKey");
        Intrinsics.checkNotNullParameter(str2, "logGoURL");
        Intrinsics.checkNotNullParameter(str3, "guestControllerURL");
        Intrinsics.checkNotNullParameter(str4, "bundlerURL");
        this.clientIDEnvKey = str;
        this.logGoURL = str2;
        this.guestControllerURL = str3;
        this.bundlerURL = str4;
    }

    public final String getClientIDEnvKey() {
        return this.clientIDEnvKey;
    }

    public final String getLogGoURL() {
        return this.logGoURL;
    }

    public final String getGuestControllerURL() {
        return this.guestControllerURL;
    }

    public final String getBundlerURL() {
        return this.bundlerURL;
    }

    /* JADX INFO: compiled from: EnvironmentConfiguration.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/EnvironmentConfiguration$Companion;", "", "<init>", "()V", "Lcom/disney/id/android/OneID$Environment;", "environment", "Lcom/disney/id/android/EnvironmentConfiguration;", "configurationFor", "(Lcom/disney/id/android/OneID$Environment;)Lcom/disney/id/android/EnvironmentConfiguration;", "PROD", "Lcom/disney/id/android/EnvironmentConfiguration;", "getPROD", "()Lcom/disney/id/android/EnvironmentConfiguration;", "", Guest.DATA, "Ljava/util/Map;", "getData", "()Ljava/util/Map;", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EnvironmentConfiguration getPROD() {
            return EnvironmentConfiguration.PROD;
        }

        public final Map<OneID.Environment, EnvironmentConfiguration> getData() {
            return EnvironmentConfiguration.data;
        }

        public final EnvironmentConfiguration configurationFor(OneID.Environment environment) {
            Intrinsics.checkNotNullParameter(environment, "environment");
            EnvironmentConfiguration environmentConfiguration = getData().get(environment);
            return environmentConfiguration == null ? getPROD() : environmentConfiguration;
        }
    }

    static {
        EnvironmentConfiguration environmentConfiguration = new EnvironmentConfiguration("QA", "https://feet-qa.segds.engsvc.go.com/", "https://qa.registerdisney.go.com/jgc/v8/client/", "https://qa.cdn.registerdisney.go.com");
        QA = environmentConfiguration;
        EnvironmentConfiguration environmentConfiguration2 = new EnvironmentConfiguration("STAGE", "https://feet-stg.segds.engsvc.go.com/", "https://stg.registerdisney.go.com/jgc/v8/client/", "https://stg.cdn.registerdisney.go.com");
        STG = environmentConfiguration2;
        EnvironmentConfiguration environmentConfiguration3 = new EnvironmentConfiguration("VAL", "https://feet-qa.segds.engsvc.go.com/", "https://val.registerdisney.go.com/jgc/v8/client/", "https://val.cdn.registerdisney.go.com");
        VAL = environmentConfiguration3;
        EnvironmentConfiguration environmentConfiguration4 = new EnvironmentConfiguration("PROD", "https://log.go.com/", "https://registerdisney.go.com/jgc/v8/client/", "https://cdn.registerdisney.go.com");
        PROD = environmentConfiguration4;
        data = MapsKt.mapOf(new Pair[]{TuplesKt.to(OneID.Environment.QA, environmentConfiguration), TuplesKt.to(OneID.Environment.STG, environmentConfiguration2), TuplesKt.to(OneID.Environment.VAL, environmentConfiguration3), TuplesKt.to(OneID.Environment.PROD, environmentConfiguration4)});
    }
}
