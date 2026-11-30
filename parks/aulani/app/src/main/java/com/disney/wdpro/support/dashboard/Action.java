package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.aligator.NavigationEntry;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.google.android.gms.common.internal.ImagesContract;
import com.tekartik.sqflite.Constant;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@JsonSubTypes({@JsonSubTypes.Type(name = "deeplink", value = DeepLink.class), @JsonSubTypes.Type(name = "analyticsAction", value = AnalyticsAction.class), @JsonSubTypes.Type(name = "externalIntent", value = ExternalIntent.class), @JsonSubTypes.Type(name = "methodCall", value = MethodCall.class)})
@JsonTypeInfo(include = JsonTypeInfo.As.PROPERTY, property = "type", use = JsonTypeInfo.Id.NAME)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0006\t\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action;", "Ljava/io/Serializable;", "()V", "AnalyticsAction", "CallIntent", "DeepLink", "ExternalIntent", "MethodCall", "NavigationCall", "Lcom/disney/wdpro/support/dashboard/Action$AnalyticsAction;", "Lcom/disney/wdpro/support/dashboard/Action$CallIntent;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "Lcom/disney/wdpro/support/dashboard/Action$ExternalIntent;", "Lcom/disney/wdpro/support/dashboard/Action$MethodCall;", "Lcom/disney/wdpro/support/dashboard/Action$NavigationCall;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class Action implements Serializable {
    public /* synthetic */ Action(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private Action() {
    }

    /* JADX INFO: compiled from: models.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000bJ0\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "Lcom/disney/wdpro/support/dashboard/Action;", ImagesContract.URL, "", "content", "loginRequired", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getContent", "()Ljava/lang/String;", "getLoginRequired", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUrl", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "equals", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class DeepLink extends Action {
        private final String content;
        private final Boolean loginRequired;
        private final String url;

        public static /* synthetic */ DeepLink copy$default(DeepLink deepLink, String str, String str2, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                str = deepLink.url;
            }
            if ((i & 2) != 0) {
                str2 = deepLink.content;
            }
            if ((i & 4) != 0) {
                bool = deepLink.loginRequired;
            }
            return deepLink.copy(str, str2, bool);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getLoginRequired() {
            return this.loginRequired;
        }

        public final DeepLink copy(String url, String content, Boolean loginRequired) {
            Intrinsics.checkNotNullParameter(url, ImagesContract.URL);
            return new DeepLink(url, content, loginRequired);
        }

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
            return "DeepLink(url=" + this.url + ", content=" + this.content + ", loginRequired=" + this.loginRequired + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeepLink(String str, String str2, Boolean bool) {
            super(null);
            Intrinsics.checkNotNullParameter(str, ImagesContract.URL);
            this.url = str;
            this.content = str2;
            this.loginRequired = bool;
        }

        public /* synthetic */ DeepLink(String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bool);
        }

        public final String getContent() {
            return this.content;
        }

        public final Boolean getLoginRequired() {
            return this.loginRequired;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: compiled from: models.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action$ExternalIntent;", "Lcom/disney/wdpro/support/dashboard/Action;", "packageName", "", "(Ljava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class ExternalIntent extends Action {
        private final String packageName;

        public static /* synthetic */ ExternalIntent copy$default(ExternalIntent externalIntent, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = externalIntent.packageName;
            }
            return externalIntent.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        public final ExternalIntent copy(String packageName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            return new ExternalIntent(packageName);
        }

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
            return "ExternalIntent(packageName=" + this.packageName + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExternalIntent(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "packageName");
            this.packageName = str;
        }

        public final String getPackageName() {
            return this.packageName;
        }
    }

    /* JADX INFO: compiled from: models.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action$CallIntent;", "Lcom/disney/wdpro/support/dashboard/Action;", "number", "", "(Ljava/lang/String;)V", "getNumber", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class CallIntent extends Action {
        private final String number;

        public static /* synthetic */ CallIntent copy$default(CallIntent callIntent, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = callIntent.number;
            }
            return callIntent.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNumber() {
            return this.number;
        }

        public final CallIntent copy(String number) {
            Intrinsics.checkNotNullParameter(number, "number");
            return new CallIntent(number);
        }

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
            return "CallIntent(number=" + this.number + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CallIntent(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "number");
            this.number = str;
        }

        public final String getNumber() {
            return this.number;
        }
    }

    /* JADX INFO: compiled from: models.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action$AnalyticsAction;", "Lcom/disney/wdpro/support/dashboard/Action;", "dummy", "", "(Z)V", "getDummy", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class AnalyticsAction extends Action {
        private final boolean dummy;

        public AnalyticsAction() {
            this(false, 1, null);
        }

        public static /* synthetic */ AnalyticsAction copy$default(AnalyticsAction analyticsAction, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = analyticsAction.dummy;
            }
            return analyticsAction.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getDummy() {
            return this.dummy;
        }

        public final AnalyticsAction copy(boolean dummy) {
            return new AnalyticsAction(dummy);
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
            return "AnalyticsAction(dummy=" + this.dummy + ')';
        }

        public AnalyticsAction(boolean z) {
            super(null);
            this.dummy = z;
        }

        public /* synthetic */ AnalyticsAction(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }

        public final boolean getDummy() {
            return this.dummy;
        }
    }

    /* JADX INFO: compiled from: models.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action$MethodCall;", "Lcom/disney/wdpro/support/dashboard/Action;", Constant.PARAM_METHOD, "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "getMethod", "()Lkotlin/jvm/functions/Function0;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class MethodCall extends Action {
        private final Function0<Unit> method;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MethodCall copy$default(MethodCall methodCall, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                function0 = methodCall.method;
            }
            return methodCall.copy(function0);
        }

        public final Function0<Unit> component1() {
            return this.method;
        }

        public final MethodCall copy(Function0<Unit> method) {
            Intrinsics.checkNotNullParameter(method, Constant.PARAM_METHOD);
            return new MethodCall(method);
        }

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
            return "MethodCall(method=" + this.method + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MethodCall(Function0<Unit> function0) {
            super(null);
            Intrinsics.checkNotNullParameter(function0, Constant.PARAM_METHOD);
            this.method = function0;
        }

        public final Function0<Unit> getMethod() {
            return this.method;
        }
    }

    /* JADX INFO: compiled from: models.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\r\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0003HÆ\u0003J\u0017\u0010\b\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action$NavigationCall;", "Lcom/disney/wdpro/support/dashboard/Action;", "navigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "getNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class NavigationCall extends Action {
        private final NavigationEntry<?> navigationEntry;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NavigationCall copy$default(NavigationCall navigationCall, NavigationEntry navigationEntry, int i, Object obj) {
            if ((i & 1) != 0) {
                navigationEntry = navigationCall.navigationEntry;
            }
            return navigationCall.copy(navigationEntry);
        }

        public final NavigationEntry<?> component1() {
            return this.navigationEntry;
        }

        public final NavigationCall copy(NavigationEntry<?> navigationEntry) {
            Intrinsics.checkNotNullParameter(navigationEntry, "navigationEntry");
            return new NavigationCall(navigationEntry);
        }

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
            return "NavigationCall(navigationEntry=" + this.navigationEntry + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigationCall(NavigationEntry<?> navigationEntry) {
            super(null);
            Intrinsics.checkNotNullParameter(navigationEntry, "navigationEntry");
            this.navigationEntry = navigationEntry;
        }

        public final NavigationEntry<?> getNavigationEntry() {
            return this.navigationEntry;
        }
    }
}
