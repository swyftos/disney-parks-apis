package com.disney.wdpro.service.model.dining.explorer;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class ExplorerDiningAvailabilities implements Serializable {
    private static final long serialVersionUID = 1;
    private p<ExplorerDiningAvailability> availability = p.a();
    private p<List<ExplorerDiningAvailabilityError>> errors = p.a();

    public p<ExplorerDiningAvailability> getAvailability() {
        return this.availability;
    }

    public p<List<ExplorerDiningAvailabilityError>> getErrors() {
        return this.errors;
    }
}
