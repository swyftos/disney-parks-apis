package com.disney.wdpro.dlr.fastpass_lib.common.model;

import com.disney.wdpro.fastpassui.business.model.PartyGuestResponse;
import com.disney.wdpro.fastpassui.model.EntitlementStatus;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassPartyGuestResponse extends PartyGuestResponse {
    public boolean canRedeem;

    public DLRFastPassPartyGuestResponse(String str, String str2, EntitlementStatus entitlementStatus, boolean z, boolean z2, boolean z3) {
        super(str, str2, entitlementStatus, z, z2);
        this.canRedeem = z3;
    }
}
