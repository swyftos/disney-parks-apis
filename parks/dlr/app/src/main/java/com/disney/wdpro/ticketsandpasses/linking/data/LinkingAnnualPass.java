package com.disney.wdpro.ticketsandpasses.linking.data;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class LinkingAnnualPass extends LinkingTicket {
    public static final Parcelable.Creator<LinkingAnnualPass> CREATOR = new Parcelable.Creator<LinkingAnnualPass>() { // from class: com.disney.wdpro.ticketsandpasses.linking.data.LinkingAnnualPass.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LinkingAnnualPass createFromParcel(Parcel parcel) {
            return new LinkingAnnualPass(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LinkingAnnualPass[] newArray(int i) {
            return new LinkingAnnualPass[i];
        }
    };

    @Override // com.disney.wdpro.ticketsandpasses.linking.data.LinkingTicket, com.disney.wdpro.ticketsandpasses.linking.data.LinkingEntitlement
    public LinkingEntitlement.Type getType() {
        return LinkingEntitlement.Type.LINKING_ANNUAL_PASS;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.data.LinkingTicket, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
    }

    public LinkingAnnualPass(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List<String> list) {
        super(str, str2, str3, str4, str5, str6, str7, str8, list);
    }

    private LinkingAnnualPass(Parcel parcel) {
        super(parcel);
    }
}
