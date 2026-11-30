package com.disney.wdpro.ticketsandpasses.service.model;

import com.google.common.collect.n1;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class TicketAgeMismatch {
    private List<Option> options;

    public static class Option {
        private String optionType;
        private List<String> optionValue;

        public String getOptionType() {
            return this.optionType;
        }

        public List<String> getOptionValue() {
            return this.optionValue;
        }
    }

    public List<Option> getOptions() {
        List<Option> list = this.options;
        return list == null ? n1.i() : list;
    }
}
