package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.aligator.NavigationEntry;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@JsonSubTypes({@JsonSubTypes.Type(name = "deeplink", value = DeepLink.class), @JsonSubTypes.Type(name = "analyticsAction", value = AnalyticsAction.class), @JsonSubTypes.Type(name = "externalIntent", value = ExternalIntent.class), @JsonSubTypes.Type(name = "methodCall", value = MethodCall.class)})
@JsonTypeInfo(include = JsonTypeInfo.As.PROPERTY, property = com.disney.wdpro.support.dialog.p.TYPE, use = JsonTypeInfo.Id.NAME)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action;", "Ljava/io/Serializable;", "<init>", "()V", "DeepLink", "ExternalIntent", "CallIntent", "AnalyticsAction", "MethodCall", "NavigationCall", "Lcom/disney/wdpro/support/dashboard/Action$AnalyticsAction;", "Lcom/disney/wdpro/support/dashboard/Action$CallIntent;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "Lcom/disney/wdpro/support/dashboard/Action$ExternalIntent;", "Lcom/disney/wdpro/support/dashboard/Action$MethodCall;", "Lcom/disney/wdpro/support/dashboard/Action$NavigationCall;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class Action implements Serializable {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action$AnalyticsAction;", "Lcom/disney/wdpro/support/dashboard/Action;", "dummy", "", "<init>", "(Z)V", "getDummy", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AnalyticsAction extends Action {
        public static final int $stable = 0;
        private final boolean dummy;

        @JsonCreator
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

        @NotNull
        public final AnalyticsAction copy(@JsonProperty("dummy") boolean dummy) {
            return new AnalyticsAction(dummy);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AnalyticsAction) && this.dummy == ((AnalyticsAction) other).dummy;
        }

        public final boolean getDummy() {
            return this.dummy;
        }

        public int hashCode() {
            return Boolean.hashCode(this.dummy);
        }

        @NotNull
        public String toString() {
            return "AnalyticsAction(dummy=" + this.dummy + ")";
        }

        @JsonCreator
        public AnalyticsAction(@JsonProperty("dummy") boolean z) {
            super(null);
            this.dummy = z;
        }

        public /* synthetic */ AnalyticsAction(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action$CallIntent;", "Lcom/disney/wdpro/support/dashboard/Action;", "number", "", "<init>", "(Ljava/lang/String;)V", "getNumber", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CallIntent extends Action {
        public static final int $stable = 0;

        @NotNull
        private final String number;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @JsonCreator
        public CallIntent(@JsonProperty("number") @NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "number");
            this.number = str;
        }

        public static /* synthetic */ CallIntent copy$default(CallIntent callIntent, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = callIntent.number;
            }
            return callIntent.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNumber() {
            return this.number;
        }

        @NotNull
        public final CallIntent copy(@JsonProperty("number") @NotNull String number) {
            Intrinsics.checkNotNullParameter(number, "number");
            return new CallIntent(number);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CallIntent) && Intrinsics.areEqual(this.number, ((CallIntent) other).number);
        }

        @NotNull
        public final String getNumber() {
            return this.number;
        }

        public int hashCode() {
            return this.number.hashCode();
        }

        @NotNull
        public String toString() {
            return "CallIntent(number=" + this.number + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action$ExternalIntent;", "Lcom/disney/wdpro/support/dashboard/Action;", "packageName", "", "<init>", "(Ljava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ExternalIntent extends Action {
        public static final int $stable = 0;

        @NotNull
        private final String packageName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @JsonCreator
        public ExternalIntent(@JsonProperty("packageName") @NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "packageName");
            this.packageName = str;
        }

        public static /* synthetic */ ExternalIntent copy$default(ExternalIntent externalIntent, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = externalIntent.packageName;
            }
            return externalIntent.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        @NotNull
        public final ExternalIntent copy(@JsonProperty("packageName") @NotNull String packageName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            return new ExternalIntent(packageName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExternalIntent) && Intrinsics.areEqual(this.packageName, ((ExternalIntent) other).packageName);
        }

        @NotNull
        public final String getPackageName() {
            return this.packageName;
        }

        public int hashCode() {
            return this.packageName.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExternalIntent(packageName=" + this.packageName + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action$MethodCall;", "Lcom/disney/wdpro/support/dashboard/Action;", "method", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "getMethod", "()Lkotlin/jvm/functions/Function0;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MethodCall extends Action {
        public static final int $stable = 0;

        @NotNull
        private final Function0<Unit> method;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @JsonCreator
        public MethodCall(@JsonProperty("method") @NotNull Function0<Unit> function0) {
            super(null);
            Intrinsics.checkNotNullParameter(function0, "method");
            this.method = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MethodCall copy$default(MethodCall methodCall, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                function0 = methodCall.method;
            }
            return methodCall.copy(function0);
        }

        @NotNull
        public final Function0<Unit> component1() {
            return this.method;
        }

        @NotNull
        public final MethodCall copy(@JsonProperty("method") @NotNull Function0<Unit> method) {
            Intrinsics.checkNotNullParameter(method, "method");
            return new MethodCall(method);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MethodCall) && Intrinsics.areEqual(this.method, ((MethodCall) other).method);
        }

        @NotNull
        public final Function0<Unit> getMethod() {
            return this.method;
        }

        public int hashCode() {
            return this.method.hashCode();
        }

        @NotNull
        public String toString() {
            return "MethodCall(method=" + this.method + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\b\u0001\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0003HÆ\u0003J\u0017\u0010\t\u001a\u00020\u00002\f\b\u0003\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action$NavigationCall;", "Lcom/disney/wdpro/support/dashboard/Action;", "navigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "<init>", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "getNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NavigationCall extends Action {
        public static final int $stable = 8;

        @NotNull
        private final NavigationEntry<?> navigationEntry;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @JsonCreator
        public NavigationCall(@JsonProperty("navigationEntry") @NotNull NavigationEntry<?> navigationEntry) {
            super(null);
            Intrinsics.checkNotNullParameter(navigationEntry, "navigationEntry");
            this.navigationEntry = navigationEntry;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NavigationCall copy$default(NavigationCall navigationCall, NavigationEntry navigationEntry, int i, Object obj) {
            if ((i & 1) != 0) {
                navigationEntry = navigationCall.navigationEntry;
            }
            return navigationCall.copy(navigationEntry);
        }

        @NotNull
        public final NavigationEntry<?> component1() {
            return this.navigationEntry;
        }

        @NotNull
        public final NavigationCall copy(@JsonProperty("navigationEntry") @NotNull NavigationEntry<?> navigationEntry) {
            Intrinsics.checkNotNullParameter(navigationEntry, "navigationEntry");
            return new NavigationCall(navigationEntry);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigationCall) && Intrinsics.areEqual(this.navigationEntry, ((NavigationCall) other).navigationEntry);
        }

        @NotNull
        public final NavigationEntry<?> getNavigationEntry() {
            return this.navigationEntry;
        }

        public int hashCode() {
            return this.navigationEntry.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigationCall(navigationEntry=" + this.navigationEntry + ")";
        }
    }

    public /* synthetic */ Action(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private Action() {
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ0\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "Lcom/disney/wdpro/support/dashboard/Action;", "url", "", "content", "loginRequired", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getUrl", "()Ljava/lang/String;", "getContent", "getLoginRequired", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "equals", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DeepLink extends Action {
        public static final int $stable = 0;

        @Nullable
        private final String content;

        @Nullable
        private final Boolean loginRequired;

        @NotNull
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @JsonCreator
        public DeepLink(@JsonProperty("url") @NotNull String str, @JsonProperty("content") @Nullable String str2, @JsonProperty("loginRequired") @Nullable Boolean bool) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "url");
            this.url = str;
            this.content = str2;
            this.loginRequired = bool;
        }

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

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getLoginRequired() {
            return this.loginRequired;
        }

        @NotNull
        public final DeepLink copy(@JsonProperty("url") @NotNull String url, @JsonProperty("content") @Nullable String content, @JsonProperty("loginRequired") @Nullable Boolean loginRequired) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new DeepLink(url, content, loginRequired);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeepLink)) {
                return false;
            }
            DeepLink deepLink = (DeepLink) other;
            return Intrinsics.areEqual(this.url, deepLink.url) && Intrinsics.areEqual(this.content, deepLink.content) && Intrinsics.areEqual(this.loginRequired, deepLink.loginRequired);
        }

        @Nullable
        public final String getContent() {
            return this.content;
        }

        @Nullable
        public final Boolean getLoginRequired() {
            return this.loginRequired;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            String str = this.content;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool = this.loginRequired;
            return iHashCode2 + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DeepLink(url=" + this.url + ", content=" + this.content + ", loginRequired=" + this.loginRequired + ")";
        }

        public /* synthetic */ DeepLink(String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bool);
        }
    }
}
