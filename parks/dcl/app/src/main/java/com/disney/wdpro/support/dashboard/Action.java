package com.disney.wdpro.support.dashboard;

import com.braze.models.FeatureFlag;
import com.disney.wdpro.aligator.NavigationEntry;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeContentViewModel;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.newrelic.agent.android.hybrid.data.HexAttribute;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonSubTypes({@JsonSubTypes.Type(name = OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK, value = DeepLink.class), @JsonSubTypes.Type(name = AtHomeContentViewModel.VIDEO_ANALYTICS_ACTION, value = AnalyticsAction.class), @JsonSubTypes.Type(name = "externalIntent", value = ExternalIntent.class), @JsonSubTypes.Type(name = "methodCall", value = MethodCall.class)})
@JsonTypeInfo(include = JsonTypeInfo.As.PROPERTY, property = "type", use = JsonTypeInfo.Id.NAME)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0006\t\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action;", "Ljava/io/Serializable;", "()V", "AnalyticsAction", "CallIntent", "DeepLink", "ExternalIntent", "MethodCall", "NavigationCall", "Lcom/disney/wdpro/support/dashboard/Action$AnalyticsAction;", "Lcom/disney/wdpro/support/dashboard/Action$CallIntent;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "Lcom/disney/wdpro/support/dashboard/Action$ExternalIntent;", "Lcom/disney/wdpro/support/dashboard/Action$MethodCall;", "Lcom/disney/wdpro/support/dashboard/Action$NavigationCall;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class Action implements Serializable {

    /* JADX INFO: compiled from: models.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action$CallIntent;", "Lcom/disney/wdpro/support/dashboard/Action;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", FeatureFlag.PROPERTIES_TYPE_NUMBER, "Ljava/lang/String;", "getNumber", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class CallIntent extends Action {
        private final String number;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CallIntent) && Intrinsics.areEqual(this.number, ((CallIntent) other).number);
        }

        public int hashCode() {
            return this.number.hashCode();
        }

        public String toString() {
            return "CallIntent(number=" + this.number + ")";
        }
    }

    /* JADX INFO: compiled from: models.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action$ExternalIntent;", "Lcom/disney/wdpro/support/dashboard/Action;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "packageName", "Ljava/lang/String;", "getPackageName", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class ExternalIntent extends Action {
        private final String packageName;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExternalIntent) && Intrinsics.areEqual(this.packageName, ((ExternalIntent) other).packageName);
        }

        public int hashCode() {
            return this.packageName.hashCode();
        }

        public String toString() {
            return "ExternalIntent(packageName=" + this.packageName + ")";
        }
    }

    /* JADX INFO: compiled from: models.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action$MethodCall;", "Lcom/disney/wdpro/support/dashboard/Action;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function0;", "", HexAttribute.HEX_ATTR_JSERROR_METHOD, "Lkotlin/jvm/functions/Function0;", "getMethod", "()Lkotlin/jvm/functions/Function0;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MethodCall extends Action {
        private final Function0<Unit> method;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MethodCall) && Intrinsics.areEqual(this.method, ((MethodCall) other).method);
        }

        public int hashCode() {
            return this.method.hashCode();
        }

        public String toString() {
            return "MethodCall(method=" + this.method + ")";
        }
    }

    /* JADX INFO: compiled from: models.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action$NavigationCall;", "Lcom/disney/wdpro/support/dashboard/Action;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class NavigationCall extends Action {
        private final NavigationEntry<?> navigationEntry;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigationCall) && Intrinsics.areEqual(this.navigationEntry, ((NavigationCall) other).navigationEntry);
        }

        public int hashCode() {
            return this.navigationEntry.hashCode();
        }

        public String toString() {
            return "NavigationCall(navigationEntry=" + this.navigationEntry + ")";
        }
    }

    public /* synthetic */ Action(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private Action() {
    }

    /* JADX INFO: compiled from: models.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "Lcom/disney/wdpro/support/dashboard/Action;", "", "url", "content", "", "loginRequired", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUrl", "getContent", "Ljava/lang/Boolean;", "getLoginRequired", "()Ljava/lang/Boolean;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class DeepLink extends Action {
        private final String content;
        private final Boolean loginRequired;
        private final String url;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeepLink)) {
                return false;
            }
            DeepLink deepLink = (DeepLink) other;
            return Intrinsics.areEqual(this.url, deepLink.url) && Intrinsics.areEqual(this.content, deepLink.content) && Intrinsics.areEqual(this.loginRequired, deepLink.loginRequired);
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            String str = this.content;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool = this.loginRequired;
            return iHashCode2 + (bool != null ? bool.hashCode() : 0);
        }

        public String toString() {
            return "DeepLink(url=" + this.url + ", content=" + this.content + ", loginRequired=" + this.loginRequired + ")";
        }

        public /* synthetic */ DeepLink(String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bool);
        }

        public final String getUrl() {
            return this.url;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @JsonCreator
        public DeepLink(@JsonProperty("url") String url, @JsonProperty("content") String str, @JsonProperty("loginRequired") Boolean bool) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.content = str;
            this.loginRequired = bool;
        }
    }

    /* JADX INFO: compiled from: models.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action$AnalyticsAction;", "Lcom/disney/wdpro/support/dashboard/Action;", "", "dummy", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getDummy", "()Z", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class AnalyticsAction extends Action {
        private final boolean dummy;

        @JsonCreator
        public AnalyticsAction() {
            this(false, 1, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AnalyticsAction) && this.dummy == ((AnalyticsAction) other).dummy;
        }

        public int hashCode() {
            boolean z = this.dummy;
            if (z) {
                return 1;
            }
            return z ? 1 : 0;
        }

        public String toString() {
            return "AnalyticsAction(dummy=" + this.dummy + ")";
        }

        public /* synthetic */ AnalyticsAction(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }

        @JsonCreator
        public AnalyticsAction(@JsonProperty("dummy") boolean z) {
            super(null);
            this.dummy = z;
        }
    }
}
