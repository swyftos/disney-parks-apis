package com.disney.flutter.oneid_flutter.model;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.id.android.OneID;
import io.flutter.plugin.common.MethodCall;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneIDConfiguration.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/flutter/oneid_flutter/model/OneIDConfiguration;", "", "clientId", "", "cssOverrideUrl", AssuranceConstants.DataStoreKeys.ENVIRONMENT, "Lcom/disney/id/android/OneID$Environment;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/OneID$Environment;)V", "getClientId", "()Ljava/lang/String;", "getCssOverrideUrl", "getEnvironment", "()Lcom/disney/id/android/OneID$Environment;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "oneid_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class OneIDConfiguration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String clientId;
    private final String cssOverrideUrl;
    private final OneID.Environment environment;

    public static /* synthetic */ OneIDConfiguration copy$default(OneIDConfiguration oneIDConfiguration, String str, String str2, OneID.Environment environment, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oneIDConfiguration.clientId;
        }
        if ((i & 2) != 0) {
            str2 = oneIDConfiguration.cssOverrideUrl;
        }
        if ((i & 4) != 0) {
            environment = oneIDConfiguration.environment;
        }
        return oneIDConfiguration.copy(str, str2, environment);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCssOverrideUrl() {
        return this.cssOverrideUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OneID.Environment getEnvironment() {
        return this.environment;
    }

    public final OneIDConfiguration copy(String clientId, String cssOverrideUrl, OneID.Environment environment) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(environment, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
        return new OneIDConfiguration(clientId, cssOverrideUrl, environment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneIDConfiguration)) {
            return false;
        }
        OneIDConfiguration oneIDConfiguration = (OneIDConfiguration) other;
        return Intrinsics.areEqual(this.clientId, oneIDConfiguration.clientId) && Intrinsics.areEqual(this.cssOverrideUrl, oneIDConfiguration.cssOverrideUrl) && this.environment == oneIDConfiguration.environment;
    }

    public int hashCode() {
        int iHashCode = this.clientId.hashCode() * 31;
        String str = this.cssOverrideUrl;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.environment.hashCode();
    }

    public String toString() {
        return "OneIDConfiguration(clientId=" + this.clientId + ", cssOverrideUrl=" + this.cssOverrideUrl + ", environment=" + this.environment + ")";
    }

    public OneIDConfiguration(String str, String str2, OneID.Environment environment) {
        Intrinsics.checkNotNullParameter(str, "clientId");
        Intrinsics.checkNotNullParameter(environment, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
        this.clientId = str;
        this.cssOverrideUrl = str2;
        this.environment = environment;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getCssOverrideUrl() {
        return this.cssOverrideUrl;
    }

    public final OneID.Environment getEnvironment() {
        return this.environment;
    }

    /* JADX INFO: compiled from: OneIDConfiguration.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\f"}, d2 = {"Lcom/disney/flutter/oneid_flutter/model/OneIDConfiguration$Companion;", "", "<init>", "()V", "fromCall", "Lcom/disney/flutter/oneid_flutter/model/OneIDConfiguration;", "call", "Lio/flutter/plugin/common/MethodCall;", "getEnvironment", "Lcom/disney/id/android/OneID$Environment;", AssuranceConstants.DataStoreKeys.ENVIRONMENT, "", "oneid_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OneIDConfiguration fromCall(MethodCall call) {
            Intrinsics.checkNotNullParameter(call, "call");
            if (!call.hasArgument("clientId") || !call.hasArgument(AssuranceConstants.DataStoreKeys.ENVIRONMENT)) {
                return null;
            }
            String str = (String) call.argument("clientId");
            if (str == null) {
                str = "";
            }
            String str2 = (String) call.argument("cssOverrideUrl");
            String str3 = (String) call.argument(AssuranceConstants.DataStoreKeys.ENVIRONMENT);
            return new OneIDConfiguration(str, str2, getEnvironment(str3 != null ? str3 : ""));
        }

        private final OneID.Environment getEnvironment(String environment) throws Exception {
            int iHashCode = environment.hashCode();
            if (iHashCode != 3600) {
                if (iHashCode != 114214) {
                    if (iHashCode == 3449687 && environment.equals("prod")) {
                        return OneID.Environment.PROD;
                    }
                } else if (environment.equals("stg")) {
                    return OneID.Environment.STG;
                }
            } else if (environment.equals("qa")) {
                return OneID.Environment.QA;
            }
            throw new Exception("Missing environment");
        }
    }
}
