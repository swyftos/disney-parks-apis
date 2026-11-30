package com.newrelic.agent.android.harvest.crash;

import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.harvest.type.HarvestableObject;
import com.newrelic.com.google.gson.n;
import com.newrelic.com.google.gson.q;

/* JADX INFO: loaded from: classes4.dex */
public class ExceptionInfo extends HarvestableObject {
    private String className;
    private String message;

    public ExceptionInfo() {
    }

    public static ExceptionInfo newFromJson(n nVar) {
        ExceptionInfo exceptionInfo = new ExceptionInfo();
        exceptionInfo.className = nVar.v("name") ? nVar.u("name").j() : "";
        exceptionInfo.message = nVar.v(HexAttribute.HEX_ATTR_CAUSE) ? nVar.u(HexAttribute.HEX_ATTR_CAUSE).j() : "";
        return exceptionInfo;
    }

    @Override // com.newrelic.agent.android.harvest.type.HarvestableObject, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public n asJsonObject() {
        n nVar = new n();
        String str = this.className;
        if (str == null) {
            str = "";
        }
        nVar.q("name", new q(str));
        String str2 = this.message;
        nVar.q(HexAttribute.HEX_ATTR_CAUSE, new q(str2 != null ? str2 : ""));
        return nVar;
    }

    public String getClassName() {
        return this.className;
    }

    public String getMessage() {
        return this.message;
    }

    public ExceptionInfo(Throwable th) {
        this.className = th.getClass().getName();
        if (th.getMessage() != null) {
            this.message = th.getMessage();
        } else {
            this.message = "";
        }
    }
}
