package com.disney.wdpro.facilityui.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR \u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR \u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/facilityui/model/Description;", "Ljava/io/Serializable;", "<init>", "()V", "title", "Lcom/disney/wdpro/facilityui/model/DescriptionDetail;", "getTitle", "()Lcom/disney/wdpro/facilityui/model/DescriptionDetail;", "setTitle", "(Lcom/disney/wdpro/facilityui/model/DescriptionDetail;)V", "description", "getDescription", "setDescription", "ticket", "getTicket", "setTicket", "shortDescription", "getShortDescription", "setShortDescription", "groupTag", "getGroupTag", "setGroupTag", "facilityId", "Lcom/disney/wdpro/facilityui/model/DescriptionFacility;", "getFacilityId", "()Lcom/disney/wdpro/facilityui/model/DescriptionFacility;", "setFacilityId", "(Lcom/disney/wdpro/facilityui/model/DescriptionFacility;)V", "productUnitLabel", "Lcom/disney/wdpro/facilityui/model/DescriptionProductUnit;", "getProductUnitLabel", "()Lcom/disney/wdpro/facilityui/model/DescriptionProductUnit;", "setProductUnitLabel", "(Lcom/disney/wdpro/facilityui/model/DescriptionProductUnit;)V", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Description implements Serializable {

    @SerializedName("description")
    private DescriptionDetail description;
    private DescriptionFacility facilityId;

    @SerializedName("groupTag")
    private DescriptionDetail groupTag;
    private DescriptionProductUnit productUnitLabel;

    @SerializedName("shortDescription")
    private DescriptionDetail shortDescription;

    @SerializedName("ticketId")
    private DescriptionDetail ticket;

    @SerializedName("title")
    private DescriptionDetail title;

    public final DescriptionDetail getDescription() {
        return this.description;
    }

    public final DescriptionFacility getFacilityId() {
        return this.facilityId;
    }

    public final DescriptionDetail getGroupTag() {
        return this.groupTag;
    }

    public final DescriptionProductUnit getProductUnitLabel() {
        return this.productUnitLabel;
    }

    public final DescriptionDetail getShortDescription() {
        return this.shortDescription;
    }

    public final DescriptionDetail getTicket() {
        return this.ticket;
    }

    public final DescriptionDetail getTitle() {
        return this.title;
    }

    public final void setDescription(DescriptionDetail descriptionDetail) {
        this.description = descriptionDetail;
    }

    public final void setFacilityId(DescriptionFacility descriptionFacility) {
        this.facilityId = descriptionFacility;
    }

    public final void setGroupTag(DescriptionDetail descriptionDetail) {
        this.groupTag = descriptionDetail;
    }

    public final void setProductUnitLabel(DescriptionProductUnit descriptionProductUnit) {
        this.productUnitLabel = descriptionProductUnit;
    }

    public final void setShortDescription(DescriptionDetail descriptionDetail) {
        this.shortDescription = descriptionDetail;
    }

    public final void setTicket(DescriptionDetail descriptionDetail) {
        this.ticket = descriptionDetail;
    }

    public final void setTitle(DescriptionDetail descriptionDetail) {
        this.title = descriptionDetail;
    }
}
