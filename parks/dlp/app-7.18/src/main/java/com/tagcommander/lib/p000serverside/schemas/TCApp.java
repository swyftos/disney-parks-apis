package com.tagcommander.lib.p000serverside.schemas;

import com.tagcommander.lib.core.CoreGenerated;
import com.tagcommander.lib.core.TCAdditionalProperties;
import com.tagcommander.lib.core.TCCoreConstants;
import com.tagcommander.lib.core.TCCoreVariables;
import com.tagcommander.lib.core.TCLogger;
import com.tagcommander.lib.core.TCUtils;
import com.tagcommander.lib.p000serverside.ServerSideGenerated;
import com.tagcommander.lib.p000serverside.TCPredefinedVariables;
import com.tagcommander.lib.p000serverside.TCServerSideConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class TCApp extends TCAdditionalProperties {
    private static volatile TCApp INSTANCE;
    public String build;
    public String consentVersion;
    public String coreVersion;
    public String name;
    public String nameSpace;
    public String serverSideVersion;
    public String version;

    private TCApp() {
        TCPredefinedVariables tCPredefinedVariables = TCPredefinedVariables.getInstance();
        this.name = tCPredefinedVariables.getData(TCServerSideConstants.kTCPredefinedVariable_ApplicationName);
        this.version = tCPredefinedVariables.getData(TCServerSideConstants.kTCPredefinedVariable_ApplicationVersion);
        this.build = tCPredefinedVariables.getData(TCServerSideConstants.kTCPredefinedVariable_ApplicationBuild);
        this.nameSpace = tCPredefinedVariables.getData(TCServerSideConstants.kTCPredefinedVariable_BundleID);
        this.coreVersion = CoreGenerated.kTCCoreVersion;
        this.serverSideVersion = ServerSideGenerated.kTCServerSideVersion;
        this.consentVersion = "";
    }

    public static TCApp getInstance() {
        if (INSTANCE == null) {
            synchronized (TCApp.class) {
                try {
                    if (INSTANCE == null) {
                        INSTANCE = new TCApp();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return INSTANCE;
    }

    public JSONObject getJsonObject() {
        JSONObject jSONObject = new JSONObject(getAdditionalProperties());
        this.consentVersion = TCCoreVariables.getInstance().getData(TCCoreConstants.TC_ConsentVersion);
        try {
            TCUtils.setString("name", this.name, jSONObject);
            TCUtils.setString("version", this.version, jSONObject);
            TCUtils.setString("build", this.build, jSONObject);
            TCUtils.setString("namespace", this.nameSpace, jSONObject);
            TCUtils.setString(TCEventPropertiesNames.TCA_COREVERSION, this.coreVersion, jSONObject);
            TCUtils.setString(TCEventPropertiesNames.TCA_SERVERSIDEVERSION, this.serverSideVersion, jSONObject);
            TCUtils.setString(TCEventPropertiesNames.TCA_CONSENTVERSION, this.consentVersion, jSONObject);
        } catch (Exception e) {
            TCLogger.getInstance().logMessage("TCApp: Error putting information in JSON Object: " + e.getMessage(), 6);
        }
        return jSONObject;
    }
}
