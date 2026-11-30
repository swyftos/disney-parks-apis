package com.disney.wdpro.ticketsandpasses.service.model.tms;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class AssignedGuest implements Serializable {
    private p<String> firstName = p.a();
    private p<String> lastName = p.a();
    private p<String> nickname = p.a();

    public p<String> getFirstName() {
        return this.firstName;
    }

    public p<String> getLastName() {
        return this.lastName;
    }

    public p<String> getNickname() {
        return this.nickname;
    }
}
