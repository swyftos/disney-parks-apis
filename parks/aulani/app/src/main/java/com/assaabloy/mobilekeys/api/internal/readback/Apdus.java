package com.assaabloy.mobilekeys.api.internal.readback;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class Apdus {

    @SerializedName("apdus")
    private final List<String> readbackApdus;
    private final String sessionId;

    public Apdus(String str, List<String> list) {
        this.sessionId = str;
        this.readbackApdus = list;
    }

    public List<String> getReadbackApdus() {
        return this.readbackApdus;
    }

    public String getSessionId() {
        return this.sessionId;
    }
}
