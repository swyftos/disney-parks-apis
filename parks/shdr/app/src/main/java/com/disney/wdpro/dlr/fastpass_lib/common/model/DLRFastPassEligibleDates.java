package com.disney.wdpro.dlr.fastpass_lib.common.model;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassEligibleDates implements Serializable {
    private static final long serialVersionUID = 1;
    private List<Date> dates;

    public List<Date> getDates() {
        return this.dates;
    }

    public void setDates(List<Date> list) {
        this.dates = list;
    }
}
