package com.disney.wdpro.ticketsandpasses.service.model.tms;

import com.disney.wdpro.ticketsandpasses.service.model.Name;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Option;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.Policy;
import com.google.common.base.p;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ProductInstance implements Serializable {
    private static final long serialVersionUID = 1;
    private p<List<String>> blockoutDates;
    private Map<String, Name> names;
    private p<List<Option>> options;
    private p<List<Policy>> policies;

    public p<List<String>> getBlockoutDates() {
        return this.blockoutDates;
    }

    public Map<String, Name> getNames() {
        return this.names;
    }

    public p<List<Option>> getOptions() {
        return this.options;
    }

    public p<List<Policy>> getPolicies() {
        return this.policies;
    }
}
