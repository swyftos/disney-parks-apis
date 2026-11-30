package com.newrelic.agent.android.sessionReplay.models;

import com.newrelic.com.google.gson.annotations.JsonAdapter;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
@JsonAdapter(AttributesSerializer.class)
public class Attributes {
    public String id;
    public Map<String, String> metadata = new HashMap();
    public String type;
    public String value;

    public Map<String, String> getMetadata() {
        return this.metadata;
    }

    public void setMetadata(Map<String, String> map) {
        this.metadata = map;
    }

    public Attributes(String str) {
        this.id = str;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
