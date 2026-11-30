package com.newrelic.agent.android.harvest.crash;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.harvest.ApplicationInformation;
import com.newrelic.agent.android.harvest.type.HarvestableObject;
import com.newrelic.agent.android.hybrid.data.HexAttribute;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.com.google.gson.n;

/* JADX INFO: loaded from: classes4.dex */
public class ApplicationInfo extends HarvestableObject {
    private String applicationBuild;
    private String applicationName;
    private String applicationVersion;
    private String bundleId;
    private int processId;

    public ApplicationInfo() {
        this.applicationName = "";
        this.applicationVersion = "";
        this.applicationBuild = "";
        this.bundleId = "";
        this.processId = 0;
    }

    public static ApplicationInfo newFromJson(n nVar) {
        ApplicationInfo applicationInfo = new ApplicationInfo();
        applicationInfo.applicationName = nVar.u(AnalyticsAttribute.APP_NAME_ATTRIBUTE).j();
        applicationInfo.applicationVersion = nVar.u("appVersion").j();
        applicationInfo.applicationBuild = nVar.u("appBuild").j();
        applicationInfo.bundleId = nVar.u(HexAttribute.HEX_ATTR_JSERROR_BUNDLEID).j();
        applicationInfo.processId = nVar.u("processId").d();
        return applicationInfo;
    }

    @Override // com.newrelic.agent.android.harvest.type.HarvestableObject, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public n asJsonObject() {
        n nVar = new n();
        nVar.q(AnalyticsAttribute.APP_NAME_ATTRIBUTE, SafeJsonPrimitive.factory(this.applicationName));
        nVar.q("appVersion", SafeJsonPrimitive.factory(this.applicationVersion));
        nVar.q("appBuild", SafeJsonPrimitive.factory(this.applicationBuild));
        nVar.q(HexAttribute.HEX_ATTR_JSERROR_BUNDLEID, SafeJsonPrimitive.factory(this.bundleId));
        nVar.q("processId", SafeJsonPrimitive.factory(Integer.valueOf(this.processId)));
        return nVar;
    }

    public String getApplicationBuild() {
        return this.applicationBuild;
    }

    public String getApplicationName() {
        return this.applicationName;
    }

    public String getApplicationVersion() {
        return this.applicationVersion;
    }

    public ApplicationInfo(ApplicationInformation applicationInformation) {
        this.applicationName = "";
        this.applicationVersion = "";
        this.applicationBuild = "";
        this.bundleId = "";
        this.processId = 0;
        this.applicationName = applicationInformation.getAppName();
        this.applicationVersion = applicationInformation.getAppVersion();
        this.applicationBuild = applicationInformation.getAppBuild();
        this.bundleId = applicationInformation.getPackageId();
    }
}
