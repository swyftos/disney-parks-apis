package com.disney.id.android;

import androidx.annotation.Keep;
import java.util.Map;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: EnvironmentConfiguration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n¨\u0006\u001f"}, d2 = {"Lcom/disney/id/android/EnvironmentConfiguration;", "", "", "clientIDEnvKey", "logGoURL", "guestControllerURL", "bundlerURL", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/id/android/EnvironmentConfiguration;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getClientIDEnvKey", "getLogGoURL", "getGuestControllerURL", "getBundlerURL", "Companion", "a", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class EnvironmentConfiguration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final EnvironmentConfiguration EDNA;
    private static final EnvironmentConfiguration PROD;
    private static final EnvironmentConfiguration QA;
    private static final EnvironmentConfiguration STG;
    private static final EnvironmentConfiguration VAL;
    private static final Map<C2552p.c, EnvironmentConfiguration> data;
    private final String bundlerURL;
    private final String clientIDEnvKey;
    private final String guestControllerURL;
    private final String logGoURL;

    /* JADX INFO: renamed from: com.disney.id.android.EnvironmentConfiguration$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnvironmentConfiguration.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/EnvironmentConfiguration$a;", "", "<init>", "()V", "Lcom/disney/id/android/p$c;", "environment", "Lcom/disney/id/android/EnvironmentConfiguration;", "a", "(Lcom/disney/id/android/p$c;)Lcom/disney/id/android/EnvironmentConfiguration;", "PROD", "Lcom/disney/id/android/EnvironmentConfiguration;", "c", "()Lcom/disney/id/android/EnvironmentConfiguration;", "", Guest.DATA, "Ljava/util/Map;", "b", "()Ljava/util/Map;", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final EnvironmentConfiguration a(C2552p.c environment) {
            C4448t.f(environment, "environment");
            EnvironmentConfiguration environmentConfiguration = b().get(environment);
            return environmentConfiguration == null ? c() : environmentConfiguration;
        }

        public final Map<C2552p.c, EnvironmentConfiguration> b() {
            return EnvironmentConfiguration.data;
        }

        public final EnvironmentConfiguration c() {
            return EnvironmentConfiguration.PROD;
        }

        private Companion() {
        }
    }

    static {
        EnvironmentConfiguration environmentConfiguration = new EnvironmentConfiguration("QA", "https://feet-qa.segds.engsvc.go.com/", "https://qa.registerdisney.go.com/jgc/v8/client/", "https://edna.cdn.registerdisney.go.com");
        EDNA = environmentConfiguration;
        EnvironmentConfiguration environmentConfiguration2 = new EnvironmentConfiguration("QA", "https://feet-qa.segds.engsvc.go.com/", "https://qa.registerdisney.go.com/jgc/v8/client/", "https://qa.cdn.registerdisney.go.com");
        QA = environmentConfiguration2;
        EnvironmentConfiguration environmentConfiguration3 = new EnvironmentConfiguration("STAGE", "https://feet-stg.segds.engsvc.go.com/", "https://stg.registerdisney.go.com/jgc/v8/client/", "https://stg.cdn.registerdisney.go.com");
        STG = environmentConfiguration3;
        EnvironmentConfiguration environmentConfiguration4 = new EnvironmentConfiguration("VAL", "https://feet-qa.segds.engsvc.go.com/", "https://val.registerdisney.go.com/jgc/v8/client/", "https://val.cdn.registerdisney.go.com");
        VAL = environmentConfiguration4;
        EnvironmentConfiguration environmentConfiguration5 = new EnvironmentConfiguration("PROD", "https://log.go.com/", "https://registerdisney.go.com/jgc/v8/client/", "https://cdn.registerdisney.go.com");
        PROD = environmentConfiguration5;
        data = p144kotlin.collections.M.k(p337za.w.a(C2552p.c.EDNA, environmentConfiguration), p337za.w.a(C2552p.c.QA, environmentConfiguration2), p337za.w.a(C2552p.c.STG, environmentConfiguration3), p337za.w.a(C2552p.c.VAL, environmentConfiguration4), p337za.w.a(C2552p.c.PROD, environmentConfiguration5));
    }

    public EnvironmentConfiguration(String clientIDEnvKey, String logGoURL, String guestControllerURL, String bundlerURL) {
        C4448t.f(clientIDEnvKey, "clientIDEnvKey");
        C4448t.f(logGoURL, "logGoURL");
        C4448t.f(guestControllerURL, "guestControllerURL");
        C4448t.f(bundlerURL, "bundlerURL");
        this.clientIDEnvKey = clientIDEnvKey;
        this.logGoURL = logGoURL;
        this.guestControllerURL = guestControllerURL;
        this.bundlerURL = bundlerURL;
    }

    public static /* synthetic */ EnvironmentConfiguration copy$default(EnvironmentConfiguration environmentConfiguration, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = environmentConfiguration.clientIDEnvKey;
        }
        if ((i10 & 2) != 0) {
            str2 = environmentConfiguration.logGoURL;
        }
        if ((i10 & 4) != 0) {
            str3 = environmentConfiguration.guestControllerURL;
        }
        if ((i10 & 8) != 0) {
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
        C4448t.f(clientIDEnvKey, "clientIDEnvKey");
        C4448t.f(logGoURL, "logGoURL");
        C4448t.f(guestControllerURL, "guestControllerURL");
        C4448t.f(bundlerURL, "bundlerURL");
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
        return C4448t.a(this.clientIDEnvKey, environmentConfiguration.clientIDEnvKey) && C4448t.a(this.logGoURL, environmentConfiguration.logGoURL) && C4448t.a(this.guestControllerURL, environmentConfiguration.guestControllerURL) && C4448t.a(this.bundlerURL, environmentConfiguration.bundlerURL);
    }

    public final String getBundlerURL() {
        return this.bundlerURL;
    }

    public final String getClientIDEnvKey() {
        return this.clientIDEnvKey;
    }

    public final String getGuestControllerURL() {
        return this.guestControllerURL;
    }

    public final String getLogGoURL() {
        return this.logGoURL;
    }

    public int hashCode() {
        return (((((this.clientIDEnvKey.hashCode() * 31) + this.logGoURL.hashCode()) * 31) + this.guestControllerURL.hashCode()) * 31) + this.bundlerURL.hashCode();
    }

    public String toString() {
        return "EnvironmentConfiguration(clientIDEnvKey=" + this.clientIDEnvKey + ", logGoURL=" + this.logGoURL + ", guestControllerURL=" + this.guestControllerURL + ", bundlerURL=" + this.bundlerURL + ")";
    }
}
