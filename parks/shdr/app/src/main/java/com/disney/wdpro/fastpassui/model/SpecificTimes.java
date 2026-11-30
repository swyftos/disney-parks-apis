package com.disney.wdpro.fastpassui.model;

import java.io.Serializable;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class SpecificTimes implements Serializable {
    private static final long serialVersionUID = 1;
    private final Date time;
    private final boolean valid;

    public SpecificTimes(Date date, boolean z) {
        this.time = new Date(date.getTime());
        this.valid = z;
    }

    public Date getLocalTime() {
        return new Date(this.time.getTime());
    }

    public boolean isValid() {
        return this.valid;
    }
}
