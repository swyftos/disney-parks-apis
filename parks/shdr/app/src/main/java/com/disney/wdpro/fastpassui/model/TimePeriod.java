package com.disney.wdpro.fastpassui.model;

import java.io.Serializable;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class TimePeriod implements Serializable {
    private static final long serialVersionUID = 1;
    private final Date endTime;
    private final Period period;
    private final Date startTime;
    private final boolean valid;

    public TimePeriod(Date date, Date date2, boolean z, Period period) {
        this.startTime = new Date(date.getTime());
        this.endTime = new Date(date2.getTime());
        this.valid = z;
        this.period = period;
    }

    public Date getEndTime() {
        return new Date(this.endTime.getTime());
    }

    public Period getPeriod() {
        return this.period;
    }

    public Date getStartTime() {
        return new Date(this.startTime.getTime());
    }

    public boolean isValid() {
        return this.valid;
    }
}
