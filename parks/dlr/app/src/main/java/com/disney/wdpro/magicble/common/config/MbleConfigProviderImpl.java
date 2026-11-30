package com.disney.wdpro.magicble.common.config;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.p;
import com.disney.wdpro.commons.settings.f;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.magicble.beacon.model.MbleBeacon;
import com.disney.wdpro.magicble.common.MbleGeofence;
import com.disney.wdpro.magicble.settings.LocationRegionsSecretConfig;
import com.disney.wdpro.magicble.settings.MbleSecretConfig;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\t\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0012H\u0016¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\u0012H\u0016¢\u0006\u0004\b&\u0010$J\u000f\u0010'\u001a\u00020\u0012H\u0016¢\u0006\u0004\b'\u0010$J\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100(H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0012H\u0016¢\u0006\u0004\b+\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00100¨\u00061"}, d2 = {"Lcom/disney/wdpro/magicble/common/config/MbleConfigProviderImpl;", "Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfig", "Lcom/disney/wdpro/magicble/settings/MbleSecretConfig;", "secretSettings", "Lcom/disney/wdpro/magicble/settings/LocationRegionsSecretConfig;", "locationServicesSecretSettings", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/n;", "parkAppIdentifier", "<init>", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/magicble/settings/MbleSecretConfig;Lcom/disney/wdpro/magicble/settings/LocationRegionsSecretConfig;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/commons/settings/f$b;", "state", "", "key", "", "default", "secretSettingsOrMinVersionCheck", "(Lcom/disney/wdpro/commons/settings/f$b;Ljava/lang/String;Z)Z", "minVersionCheck", "(Ljava/lang/String;Z)Z", "Lcom/disney/wdpro/magicble/common/config/MbleCastAreaConfig;", "getCastAreaConfig", "()Lcom/disney/wdpro/magicble/common/config/MbleCastAreaConfig;", "Lcom/disney/wdpro/magicble/common/config/MbleBeaconConfig;", "getBeaconConfig", "()Lcom/disney/wdpro/magicble/common/config/MbleBeaconConfig;", "", "getUpdateTokenTimeIntervalHours", "()I", "getUpdateTokenTimePeriodMins", "getRefreshTokenListTimePeriodHours", "isReportingEnabled", "()Z", "isMagicBleEnabled", "isAdvertiseOutsideGeofenceEnabled", "isBeaconDetectionEnabled", "", "getBeaconUuids", "()Ljava/util/List;", "isDisneyLocationServicesEnabled", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/magicble/settings/MbleSecretConfig;", "Lcom/disney/wdpro/magicble/settings/LocationRegionsSecretConfig;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/commons/n;", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMbleConfigProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MbleConfigProviderImpl.kt\ncom/disney/wdpro/magicble/common/config/MbleConfigProviderImpl\n+ 2 RemoteConfiguration.kt\ncom/disney/wdpro/commons/config/RemoteConfigurationKt\n*L\n1#1,185:1\n25#2:186\n25#2:187\n25#2:188\n*S KotlinDebug\n*F\n+ 1 MbleConfigProviderImpl.kt\ncom/disney/wdpro/magicble/common/config/MbleConfigProviderImpl\n*L\n25#1:186\n46#1:187\n126#1:188\n*E\n"})
public final class MbleConfigProviderImpl implements MbleConfigProvider {

    @NotNull
    private final a appVersionUtils;

    @NotNull
    private final LocationRegionsSecretConfig locationServicesSecretSettings;

    @NotNull
    private final n parkAppIdentifier;

    @NotNull
    private final RemoteConfiguration remoteConfig;

    @NotNull
    private final MbleSecretConfig secretSettings;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[p.values().length];
            try {
                iArr[p.DLR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.WDW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[f.b.values().length];
            try {
                iArr2[f.b.REMOTE_CONFIG.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[f.b.ENABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Inject
    public MbleConfigProviderImpl(@NotNull RemoteConfiguration remoteConfiguration, @NotNull MbleSecretConfig mbleSecretConfig, @NotNull LocationRegionsSecretConfig locationRegionsSecretConfig, @NotNull a aVar, @NotNull n nVar) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfig");
        Intrinsics.checkNotNullParameter(mbleSecretConfig, "secretSettings");
        Intrinsics.checkNotNullParameter(locationRegionsSecretConfig, "locationServicesSecretSettings");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(nVar, "parkAppIdentifier");
        this.remoteConfig = remoteConfiguration;
        this.secretSettings = mbleSecretConfig;
        this.locationServicesSecretSettings = locationRegionsSecretConfig;
        this.appVersionUtils = aVar;
        this.parkAppIdentifier = nVar;
    }

    private final boolean minVersionCheck(String key, boolean z) {
        String asString = RemoteConfigurationKt.getAsString(this.remoteConfig, key);
        return asString != null ? this.appVersionUtils.b(asString, z) : z;
    }

    private final boolean secretSettingsOrMinVersionCheck(f.b state, String key, boolean z) {
        int i = WhenMappings.$EnumSwitchMapping$1[state.ordinal()];
        if (i != 1) {
            return i == 2;
        }
        return minVersionCheck(key, z);
    }

    @Override // com.disney.wdpro.magicble.common.config.MbleConfigProvider
    @NotNull
    public MbleBeaconConfig getBeaconConfig() {
        MbleBeaconConfig mbleBeaconConfig = (MbleBeaconConfig) this.remoteConfig.getAsType("mbleBeaconConfig", MbleBeaconConfig.class);
        if (mbleBeaconConfig != null) {
            return mbleBeaconConfig;
        }
        p pVarC = this.parkAppIdentifier.c();
        int i = pVarC == null ? -1 : WhenMappings.$EnumSwitchMapping$0[pVarC.ordinal()];
        if (i != 1) {
            return i != 2 ? new MbleBeaconConfig(CollectionsKt.emptyList(), 15, CollectionsKt.emptyList(), 15) : new MbleBeaconConfig(CollectionsKt.listOf(new MbleGeofence("MDX_region", 28.388456d, -81.575611d, 6200L)), 15, CollectionsKt.listOf(new MbleBeacon[]{new MbleBeacon("be5202c7-4017-4489-9cb2-d73d62cd529d", 1, 1), new MbleBeacon("33d7a845-8362-4bda-bf66-900ca360fa73", 1, 1)}), 15);
        }
        return new MbleBeaconConfig(CollectionsKt.listOf(new MbleGeofence[]{new MbleGeofence("DLR_region", 33.810713d, -117.921865d, 2100L), new MbleGeofence("FA_region", 28.3582677d, -81.5620185d, 2100L)}), 15, CollectionsKt.emptyList(), 15);
    }

    @Override // com.disney.wdpro.magicble.common.config.MbleConfigProvider
    @NotNull
    public List<String> getBeaconUuids() {
        List<String> list = (List) this.remoteConfig.getAsType("mbleBeaconUuids", List.class);
        if (list != null) {
            return list;
        }
        p pVarC = this.parkAppIdentifier.c();
        int i = pVarC == null ? -1 : WhenMappings.$EnumSwitchMapping$0[pVarC.ordinal()];
        if (i != 1) {
            return i != 2 ? CollectionsKt.emptyList() : CollectionsKt.listOf(new String[]{"45452533-2c8a-40eb-8cb4-c4a835d4a956", "e9d189e4-9fd4-4085-8048-fe6ba1c28f00", "65dd486d-1895-489e-89fb-1384abdeb3d8", "4469736e-6579-426b-6e31-3333374d4b50", "1083a47e-1031-4c95-a36c-059e7d834274", "bc85ceaa-e2e2-435d-b049-9b70d5151c3b"});
        }
        return CollectionsKt.listOf(new String[]{"BE5202C7-4017-4489-9CB2-D73D62CD529D", "2B6C736B-B9C0-421F-8DC1-95B8D56784E3"});
    }

    @Override // com.disney.wdpro.magicble.common.config.MbleConfigProvider
    @NotNull
    public MbleCastAreaConfig getCastAreaConfig() {
        List listListOf;
        MbleCastAreaConfig mbleCastAreaConfig = (MbleCastAreaConfig) this.remoteConfig.getAsType("mbleCastAreaConfig", MbleCastAreaConfig.class);
        if (mbleCastAreaConfig == null) {
            p pVarC = this.parkAppIdentifier.c();
            int i = pVarC == null ? -1 : WhenMappings.$EnumSwitchMapping$0[pVarC.ordinal()];
            if (i != 1) {
                listListOf = i != 2 ? CollectionsKt.emptyList() : CollectionsKt.emptyList();
            } else {
                listListOf = CollectionsKt.listOf(new MbleBeacon("BE5202C7-4017-4489-9CB2-D73D62CD529D", 1, 1));
            }
            mbleCastAreaConfig = new MbleCastAreaConfig(listListOf, 6);
        }
        return mbleCastAreaConfig;
    }

    @Override // com.disney.wdpro.mblecore.common.MbleCoreToggles
    public int getRefreshTokenListTimePeriodHours() {
        Integer asInt = RemoteConfigurationKt.getAsInt(this.remoteConfig, "mbleRefreshTokenListTimePeriodHours");
        if (asInt != null) {
            return asInt.intValue();
        }
        return 24;
    }

    @Override // com.disney.wdpro.magicble.common.config.MbleConfigProvider
    public int getUpdateTokenTimeIntervalHours() {
        Integer asInt = RemoteConfigurationKt.getAsInt(this.remoteConfig, "mbleUpdateTokenTimeIntervalHours");
        if (asInt != null) {
            return asInt.intValue();
        }
        return 24;
    }

    @Override // com.disney.wdpro.mblecore.common.MbleCoreToggles
    public int getUpdateTokenTimePeriodMins() {
        return getBeaconConfig().getUpdateTokenTimePeriodMins();
    }

    @Override // com.disney.wdpro.magicble.common.config.MbleConfigProvider
    public boolean isAdvertiseOutsideGeofenceEnabled() {
        return secretSettingsOrMinVersionCheck(this.secretSettings.getMagicBleAdvertiseOutsideGeofenceState(), "minAppVersionMbleAdvertiseOutsideGeofenceAndroid", false);
    }

    @Override // com.disney.wdpro.magicble.common.config.MbleConfigProvider
    public boolean isBeaconDetectionEnabled() {
        return minVersionCheck("minAppVersionMbleEnableBeaconDetection", true);
    }

    @Override // com.disney.wdpro.magicble.common.config.MbleConfigProvider
    public boolean isDisneyLocationServicesEnabled() {
        return secretSettingsOrMinVersionCheck(this.locationServicesSecretSettings.getLocationRegionsFeatureState(), "minAppVersionForLocationServicesFeature", true);
    }

    @Override // com.disney.wdpro.magicble.common.config.MbleConfigProvider
    public boolean isMagicBleEnabled() {
        return secretSettingsOrMinVersionCheck(this.secretSettings.getMagicBleFeatureState(), "minAppVersionMbleFeatureEnable", true);
    }

    @Override // com.disney.wdpro.magicble.common.config.MbleConfigProvider
    public boolean isReportingEnabled() {
        return minVersionCheck("minAppVersionMbleReportingEnabled", true);
    }
}
