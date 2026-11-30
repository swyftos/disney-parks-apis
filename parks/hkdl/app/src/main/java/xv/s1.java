package xv;

import android.content.Context;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionFeatureFlags;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsAnonymousConfiguration;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionLevelDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.SourceDTO;
import com.disney.wdpro.locationservices.location_regions.services.environment.LocationRegionsEnvironment;
import java.lang.ref.WeakReference;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lxv/s1;", "", "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Ljw/j;", "settings", "Lcom/disney/wdpro/park/analytics/i;", "appInstanceIdProvider", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", "b", "(Landroid/content/Context;Ljw/j;Lcom/disney/wdpro/park/analytics/i;)Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lbp/a;", "appVersionUtils", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionFeatureFlags;", "d", "(Ljw/j;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lbp/a;)Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionFeatureFlags;", "Ljw/f;", "environment", "Lcom/disney/wdpro/locationservices/location_regions/services/environment/LocationRegionsEnvironment;", "c", "(Ljw/f;)Lcom/disney/wdpro/locationservices/location_regions/services/environment/LocationRegionsEnvironment;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lnx/b;", "a", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)Lnx/b;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class s1 {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"xv/s1$a", "Lnx/b;", "", "getAccessToken", "()Ljava/lang/String;", "getGuestSwid", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements nx.b {
        final /* synthetic */ AuthenticationManager $authenticationManager;

        a(AuthenticationManager authenticationManager) {
            this.$authenticationManager = authenticationManager;
        }

        public String getAccessToken() {
            return this.$authenticationManager.getAuthToken("com.disney.android.public", null, false);
        }

        public String getGuestSwid() {
            String userSwid = this.$authenticationManager.getUserSwid();
            if (userSwid == null || userSwid.length() == 0) {
                return null;
            }
            return userSwid;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"xv/s1$b", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionFeatureFlags;", "", "isEnabled", "()Z", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHKDLLocationRegionsModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLLocationRegionsModule.kt\ncom/disney/wdpro/hkdl/di/HKDLLocationRegionsModule$providesLocationRegionsFeatureFlags$1\n+ 2 RemoteConfiguration.kt\ncom/disney/wdpro/commons/config/RemoteConfigurationKt\n*L\n1#1,89:1\n25#2:90\n*S KotlinDebug\n*F\n+ 1 HKDLLocationRegionsModule.kt\ncom/disney/wdpro/hkdl/di/HKDLLocationRegionsModule$providesLocationRegionsFeatureFlags$1\n*L\n53#1:90\n*E\n"})
    public static final class b implements DisneyLocationRegionFeatureFlags {
        final /* synthetic */ bp.a $appVersionUtils;
        final /* synthetic */ RemoteConfiguration $remoteConfiguration;
        final /* synthetic */ jw.j $settings;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[SecretConfig.FeatureState.values().length];
                try {
                    iArr[SecretConfig.FeatureState.ENABLED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SecretConfig.FeatureState.DISABLED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SecretConfig.FeatureState.REMOTE_CONFIG.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        b(RemoteConfiguration remoteConfiguration, bp.a aVar, jw.j jVar) {
            this.$remoteConfiguration = remoteConfiguration;
            this.$appVersionUtils = aVar;
            this.$settings = jVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public boolean isEnabled() throws NoWhenBranchMatchedException {
            boolean zB = this.$appVersionUtils.b((String) this.$remoteConfiguration.getAsType("minAppVersionForLocationServicesFeature", String.class), false);
            int i = a.$EnumSwitchMapping$0[this.$settings.getLocationRegionsFeatureState().ordinal()];
            if (i == 1) {
                return true;
            }
            if (i == 2) {
                return false;
            }
            if (i == 3) {
                return zB;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    @Singleton
    public final nx.b a(AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        return new a(authenticationManager);
    }

    @Singleton
    public final LocationRegionsConfiguration b(Context context, jw.j settings, com.disney.wdpro.park.analytics.i appInstanceIdProvider) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(appInstanceIdProvider, "appInstanceIdProvider");
        return new LocationRegionsConfiguration(new WeakReference(context), "android_id", SourceDTO.HKDL_PARK_APP, settings.getLocationRegionParentId(), (RegionLevelDTO) null, new LocationRegionsAnonymousConfiguration.AnonymousUploadingEnabled(appInstanceIdProvider.getAppId()), false, 0L, 208, (DefaultConstructorMarker) null);
    }

    @Singleton
    public final LocationRegionsEnvironment c(jw.f environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }

    @Singleton
    public final DisneyLocationRegionFeatureFlags d(jw.j settings, RemoteConfiguration remoteConfiguration, bp.a appVersionUtils) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        return new b(remoteConfiguration, appVersionUtils, settings);
    }
}
