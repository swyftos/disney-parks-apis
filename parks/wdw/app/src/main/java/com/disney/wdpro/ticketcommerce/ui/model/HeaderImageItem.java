package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;

/* JADX INFO: loaded from: classes28.dex */
public class HeaderImageItem implements g {
    private String imageURL;
    private int placeHolderResource;

    public HeaderImageItem(String str, int i) {
        this.imageURL = str;
        this.placeHolderResource = i;
    }

    public String getImageURL() {
        return this.imageURL;
    }

    public int getPlaceHolderResource() {
        return this.placeHolderResource;
    }

    public int getViewType() {
        return RecyclerViewConstants.HEADER_IMAGE_ITEM;
    }
}
