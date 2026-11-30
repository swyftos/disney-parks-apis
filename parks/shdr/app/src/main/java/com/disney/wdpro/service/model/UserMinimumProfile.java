package com.disney.wdpro.service.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class UserMinimumProfile implements Serializable {
    private static final int MODEL_VERSION = 1;
    private static final long serialVersionUID = -4244212511206581916L;

    @SerializedName("isAdult")
    private boolean adult;
    private int modelVersion = 1;

    public boolean isCurrentVersion() {
        return 1 == this.modelVersion;
    }
}
