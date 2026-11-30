package com.disney.wdpro.park.settings;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ)\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/park/settings/v;", "", "<init>", "()V", "Lcom/disney/wdpro/park/settings/u;", "config", "", "", "b", "(Lcom/disney/wdpro/park/settings/u;)Ljava/util/Map;", "key", "value", "", "a", "(Lcom/disney/wdpro/park/settings/u;Ljava/lang/String;Ljava/lang/Object;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkLibSecretConfigFlutterBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkLibSecretConfigFlutterBridge.kt\ncom/disney/wdpro/park/settings/ParkLibSecretConfigFlutterBridge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,227:1\n204#1:228\n204#1:230\n204#1:232\n1#2:229\n1#2:231\n1#2:233\n1#2:234\n*S KotlinDebug\n*F\n+ 1 ParkLibSecretConfigFlutterBridge.kt\ncom/disney/wdpro/park/settings/ParkLibSecretConfigFlutterBridge\n*L\n133#1:228\n137#1:230\n165#1:232\n133#1:229\n137#1:231\n165#1:233\n*E\n"})
public final class v {
    public static final int $stable = 0;

    @NotNull
    public static final v INSTANCE = new v();

    private v() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JvmStatic
    public static final void a(@NotNull u config, @NotNull String key, @Nullable Object value) {
        Object obj;
        Object obj2;
        Object obj3;
        int iIntValue;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(key, "key");
        switch (key.hashCode()) {
            case -2128059866:
                if (key.equals("aepLogsEnabled")) {
                    Boolean bool = value instanceof Boolean ? (Boolean) value : null;
                    config.setAepLogsEnabled(bool != null ? bool.booleanValue() : config.getAepLogsEnabled());
                    break;
                }
                break;
            case -2002469177:
                if (key.equals("branchIoTestEnabled")) {
                    Boolean bool2 = value instanceof Boolean ? (Boolean) value : null;
                    config.setBranchIoTestEnabled(bool2 != null ? bool2.booleanValue() : config.getBranchIoTestEnabled());
                    break;
                }
                break;
            case -1912492655:
                if (key.equals(com.disney.wdpro.park.dashboard.utils.e.APP_INSTANCE_ID)) {
                    String appInstanceId = value instanceof String ? (String) value : null;
                    if (appInstanceId == null) {
                        appInstanceId = config.getAppInstanceId();
                    }
                    config.setAppInstanceId(appInstanceId);
                    break;
                }
                break;
            case -1868706042:
                if (key.equals("locationCoordinates")) {
                    String locationCoordinates = value instanceof String ? (String) value : null;
                    if (locationCoordinates == null) {
                        locationCoordinates = config.getLocationCoordinates();
                    }
                    config.setLocationCoordinates(locationCoordinates);
                    break;
                }
                break;
            case -1724652844:
                if (key.equals("dineBookingState")) {
                    String str = value instanceof String ? (String) value : null;
                    if (str != null) {
                        try {
                            Result.Companion companion = Result.Companion;
                            obj = Result.constructor-impl(com.disney.wdpro.commons.settings.f.b.valueOf(str));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        com.disney.wdpro.commons.settings.f.b dineBookingState = (com.disney.wdpro.commons.settings.f.b) ((Enum) (Result.isFailure-impl(obj) ? null : obj));
                        if (dineBookingState == null) {
                            dineBookingState = config.getDineBookingState();
                        }
                        config.setDineBookingState(dineBookingState);
                    }
                    break;
                }
                break;
            case -1696033413:
                if (key.equals("ticketSalesScreenshotEnabled")) {
                    Boolean bool3 = value instanceof Boolean ? (Boolean) value : null;
                    config.setTicketSalesScreenshotEnabled(bool3 != null ? bool3.booleanValue() : config.getTicketSalesScreenshotEnabled());
                    break;
                }
                break;
            case -1386267645:
                if (key.equals("customHeaderEnabled")) {
                    Boolean bool4 = value instanceof Boolean ? (Boolean) value : null;
                    config.setCustomHeaderEnabled(bool4 != null ? bool4.booleanValue() : config.getCustomHeaderEnabled());
                    break;
                }
                break;
            case -1305870507:
                if (key.equals("displayPropertyBoundsEnabled")) {
                    Boolean bool5 = value instanceof Boolean ? (Boolean) value : null;
                    config.setDisplayPropertyBoundsEnabled(bool5 != null ? bool5.booleanValue() : config.getDisplayPropertyBoundsEnabled());
                    break;
                }
                break;
            case -1252377131:
                if (key.equals("prodCEnabled")) {
                    Boolean bool6 = value instanceof Boolean ? (Boolean) value : null;
                    config.setProdCEnabled(bool6 != null ? bool6.booleanValue() : config.getProdCEnabled());
                    break;
                }
                break;
            case -1124396057:
                if (key.equals("timeMachineHeader")) {
                    String timeMachineHeader = value instanceof String ? (String) value : null;
                    if (timeMachineHeader == null) {
                        timeMachineHeader = config.getTimeMachineHeader();
                    }
                    config.setTimeMachineHeader(timeMachineHeader);
                    break;
                }
                break;
            case -1041258653:
                if (key.equals("adobeAssuranceEnabled")) {
                    Boolean bool7 = value instanceof Boolean ? (Boolean) value : null;
                    config.setAdobeAssuranceEnabled(bool7 != null ? bool7.booleanValue() : config.getAdobeAssuranceEnabled());
                    break;
                }
                break;
            case -998903868:
                if (key.equals("dineModsState")) {
                    String str2 = value instanceof String ? (String) value : null;
                    if (str2 != null) {
                        try {
                            Result.Companion companion3 = Result.Companion;
                            obj2 = Result.constructor-impl(com.disney.wdpro.commons.settings.f.b.valueOf(str2));
                        } catch (Throwable th2) {
                            Result.Companion companion4 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                        }
                        com.disney.wdpro.commons.settings.f.b dineModsState = (com.disney.wdpro.commons.settings.f.b) ((Enum) (Result.isFailure-impl(obj2) ? null : obj2));
                        if (dineModsState == null) {
                            dineModsState = config.getDineModsState();
                        }
                        config.setDineModsState(dineModsState);
                    }
                    break;
                }
                break;
            case -952039718:
                if (key.equals("switchRemoteConfigurationPriorityLaunchDarklyFirst")) {
                    Boolean bool8 = value instanceof Boolean ? (Boolean) value : null;
                    config.setSwitchRemoteConfigurationPriorityLaunchDarklyFirst(bool8 != null ? bool8.booleanValue() : config.getSwitchRemoteConfigurationPriorityLaunchDarklyFirst());
                    break;
                }
                break;
            case -829057603:
                if (key.equals("flutterSearchEnabled")) {
                    Boolean bool9 = value instanceof Boolean ? (Boolean) value : null;
                    config.setFlutterSearchEnabled(bool9 != null ? bool9.booleanValue() : config.getFlutterSearchEnabled());
                    break;
                }
                break;
            case -518740772:
                if (key.equals("couchbaseVerboseLogging")) {
                    Boolean bool10 = value instanceof Boolean ? (Boolean) value : null;
                    config.setCouchbaseVerboseLogging(bool10 != null ? bool10.booleanValue() : config.getCouchbaseVerboseLogging());
                    break;
                }
                break;
            case -476123121:
                if (key.equals("proxyPort")) {
                    String proxyPort = value instanceof String ? (String) value : null;
                    if (proxyPort == null) {
                        proxyPort = config.getProxyPort();
                    }
                    config.setProxyPort(proxyPort);
                    break;
                }
                break;
            case -308875211:
                if (key.equals("proxyIp")) {
                    String proxyIp = value instanceof String ? (String) value : null;
                    if (proxyIp == null) {
                        proxyIp = config.getProxyIp();
                    }
                    config.setProxyIp(proxyIp);
                    break;
                }
                break;
            case -289311336:
                if (key.equals("reachabilityUrl")) {
                    String reachabilityUrl = value instanceof String ? (String) value : null;
                    if (reachabilityUrl == null) {
                        reachabilityUrl = config.getReachabilityUrl();
                    }
                    config.setReachabilityUrl(reachabilityUrl);
                    break;
                }
                break;
            case -165101749:
                if (key.equals("debugRemoteConfigurationsEnabled")) {
                    Boolean bool11 = value instanceof Boolean ? (Boolean) value : null;
                    config.setDebugRemoteConfigurationsEnabled(bool11 != null ? bool11.booleanValue() : config.getDebugRemoteConfigurationsEnabled());
                    break;
                }
                break;
            case -58496289:
                if (key.equals("locationMock")) {
                    String locationMock = value instanceof String ? (String) value : null;
                    if (locationMock == null) {
                        locationMock = config.getLocationMock();
                    }
                    config.setLocationMock(locationMock);
                    break;
                }
                break;
            case 323520363:
                if (key.equals("contentSquareEnabled")) {
                    Boolean bool12 = value instanceof Boolean ? (Boolean) value : null;
                    config.setContentSquareEnabled(bool12 != null ? bool12.booleanValue() : config.getContentSquareEnabled());
                    break;
                }
                break;
            case 639821821:
                if (key.equals("forceShuriMinAppVersion")) {
                    String forceShuriMinAppVersion = value instanceof String ? (String) value : null;
                    if (forceShuriMinAppVersion == null) {
                        forceShuriMinAppVersion = config.getForceShuriMinAppVersion();
                    }
                    config.setForceShuriMinAppVersion(forceShuriMinAppVersion);
                    break;
                }
                break;
            case 795324295:
                if (key.equals("forceConnectivityInterceptorFailure")) {
                    Boolean bool13 = value instanceof Boolean ? (Boolean) value : null;
                    config.setForceConnectivityInterceptorFailure(bool13 != null ? bool13.booleanValue() : config.getForceConnectivityInterceptorFailure());
                    break;
                }
                break;
            case 875716851:
                if (key.equals("proxyEnabled")) {
                    Boolean bool14 = value instanceof Boolean ? (Boolean) value : null;
                    config.setProxyEnabled(bool14 != null ? bool14.booleanValue() : config.getProxyEnabled());
                    break;
                }
                break;
            case 1182303332:
                if (key.equals("discoverySearchServiceEnabled")) {
                    Boolean bool15 = value instanceof Boolean ? (Boolean) value : null;
                    config.setDiscoverySearchServiceEnabled(bool15 != null ? bool15.booleanValue() : config.getDiscoverySearchServiceEnabled());
                    break;
                }
                break;
            case 1338645163:
                if (key.equals("vendoFromCouchbase")) {
                    Boolean bool16 = value instanceof Boolean ? (Boolean) value : null;
                    config.setVendoFromCouchbase(bool16 != null ? bool16.booleanValue() : config.getVendoFromCouchbase());
                    break;
                }
                break;
            case 1894739468:
                if (key.equals("trackingOption")) {
                    String str3 = value instanceof String ? (String) value : null;
                    if (str3 != null) {
                        try {
                            Result.Companion companion5 = Result.Companion;
                            obj3 = Result.constructor-impl(com.disney.wdpro.analytics.n.a.valueOf(str3));
                        } catch (Throwable th3) {
                            Result.Companion companion6 = Result.Companion;
                            obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
                        }
                        com.disney.wdpro.analytics.n.a trackingOption = (com.disney.wdpro.analytics.n.a) ((Enum) (Result.isFailure-impl(obj3) ? null : obj3));
                        if (trackingOption == null) {
                            trackingOption = config.getTrackingOption();
                        }
                        config.setTrackingOption(trackingOption);
                    }
                    break;
                }
                break;
            case 1912845020:
                if (key.equals("newRelicAnalyticsTrackerEnabled")) {
                    Boolean bool17 = value instanceof Boolean ? (Boolean) value : null;
                    config.setNewRelicAnalyticsTrackerEnabled(bool17 != null ? bool17.booleanValue() : config.getNewRelicAnalyticsTrackerEnabled());
                    break;
                }
                break;
            case 1994428837:
                if (key.equals("profileScreenRecordingEnabled")) {
                    Boolean bool18 = value instanceof Boolean ? (Boolean) value : null;
                    config.setProfileScreenRecordingEnabled(bool18 != null ? bool18.booleanValue() : config.getProfileScreenRecordingEnabled());
                    break;
                }
                break;
            case 1995731616:
                if (key.equals("logLevel")) {
                    Integer num = value instanceof Integer ? (Integer) value : null;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        Long l = value instanceof Long ? (Long) value : null;
                        Integer numValueOf = l != null ? Integer.valueOf((int) l.longValue()) : null;
                        iIntValue = numValueOf != null ? numValueOf.intValue() : config.getLogLevel();
                    }
                    config.setLogLevel(iIntValue);
                    break;
                }
                break;
            case 2020164731:
                if (key.equals("localCouchbaseUrl")) {
                    String localCouchbaseUrl = value instanceof String ? (String) value : null;
                    if (localCouchbaseUrl == null) {
                        localCouchbaseUrl = config.getLocalCouchbaseUrl();
                    }
                    config.setLocalCouchbaseUrl(localCouchbaseUrl);
                    break;
                }
                break;
            case 2063388676:
                if (key.equals("softLaunchEnabled")) {
                    Boolean bool19 = value instanceof Boolean ? (Boolean) value : null;
                    config.setSoftLaunchEnabled(bool19 != null ? bool19.booleanValue() : config.getSoftLaunchEnabled());
                    break;
                }
                break;
        }
    }

    @JvmStatic
    @NotNull
    public static final Map<String, Object> b(@NotNull u config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("logLevel", Integer.valueOf(config.getLogLevel()));
        mapCreateMapBuilder.put("softLaunchEnabled", Boolean.valueOf(config.getSoftLaunchEnabled()));
        mapCreateMapBuilder.put("displayPropertyBoundsEnabled", Boolean.valueOf(config.getDisplayPropertyBoundsEnabled()));
        mapCreateMapBuilder.put("forceConnectivityInterceptorFailure", Boolean.valueOf(config.getForceConnectivityInterceptorFailure()));
        String localCouchbaseUrl = config.getLocalCouchbaseUrl();
        if (localCouchbaseUrl == null) {
            localCouchbaseUrl = "";
        }
        mapCreateMapBuilder.put("localCouchbaseUrl", localCouchbaseUrl);
        String locationMock = config.getLocationMock();
        if (locationMock == null) {
            locationMock = "";
        }
        mapCreateMapBuilder.put("locationMock", locationMock);
        mapCreateMapBuilder.put("proxyEnabled", Boolean.valueOf(config.getProxyEnabled()));
        mapCreateMapBuilder.put("proxyIp", config.getProxyIp());
        mapCreateMapBuilder.put("proxyPort", config.getProxyPort());
        mapCreateMapBuilder.put("reachabilityUrl", config.getReachabilityUrl());
        mapCreateMapBuilder.put("dineBookingState", config.getDineBookingState().name());
        mapCreateMapBuilder.put("dineModsState", config.getDineModsState().name());
        String locationCoordinates = config.getLocationCoordinates();
        if (locationCoordinates == null) {
            locationCoordinates = "";
        }
        mapCreateMapBuilder.put("locationCoordinates", locationCoordinates);
        String timeMachineHeader = config.getTimeMachineHeader();
        mapCreateMapBuilder.put("timeMachineHeader", timeMachineHeader != null ? timeMachineHeader : "");
        mapCreateMapBuilder.put("ticketSalesScreenshotEnabled", Boolean.valueOf(config.getTicketSalesScreenshotEnabled()));
        mapCreateMapBuilder.put("newRelicAnalyticsTrackerEnabled", Boolean.valueOf(config.getNewRelicAnalyticsTrackerEnabled()));
        mapCreateMapBuilder.put("profileScreenRecordingEnabled", Boolean.valueOf(config.getProfileScreenRecordingEnabled()));
        mapCreateMapBuilder.put("prodCEnabled", Boolean.valueOf(config.getProdCEnabled()));
        mapCreateMapBuilder.put("aepLogsEnabled", Boolean.valueOf(config.getAepLogsEnabled()));
        mapCreateMapBuilder.put("branchIoTestEnabled", Boolean.valueOf(config.getBranchIoTestEnabled()));
        mapCreateMapBuilder.put("trackingOption", config.getTrackingOption().name());
        mapCreateMapBuilder.put("adobeAssuranceEnabled", Boolean.valueOf(config.getAdobeAssuranceEnabled()));
        mapCreateMapBuilder.put("contentSquareEnabled", Boolean.valueOf(config.getContentSquareEnabled()));
        mapCreateMapBuilder.put("vendoFromCouchbase", Boolean.valueOf(config.getVendoFromCouchbase()));
        mapCreateMapBuilder.put(com.disney.wdpro.park.dashboard.utils.e.APP_INSTANCE_ID, config.getAppInstanceId());
        mapCreateMapBuilder.put("forceShuriMinAppVersion", config.getForceShuriMinAppVersion());
        mapCreateMapBuilder.put("couchbaseVerboseLogging", Boolean.valueOf(config.getCouchbaseVerboseLogging()));
        mapCreateMapBuilder.put("discoverySearchServiceEnabled", Boolean.valueOf(config.getDiscoverySearchServiceEnabled()));
        mapCreateMapBuilder.put("flutterSearchEnabled", Boolean.valueOf(config.getFlutterSearchEnabled()));
        mapCreateMapBuilder.put("switchRemoteConfigurationPriorityLaunchDarklyFirst", Boolean.valueOf(config.getSwitchRemoteConfigurationPriorityLaunchDarklyFirst()));
        mapCreateMapBuilder.put("customHeaderEnabled", Boolean.valueOf(config.getCustomHeaderEnabled()));
        mapCreateMapBuilder.put("debugRemoteConfigurationsEnabled", Boolean.valueOf(config.getDebugRemoteConfigurationsEnabled()));
        return MapsKt.build(mapCreateMapBuilder);
    }
}
