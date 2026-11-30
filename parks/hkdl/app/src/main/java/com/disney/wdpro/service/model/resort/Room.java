package com.disney.wdpro.service.model.resort;

import com.disney.wdpro.service.dto.RoomDTO;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class Room implements Serializable {
    private static final long serialVersionUID = 741802270219437679L;
    private final String roomDescription;
    private final String roomNumber;
    private final String roomTitle;
    private final String roomTypeCode;

    public static class Builder {
        private String roomDescription;
        private String roomNumber;
        private String roomTitle;
        private String roomTypeCode;

        public Builder(RoomDTO roomDTO) {
            if (roomDTO.getDescription().d()) {
                this.roomDescription = (String) roomDTO.getDescription().c();
            }
            if (roomDTO.getTypeCode().d()) {
                this.roomTypeCode = (String) roomDTO.getTypeCode().c();
            }
            if (roomDTO.getDescription().d()) {
                this.roomDescription = (String) roomDTO.getDescription().c();
            }
            if (roomDTO.getTypeCode().d()) {
                this.roomTypeCode = (String) roomDTO.getTypeCode().c();
            }
            if (roomDTO.getNumber().d()) {
                this.roomNumber = (String) roomDTO.getNumber().c();
            }
            if (roomDTO.getTitle().d()) {
                this.roomTitle = (String) roomDTO.getTitle().c();
            }
        }

        public Room build() {
            return new Room(this);
        }
    }

    protected Room(Builder builder) {
        this.roomDescription = builder.roomDescription;
        this.roomTypeCode = builder.roomTypeCode;
        this.roomNumber = builder.roomNumber;
        this.roomTitle = builder.roomTitle;
    }

    public String getRoomDescription() {
        return this.roomDescription;
    }

    public String getRoomNumber() {
        return this.roomNumber;
    }

    public String getRoomTitle() {
        return this.roomTitle;
    }

    public String getRoomTypeCode() {
        return this.roomTypeCode;
    }
}
