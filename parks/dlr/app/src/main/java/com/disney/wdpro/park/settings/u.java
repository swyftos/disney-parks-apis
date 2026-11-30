package com.disney.wdpro.park.settings;

import android.content.Context;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t30.CustomHeader;
import t30.DebugRemoteConfig;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b+\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\u008c\u0001B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R*\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R6\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010\"\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0015\u001a\u0004\b#\u0010\u0017\"\u0004\b$\u0010\u0019R6\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001a2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020%0\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010!R*\u0010*\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u00100\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R*\u00103\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b3\u0010\u0015\u001a\u0004\b4\u0010\u0017\"\u0004\b5\u0010\u0019R*\u00107\u001a\u0002062\u0006\u0010\u0013\u001a\u0002068\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R*\u0010=\u001a\u0002062\u0006\u0010\u0013\u001a\u0002068\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b=\u00108\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<R.\u0010@\u001a\u0004\u0018\u00010)2\b\u0010\u0013\u001a\u0004\u0018\u00010)8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b@\u0010+\u001a\u0004\bA\u0010-\"\u0004\bB\u0010/R.\u0010C\u001a\u0004\u0018\u00010)2\b\u0010\u0013\u001a\u0004\u0018\u00010)8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bC\u0010+\u001a\u0004\bD\u0010-\"\u0004\bE\u0010/R*\u0010F\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bF\u0010\u0015\u001a\u0004\bG\u0010\u0017\"\u0004\bH\u0010\u0019R.\u0010J\u001a\u0004\u0018\u00010I2\b\u0010\u0013\u001a\u0004\u0018\u00010I8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR*\u0010P\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bP\u0010\u0015\u001a\u0004\bQ\u0010\u0017\"\u0004\bR\u0010\u0019R*\u0010S\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bS\u0010+\u001a\u0004\bT\u0010-\"\u0004\bU\u0010/R*\u0010V\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010\u0015\u001a\u0004\bW\u0010\u0017\"\u0004\bX\u0010\u0019R*\u0010Y\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010\u0015\u001a\u0004\bZ\u0010\u0017\"\u0004\b[\u0010\u0019R*\u0010\\\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010\u0015\u001a\u0004\b]\u0010\u0017\"\u0004\b^\u0010\u0019R*\u0010_\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010\u0015\u001a\u0004\b`\u0010\u0017\"\u0004\ba\u0010\u0019R*\u0010c\u001a\u00020b2\u0006\u0010\u0013\u001a\u00020b8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR*\u0010i\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010\u0015\u001a\u0004\bj\u0010\u0017\"\u0004\bk\u0010\u0019R*\u0010l\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010\u0015\u001a\u0004\bm\u0010\u0017\"\u0004\bn\u0010\u0019R*\u0010o\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010\u0015\u001a\u0004\bp\u0010\u0017\"\u0004\bq\u0010\u0019R*\u0010r\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010+\u001a\u0004\bs\u0010-\"\u0004\bt\u0010/R*\u0010u\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010+\u001a\u0004\bv\u0010-\"\u0004\bw\u0010/R*\u0010x\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010\u0015\u001a\u0004\by\u0010\u0017\"\u0004\bz\u0010\u0019R*\u0010{\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b{\u0010\u0015\u001a\u0004\b|\u0010\u0017\"\u0004\b}\u0010\u0019R+\u0010~\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0013\n\u0004\b~\u0010\u0015\u001a\u0004\b\u007f\u0010\u0017\"\u0005\b\u0080\u0001\u0010\u0019R.\u0010\u0081\u0001\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010\u0015\u001a\u0005\b\u0082\u0001\u0010\u0017\"\u0005\b\u0083\u0001\u0010\u0019R\u001d\u0010\u0084\u0001\u001a\u00020\u00128\u0016X\u0096D¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010\u0015\u001a\u0005\b\u0085\u0001\u0010\u0017R.\u0010\u0086\u0001\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010\u0015\u001a\u0005\b\u0087\u0001\u0010\u0017\"\u0005\b\u0088\u0001\u0010\u0019R+\u0010\u008b\u0001\u001a\u0004\u0018\u00010)2\b\u0010\u0013\u001a\u0004\u0018\u00010)8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0089\u0001\u0010-\"\u0005\b\u008a\u0001\u0010/¨\u0006\u008d\u0001"}, d2 = {"Lcom/disney/wdpro/park/settings/u;", "Lcom/disney/wdpro/commons/settings/f;", "Lcom/disney/wdpro/commons/settings/c;", "", "Lcom/disney/wdpro/commons/settings/d;", "Lcom/disney/wdpro/analytics/n;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/commons/n;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/park/settings/u$a;", "location", "Lcom/disney/wdpro/park/settings/u$a;", "", "value", "customHeaderEnabled", "Z", "getCustomHeaderEnabled", "()Z", "setCustomHeaderEnabled", "(Z)V", "", "Lt30/a;", "customHeaders", "Ljava/util/List;", "getCustomHeaders", "()Ljava/util/List;", "setCustomHeaders", "(Ljava/util/List;)V", "debugRemoteConfigurationsEnabled", "getDebugRemoteConfigurationsEnabled", "setDebugRemoteConfigurationsEnabled", "Lt30/b;", "debugRemoteConfigurations", "getDebugRemoteConfigurations", "setDebugRemoteConfigurations", "", "proxyPort", "Ljava/lang/String;", "getProxyPort", "()Ljava/lang/String;", "setProxyPort", "(Ljava/lang/String;)V", "proxyIp", "getProxyIp", "setProxyIp", "proxyEnabled", "getProxyEnabled", "setProxyEnabled", "Lcom/disney/wdpro/commons/settings/f$b;", "dineBookingState", "Lcom/disney/wdpro/commons/settings/f$b;", "getDineBookingState", "()Lcom/disney/wdpro/commons/settings/f$b;", "setDineBookingState", "(Lcom/disney/wdpro/commons/settings/f$b;)V", "dineModsState", "getDineModsState", "setDineModsState", "locationCoordinates", "getLocationCoordinates", "setLocationCoordinates", "timeMachineHeader", "getTimeMachineHeader", "setTimeMachineHeader", "ticketSalesScreenshotEnabled", "getTicketSalesScreenshotEnabled", "setTicketSalesScreenshotEnabled", "Ljava/util/Calendar;", "ticketSalesSellableOnDate", "Ljava/util/Calendar;", "getTicketSalesSellableOnDate", "()Ljava/util/Calendar;", "setTicketSalesSellableOnDate", "(Ljava/util/Calendar;)V", "newRelicAnalyticsTrackerEnabled", "getNewRelicAnalyticsTrackerEnabled", "setNewRelicAnalyticsTrackerEnabled", "reachabilityUrl", "getReachabilityUrl", "setReachabilityUrl", "profileScreenRecordingEnabled", "getProfileScreenRecordingEnabled", "setProfileScreenRecordingEnabled", "prodCEnabled", "getProdCEnabled", "setProdCEnabled", "aepLogsEnabled", "getAepLogsEnabled", "setAepLogsEnabled", "branchIoTestEnabled", "getBranchIoTestEnabled", "setBranchIoTestEnabled", "Lcom/disney/wdpro/analytics/n$a;", "trackingOption", "Lcom/disney/wdpro/analytics/n$a;", "getTrackingOption", "()Lcom/disney/wdpro/analytics/n$a;", "setTrackingOption", "(Lcom/disney/wdpro/analytics/n$a;)V", "adobeAssuranceEnabled", "getAdobeAssuranceEnabled", "setAdobeAssuranceEnabled", "contentSquareEnabled", "getContentSquareEnabled", "setContentSquareEnabled", "vendoFromCouchbase", "getVendoFromCouchbase", "setVendoFromCouchbase", com.disney.wdpro.park.dashboard.utils.e.APP_INSTANCE_ID, "getAppInstanceId", "setAppInstanceId", "forceShuriMinAppVersion", "getForceShuriMinAppVersion", "setForceShuriMinAppVersion", "couchbaseVerboseLogging", "getCouchbaseVerboseLogging", "setCouchbaseVerboseLogging", "discoverySearchServiceEnabled", "getDiscoverySearchServiceEnabled", "setDiscoverySearchServiceEnabled", "flutterSearchEnabled", "getFlutterSearchEnabled", "setFlutterSearchEnabled", "tripExploreOmnibusEnabled", "getTripExploreOmnibusEnabled", "setTripExploreOmnibusEnabled", "tripExploreDefaultEnabled", "getTripExploreDefaultEnabled", "switchRemoteConfigurationPriorityLaunchDarklyFirst", "getSwitchRemoteConfigurationPriorityLaunchDarklyFirst", "setSwitchRemoteConfigurationPriorityLaunchDarklyFirst", "getLocationMock", "setLocationMock", "locationMock", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class u extends com.disney.wdpro.commons.settings.f implements com.disney.wdpro.commons.settings.c, com.disney.wdpro.commons.settings.d, com.disney.wdpro.analytics.n {
    public static final int $stable = 8;
    private boolean adobeAssuranceEnabled;
    private boolean aepLogsEnabled;

    @NotNull
    private String appInstanceId;
    private boolean branchIoTestEnabled;
    private boolean contentSquareEnabled;
    private boolean couchbaseVerboseLogging;
    private boolean customHeaderEnabled;

    @NotNull
    private List<CustomHeader> customHeaders;

    @NotNull
    private List<DebugRemoteConfig> debugRemoteConfigurations;
    private boolean debugRemoteConfigurationsEnabled;

    @NotNull
    private com.disney.wdpro.commons.settings.f.b dineBookingState;

    @NotNull
    private com.disney.wdpro.commons.settings.f.b dineModsState;
    private boolean discoverySearchServiceEnabled;
    private boolean flutterSearchEnabled;

    @NotNull
    private String forceShuriMinAppVersion;

    @NotNull
    private a location;

    @Nullable
    private String locationCoordinates;
    private boolean newRelicAnalyticsTrackerEnabled;

    @NotNull
    private final com.disney.wdpro.commons.n parkAppConfiguration;
    private boolean prodCEnabled;
    private boolean profileScreenRecordingEnabled;
    private boolean proxyEnabled;

    @NotNull
    private String proxyIp;

    @NotNull
    private String proxyPort;

    @NotNull
    private String reachabilityUrl;
    private boolean switchRemoteConfigurationPriorityLaunchDarklyFirst;
    private boolean ticketSalesScreenshotEnabled;

    @Nullable
    private Calendar ticketSalesSellableOnDate;

    @Nullable
    private String timeMachineHeader;

    @NotNull
    private com.disney.wdpro.analytics.n.a trackingOption;
    private final boolean tripExploreDefaultEnabled;
    private boolean tripExploreOmnibusEnabled;
    private boolean vendoFromCouchbase;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/park/settings/u$a;", "", "<init>", "()V", "", "mock", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class a {

        @Nullable
        private String mock;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getMock() {
            return this.mock;
        }

        public final void b(@Nullable String str) {
            this.mock = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(@NotNull Context context, @NotNull com.disney.wdpro.commons.n nVar) {
        super(context, (String) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.parkAppConfiguration = nVar;
        this.location = new a();
        this.customHeaders = CollectionsKt.emptyList();
        this.debugRemoteConfigurations = CollectionsKt.emptyList();
        this.proxyPort = "";
        this.proxyIp = "";
        com.disney.wdpro.commons.settings.f.b bVar = com.disney.wdpro.commons.settings.f.b.REMOTE_CONFIG;
        this.dineBookingState = bVar;
        this.dineModsState = bVar;
        this.reachabilityUrl = "";
        this.trackingOption = com.disney.wdpro.analytics.n.a.COUCHBASE_TOGGLE;
        this.appInstanceId = "";
        this.forceShuriMinAppVersion = "";
    }

    public final boolean getAdobeAssuranceEnabled() {
        return this.adobeAssuranceEnabled;
    }

    public final boolean getAepLogsEnabled() {
        return this.aepLogsEnabled;
    }

    @NotNull
    public final String getAppInstanceId() {
        return this.appInstanceId;
    }

    public final boolean getBranchIoTestEnabled() {
        return this.branchIoTestEnabled;
    }

    public final boolean getContentSquareEnabled() {
        return this.contentSquareEnabled;
    }

    public final boolean getCouchbaseVerboseLogging() {
        return this.couchbaseVerboseLogging;
    }

    public final boolean getCustomHeaderEnabled() {
        return this.customHeaderEnabled;
    }

    @NotNull
    public final List<CustomHeader> getCustomHeaders() {
        return this.customHeaders;
    }

    @NotNull
    public final List<DebugRemoteConfig> getDebugRemoteConfigurations() {
        return this.debugRemoteConfigurations;
    }

    public final boolean getDebugRemoteConfigurationsEnabled() {
        return this.debugRemoteConfigurationsEnabled;
    }

    @NotNull
    public com.disney.wdpro.commons.settings.f.b getDineBookingState() {
        return this.dineBookingState;
    }

    @NotNull
    public com.disney.wdpro.commons.settings.f.b getDineModsState() {
        return this.dineModsState;
    }

    public final boolean getDiscoverySearchServiceEnabled() {
        return this.discoverySearchServiceEnabled;
    }

    public final boolean getFlutterSearchEnabled() {
        return this.flutterSearchEnabled;
    }

    @NotNull
    public final String getForceShuriMinAppVersion() {
        return this.forceShuriMinAppVersion;
    }

    @Nullable
    public String getLocationCoordinates() {
        return this.locationCoordinates;
    }

    @Nullable
    public String getLocationMock() {
        if (this.parkAppConfiguration.j()) {
            return null;
        }
        return this.location.getMock();
    }

    public boolean getNewRelicAnalyticsTrackerEnabled() {
        return this.newRelicAnalyticsTrackerEnabled;
    }

    @NotNull
    public final com.disney.wdpro.commons.n getParkAppConfiguration() {
        return this.parkAppConfiguration;
    }

    public final boolean getProdCEnabled() {
        return this.prodCEnabled;
    }

    public final boolean getProfileScreenRecordingEnabled() {
        return this.profileScreenRecordingEnabled;
    }

    public boolean getProxyEnabled() {
        return this.proxyEnabled;
    }

    @NotNull
    public String getProxyIp() {
        return this.proxyIp;
    }

    @NotNull
    public String getProxyPort() {
        return this.proxyPort;
    }

    @NotNull
    public String getReachabilityUrl() {
        return this.reachabilityUrl;
    }

    public final boolean getSwitchRemoteConfigurationPriorityLaunchDarklyFirst() {
        return this.switchRemoteConfigurationPriorityLaunchDarklyFirst;
    }

    public boolean getTicketSalesScreenshotEnabled() {
        return this.ticketSalesScreenshotEnabled;
    }

    @Nullable
    public Calendar getTicketSalesSellableOnDate() {
        if (this.parkAppConfiguration.j()) {
            return null;
        }
        return this.ticketSalesSellableOnDate;
    }

    @Nullable
    public String getTimeMachineHeader() {
        return this.timeMachineHeader;
    }

    @NotNull
    public com.disney.wdpro.analytics.n.a getTrackingOption() {
        return this.trackingOption;
    }

    public boolean getTripExploreDefaultEnabled() {
        return this.tripExploreDefaultEnabled;
    }

    public final boolean getTripExploreOmnibusEnabled() {
        return this.tripExploreOmnibusEnabled;
    }

    public final boolean getVendoFromCouchbase() {
        return this.vendoFromCouchbase;
    }

    public final void setAdobeAssuranceEnabled(boolean z) {
        this.adobeAssuranceEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public final void setAepLogsEnabled(boolean z) {
        this.aepLogsEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public final void setAppInstanceId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.appInstanceId = str;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public final void setBranchIoTestEnabled(boolean z) {
        this.branchIoTestEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public final void setContentSquareEnabled(boolean z) {
        this.contentSquareEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public final void setCouchbaseVerboseLogging(boolean z) {
        this.couchbaseVerboseLogging = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public final void setCustomHeaderEnabled(boolean z) {
        this.customHeaderEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public final void setCustomHeaders(@NotNull List<CustomHeader> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.customHeaders = list;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public final void setDebugRemoteConfigurations(@NotNull List<DebugRemoteConfig> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.debugRemoteConfigurations = list;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public final void setDebugRemoteConfigurationsEnabled(boolean z) {
        this.debugRemoteConfigurationsEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setDineBookingState(@NotNull com.disney.wdpro.commons.settings.f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this.dineBookingState = bVar;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setDineModsState(@NotNull com.disney.wdpro.commons.settings.f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "value");
        this.dineModsState = bVar;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public final void setDiscoverySearchServiceEnabled(boolean z) {
        this.discoverySearchServiceEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public final void setFlutterSearchEnabled(boolean z) {
        this.flutterSearchEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public final void setForceShuriMinAppVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.forceShuriMinAppVersion = str;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setLocationCoordinates(@Nullable String str) {
        this.locationCoordinates = str;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setLocationMock(@Nullable String str) {
        this.location.b(str);
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setNewRelicAnalyticsTrackerEnabled(boolean z) {
        this.newRelicAnalyticsTrackerEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public final void setProdCEnabled(boolean z) {
        this.prodCEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public final void setProfileScreenRecordingEnabled(boolean z) {
        this.profileScreenRecordingEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setProxyEnabled(boolean z) {
        this.proxyEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setProxyIp(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.proxyIp = str;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setProxyPort(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.proxyPort = str;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setReachabilityUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.reachabilityUrl = str;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public final void setSwitchRemoteConfigurationPriorityLaunchDarklyFirst(boolean z) {
        this.switchRemoteConfigurationPriorityLaunchDarklyFirst = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setTicketSalesScreenshotEnabled(boolean z) {
        this.ticketSalesScreenshotEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setTicketSalesSellableOnDate(@Nullable Calendar calendar) {
        this.ticketSalesSellableOnDate = calendar;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setTimeMachineHeader(@Nullable String str) {
        this.timeMachineHeader = str;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public void setTrackingOption(@NotNull com.disney.wdpro.analytics.n.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "value");
        this.trackingOption = aVar;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public final void setTripExploreOmnibusEnabled(boolean z) {
        this.tripExploreOmnibusEnabled = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }

    public final void setVendoFromCouchbase(boolean z) {
        this.vendoFromCouchbase = z;
        com.disney.wdpro.commons.settings.f.save$default(this, false, 1, (Object) null);
    }
}
