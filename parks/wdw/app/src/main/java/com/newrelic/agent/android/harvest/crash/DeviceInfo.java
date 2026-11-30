package com.newrelic.agent.android.harvest.crash;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.harvest.DeviceInformation;
import com.newrelic.agent.android.harvest.EnvironmentInformation;
import com.newrelic.agent.android.harvest.type.HarvestableObject;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.com.google.gson.h;
import com.newrelic.com.google.gson.k;
import com.newrelic.com.google.gson.n;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceInfo extends HarvestableObject {
    private String OSBuild;
    private String OSVersion;
    private String architecture;
    private String deviceName;
    private String deviceUuid;
    private long[] diskAvailable;
    private long memoryUsage;
    private String modelNumber;
    private String networkStatus;
    private int orientation;
    private String runTime;
    private String screenResolution;

    public DeviceInfo() {
    }

    private h getDiskAvailableAsJson() {
        h hVar = new h();
        for (long j : this.diskAvailable) {
            hVar.q(SafeJsonPrimitive.factory(Long.valueOf(j)));
        }
        return hVar;
    }

    private static long[] longArrayFromJsonArray(h hVar) {
        long[] jArr = new long[hVar.size()];
        Iterator<k> it = hVar.iterator();
        int i = 0;
        while (it.hasNext()) {
            jArr[i] = it.next().i();
            i++;
        }
        return jArr;
    }

    public static DeviceInfo newFromJson(n nVar) {
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.memoryUsage = nVar.u("memoryUsage").i();
        deviceInfo.orientation = nVar.u("orientation").d();
        deviceInfo.networkStatus = nVar.u("networkStatus").j();
        deviceInfo.diskAvailable = longArrayFromJsonArray(nVar.u("diskAvailable").e());
        deviceInfo.OSVersion = nVar.u(AnalyticsAttribute.OS_VERSION_ATTRIBUTE).j();
        deviceInfo.deviceName = nVar.u("deviceName").j();
        deviceInfo.OSBuild = nVar.u(AnalyticsAttribute.OS_BUILD_ATTRIBUTE).j();
        deviceInfo.architecture = nVar.u(AnalyticsAttribute.ARCHITECTURE_ATTRIBUTE).j();
        deviceInfo.runTime = nVar.u(AnalyticsAttribute.RUNTIME_ATTRIBUTE).j();
        deviceInfo.modelNumber = nVar.u("modelNumber").j();
        deviceInfo.screenResolution = nVar.u("screenResolution").j();
        deviceInfo.deviceUuid = nVar.u("deviceUuid").j();
        return deviceInfo;
    }

    @Override // com.newrelic.agent.android.harvest.type.HarvestableObject, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public n asJsonObject() {
        n nVar = new n();
        nVar.q("memoryUsage", SafeJsonPrimitive.factory(Long.valueOf(this.memoryUsage)));
        nVar.q("orientation", SafeJsonPrimitive.factory(Integer.valueOf(this.orientation)));
        nVar.q("networkStatus", SafeJsonPrimitive.factory(this.networkStatus));
        nVar.q("diskAvailable", getDiskAvailableAsJson());
        nVar.q(AnalyticsAttribute.OS_VERSION_ATTRIBUTE, SafeJsonPrimitive.factory(this.OSVersion));
        nVar.q("deviceName", SafeJsonPrimitive.factory(this.deviceName));
        nVar.q(AnalyticsAttribute.OS_BUILD_ATTRIBUTE, SafeJsonPrimitive.factory(this.OSBuild));
        nVar.q(AnalyticsAttribute.ARCHITECTURE_ATTRIBUTE, SafeJsonPrimitive.factory(this.architecture));
        nVar.q(AnalyticsAttribute.RUNTIME_ATTRIBUTE, SafeJsonPrimitive.factory(this.runTime));
        nVar.q("modelNumber", SafeJsonPrimitive.factory(this.modelNumber));
        nVar.q("screenResolution", SafeJsonPrimitive.factory(this.screenResolution));
        nVar.q("deviceUuid", SafeJsonPrimitive.factory(this.deviceUuid));
        return nVar;
    }

    public DeviceInfo(DeviceInformation deviceInformation, EnvironmentInformation environmentInformation) {
        this.memoryUsage = environmentInformation.getMemoryUsage();
        this.orientation = environmentInformation.getOrientation();
        this.networkStatus = environmentInformation.getNetworkStatus();
        this.diskAvailable = environmentInformation.getDiskAvailable();
        this.OSVersion = deviceInformation.getOsVersion();
        this.deviceName = deviceInformation.getManufacturer();
        this.OSBuild = deviceInformation.getOsBuild();
        this.architecture = deviceInformation.getArchitecture();
        this.modelNumber = deviceInformation.getModel();
        this.screenResolution = deviceInformation.getSize();
        this.deviceUuid = deviceInformation.getDeviceId();
        this.runTime = deviceInformation.getRunTime();
    }
}
