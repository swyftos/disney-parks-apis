package com.disney.wdpro.fastpassui.model;

import com.google.common.collect.Maps;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PartyMember implements Serializable {
    private static final long serialVersionUID = 1;
    private String avatarId;
    private boolean gxpEligible;
    private Map<String, Link> links;
    private int mepSerialNumber;
    private PartyMemberName name;

    @SerializedName("id")
    private final String partyMemberId;

    public PartyMember(String str) {
        this.partyMemberId = str;
    }

    public PartyMember(String str, PartyMemberName partyMemberName, int i, String str2, boolean z, Map<String, Link> map) {
        this.partyMemberId = str;
        this.name = partyMemberName;
        this.mepSerialNumber = i;
        this.avatarId = str2;
        this.gxpEligible = z;
        this.links = map == null ? Maps.newHashMap() : map;
    }

    public boolean equals(Object obj) {
        String str;
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            PartyMember partyMember = (PartyMember) obj;
            if (this.mepSerialNumber == partyMember.mepSerialNumber && ((str = this.partyMemberId) == null ? partyMember.partyMemberId == null : str.equals(partyMember.partyMemberId))) {
                return true;
            }
        }
        return false;
    }

    public String getAvatarId() {
        return this.avatarId;
    }

    public String getId() {
        return this.partyMemberId;
    }

    public Map<String, Link> getLinks() {
        return this.links;
    }

    public int getMepSerialNumber() {
        return this.mepSerialNumber;
    }

    public PartyMemberName getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.partyMemberId;
        return ((str != null ? str.hashCode() : 0) * 31) + this.mepSerialNumber;
    }

    public boolean isGxpEligible() {
        return this.gxpEligible;
    }
}
