package com.newrelic.agent.android.sessionReplay.models.IncrementalEvent;

import com.newrelic.com.google.gson.k;
import com.newrelic.com.google.gson.r;
import com.newrelic.com.google.gson.s;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public abstract class RRWebIncrementalData {
    public int source;

    public static class RRWebIncrementalDataSerializer implements s<RRWebIncrementalData> {
        @Override // com.newrelic.com.google.gson.s
        public k serialize(RRWebIncrementalData rRWebIncrementalData, Type type, r rVar) {
            return rVar.serialize(rRWebIncrementalData);
        }
    }
}
