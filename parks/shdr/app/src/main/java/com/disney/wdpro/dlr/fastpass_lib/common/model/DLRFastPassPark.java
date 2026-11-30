package com.disney.wdpro.dlr.fastpass_lib.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dlr.fastpass_lib.choose_party.model.DLRFastPassPartyMemberConflict;
import com.disney.wdpro.fastpassui.model.SpecificTimes;
import com.disney.wdpro.fastpassui.model.TimePeriod;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassPark implements Parcelable {
    public static final Parcelable.Creator<DLRFastPassPark> CREATOR = new Parcelable.Creator<DLRFastPassPark>() { // from class: com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassPark.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DLRFastPassPark createFromParcel(Parcel parcel) {
            return new DLRFastPassPark(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DLRFastPassPark[] newArray(int i) {
            return new DLRFastPassPark[i];
        }
    };
    private List<DLRFastPassPartyMemberConflict> conflicts;
    private List<SpecificTimes> specificTimes;
    private List<TimePeriod> timePeriods;

    private DLRFastPassPark(Parcel parcel) {
        this.timePeriods = new ArrayList();
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            TimePeriod timePeriod = (TimePeriod) parcel.readSerializable();
            if (timePeriod != null) {
                this.timePeriods.add(timePeriod);
            }
        }
        this.specificTimes = new ArrayList();
        int i3 = parcel.readInt();
        for (int i4 = 0; i4 < i3; i4++) {
            SpecificTimes specificTimes = (SpecificTimes) parcel.readSerializable();
            if (specificTimes != null) {
                this.specificTimes.add(specificTimes);
            }
        }
        this.conflicts = parcel.createTypedArrayList(DLRFastPassPartyMemberConflict.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<DLRFastPassPartyMemberConflict> getConflicts() {
        if (this.conflicts == null) {
            setConflicts(Lists.newArrayList());
        }
        return this.conflicts;
    }

    List<SpecificTimes> getSpecificTimes() {
        return this.specificTimes;
    }

    public List<TimePeriod> getTimePeriods() {
        return this.timePeriods;
    }

    public void setConflicts(List<DLRFastPassPartyMemberConflict> list) {
        this.conflicts = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.timePeriods.size());
        Iterator<TimePeriod> it = this.timePeriods.iterator();
        while (it.hasNext()) {
            parcel.writeSerializable(it.next());
        }
        parcel.writeInt(this.specificTimes.size());
        Iterator<SpecificTimes> it2 = this.specificTimes.iterator();
        while (it2.hasNext()) {
            parcel.writeSerializable(it2.next());
        }
        parcel.writeTypedList(this.conflicts);
    }
}
