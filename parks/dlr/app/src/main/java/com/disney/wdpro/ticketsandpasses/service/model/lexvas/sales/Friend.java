package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales;

import com.google.common.base.l;
import com.google.common.base.p;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class Friend {
    private static final int BAD_AGE = -1;
    private static final String BLANK_SPACE_SEPARATOR = " ";
    private String age;
    private String firstName;
    private String lastName;
    private String xid;
    private p<String> swid = p.a();
    private p<String> guid = p.a();
    private p<String> middleName = p.a();
    private p<String> birthdate = p.a();
    private p<String> avatarId = p.a();

    public int getAge() {
        try {
            return Integer.parseInt(this.age);
        } catch (NumberFormatException unused) {
            return BAD_AGE;
        }
    }

    public String getAvatarId() {
        p<String> pVar = this.avatarId;
        return pVar == null ? "" : (String) pVar.g("");
    }

    public String getBirthdate() {
        p<String> pVar = this.birthdate;
        return pVar == null ? "" : (String) pVar.g("");
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getFullName() {
        return l.k(" ").l().g(this.firstName, this.middleName, new Object[]{this.lastName});
    }

    public String getGuid() {
        p<String> pVar = this.guid;
        return pVar == null ? "" : (String) pVar.g("");
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getMiddleName() {
        p<String> pVar = this.middleName;
        return pVar == null ? "" : (String) pVar.g("");
    }

    public String getSwid() {
        p<String> pVar = this.swid;
        return pVar == null ? "" : (String) pVar.g("");
    }

    public String getXid() {
        return this.xid;
    }
}
