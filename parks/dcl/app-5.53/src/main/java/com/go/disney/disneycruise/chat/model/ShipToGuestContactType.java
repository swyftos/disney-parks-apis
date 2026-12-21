package com.go.disney.disneycruise.chat.model;

import com.android.tools.r8.RecordTag;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ShipToGuestContactType extends RecordTag {
    private final String key;
    private final String localPartJid;
    private final int order;

    private /* synthetic */ boolean $record$equals(Object obj) {
        if (!(obj instanceof ShipToGuestContactType)) {
            return false;
        }
        ShipToGuestContactType shipToGuestContactType = (ShipToGuestContactType) obj;
        return this.order == shipToGuestContactType.order && Objects.equals(this.key, shipToGuestContactType.key) && Objects.equals(this.localPartJid, shipToGuestContactType.localPartJid);
    }

    private /* synthetic */ Object[] $record$getFieldsAsObjects() {
        return new Object[]{this.key, this.localPartJid, Integer.valueOf(this.order)};
    }

    public ShipToGuestContactType(String key, String localPartJid, int order) {
        this.key = key;
        this.localPartJid = localPartJid;
        this.order = order;
    }

    public final boolean equals(Object o) {
        return $record$equals(o);
    }

    public final int hashCode() {
        return ShipToGuestContactType$$ExternalSyntheticRecord1.m(this.order, this.key, this.localPartJid);
    }

    public String key() {
        return this.key;
    }

    public String localPartJid() {
        return this.localPartJid;
    }

    public int order() {
        return this.order;
    }

    public final String toString() {
        return ShipToGuestContactType$$ExternalSyntheticRecord0.m($record$getFieldsAsObjects(), ShipToGuestContactType.class, "key;localPartJid;order");
    }
}
