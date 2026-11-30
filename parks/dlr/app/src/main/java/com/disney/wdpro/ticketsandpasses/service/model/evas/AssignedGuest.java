package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class AssignedGuest implements Serializable {
    private static final String XID_IDENTIFIER_TYPE = "XID";
    private static final long serialVersionUID = 1;
    private p<String> firstName = p.a();
    private p<String> lastName = p.a();
    private p<String> nickname = p.a();
    private p<String> profileId = p.a();
    private p<String> profileIdentifierType = p.a();
    private p<String> avatarId = p.a();
    private p<String> birthdate = p.a();

    public p<String> getAvatarId() {
        return this.avatarId;
    }

    public p<String> getBirthdate() {
        return this.birthdate;
    }

    public p<String> getFirstName() {
        return this.firstName;
    }

    public p<String> getLastName() {
        return this.lastName;
    }

    public p<String> getNickname() {
        return this.nickname;
    }

    public p<String> getProfileId() {
        return this.profileId;
    }

    public p<String> getProfileIdentifierType() {
        return this.profileIdentifierType;
    }

    public boolean isIdentifierTypeXid() {
        return XID_IDENTIFIER_TYPE.equals(getProfileIdentifierType().h());
    }
}
