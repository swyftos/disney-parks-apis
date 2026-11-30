package com.newrelic.agent.android.sessionReplay.models;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.com.google.gson.k;
import com.newrelic.com.google.gson.n;
import com.newrelic.com.google.gson.r;
import com.newrelic.com.google.gson.s;
import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AttributesSerializer implements s<Attributes> {
    @Override // com.newrelic.com.google.gson.s
    public k serialize(Attributes attributes, Type type, r rVar) {
        n nVar = new n();
        n nVar2 = new n();
        for (Map.Entry<String, String> entry : attributes.getMetadata().entrySet()) {
            if (ComposeSessionReplayConstants.CSS.STYLE.equals(entry.getKey())) {
                nVar.t(entry.getKey(), entry.getValue());
            } else {
                nVar2.t(entry.getKey(), entry.getValue());
            }
        }
        if (nVar2.size() > 0) {
            nVar.q(ComposeSessionReplayConstants.CSS.STYLE, nVar2);
        }
        if (attributes.getId() != null) {
            nVar.t("id", attributes.getId());
        }
        if (attributes.getType() != null) {
            nVar.t(AnalyticsAttribute.TYPE_ATTRIBUTE, attributes.getType());
        }
        if (attributes.getValue() != null) {
            nVar.t("value", attributes.getValue());
        }
        return nVar;
    }
}
