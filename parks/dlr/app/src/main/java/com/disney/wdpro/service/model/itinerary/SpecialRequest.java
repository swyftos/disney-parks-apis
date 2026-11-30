package com.disney.wdpro.service.model.itinerary;

import com.disney.wdpro.service.dto.ItineraryDTO;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class SpecialRequest implements Serializable {
    private static final long serialVersionUID = 1;
    private final String code;
    private final String name;
    private final SpecialRequestType type;

    public static class Builder {
        private String code;
        private String name;
        private SpecialRequestType type;

        public Builder(ItineraryDTO.SpecialRequestDTO specialRequestDTO) {
            if (specialRequestDTO.getCode().d()) {
                this.code = (String) specialRequestDTO.getCode().c();
            }
            if (specialRequestDTO.getName().d()) {
                this.name = (String) specialRequestDTO.getName().c();
            }
            if (specialRequestDTO.getType().d()) {
                this.type = SpecialRequestType.findType((String) specialRequestDTO.getType().c());
            }
        }

        public SpecialRequest build() {
            return new SpecialRequest(this);
        }

        public Builder code(String str) {
            this.code = str;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder type(SpecialRequestType specialRequestType) {
            this.type = specialRequestType;
            return this;
        }
    }

    protected SpecialRequest(Builder builder) {
        this.code = builder.code;
        this.name = builder.name;
        this.type = builder.type;
    }

    public String getCode() {
        return this.code;
    }

    public String getName() {
        return this.name;
    }

    public SpecialRequestType getType() {
        return this.type;
    }
}
