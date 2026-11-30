package com.go.disney.disneycruise.vendomatic.model;

import com.google.gson.annotations.SerializedName;
import com.twilio.voice.EventKeys;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class VendomaticApiClientResponseBody {

    @SerializedName(EventKeys.VALUES_KEY)
    private Map<String, String> values;

    public Map<String, String> getValues() {
        return this.values;
    }
}
