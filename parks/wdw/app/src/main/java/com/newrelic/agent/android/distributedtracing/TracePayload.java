package com.newrelic.agent.android.distributedtracing;

import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.com.google.gson.h;
import com.newrelic.com.google.gson.n;
import com.newrelic.com.google.gson.q;

/* JADX INFO: loaded from: classes4.dex */
public class TracePayload implements TraceHeader {
    static final String ACCOUNT_ID_KEY = "ac";
    static final String APP_ID_KEY = "ap";
    static final String CALLER_TYPE = "Mobile";
    static final String DATA_KEY = "d";
    static final String GUID_KEY = "id";
    static final int MAJOR_VERSION = 0;
    static final int MINOR_VERSION = 2;
    static final String PAYLOAD_TYPE_KEY = "ty";
    static final String TIMESTAMP_KEY = "ti";
    static final String TRACE_ID_KEY = "tr";
    public static final String TRACE_PAYLOAD_HEADER = "newrelic";
    static final String TRUST_ACCOUNT_KEY = "tk";
    static final String VERSION_KEY = "v";
    private static final AgentLog log = AgentLogManager.getAgentLog();
    final String spanId;
    final long timestampMs = DistributedTracing.generateNormalizedTimestamp();
    final TraceContext traceContext;

    public TracePayload(TraceContext traceContext) {
        this.traceContext = traceContext;
        TracePayload tracePayload = traceContext.tracePayload;
        this.spanId = tracePayload == null ? traceContext.getParentId() : tracePayload.spanId;
    }

    String asBase64Json() {
        try {
            return Agent.getEncoder().encodeNoWrap(asJson().toString().getBytes());
        } catch (Exception e) {
            log.error("asBase64Json: " + e.getLocalizedMessage());
            return "";
        }
    }

    public n asJson() {
        n nVar = new n();
        h hVar = new h();
        n nVar2 = new n();
        try {
            hVar.q(new q((Number) 0));
            hVar.q(new q((Number) 2));
            nVar2.q(PAYLOAD_TYPE_KEY, new q("Mobile"));
            nVar2.q(ACCOUNT_ID_KEY, new q(this.traceContext.traceConfiguration.accountId));
            nVar2.q(APP_ID_KEY, new q(this.traceContext.traceConfiguration.applicationId));
            nVar2.q(TRACE_ID_KEY, new q(this.traceContext.traceId));
            nVar2.q("id", new q(this.spanId));
            nVar2.q(TIMESTAMP_KEY, new q(Long.valueOf(this.timestampMs)));
            nVar2.q(TRUST_ACCOUNT_KEY, new q(this.traceContext.traceConfiguration.trustedAccountId));
            nVar.q(VERSION_KEY, hVar);
            nVar.q(DATA_KEY, nVar2);
            return nVar;
        } catch (Exception e) {
            log.error("Unable to create payload asJSON", e);
            return nVar;
        }
    }

    @Override // com.newrelic.agent.android.distributedtracing.TraceHeader
    public String getHeaderName() {
        return "newrelic";
    }

    @Override // com.newrelic.agent.android.distributedtracing.TraceHeader
    public String getHeaderValue() {
        return asBase64Json();
    }

    public String getSpanId() {
        return this.spanId;
    }

    public String getTraceId() {
        return this.traceContext.getTraceId();
    }
}
