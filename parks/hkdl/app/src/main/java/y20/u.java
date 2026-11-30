package y20;

import android.content.Context;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import x10.CustomHeader;
import x10.DebugRemoteConfig;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b)\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00032\u00020\u00042\u00020\u0005:\u00014B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R*\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R6\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010\"\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0015\u001a\u0004\b#\u0010\u0017\"\u0004\b$\u0010\u0019R6\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001a2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020%0\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010!R*\u0010*\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u00100\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R*\u00103\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b3\u0010\u0015\u001a\u0004\b4\u0010\u0017\"\u0004\b5\u0010\u0019R*\u00107\u001a\u0002062\u0006\u0010\u0013\u001a\u0002068\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R*\u0010=\u001a\u0002062\u0006\u0010\u0013\u001a\u0002068\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b=\u00108\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<R.\u0010@\u001a\u0004\u0018\u00010)2\b\u0010\u0013\u001a\u0004\u0018\u00010)8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b@\u0010+\u001a\u0004\bA\u0010-\"\u0004\bB\u0010/R.\u0010C\u001a\u0004\u0018\u00010)2\b\u0010\u0013\u001a\u0004\u0018\u00010)8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bC\u0010+\u001a\u0004\bD\u0010-\"\u0004\bE\u0010/R*\u0010F\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bF\u0010\u0015\u001a\u0004\bG\u0010\u0017\"\u0004\bH\u0010\u0019R.\u0010J\u001a\u0004\u0018\u00010I2\b\u0010\u0013\u001a\u0004\u0018\u00010I8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR*\u0010P\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bP\u0010\u0015\u001a\u0004\bQ\u0010\u0017\"\u0004\bR\u0010\u0019R*\u0010S\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bS\u0010+\u001a\u0004\bT\u0010-\"\u0004\bU\u0010/R*\u0010V\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010\u0015\u001a\u0004\bW\u0010\u0017\"\u0004\bX\u0010\u0019R*\u0010Y\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010\u0015\u001a\u0004\bZ\u0010\u0017\"\u0004\b[\u0010\u0019R*\u0010\\\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010\u0015\u001a\u0004\b]\u0010\u0017\"\u0004\b^\u0010\u0019R*\u0010_\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010\u0015\u001a\u0004\b`\u0010\u0017\"\u0004\ba\u0010\u0019R*\u0010c\u001a\u00020b2\u0006\u0010\u0013\u001a\u00020b8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR*\u0010i\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010\u0015\u001a\u0004\bj\u0010\u0017\"\u0004\bk\u0010\u0019R*\u0010l\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010\u0015\u001a\u0004\bm\u0010\u0017\"\u0004\bn\u0010\u0019R*\u0010o\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010\u0015\u001a\u0004\b\u0015\u0010\u0017\"\u0004\bp\u0010\u0019R*\u0010q\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010+\u001a\u0004\br\u0010-\"\u0004\bs\u0010/R*\u0010t\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010+\u001a\u0004\bu\u0010-\"\u0004\bv\u0010/R*\u0010w\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010\u0015\u001a\u0004\bx\u0010\u0017\"\u0004\by\u0010\u0019R*\u0010z\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bz\u0010\u0015\u001a\u0004\b{\u0010\u0017\"\u0004\b|\u0010\u0019R*\u0010}\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b}\u0010\u0015\u001a\u0004\b~\u0010\u0017\"\u0004\b\u007f\u0010\u0019R.\u0010\u0080\u0001\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010\u0015\u001a\u0005\b\u0081\u0001\u0010\u0017\"\u0005\b\u0082\u0001\u0010\u0019R\u001d\u0010\u0083\u0001\u001a\u00020\u00128\u0016X\u0096D¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010\u0015\u001a\u0005\b\u0084\u0001\u0010\u0017R.\u0010\u0085\u0001\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010\u0015\u001a\u0005\b\u0086\u0001\u0010\u0017\"\u0005\b\u0087\u0001\u0010\u0019R+\u0010\u008a\u0001\u001a\u0004\u0018\u00010)2\b\u0010\u0013\u001a\u0004\u0018\u00010)8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0088\u0001\u0010-\"\u0005\b\u0089\u0001\u0010/¨\u0006\u008b\u0001"}, d2 = {"Ly20/u;", "Lcom/disney/wdpro/commons/settings/SecretConfig;", "Lcom/disney/wdpro/commons/settings/c;", "", "Lcom/disney/wdpro/commons/settings/d;", "Lqm/m;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/commons/n;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/n;", "Ly20/u$a;", "location", "Ly20/u$a;", "", "value", "customHeaderEnabled", "Z", "E", "()Z", "g0", "(Z)V", "", "Lx10/a;", "customHeaders", "Ljava/util/List;", "F", "()Ljava/util/List;", "h0", "(Ljava/util/List;)V", "debugRemoteConfigurationsEnabled", "H", "j0", "Lx10/b;", "debugRemoteConfigurations", "G", "i0", "", "proxyPort", "Ljava/lang/String;", "S", "()Ljava/lang/String;", "w0", "(Ljava/lang/String;)V", "proxyIp", "R", "v0", "proxyEnabled", "a", "u0", "Lcom/disney/wdpro/commons/settings/SecretConfig$FeatureState;", "dineBookingState", "Lcom/disney/wdpro/commons/settings/SecretConfig$FeatureState;", "I", "()Lcom/disney/wdpro/commons/settings/SecretConfig$FeatureState;", "k0", "(Lcom/disney/wdpro/commons/settings/SecretConfig$FeatureState;)V", "dineModsState", "J", "l0", "locationCoordinates", "N", "p0", "timeMachineHeader", "W", "B0", "ticketSalesScreenshotEnabled", "U", "z0", "Ljava/util/Calendar;", "ticketSalesSellableOnDate", "Ljava/util/Calendar;", "V", "()Ljava/util/Calendar;", "A0", "(Ljava/util/Calendar;)V", "newRelicAnalyticsTrackerEnabled", "O", "r0", "reachabilityUrl", "getReachabilityUrl", "x0", "profileScreenRecordingEnabled", "Q", "t0", "prodCEnabled", "P", "s0", "aepLogsEnabled", "z", "b0", "branchIoTestEnabled", "B", "d0", "Lqm/m$a;", "trackingOption", "Lqm/m$a;", "b", "()Lqm/m$a;", "C0", "(Lqm/m$a;)V", "adobeAssuranceEnabled", "y", "a0", "contentSquareEnabled", "C", "e0", "vendoFromCouchbase", "E0", "appInstanceId", "A", "c0", "forceShuriMinAppVersion", "M", "o0", "couchbaseVerboseLogging", "D", "f0", "discoverySearchServiceEnabled", "K", "m0", "flutterSearchEnabled", "L", "n0", "tripExploreOmnibusEnabled", "Y", "D0", "tripExploreDefaultEnabled", "X", "switchRemoteConfigurationPriorityLaunchDarklyFirst", "T", "y0", "k", "q0", "locationMock", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public class u extends SecretConfig implements com.disney.wdpro.commons.settings.c, com.disney.wdpro.commons.settings.d, qm.m {
    private boolean adobeAssuranceEnabled;
    private boolean aepLogsEnabled;
    private String appInstanceId;
    private boolean branchIoTestEnabled;
    private boolean contentSquareEnabled;
    private boolean couchbaseVerboseLogging;
    private boolean customHeaderEnabled;
    private List<CustomHeader> customHeaders;
    private List<DebugRemoteConfig> debugRemoteConfigurations;
    private boolean debugRemoteConfigurationsEnabled;
    private SecretConfig.FeatureState dineBookingState;
    private SecretConfig.FeatureState dineModsState;
    private boolean discoverySearchServiceEnabled;
    private boolean flutterSearchEnabled;
    private String forceShuriMinAppVersion;
    private a location;
    private String locationCoordinates;
    private boolean newRelicAnalyticsTrackerEnabled;
    private final com.disney.wdpro.commons.n parkAppConfiguration;
    private boolean prodCEnabled;
    private boolean profileScreenRecordingEnabled;
    private boolean proxyEnabled;
    private String proxyIp;
    private String proxyPort;
    private String reachabilityUrl;
    private boolean switchRemoteConfigurationPriorityLaunchDarklyFirst;
    private boolean ticketSalesScreenshotEnabled;
    private Calendar ticketSalesSellableOnDate;
    private String timeMachineHeader;
    private qm.m.a trackingOption;
    private final boolean tripExploreDefaultEnabled;
    private boolean tripExploreOmnibusEnabled;
    private boolean vendoFromCouchbase;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ly20/u$a;", "", "<init>", "()V", "", "mock", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    private static final class a {
        private String mock;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getMock() {
            return this.mock;
        }

        public final void b(String str) {
            this.mock = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context context, com.disney.wdpro.commons.n nVar) {
        super(context, (String) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.parkAppConfiguration = nVar;
        this.location = new a();
        this.customHeaders = CollectionsKt.emptyList();
        this.debugRemoteConfigurations = CollectionsKt.emptyList();
        this.proxyPort = "";
        this.proxyIp = "";
        SecretConfig.FeatureState featureState = SecretConfig.FeatureState.REMOTE_CONFIG;
        this.dineBookingState = featureState;
        this.dineModsState = featureState;
        this.reachabilityUrl = "";
        this.trackingOption = qm.m.a.COUCHBASE_TOGGLE;
        this.appInstanceId = "";
        this.forceShuriMinAppVersion = "";
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final String getAppInstanceId() {
        return this.appInstanceId;
    }

    public void A0(Calendar calendar) {
        this.ticketSalesSellableOnDate = calendar;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final boolean getBranchIoTestEnabled() {
        return this.branchIoTestEnabled;
    }

    public void B0(String str) {
        this.timeMachineHeader = str;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final boolean getContentSquareEnabled() {
        return this.contentSquareEnabled;
    }

    public void C0(qm.m.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "value");
        this.trackingOption = aVar;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final boolean getCouchbaseVerboseLogging() {
        return this.couchbaseVerboseLogging;
    }

    public final void D0(boolean z) {
        this.tripExploreOmnibusEnabled = z;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final boolean getCustomHeaderEnabled() {
        return this.customHeaderEnabled;
    }

    public final void E0(boolean z) {
        this.vendoFromCouchbase = z;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public final List<CustomHeader> F() {
        return this.customHeaders;
    }

    public final List<DebugRemoteConfig> G() {
        return this.debugRemoteConfigurations;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final boolean getDebugRemoteConfigurationsEnabled() {
        return this.debugRemoteConfigurationsEnabled;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public SecretConfig.FeatureState getDineBookingState() {
        return this.dineBookingState;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public SecretConfig.FeatureState getDineModsState() {
        return this.dineModsState;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final boolean getDiscoverySearchServiceEnabled() {
        return this.discoverySearchServiceEnabled;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final boolean getFlutterSearchEnabled() {
        return this.flutterSearchEnabled;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final String getForceShuriMinAppVersion() {
        return this.forceShuriMinAppVersion;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public String getLocationCoordinates() {
        return this.locationCoordinates;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public boolean getNewRelicAnalyticsTrackerEnabled() {
        return this.newRelicAnalyticsTrackerEnabled;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final boolean getProdCEnabled() {
        return this.prodCEnabled;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final boolean getProfileScreenRecordingEnabled() {
        return this.profileScreenRecordingEnabled;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public String getProxyIp() {
        return this.proxyIp;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public String getProxyPort() {
        return this.proxyPort;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final boolean getSwitchRemoteConfigurationPriorityLaunchDarklyFirst() {
        return this.switchRemoteConfigurationPriorityLaunchDarklyFirst;
    }

    /* JADX INFO: renamed from: U, reason: from getter */
    public boolean getTicketSalesScreenshotEnabled() {
        return this.ticketSalesScreenshotEnabled;
    }

    public Calendar V() {
        if (this.parkAppConfiguration.j()) {
            return null;
        }
        return this.ticketSalesSellableOnDate;
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public String getTimeMachineHeader() {
        return this.timeMachineHeader;
    }

    /* JADX INFO: renamed from: X, reason: from getter */
    public boolean getTripExploreDefaultEnabled() {
        return this.tripExploreDefaultEnabled;
    }

    /* JADX INFO: renamed from: Y, reason: from getter */
    public final boolean getTripExploreOmnibusEnabled() {
        return this.tripExploreOmnibusEnabled;
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public final boolean getVendoFromCouchbase() {
        return this.vendoFromCouchbase;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public boolean getProxyEnabled() {
        return this.proxyEnabled;
    }

    public final void a0(boolean z) {
        this.adobeAssuranceEnabled = z;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public qm.m.a getTrackingOption() {
        return this.trackingOption;
    }

    public final void b0(boolean z) {
        this.aepLogsEnabled = z;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public final void c0(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.appInstanceId = str;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public final void d0(boolean z) {
        this.branchIoTestEnabled = z;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public final void e0(boolean z) {
        this.contentSquareEnabled = z;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public final void f0(boolean z) {
        this.couchbaseVerboseLogging = z;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public final void g0(boolean z) {
        this.customHeaderEnabled = z;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public String getReachabilityUrl() {
        return this.reachabilityUrl;
    }

    public final void h0(List<CustomHeader> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.customHeaders = list;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public final void i0(List<DebugRemoteConfig> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.debugRemoteConfigurations = list;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public final void j0(boolean z) {
        this.debugRemoteConfigurationsEnabled = z;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public String k() {
        if (this.parkAppConfiguration.j()) {
            return null;
        }
        return this.location.getMock();
    }

    public void k0(SecretConfig.FeatureState featureState) {
        Intrinsics.checkNotNullParameter(featureState, "value");
        this.dineBookingState = featureState;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public void l0(SecretConfig.FeatureState featureState) {
        Intrinsics.checkNotNullParameter(featureState, "value");
        this.dineModsState = featureState;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public final void m0(boolean z) {
        this.discoverySearchServiceEnabled = z;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public final void n0(boolean z) {
        this.flutterSearchEnabled = z;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public final void o0(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.forceShuriMinAppVersion = str;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public void p0(String str) {
        this.locationCoordinates = str;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public void q0(String str) {
        this.location.b(str);
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public void r0(boolean z) {
        this.newRelicAnalyticsTrackerEnabled = z;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public final void s0(boolean z) {
        this.prodCEnabled = z;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public final void t0(boolean z) {
        this.profileScreenRecordingEnabled = z;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public void u0(boolean z) {
        this.proxyEnabled = z;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public void v0(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.proxyIp = str;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public void w0(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.proxyPort = str;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    public void x0(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.reachabilityUrl = str;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final boolean getAdobeAssuranceEnabled() {
        return this.adobeAssuranceEnabled;
    }

    public final void y0(boolean z) {
        this.switchRemoteConfigurationPriorityLaunchDarklyFirst = z;
        SecretConfig.q(this, false, 1, (Object) null);
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final boolean getAepLogsEnabled() {
        return this.aepLogsEnabled;
    }

    public void z0(boolean z) {
        this.ticketSalesScreenshotEnabled = z;
        SecretConfig.q(this, false, 1, (Object) null);
    }
}
