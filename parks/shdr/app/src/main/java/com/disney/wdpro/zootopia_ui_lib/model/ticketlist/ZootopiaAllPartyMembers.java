package com.disney.wdpro.zootopia_ui_lib.model.ticketlist;

import com.google.common.collect.Lists;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class ZootopiaAllPartyMembers implements Serializable {
    private static final long serialVersionUID = 1;
    private List<ZootopiaPartyMemberConflict> conflicts;
    private List<ZootopiaPartyMember> partyMembers;

    public List<ZootopiaPartyMemberConflict> getConflicts() {
        if (this.conflicts == null) {
            initializeConflicts();
        }
        return this.conflicts;
    }

    public List<ZootopiaPartyMember> getPartyMembers() {
        return this.partyMembers;
    }

    public void initializeConflicts() {
        this.conflicts = Lists.newArrayList();
    }

    public void setConflicts(List<ZootopiaPartyMemberConflict> list) {
        this.conflicts = list;
    }

    public void setPartyMembers(List<ZootopiaPartyMember> list) {
        this.partyMembers = list;
    }
}
