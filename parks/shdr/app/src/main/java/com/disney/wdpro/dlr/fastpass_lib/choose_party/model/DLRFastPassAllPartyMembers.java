package com.disney.wdpro.dlr.fastpass_lib.choose_party.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassAllPartyMembers implements Serializable, Parcelable {
    public static final Parcelable.Creator<DLRFastPassAllPartyMembers> CREATOR = new Parcelable.Creator() { // from class: com.disney.wdpro.dlr.fastpass_lib.choose_party.model.DLRFastPassAllPartyMembers.1
        @Override // android.os.Parcelable.Creator
        public DLRFastPassAllPartyMembers createFromParcel(Parcel parcel) {
            return new DLRFastPassAllPartyMembers(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public DLRFastPassAllPartyMembers[] newArray(int i) {
            return new DLRFastPassAllPartyMembers[0];
        }
    };
    private static final long serialVersionUID = 1;
    private List<DLRFastPassPartyMemberConflict> conflicts;
    private List<DLRFastPassPartyMember> partyMembers;
    private List<String> uncappedEligibleGuestXids;

    public static class Builder {
        private String activeGuestXid;
        private List<DLRFastPassPartyMemberConflict> conflicts;
        private List<DLRFastPassPartyMember> partyMembers;
        private List<String> uncappedEligibleGuestXids;

        public DLRFastPassAllPartyMembers build() {
            Preconditions.checkNotNull(this.partyMembers);
            Preconditions.checkNotNull(this.conflicts);
            return new DLRFastPassAllPartyMembers(this);
        }

        public Builder conflicts(List<DLRFastPassPartyMemberConflict> list) {
            this.conflicts = list;
            return this;
        }

        public Builder partyMembers(List<DLRFastPassPartyMember> list) {
            this.partyMembers = list;
            return this;
        }

        public Builder uncappedEligibleGuestXids(List<String> list) {
            this.uncappedEligibleGuestXids = list;
            return this;
        }
    }

    public DLRFastPassAllPartyMembers() {
    }

    protected DLRFastPassAllPartyMembers(Parcel parcel) {
        this.partyMembers = parcel.createTypedArrayList(DLRFastPassPartyMember.CREATOR);
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        this.uncappedEligibleGuestXids = arrayListNewArrayList;
        parcel.readStringList(arrayListNewArrayList);
        this.conflicts = parcel.createTypedArrayList(DLRFastPassPartyMemberConflict.CREATOR);
    }

    private DLRFastPassAllPartyMembers(Builder builder) {
        this.partyMembers = builder.partyMembers;
        this.conflicts = builder.conflicts;
        this.uncappedEligibleGuestXids = builder.uncappedEligibleGuestXids;
    }

    private List<String> getUncappedEligibleGuestXids() {
        return this.uncappedEligibleGuestXids;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<DLRFastPassPartyMemberConflict> getConflicts() {
        if (this.conflicts == null) {
            initializeConflicts();
        }
        return this.conflicts;
    }

    public List<DLRFastPassPartyMember> getPartyMembers() {
        return this.partyMembers;
    }

    public void initializeConflicts() {
        this.conflicts = Lists.newArrayList();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("\n");
        for (DLRFastPassPartyMember dLRFastPassPartyMember : this.partyMembers) {
            sb.append(dLRFastPassPartyMember.getName());
            sb.append(" - ");
            sb.append(dLRFastPassPartyMember.getId());
            sb.append("\n");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.partyMembers);
        parcel.writeStringList(this.uncappedEligibleGuestXids);
        parcel.writeTypedList(this.conflicts);
    }
}
