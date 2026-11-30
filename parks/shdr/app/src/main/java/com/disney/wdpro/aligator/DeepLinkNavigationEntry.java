package com.disney.wdpro.aligator;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DeepLinkNavigationEntry extends NavigationEntry {
    public static final Parcelable.Creator<DeepLinkNavigationEntry> CREATOR = new Parcelable.Creator() { // from class: com.disney.wdpro.aligator.DeepLinkNavigationEntry.1
        @Override // android.os.Parcelable.Creator
        public DeepLinkNavigationEntry createFromParcel(Parcel parcel) {
            return new DeepLinkNavigationEntry(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public DeepLinkNavigationEntry[] newArray(int i) {
            return new DeepLinkNavigationEntry[i];
        }
    };
    private boolean launchWithImplicitIntent;

    DeepLinkNavigationEntry(Parcel parcel) {
        super(parcel, (Uri) parcel.readValue(null));
        this.launchWithImplicitIntent = ((Boolean) parcel.readValue(null)).booleanValue();
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry
    public Class getInternalTargetClass() {
        return ((Uri) getTarget()).getClass();
    }

    public boolean willLaunchWithImplicitIntent() {
        return this.launchWithImplicitIntent;
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(getTarget());
        super.writeToParcel(parcel, i);
        parcel.writeValue(Boolean.valueOf(this.launchWithImplicitIntent));
    }
}
