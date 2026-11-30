package com.disney.wdpro.fastpassui.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class Conflict implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("message")
    private final ConflictType conflictType;
    private final List<String> entitlements;

    public Conflict(List<String> list, ConflictType conflictType) {
        this.entitlements = list;
        this.conflictType = conflictType;
    }

    public ConflictType getConflictType() {
        return this.conflictType;
    }

    public List<String> getEntitlements() {
        return this.entitlements;
    }
}
