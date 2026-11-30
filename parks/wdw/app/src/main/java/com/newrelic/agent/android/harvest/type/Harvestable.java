package com.newrelic.agent.android.harvest.type;

import com.newrelic.com.google.gson.h;
import com.newrelic.com.google.gson.k;
import com.newrelic.com.google.gson.n;
import com.newrelic.com.google.gson.q;

/* JADX INFO: loaded from: classes4.dex */
public interface Harvestable {

    public enum Type {
        OBJECT,
        ARRAY,
        VALUE
    }

    k asJson();

    h asJsonArray();

    n asJsonObject();

    q asJsonPrimitive();

    Type getType();

    String toJsonString();
}
