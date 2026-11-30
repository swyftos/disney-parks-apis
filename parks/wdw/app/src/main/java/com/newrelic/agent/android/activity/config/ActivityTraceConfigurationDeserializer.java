package com.newrelic.agent.android.activity.config;

import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.com.google.gson.h;
import com.newrelic.com.google.gson.i;
import com.newrelic.com.google.gson.j;
import com.newrelic.com.google.gson.k;
import com.newrelic.com.google.gson.o;
import com.newrelic.com.google.gson.q;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityTraceConfigurationDeserializer implements j<ActivityTraceConfiguration> {
    private final AgentLog log = AgentLogManager.getAgentLog();

    private void error(String str) {
        this.log.error("ActivityTraceConfigurationDeserializer: " + str);
    }

    private Integer getInteger(k kVar) {
        if (!kVar.p()) {
            error("Expected an integer.");
            return null;
        }
        q qVarH = kVar.h();
        if (!qVarH.v()) {
            error("Expected an integer.");
            return null;
        }
        int iD = qVarH.d();
        if (iD >= 0) {
            return Integer.valueOf(iD);
        }
        error("Integer value must not be negative");
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.newrelic.com.google.gson.j
    public ActivityTraceConfiguration deserialize(k kVar, Type type, i iVar) throws o {
        ActivityTraceConfiguration activityTraceConfiguration = new ActivityTraceConfiguration();
        if (!kVar.k()) {
            error("Expected root element to be an array.");
            return null;
        }
        h hVarE = kVar.e();
        if (hVarE.size() != 2) {
            error("Root array must contain 2 elements.");
            return null;
        }
        Integer integer = getInteger(hVarE.s(0));
        if (integer == null) {
            return null;
        }
        if (integer.intValue() < 0) {
            error("The first element of the root array must not be negative.");
            return null;
        }
        activityTraceConfiguration.setMaxTotalTraceCount(integer.intValue());
        return activityTraceConfiguration;
    }
}
