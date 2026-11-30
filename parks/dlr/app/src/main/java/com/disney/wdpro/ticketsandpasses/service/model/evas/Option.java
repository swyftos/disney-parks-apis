package com.disney.wdpro.ticketsandpasses.service.model.evas;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class Option implements Serializable {
    private static final long serialVersionUID = 1;
    private String optionType;
    private List<String> optionValue;

    public String getOptionType() {
        return this.optionType;
    }

    public List<String> getOptionValue() {
        return this.optionValue;
    }

    public void setOptionType(String str) {
        this.optionType = str;
    }

    public void setOptionValue(List<String> list) {
        this.optionValue = list;
    }
}
