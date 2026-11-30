package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class Owner implements Serializable {
    private static final long serialVersionUID = 1;
    private p<String> ownerType = p.a();
    private p<String> profileId = p.a();

    public p<String> getOwnerType() {
        return this.ownerType;
    }

    public p<String> getProfileId() {
        return this.profileId;
    }
}
