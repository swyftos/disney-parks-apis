package com.disney.wdpro.guestphotolib.model;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.guestphotolib.utils.GuestPhotoConstants;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class GuestImageModel implements Serializable, RecyclerViewType {
    public String assembledImageUrl;
    public String firstName;
    public String imageUrl;
    public String lastName;
    public String mobile;
    public String swid;
    public String visualId;

    public String getAssembledImageUrl() {
        return this.assembledImageUrl;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getMobile() {
        return this.mobile;
    }

    public String getSwid() {
        return this.swid;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return GuestPhotoConstants.GUEST_PHOTO_IMAGE_TYPE;
    }

    public String getVisualId() {
        return this.visualId;
    }

    public void setAssembledImageUrl(String str) {
        this.assembledImageUrl = str;
    }
}
