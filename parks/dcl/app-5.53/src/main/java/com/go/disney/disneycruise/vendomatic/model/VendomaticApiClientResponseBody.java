package com.go.disney.disneycruise.vendomatic.model;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class VendomaticApiClientResponseBody {

    @SerializedName("values")
    private Map<String, String> values;

    public Map<String, String> getValues() {
        return this.values;
    }
}
