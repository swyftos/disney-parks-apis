package com.disney.wdpro.fastpassui.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class GuestConflicts implements Serializable {
    private static final long serialVersionUID = 1;
    private final List<Conflict> conflicts;
    private final String guestXid;

    public GuestConflicts(String str, List<Conflict> list) {
        this.guestXid = str;
        this.conflicts = list;
    }

    public List<Conflict> getConflicts() {
        return this.conflicts;
    }

    public String getGuestXid() {
        return this.guestXid;
    }
}
